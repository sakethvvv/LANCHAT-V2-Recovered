package com.saketh.lanchat.network

import android.util.Log
import com.saketh.lanchat.network.protocol.FrameCodec
import com.saketh.lanchat.network.protocol.LegacyHandshakeCodec
import com.saketh.lanchat.network.protocol.ChatMessagePacket
import com.saketh.lanchat.network.protocol.MessageAckPacket
import com.saketh.lanchat.network.protocol.MessagePacketCodec
import com.saketh.lanchat.network.protocol.ContactPacketCodec
import com.saketh.lanchat.network.protocol.ContactRequestPacket
import com.saketh.lanchat.network.protocol.ContactDecisionPacket
import com.saketh.lanchat.network.protocol.PeerHandshake
import com.saketh.lanchat.security.LegacyCryptoProtocol
import com.saketh.lanchat.security.PeerIdentity
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.DataInputStream
import java.io.DataOutputStream
import java.io.IOException
import java.net.InetSocketAddress
import java.net.ServerSocket
import java.net.Socket
import java.net.SocketException
import java.net.SocketTimeoutException
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicLong
import javax.crypto.SecretKey

enum class PeerConnectionStatus {
    DISCONNECTED,
    CONNECTING,
    CONNECTED,
    ERROR
}

data class PeerConnectionState(
    val status: PeerConnectionStatus,
    val error: String? = null,
    val generation: Long = 0L,
    val peerAddress: PeerAddress? = null
)

data class PeerAddress(
    val deviceId: String,
    val displayName: String,
    val host: String,
    val port: Int,
    val publicKey: String
)

sealed interface PeerMessageEvent {
    data class IncomingMessage(
        val peerDeviceId: String,
        val peerDisplayName: String,
        val peerHost: String,
        val peerPort: Int,
        val peerPublicKey: String,
        val packet: ChatMessagePacket
    ) : PeerMessageEvent

    data class MessageAcknowledged(
        val peerDeviceId: String,
        val packet: MessageAckPacket
    ) : PeerMessageEvent

    data class ContactRequest(
        val peerDeviceId: String,
        val packet: ContactRequestPacket
    ) : PeerMessageEvent

    data class ContactDecision(
        val peerDeviceId: String,
        val packet: ContactDecisionPacket
    ) : PeerMessageEvent

    data class RawApplicationPacket(
        val peerDeviceId: String,
        val payload: ByteArray
    ) : PeerMessageEvent
}

