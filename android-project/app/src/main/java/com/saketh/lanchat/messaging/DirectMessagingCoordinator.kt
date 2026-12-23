package com.saketh.lanchat.messaging

import android.database.sqlite.SQLiteException
import android.util.Log
import com.saketh.lanchat.data.repository.MessageRepository
import com.saketh.lanchat.network.PeerConnectionManager
import com.saketh.lanchat.network.PeerConnectionStatus
import com.saketh.lanchat.network.PeerMessageEvent
import com.saketh.lanchat.network.protocol.ChatMessagePacket
import com.saketh.lanchat.network.protocol.MessageAckPacket
import com.saketh.lanchat.network.protocol.ContactRequestPacket
import com.saketh.lanchat.network.protocol.MessagePacketCodec
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.io.IOException
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

class DirectMessagingCoordinator(
    private val localDeviceId: String,
    private val connections: PeerConnectionManager,
    private val repository: MessageRepository,
    scope: CoroutineScope,
    private val localDisplayName: String = localDeviceId,
    private val fileTransferCoordinator: FileTransferCoordinator? = null,
    private val groupMessagingCoordinator: GroupMessagingCoordinator? = null,
    private val notifications: LanChatNotifications? = null
) {
    private val mutableError = MutableStateFlow<String?>(null)
    private val deliveryLocks = ConcurrentHashMap<String, Mutex>()
    private val eventJob: Job = scope.launch {
        connections.messageEvents.collect(::handleEvent)
    }
    private val connectionJob: Job = scope.launch {
        var connectedGenerations = emptyMap<String, Long>()
        connections.peerStates.collect { states ->
            val currentlyConnected = states.filterValues {
                it.status == PeerConnectionStatus.CONNECTED
            }.mapValues { it.value.generation }
            for ((peerDeviceId, generation) in currentlyConnected) {
                if (connectedGenerations[peerDeviceId] != generation) {
                    Log.i(TAG, "Drain triggered peer=$peerDeviceId gen=$generation")
                    try {
                        deliverPendingMessages(peerDeviceId)
                        when (repository.getConversation(peerDeviceId)?.contactStatus) {
                            MessageRepository.CONTACT_PENDING_OUTGOING -> connections.sendContactRequest(
                                peerDeviceId,
                                ContactRequestPacket(
                                    UUID.randomUUID().toString(), localDeviceId,
                                    localDisplayName, "", System.currentTimeMillis()
                                )
                            )
                            MessageRepository.CONTACT_ACCEPTED -> connections.sendContactDecision(peerDeviceId, true)
                        }
                    } catch (exception: SQLiteException) {
                        mutableError.value = "Queued messages could not be loaded."
                        Log.e(TAG, "Could not load queued messages peer=$peerDeviceId", exception)
                    }
                }
            }
            connectedGenerations = currentlyConnected
        }
    }

    val error: StateFlow<String?> = mutableError

    suspend fun sendMessage(peerDeviceId: String, text: String): String {
        require(text.isNotBlank()) { "Message cannot be empty" }
        val packet = ChatMessagePacket(
            messageId = UUID.randomUUID().toString(),
            conversationId = localDeviceId,
            senderDeviceId = localDeviceId,
            text = text,
            timestamp = System.currentTimeMillis()
        )
        MessagePacketCodec.encodeChatMessage(packet)
        repository.createOutgoingMessage(
            peerDeviceId = peerDeviceId,
            localDeviceId = localDeviceId,
            messageId = packet.messageId,
            text = packet.text,
            timestamp = packet.timestamp
        )
        transmit(peerDeviceId, packet)
        return packet.messageId
    }

    suspend fun retryMessage(peerDeviceId: String, messageId: String) {
        Log.i(TAG, "retryMessage requested peer=$peerDeviceId msg=$messageId")
        val lock = deliveryLocks.computeIfAbsent(peerDeviceId) { Mutex() }
        lock.withLock {
            val message = repository.getMessage(messageId)
                ?: throw IllegalArgumentException("Message no longer exists")
            require(message.isOutgoing && message.conversationId == peerDeviceId) {
                "Message does not belong to this conversation"
            }
            if (
                message.status == MessageRepository.STATUS_DELIVERED ||
                message.status == MessageRepository.STATUS_SENDING
            ) {
                Log.d(
                    TAG,
                    "retryMessage skipped peer=$peerDeviceId msg=$messageId status=${message.status}"
                )
                return@withLock
            }
            val packet = ChatMessagePacket(
                messageId = message.id,
                conversationId = localDeviceId,
                senderDeviceId = localDeviceId,
                text = message.text,
                timestamp = message.timestamp
            )
            MessagePacketCodec.encodeChatMessage(packet)
            repository.updateOutgoingStatusUnlessDelivered(
                messageId,
                peerDeviceId,
                MessageRepository.STATUS_QUEUED
            )
            Log.d(
                TAG,
                "State transition peer=$peerDeviceId msg=$messageId ${message.status}->QUEUED"
            )
            transmitLocked(peerDeviceId, packet)
        }
    }

    fun clearError() {
        mutableError.value = null
    }

    suspend fun requestContact(peerDeviceId: String, displayName: String, note: String = "") {
        val requestId = java.util.UUID.randomUUID().toString()
        if (!repository.requestContact(peerDeviceId)) return
        if (!connections.isConnected(peerDeviceId)) return
        connections.sendContactRequest(
            peerDeviceId,
            ContactRequestPacket(requestId, localDeviceId, displayName, note, System.currentTimeMillis())
        )
    }

    suspend fun decideContact(peerDeviceId: String, accepted: Boolean) {
        if (repository.decideContact(peerDeviceId, accepted)) {
            connections.sendContactDecision(peerDeviceId, accepted)
            if (accepted && connections.isConnected(peerDeviceId)) deliverPendingMessages(peerDeviceId)
        }
    }

    fun close() {
        eventJob.cancel()
        connectionJob.cancel()
    }

    private suspend fun transmit(peerDeviceId: String, packet: ChatMessagePacket) {
        val lock = deliveryLocks.computeIfAbsent(peerDeviceId) { Mutex() }
        lock.withLock {
            transmitLocked(peerDeviceId, packet)
        }
    }

    private suspend fun transmitLocked(peerDeviceId: String, packet: ChatMessagePacket) {
        if (!connections.isConnected(peerDeviceId)) {
            Log.d(TAG, "Transmit deferred (offline) peer=$peerDeviceId msg=${packet.messageId}")
            return
        }
        val message = repository.getMessage(packet.messageId) ?: return
        if (
            !message.isOutgoing ||
            message.conversationId != peerDeviceId ||
            message.status == MessageRepository.STATUS_DELIVERED
        ) {
            return
        }
        repository.updateOutgoingStatusUnlessDelivered(
            packet.messageId,
            peerDeviceId,
            MessageRepository.STATUS_SENDING
        )
        Log.d(
            TAG,
            "State transition peer=$peerDeviceId msg=${packet.messageId} ${message.status}->SENDING"
        )
        try {
            if (connections.sendChatMessage(peerDeviceId, packet)) {
                repository.updateOutgoingStatusUnlessDelivered(
                    packet.messageId,
                    peerDeviceId,
                    MessageRepository.STATUS_SENT
                )
                Log.d(
                    TAG,
                    "State transition peer=$peerDeviceId msg=${packet.messageId} SENDING->SENT"
                )
            } else {
                repository.updateOutgoingStatusUnlessDelivered(
                    packet.messageId,
                    peerDeviceId,
                    MessageRepository.STATUS_QUEUED
                )
                Log.d(
                    TAG,
                    "State transition peer=$peerDeviceId msg=${packet.messageId} SENDING->QUEUED (no session)"
                )
            }
        } catch (exception: CancellationException) {
            withContext(NonCancellable) {
                repository.updateOutgoingStatusUnlessDelivered(
                    packet.messageId,
                    peerDeviceId,
                    MessageRepository.STATUS_QUEUED
                )
            }
            throw exception
        } catch (exception: IOException) {
            repository.updateOutgoingStatusUnlessDelivered(
                packet.messageId,
                peerDeviceId,
                MessageRepository.STATUS_FAILED
            )
            Log.w(
                TAG,
                "State transition peer=$peerDeviceId msg=${packet.messageId} SENDING->FAILED",
                exception
            )
        }
    }

    private suspend fun deliverPendingMessages(peerDeviceId: String) {
        val pendingMessages = repository.getPendingOutgoingMessages(peerDeviceId)
        Log.d(TAG, "deliverPendingMessages peer=$peerDeviceId count=${pendingMessages.size}")
        for (message in pendingMessages) {
            if (!connections.isConnected(peerDeviceId)) return
            transmit(
                peerDeviceId,
                ChatMessagePacket(
                    messageId = message.id,
                    conversationId = localDeviceId,
                    senderDeviceId = localDeviceId,
                    text = message.text,
                    timestamp = message.timestamp
                )
            )
        }
    }

    private suspend fun handleEvent(event: PeerMessageEvent) {
        when (event) {
            is PeerMessageEvent.IncomingMessage -> storeAndAcknowledge(event)
            is PeerMessageEvent.MessageAcknowledged -> applyAcknowledgement(event)
            is PeerMessageEvent.ContactRequest -> {
                val address = connections.peerStates.value[event.peerDeviceId]?.peerAddress
                if (address != null) {
                    repository.receiveContactRequest(
                        com.saketh.lanchat.network.discovery.DiscoveredPeer(
                            deviceId = event.peerDeviceId,
                            displayName = event.packet.displayName,
                            hostAddress = address.host,
                            port = address.port,
                            publicKeyBase64 = address.publicKey,
                            isOnline = true,
                            lastSeenMillis = System.currentTimeMillis(),
                            serviceName = "LANCHAT-${event.packet.displayName}"
                        )
                    )
                    if (repository.getConversation(event.peerDeviceId)?.contactStatus == MessageRepository.CONTACT_ACCEPTED) {
                        connections.sendContactDecision(event.peerDeviceId, true)
                    }
                }
            }
            is PeerMessageEvent.ContactDecision -> {
                repository.applyContactDecision(event.peerDeviceId, event.packet.accepted)
            }
            is PeerMessageEvent.RawApplicationPacket -> {
                try {
                    val groupHandled = groupMessagingCoordinator?.handle(event.peerDeviceId, event.payload) == true
                    if (!groupHandled) fileTransferCoordinator?.handlePacket(event.peerDeviceId, event.payload)
                } catch (exception: CancellationException) {
                    throw exception
                } catch (exception: Exception) {
                    mutableError.value = exception.message ?: "File transfer packet could not be handled."
                    Log.w(TAG, "Rejected application packet peer=${event.peerDeviceId}", exception)
                }
            }
        }
    }

    private suspend fun storeAndAcknowledge(event: PeerMessageEvent.IncomingMessage) {
        if (repository.getConversation(event.peerDeviceId)?.contactStatus != MessageRepository.CONTACT_ACCEPTED) {
            Log.w(TAG, "Rejected message from unaccepted peer=${event.peerDeviceId}")
            return
        }
        try {
            repository.storeIncomingMessage(
                peerDeviceId = event.peerDeviceId,
                peerDisplayName = event.peerDisplayName,
                peerHost = event.peerHost,
                peerPort = event.peerPort,
                peerPublicKey = event.peerPublicKey,
                packet = event.packet
            )
        } catch (exception: MessageRepository.IncomingMessageConflictException) {
            Log.w(TAG, "Rejected conflicting message ${event.packet.messageId}", exception)
            return
        } catch (exception: SQLiteException) {
            mutableError.value = "An incoming message could not be saved."
            Log.e(TAG, "Could not persist an incoming message", exception)
            return
        }

        notifications?.showMessage(event.peerDisplayName, event.packet.text,
            (event.packet.messageId.hashCode() and 0x7fffffff).coerceAtLeast(1))

        try {
            connections.sendMessageAcknowledgement(
                event.peerDeviceId,
                MessageAckPacket(
                    messageId = event.packet.messageId,
                    conversationId = event.packet.conversationId,
                    status = MessagePacketCodec.DELIVERED_STATUS
                )
            )
        } catch (exception: IOException) {
            mutableError.value = "Message saved, but its delivery receipt could not be sent."
            Log.w(TAG, "Could not acknowledge message ${event.packet.messageId}", exception)
        }
    }

    private suspend fun applyAcknowledgement(event: PeerMessageEvent.MessageAcknowledged) {
        if (event.packet.status != MessagePacketCodec.DELIVERED_STATUS) return
        try {
            val updated = repository.markOutgoingDelivered(
                messageId = event.packet.messageId,
                peerDeviceId = event.peerDeviceId
            )
            Log.d(
                TAG,
                "ACK processed peer=${event.peerDeviceId} msg=${event.packet.messageId} updated=$updated"
            )
        } catch (exception: SQLiteException) {
            mutableError.value = "A delivery receipt could not be saved."
            Log.e(
                TAG,
                "Could not persist delivery receipt peer=${event.peerDeviceId} msg=${event.packet.messageId}",
                exception
            )
        }
    }

    private companion object {
        const val TAG = "LanChatMessaging"
    }
}