class PeerConnectionManager(
    private val identity: PeerIdentity,
    private val scope: CoroutineScope,
    private val staleSessionReplaceMs: Long = STALE_SESSION_REPLACE_MS
) {
    private val peerStatesLock = Any()
    private val connectionLock = Any()
    private val serverStartMutex = Mutex()
    private val connectLocks = ConcurrentHashMap<String, Mutex>()
    private val sessions = ConcurrentHashMap<String, PeerSession>()
    private val sessionGenerationCounter = AtomicLong(0L)
    private val messageEventsChannel = Channel<PeerMessageEvent>(MESSAGE_EVENT_BUFFER_CAPACITY)
    private val mutablePeerStates = kotlinx.coroutines.flow.MutableStateFlow<
        Map<String, PeerConnectionState>
    >(emptyMap())
    private val mutableServerRunning = kotlinx.coroutines.flow.MutableStateFlow(false)
    private val mutableServerError = kotlinx.coroutines.flow.MutableStateFlow<String?>(null)

    @Volatile
    private var serverSocket: ServerSocket? = null

    @Volatile
    private var acceptJob: Job? = null

    val peerStates: kotlinx.coroutines.flow.StateFlow<Map<String, PeerConnectionState>> =
        mutablePeerStates
    val serverRunning: kotlinx.coroutines.flow.StateFlow<Boolean> = mutableServerRunning
    val serverError: kotlinx.coroutines.flow.StateFlow<String?> = mutableServerError
    val messageEvents = messageEventsChannel.receiveAsFlow()

    suspend fun startServer(port: Int = DEFAULT_PORT): Int = serverStartMutex.withLock {
        serverSocket?.takeUnless(ServerSocket::isClosed)?.let { return@withLock it.localPort }
        withContext(Dispatchers.IO) {
            val server = ServerSocket()
            try {
                server.reuseAddress = true
                server.bind(InetSocketAddress(port), SERVER_BACKLOG)
            } catch (exception: Exception) {
                closeQuietly(server)
                mutableServerError.value = exception.message ?: "Unable to listen for LAN connections"
                throw exception
            }
            serverSocket = server
            mutableServerError.value = null
            mutableServerRunning.value = true
            acceptJob = scope.launch(Dispatchers.IO) { acceptConnections(server) }
            server.localPort
        }
    }

    suspend fun connect(peer: PeerAddress): Boolean {
        require(peer.deviceId.isNotBlank())
        require(peer.deviceId != identity.deviceId) { "A device cannot connect to itself" }
        require(peer.host.isNotBlank())
        require(peer.port in 1..MAX_PORT)
        val lock = connectLocks.computeIfAbsent(peer.deviceId) { Mutex() }
        return lock.withLock {
            val current = sessions[peer.deviceId]
            if (
                current?.isConnected() == true &&
                current.isOutgoing == prefersOutgoing(peer.deviceId) &&
                !isSessionStaleForReplacement(current)
            ) {
                return@withLock true
            }
            updatePeerState(peer.deviceId, PeerConnectionState(PeerConnectionStatus.CONNECTING))
            try {
                withContext(Dispatchers.IO) {
                    connectBlocking(peer)
                }
            } catch (cancellation: CancellationException) {
                updatePeerState(
                    peer.deviceId,
                    PeerConnectionState(PeerConnectionStatus.DISCONNECTED)
                )
                throw cancellation
            } catch (exception: Exception) {
                if (isConnected(peer.deviceId)) {
                    updatePeerState(
                        peer.deviceId,
                        PeerConnectionState(PeerConnectionStatus.CONNECTED)
                    )
                    true
                } else {
                    updatePeerState(
                        peer.deviceId,
                        PeerConnectionState(
                            PeerConnectionStatus.ERROR,
                            exception.message ?: "Could not connect to this device"
                        )
                    )
                    false
                }
            }
        }
    }

    suspend fun disconnect(peerDeviceId: String) {
        val session = sessions[peerDeviceId] ?: return
        withContext(Dispatchers.IO) {
            try {
                sendPacket(session, DISCONNECT_PACKET)
            } catch (_: IOException) {
                closeSession(session, null)
            } finally {
                closeSession(session, null)
            }
        }
    }

    fun isConnected(peerDeviceId: String): Boolean =
        sessions[peerDeviceId]?.isConnected() == true

    suspend fun sendChatMessage(peerDeviceId: String, packet: ChatMessagePacket): Boolean {
        require(packet.conversationId == identity.deviceId)
        require(packet.senderDeviceId == identity.deviceId)
        val payload = MessagePacketCodec.encodeChatMessage(packet)
        return sendApplicationPacket(peerDeviceId, payload)
    }

    suspend fun sendMessageAcknowledgement(
        peerDeviceId: String,
        packet: MessageAckPacket
    ): Boolean {
        require(packet.conversationId == peerDeviceId)
        require(packet.status == MessagePacketCodec.DELIVERED_STATUS)
        return sendApplicationPacket(
            peerDeviceId,
            MessagePacketCodec.encodeMessageAck(packet)
        )
    }

    suspend fun sendApplicationPacket(
        peerDeviceId: String,
        payload: ByteArray
    ): Boolean = sendEncryptedPayload(peerDeviceId, payload)

    suspend fun sendContactRequest(peerDeviceId: String, packet: ContactRequestPacket): Boolean =
        sendApplicationPacket(peerDeviceId, ContactPacketCodec.encodeRequest(packet))

    suspend fun sendContactDecision(peerDeviceId: String, accepted: Boolean): Boolean =
        sendApplicationPacket(
            peerDeviceId,
            ContactPacketCodec.encodeDecision(ContactDecisionPacket(identity.deviceId, accepted))
        )

    fun closeAllSessions(reason: String) {
        val snapshot = sessions.values.toList()
        if (snapshot.isEmpty()) return
        Log.i(TAG, "Closing ${snapshot.size} active session(s) reason=$reason")
        snapshot.forEach { session ->
            closeSession(session, null, reason)
        }
    }

    fun close() {
        messageEventsChannel.close()
        serverSocket?.let(::closeQuietly)
        serverSocket = null
        acceptJob?.cancel()
        acceptJob = null
        mutableServerRunning.value = false
        sessions.values.toList().forEach { session -> closeSession(session, null, "manager closed") }
    }

    private suspend fun acceptConnections(server: ServerSocket) {
        try {
            while (scope.coroutineContext.isActive && !server.isClosed) {
                val socket = server.accept()
                scope.launch(Dispatchers.IO) { acceptIncoming(socket) }
            }
        } catch (exception: SocketException) {
            if (scope.coroutineContext.isActive && !server.isClosed) {
                mutableServerError.value = exception.message ?: "LAN listener stopped unexpectedly"
            }
        } catch (exception: IOException) {
            if (scope.coroutineContext.isActive && !server.isClosed) {
                mutableServerError.value = exception.message ?: "LAN listener stopped unexpectedly"
            }
        } finally {
            if (serverSocket === server) {
                serverSocket = null
                mutableServerRunning.value = false
            }
        }
    }

    private fun connectBlocking(peer: PeerAddress): Boolean {
        val socket = Socket()
        try {
            socket.connect(InetSocketAddress(peer.host, peer.port), CONNECT_TIMEOUT_MS)
            socket.soTimeout = HANDSHAKE_TIMEOUT_MS
            val input = DataInputStream(socket.getInputStream())
            val output = DataOutputStream(socket.getOutputStream())
            writeFrame(
                output,
                HANDSHAKE_MARKER,
                LegacyHandshakeCodec.encodeHandshake(
                    identity.deviceId,
                    identity.displayName,
                    identity.publicKeyBase64,
                    serverSocket?.localPort ?: DEFAULT_PORT
                )
            )
            val response = FrameCodec.read(input)
            require(response.marker == HANDSHAKE_MARKER) {
                "Peer returned an invalid handshake frame"
            }
            val ack = LegacyHandshakeCodec.decodeHandshakeAck(response.payload)
            require(ack.accepted) { "The peer rejected the connection" }
            require(ack.deviceId == peer.deviceId) {
                "The device identity in the response does not match discovery"
            }
            if (peer.publicKey.isNotBlank()) {
                val discoveredKey = LegacyCryptoProtocol.decodePublicKey(peer.publicKey)
                val acknowledgedKey = LegacyCryptoProtocol.decodePublicKey(ack.publicKey)
                require(discoveredKey.encoded.contentEquals(acknowledgedKey.encoded)) {
                    "The peer public key does not match its LAN advertisement"
                }
            }
            val sessionKey = identity.deriveSessionKey(ack.publicKey)
            socket.tcpNoDelay = true
            socket.keepAlive = true
            socket.soTimeout = READ_TIMEOUT_MS
            val session = PeerSession(
                generation = sessionGenerationCounter.incrementAndGet(),
                peerDeviceId = ack.deviceId,
                peerDisplayName = ack.displayName,
                peerHost = peer.host,
                peerPort = peer.port,
                peerPublicKey = ack.publicKey,
                isOutgoing = true,
                socket = socket,
                input = input,
                output = output,
                sessionKey = sessionKey
            )
            Log.i(TAG, "Outgoing handshake complete peer=${ack.deviceId} gen=${session.generation}")
            if (installSession(session)) return true
            return isConnected(peer.deviceId)
        } catch (exception: Exception) {
            Log.w(TAG, "Outgoing connect failed peer=${peer.deviceId}: ${exception.javaClass.simpleName}: ${exception.message}")
            closeQuietly(socket)
            throw exception
        }
    }

    private fun acceptIncoming(socket: Socket) {
        try {
            socket.soTimeout = HANDSHAKE_TIMEOUT_MS
            val input = DataInputStream(socket.getInputStream())
            val output = DataOutputStream(socket.getOutputStream())
            val request = FrameCodec.read(input)
            require(request.marker == HANDSHAKE_MARKER) {
                "Peer sent an invalid handshake frame"
            }
            val handshake = LegacyHandshakeCodec.decodeHandshake(request.payload)
            require(handshake.deviceId != identity.deviceId) { "A device cannot connect to itself" }
            val sessionKey = identity.deriveSessionKey(handshake.publicKey)
            writeFrame(
                output,
                HANDSHAKE_MARKER,
                LegacyHandshakeCodec.encodeHandshakeAck(
                    identity.deviceId,
                    identity.displayName,
                    identity.publicKeyBase64,
                    accepted = true
                )
            )
            socket.tcpNoDelay = true
            socket.keepAlive = true
            socket.soTimeout = READ_TIMEOUT_MS
            val peerHost = socket.inetAddress.hostAddress
                ?: throw IOException("Incoming peer address is unavailable")
            val session = PeerSession(
                generation = sessionGenerationCounter.incrementAndGet(),
                peerDeviceId = handshake.deviceId,
                peerDisplayName = handshake.displayName,
                peerHost = peerHost,
                peerPort = handshake.port,
                peerPublicKey = handshake.publicKey,
                isOutgoing = false,
                socket = socket,
                input = input,
                output = output,
                sessionKey = sessionKey
            )
            Log.i(TAG, "Incoming handshake complete peer=${handshake.deviceId} gen=${session.generation}")
            if (installSession(session) && prefersOutgoing(handshake.deviceId)) {
                val peer = PeerAddress(
                    deviceId = handshake.deviceId,
                    displayName = handshake.displayName,
                    host = peerHost,
                    port = handshake.port,
                    publicKey = handshake.publicKey
                )
                scope.launch(Dispatchers.IO) {
                    delay(PREFERRED_CONNECTION_DELAY_MS)
                    connect(peer)
                }
            }
        } catch (exception: Exception) {
            Log.w(TAG, "Incoming handshake failed: ${exception.javaClass.simpleName}: ${exception.message}")
            closeQuietly(socket)
        }
    }

    private fun installSession(session: PeerSession): Boolean {
        val previous: PeerSession?
        val installed: Boolean
        val candidatePreferred: Boolean
        val previousPreferred: Boolean
        val previousStale: Boolean
        synchronized(connectionLock) {
            previous = sessions[session.peerDeviceId]
            candidatePreferred = session.isOutgoing == prefersOutgoing(session.peerDeviceId)
            previousPreferred = previous?.isConnected() == true &&
                previous.isOutgoing == prefersOutgoing(session.peerDeviceId)
            previousStale = previous != null && isSessionStaleForReplacement(previous)
            installed = previous == null || !previous.isConnected() ||
                candidatePreferred || previousStale
            if (installed) {
                sessions[session.peerDeviceId] = session
                updatePeerState(
                    session.peerDeviceId,
                    PeerConnectionState(
                        status = PeerConnectionStatus.CONNECTED,
                        generation = session.generation,
                        peerAddress = PeerAddress(
                            deviceId = session.peerDeviceId,
                            displayName = session.peerDisplayName,
                            host = session.peerHost,
                            port = session.peerPort,
                            publicKey = session.peerPublicKey
                        )
                    )
                )
            }
        }
        Log.i(
            TAG,
            "installSession peer=${session.peerDeviceId} gen=${session.generation} " +
                "outgoing=${session.isOutgoing} candidatePreferred=$candidatePreferred " +
                "prevGen=${previous?.generation} prevPreferred=$previousPreferred " +
                "prevStale=$previousStale installed=$installed"
        )
        if (!installed) {
            session.close()
            return false
        }
        if (previous != null && previous !== session) {
            previous.close()
        }
        launchSessionJobs(session)
        return true
    }

    private fun isSessionStaleForReplacement(previous: PeerSession): Boolean =
        elapsedSince(previous.lastReceivedAt.get()) >= staleSessionReplaceMs

    private fun launchSessionJobs(session: PeerSession) {
        session.readerJob = scope.launch(Dispatchers.IO) { readLoop(session) }
        session.heartbeatJob = scope.launch(Dispatchers.IO) {
            try {
                while (isActive && session.isConnected()) {
                    delay(HEARTBEAT_INTERVAL_MS)
                    if (elapsedSince(session.lastReceivedAt.get()) >= HEARTBEAT_TIMEOUT_MS) {
                        throw SocketTimeoutException("Peer heartbeat timed out")
                    }
                    sendPacket(session, PING_PACKET)
                }
            } catch (cancellation: CancellationException) {
                throw cancellation
            } catch (exception: Exception) {
                closeSession(session, exception.message)
            }
        }
    }

    private suspend fun readLoop(session: PeerSession) {
        try {
            while (session.isConnected()) {
                val frame = FrameCodec.read(session.input)
                require(frame.marker == ENCRYPTED_MARKER) {
                    "Peer sent a non-encrypted packet after the handshake"
                }
                val cleartext = LegacyCryptoProtocol.decrypt(session.sessionKey, frame.payload)
                session.lastReceivedAt.set(now())
                val packetType = JSONObject(String(cleartext, Charsets.UTF_8)).getInt("type")
                when (packetType) {
                    PING_PACKET -> sendPacket(session, PONG_PACKET)
                    PONG_PACKET -> Unit
                    DISCONNECT_PACKET -> {
                        closeSession(session, null)
                        return
                    }
                    CHAT_MESSAGE_PACKET -> {
                        val packet = MessagePacketCodec.decodeChatMessage(cleartext)
                        require(packet.conversationId == session.peerDeviceId) {
                            "Peer sent a message for a different conversation"
                        }
                        require(packet.senderDeviceId == session.peerDeviceId) {
                            "Peer message sender does not match the connection"
                        }
                        Log.d(
                            TAG,
                            "Received CHAT_MESSAGE peer=${session.peerDeviceId} " +
                                "gen=${session.generation} msg=${packet.messageId}"
                        )
                        messageEventsChannel.send(
                            PeerMessageEvent.IncomingMessage(
                                peerDeviceId = session.peerDeviceId,
                                peerDisplayName = session.peerDisplayName,
                                peerHost = session.peerHost,
                                peerPort = session.peerPort,
                                peerPublicKey = session.peerPublicKey,
                                packet = packet
                            )
                        )
                    }
                    MESSAGE_ACK_PACKET -> {
                        val packet = MessagePacketCodec.decodeMessageAck(cleartext)
                        require(packet.conversationId == identity.deviceId) {
                            "Peer acknowledged a different conversation"
                        }
                        Log.d(
                            TAG,
                            "Received MESSAGE_ACK peer=${session.peerDeviceId} " +
                                "gen=${session.generation} msg=${packet.messageId} status=${packet.status}"
                        )
                        messageEventsChannel.send(
                            PeerMessageEvent.MessageAcknowledged(
                                peerDeviceId = session.peerDeviceId,
                                packet = packet
                            )
                        )
                    }
                    ContactPacketCodec.CONTACT_REQUEST_TYPE -> {
                        val packet = ContactPacketCodec.decodeRequest(cleartext)
                        require(packet.senderDeviceId == session.peerDeviceId) {
                            "Contact request identity does not match the connected peer"
                        }
                        messageEventsChannel.send(PeerMessageEvent.ContactRequest(session.peerDeviceId, packet))
                    }
                    ContactPacketCodec.CONTACT_DECISION_TYPE -> {
                        val packet = ContactPacketCodec.decodeDecision(cleartext)
                        require(packet.senderDeviceId == session.peerDeviceId) {
                            "Contact decision identity does not match the connected peer"
                        }
                        messageEventsChannel.send(PeerMessageEvent.ContactDecision(session.peerDeviceId, packet))
                    }
                    in FIRST_APPLICATION_PACKET..LAST_PACKET -> {
                        messageEventsChannel.send(
                            PeerMessageEvent.RawApplicationPacket(
                                peerDeviceId = session.peerDeviceId,
                                payload = cleartext
                            )
                        )
                    }
                    else -> throw IOException("Peer sent an unknown packet type")
                }
            }
        } catch (exception: SocketTimeoutException) {
            closeSession(session, "Peer heartbeat timed out", "read timeout")
        } catch (exception: IOException) {
            closeSession(session, null, "read io: ${exception.javaClass.simpleName}: ${exception.message}")
        } catch (exception: Exception) {
            closeSession(session, exception.message, "read error: ${exception.javaClass.simpleName}")
        } finally {
            closeSession(session, null, "read loop exited")
        }
    }

    private fun sendPacket(session: PeerSession, packetType: Int) {
        val payload = JSONObject().put("type", packetType).toString().toByteArray(Charsets.UTF_8)
        writeFrame(
            session.output,
            ENCRYPTED_MARKER,
            LegacyCryptoProtocol.encrypt(session.sessionKey, payload)
        )
    }

    private suspend fun sendEncryptedPayload(peerDeviceId: String, payload: ByteArray): Boolean {
        val session = sessions[peerDeviceId] ?: run {
            Log.w(TAG, "sendApplicationPacket skipped: no active session peer=$peerDeviceId")
            return false
        }
        return withContext(Dispatchers.IO) {
            try {
                if (!session.isConnected()) {
                    Log.w(
                        TAG,
                        "sendApplicationPacket skipped: socket closed peer=$peerDeviceId gen=${session.generation}"
                    )
                    return@withContext false
                }
                writeFrame(
                    session.output,
                    ENCRYPTED_MARKER,
                    LegacyCryptoProtocol.encrypt(session.sessionKey, payload)
                )
                Log.d(TAG, "Frame write succeeded peer=$peerDeviceId gen=${session.generation} bytes=${payload.size}")
                true
            } catch (exception: IOException) {
                Log.w(
                    TAG,
                    "Frame write failed peer=$peerDeviceId gen=${session.generation}: " +
                        "${exception.javaClass.simpleName}: ${exception.message}"
                )
                closeSession(session, exception.message, "write io failure")
                throw exception
            } catch (exception: java.security.GeneralSecurityException) {
                Log.e(
                    TAG,
                    "Frame encryption failed peer=$peerDeviceId gen=${session.generation}",
                    exception
                )
                closeSession(session, "Could not encrypt the LAN message", "encryption failure")
                throw IOException("Could not encrypt the LAN message", exception)
            }
        }
    }

    private fun writeFrame(output: DataOutputStream, marker: Int, payload: ByteArray) {
        synchronized(output) {
            FrameCodec.write(output, marker, payload)
        }
    }

    private fun closeSession(session: PeerSession, error: String?, reason: String = "close") {
        val removed: Boolean
        synchronized(connectionLock) {
            removed = sessions.remove(session.peerDeviceId, session)
            if (removed) {
                updatePeerState(
                    session.peerDeviceId,
                    if (error.isNullOrBlank()) {
                        PeerConnectionState(
                            status = PeerConnectionStatus.DISCONNECTED,
                            generation = session.generation
                        )
                    } else {
                        PeerConnectionState(
                            status = PeerConnectionStatus.ERROR,
                            error = error,
                            generation = session.generation
                        )
                    }
                )
            }
        }
        if (removed) {
            Log.i(
                TAG,
                "Session closed peer=${session.peerDeviceId} gen=${session.generation} " +
                    "reason=$reason error=${error ?: "none"}"
            )
        }
        session.close()
    }

    private fun updatePeerState(deviceId: String, state: PeerConnectionState) {
        synchronized(peerStatesLock) {
            mutablePeerStates.value = mutablePeerStates.value.toMutableMap().apply {
                put(deviceId, state)
            }
        }
    }

    private fun prefersOutgoing(peerDeviceId: String): Boolean =
        identity.deviceId.compareTo(peerDeviceId) > 0

    private fun elapsedSince(timestamp: Long): Long = (now() - timestamp).coerceAtLeast(0L)

    private fun now(): Long = System.nanoTime() / NANOS_PER_MILLISECOND

    private fun closeQuietly(socket: Socket) {
        try {
            socket.close()
        } catch (_: IOException) {
        }
    }

    private fun closeQuietly(server: ServerSocket) {
        try {
            server.close()
        } catch (_: IOException) {
        }
    }

    private class PeerSession(
        val generation: Long,
        val peerDeviceId: String,
        val peerDisplayName: String,
        val peerHost: String,
        val peerPort: Int,
        val peerPublicKey: String,
        val isOutgoing: Boolean,
        val socket: Socket,
        val input: DataInputStream,
        val output: DataOutputStream,
        val sessionKey: SecretKey
    ) {
        val lastReceivedAt = AtomicLong(System.nanoTime() / NANOS_PER_MILLISECOND)

        @Volatile
        var readerJob: Job? = null

        @Volatile
        var heartbeatJob: Job? = null

        fun isConnected(): Boolean = socket.isConnected && !socket.isClosed

        fun close() {
            readerJob?.cancel()
            heartbeatJob?.cancel()
            try {
                socket.close()
            } catch (_: IOException) {
            }
        }
    }

    private companion object {
        const val CONNECT_TIMEOUT_MS = 5_000
        const val DEFAULT_PORT = 8888
        const val CHAT_MESSAGE_PACKET = MessagePacketCodec.CHAT_MESSAGE_TYPE
        const val DISCONNECT_PACKET = 11
        const val ENCRYPTED_MARKER = 1
        const val FIRST_APPLICATION_PACKET = 5
        const val HANDSHAKE_MARKER = 0
        const val HANDSHAKE_TIMEOUT_MS = 15_000
        const val HEARTBEAT_INTERVAL_MS = 30_000L
        const val HEARTBEAT_TIMEOUT_MS = 95_000L
        const val LAST_PACKET = 20
        const val MESSAGE_ACK_PACKET = MessagePacketCodec.MESSAGE_ACK_TYPE
        const val MAX_PORT = 65_535
        const val MESSAGE_EVENT_BUFFER_CAPACITY = 64
        const val NANOS_PER_MILLISECOND = 1_000_000L
        const val PING_PACKET = 3
        const val PONG_PACKET = 4
        const val PREFERRED_CONNECTION_DELAY_MS = 100L
        const val READ_TIMEOUT_MS = 95_000
        const val SERVER_BACKLOG = 16
        const val STALE_SESSION_REPLACE_MS = 2_000L
        const val TAG = "LanChatConn"
    }
}
