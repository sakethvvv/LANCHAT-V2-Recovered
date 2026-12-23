package com.saketh.lanchat.network

import android.content.Context
import android.database.sqlite.SQLiteException
import android.net.ConnectivityManager
import android.net.Network
import android.net.Uri
import android.util.Log
import com.saketh.lanchat.data.repository.MessageRepository
import com.saketh.lanchat.database.dao.FileTransferDao
import com.saketh.lanchat.database.dao.GroupDao
import com.saketh.lanchat.database.dao.MessageDao
import com.saketh.lanchat.database.entities.GroupEntity
import com.saketh.lanchat.database.entities.GroupMemberEntity
import com.saketh.lanchat.database.entities.ConversationEntity
import com.saketh.lanchat.database.entities.FileTransferEntity
import com.saketh.lanchat.database.entities.MessageEntity
import com.saketh.lanchat.messaging.DirectMessagingCoordinator
import com.saketh.lanchat.messaging.FileTransferCoordinator
import com.saketh.lanchat.messaging.GroupMessagingCoordinator
import com.saketh.lanchat.messaging.LanChatNotifications
import com.saketh.lanchat.network.discovery.DiscoveredPeer
import com.saketh.lanchat.network.discovery.NsdDiscoveryManager
import com.saketh.lanchat.security.PeerIdentity
import com.saketh.lanchat.security.PeerIdentityStore
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.IOException

class LanChatNetworkRuntime(
    context: Context,
    private val messageRepository: MessageRepository,
    private val fileTransferDao: FileTransferDao,
    private val groupDao: GroupDao,
    private val messageDao: MessageDao
) {
    private val appContext = context.applicationContext
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val identityStore = PeerIdentityStore(appContext)
    private val nicknamePreferences = appContext.getSharedPreferences("lanchat_peer_nicknames", Context.MODE_PRIVATE)
    private val mutableState = MutableStateFlow(NearbyDevicesState())
    private val mutableConnectionStates =
        MutableStateFlow<Map<String, PeerConnectionState>>(emptyMap())
    private val mutableMessagingError = MutableStateFlow<String?>(null)
    private val connectivityManager =
        appContext.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager

    private var identity: PeerIdentity? = null
    private var connectionManager: PeerConnectionManager? = null
    private var discoveryManager: NsdDiscoveryManager? = null
    private var observeJob: Job? = null
    private var connectionStateJob: Job? = null
    private var autoReconnectManager: PeerAutoReconnectManager? = null
    private var messagingErrorJob: Job? = null
    private var startupJob: Job? = null
    private var messagingCoordinator: DirectMessagingCoordinator? = null
    private var fileTransferCoordinator: FileTransferCoordinator? = null
    private var groupMessagingCoordinator: GroupMessagingCoordinator? = null
    private var networkCallback: ConnectivityManager.NetworkCallback? = null
    private var currentDefaultNetwork: Network? = null
    private var networkLost = false
    private var closed = false

    val state: StateFlow<NearbyDevicesState> = mutableState
    val connectionStates: StateFlow<Map<String, PeerConnectionState>> =
        mutableConnectionStates
    val messagingError: StateFlow<String?> = mutableMessagingError

    fun start() {
        if (startupJob?.isActive == true || connectionManager != null || closed) return
        startupJob = scope.launch { initializeRuntime() }
    }

    suspend fun prepareConversation(deviceId: String): ConversationEntity? {
        val peer = discoveryManager?.discoveredPeers?.value
            ?.firstOrNull { it.deviceId == deviceId }
        if (peer != null) {
            messageRepository.upsertDiscoveredPeer(peer)
        }
        return messageRepository.getConversation(deviceId)
    }

    fun observeConversation(deviceId: String): Flow<ConversationEntity?> =
        messageRepository.observeConversation(deviceId)

    fun observeConversations(): Flow<List<ConversationEntity>> =
        messageRepository.observeConversations()

    fun observeMessages(deviceId: String): Flow<List<MessageEntity>> =
        messageRepository.observeMessages(deviceId)

    fun observeFileTransfers(deviceId: String): Flow<List<FileTransferEntity>> =
        fileTransferCoordinator?.observeTransfers(deviceId) ?: kotlinx.coroutines.flow.flowOf(emptyList())

    suspend fun sendFile(deviceId: String, uri: Uri): String =
        (fileTransferCoordinator ?: throw IOException("File sharing is not ready")).sendFile(deviceId, uri)

    suspend fun acceptFile(transferId: String) =
        (fileTransferCoordinator ?: throw IOException("File sharing is not ready")).accept(transferId)

    suspend fun declineFile(transferId: String) =
        (fileTransferCoordinator ?: throw IOException("File sharing is not ready")).decline(transferId)

    fun nicknameFor(deviceId: String, fallback: String): String =
        nicknamePreferences.getString("peer:$deviceId", null)?.takeIf(String::isNotBlank) ?: fallback

    fun setPeerNickname(deviceId: String, nickname: String?) {
        nicknamePreferences.edit().putString("peer:$deviceId", nickname?.trim()?.takeIf(String::isNotBlank)).apply()
    }

    suspend fun sendMessage(deviceId: String, text: String): String =
        (messagingCoordinator ?: throw IOException("LAN messaging is not ready"))
            .sendMessage(deviceId, text)

    suspend fun retryMessage(deviceId: String, messageId: String) {
        (messagingCoordinator ?: throw IOException("LAN messaging is not ready"))
            .retryMessage(deviceId, messageId)
    }

    fun observeContactRequests(): Flow<List<ConversationEntity>> = messageRepository.observeContactRequests()

    suspend fun sendContactRequest(deviceId: String) {
        val coordinator = messagingCoordinator ?: throw IOException("LAN messaging is not ready")
        prepareConversation(deviceId) ?: throw IOException("Peer is no longer available")
        val localName = identity?.displayName ?: "LANCHAT peer"
        coordinator.requestContact(deviceId, localName)
    }

    fun setNickname(deviceId: String, nickname: String?) = setPeerNickname(deviceId, nickname)

    suspend fun decideContact(deviceId: String, accepted: Boolean) {
        (messagingCoordinator ?: throw IOException("LAN messaging is not ready"))
            .decideContact(deviceId, accepted)
    }

    suspend fun markConversationRead(deviceId: String) {
        messageRepository.resetUnreadCount(deviceId)
    }

    suspend fun createGroup(group: GroupEntity, members: List<GroupMemberEntity>) {
        (groupMessagingCoordinator ?: throw IOException("Group messaging is not ready")).createGroup(group, members)
    }

    suspend fun syncGroup(groupId: String) {
        (groupMessagingCoordinator ?: throw IOException("Group messaging is not ready")).syncGroup(groupId)
    }

    suspend fun removeGroupMember(groupId: String, peerId: String) {
        (groupMessagingCoordinator ?: throw IOException("Group messaging is not ready")).removeMember(groupId, peerId)
    }

    suspend fun sendGroupMessage(groupId: String, text: String): String =
        (groupMessagingCoordinator ?: throw IOException("Group messaging is not ready")).sendMessage(groupId, text)

    suspend fun sendGroupFile(groupId: String, uri: Uri): Int {
        val group = groupDao.getGroup(groupId) ?: throw IOException("Group not found")
        if (group.onlyAdminsCanSend && !group.isAdmin) throw IOException("Only group admins can share files")
        val members = groupDao.getMembers(groupId).filter { it.deviceId != identity?.deviceId && it.role != "REMOVED" }
        var sent = 0
        members.forEach { member ->
            runCatching { sendFile(member.deviceId, uri) }.onSuccess { sent++ }
        }
        if (sent == 0) throw IOException("Could not send the file to any connected group member")
        return sent
    }

    fun clearMessagingError() {
        messagingCoordinator?.clearError()
        mutableMessagingError.value = null
    }

    fun updateLocalDisplayName(displayName: String) {
        identityStore.updateDisplayName(displayName)
        retryInitialization()
    }

    fun retryInitialization() {
        if (startupJob?.isActive == true || closed) return
        startupJob = scope.launch {
            withContext(Dispatchers.Main.immediate) {
                discoveryManager?.close()
            }
            messagingCoordinator?.close()
            messagingCoordinator = null
            fileTransferCoordinator = null
            groupMessagingCoordinator?.close()
            groupMessagingCoordinator = null
            connectionManager?.close()
            observeJob?.cancel()
            connectionStateJob?.cancel()
            autoReconnectManager?.close()
            autoReconnectManager = null
            messagingErrorJob?.cancel()
            discoveryManager = null
            connectionManager = null
            identity = null
            mutableConnectionStates.value = emptyMap()
            mutableMessagingError.value = null
            mutableState.value = NearbyDevicesState()
            initializeRuntime()
        }
    }

    suspend fun connect(deviceId: String) {
        val discovery = discoveryManager ?: return
        val connections = connectionManager ?: return
        val peer = discovery.discoveredPeers.value.firstOrNull { it.deviceId == deviceId } ?: return
        connections.connect(
            PeerAddress(
                deviceId = peer.deviceId,
                displayName = peer.displayName,
                host = peer.hostAddress,
                port = peer.port,
                publicKey = peer.publicKeyBase64
            )
        )
    }

    fun restartDiscovery() {
        scope.launch(Dispatchers.Main.immediate) {
            discoveryManager?.restartDiscovery()
        }
    }

    fun close() {
        if (closed) return
        closed = true
        unregisterNetworkCallback()
        discoveryManager?.close()
        messagingCoordinator?.close()
        autoReconnectManager?.close()
        connectionManager?.close()
        scope.cancel()
    }

    private fun startObserving(
        localIdentity: PeerIdentity,
        discovery: NsdDiscoveryManager,
        connections: PeerConnectionManager
    ) {
        observeJob?.cancel()
        connectionStateJob?.cancel()
        autoReconnectManager?.close()
        val devices = combine(
            discovery.discoveredPeers,
            connections.peerStates
        ) { peers, peerStates ->
            peers.map { peer ->
                NearbyDeviceState(
                    deviceId = peer.deviceId,
                    displayName = peer.displayName,
                    hostAddress = peer.hostAddress,
                    port = peer.port,
                    isOnline = peer.isOnline,
                    lastSeenMillis = peer.lastSeenMillis,
                    connection = peerStates[peer.deviceId]
                        ?: PeerConnectionState(PeerConnectionStatus.DISCONNECTED)
                )
            }
        }
        val discoveryErrors = combine(
            discovery.discoveryError,
            discovery.advertisingError
        ) { discoveryError, advertisingError ->
            discoveryError to advertisingError
        }
        observeJob = scope.launch {
            combine(
                devices,
                discovery.isAdvertising,
                discovery.isDiscovering,
                discoveryErrors,
                connections.serverError
            ) { nearbyDevices, advertising, discovering, errors, serverError ->
                NearbyDevicesState(
                    isInitializing = false,
                    localDeviceId = localIdentity.deviceId,
                    localDisplayName = localIdentity.displayName,
                    isAdvertising = advertising,
                    isDiscovering = discovering,
                    advertisingError = errors.second,
                    discoveryError = errors.first,
                    serverError = serverError,
                    environmentWarning = mutableState.value.environmentWarning,
                    devices = nearbyDevices
                )
            }.collect { newState ->
                mutableState.value = newState.copy(
                    startupError = mutableState.value.startupError
                )
            }
        }
        connectionStateJob = scope.launch {
            val persistedGenerations = mutableMapOf<String, Long>()
            connections.peerStates.collect { states ->
                mutableConnectionStates.value = states
                states.forEach { (peerId, peerState) ->
                    if (
                        peerState.status == PeerConnectionStatus.CONNECTED &&
                        persistedGenerations[peerId] != peerState.generation
                    ) {
                        persistedGenerations[peerId] = peerState.generation
                        fileTransferCoordinator?.let { manager ->
                            launch { manager.resumePeer(peerId) }
                        }
                        val address = peerState.peerAddress ?: return@forEach
                        launch {
                            try {
                                messageRepository.rememberConnectedPeer(address)
                            } catch (exception: SQLiteException) {
                                mutableMessagingError.value =
                                    "The peer connection could not be saved for automatic reconnect."
                                Log.e(TAG, "Could not persist connected peer=$peerId", exception)
                            }
                        }
                    }
                }
            }
        }
        autoReconnectManager = PeerAutoReconnectManager(
            scope = scope,
            discoveredPeers = discovery.discoveredPeers,
            peerStates = connections.peerStates,
            eligiblePeerIds = messageRepository.observeAutoReconnectPeerIds(),
            connect = connections::connect
        )
    }

    private suspend fun initializeRuntime() {
        try {
            messageRepository.requeueInterruptedOutgoingMessages()
            val localIdentity = withContext(Dispatchers.IO) {
                identityStore.loadOrCreate()
            }
            identity = localIdentity
            val connections = PeerConnectionManager(localIdentity, scope)
            connectionManager = connections
            val fileTransfers = FileTransferCoordinator(
                context = appContext,
                localDeviceId = localIdentity.deviceId,
                connections = connections,
                repository = messageRepository,
                transfers = fileTransferDao
            )
            fileTransferCoordinator = fileTransfers
            val groupMessaging = GroupMessagingCoordinator(
                localDeviceId = localIdentity.deviceId,
                localDisplayName = localIdentity.displayName,
                connections = connections,
                groups = groupDao,
                messages = messageDao,
                scope = scope
            )
            groupMessagingCoordinator = groupMessaging
            val messaging = DirectMessagingCoordinator(
                localDeviceId = localIdentity.deviceId,
                connections = connections,
                repository = messageRepository,
                scope = scope,
                localDisplayName = localIdentity.displayName,
                fileTransferCoordinator = fileTransfers,
                groupMessagingCoordinator = groupMessaging,
                notifications = LanChatNotifications(appContext).also { it.ensureChannel() }
            )
            messagingCoordinator = messaging
            messagingErrorJob = scope.launch {
                messaging.error.collect { mutableMessagingError.value = it }
            }
            val port = connections.startServer(LISTENING_PORT)
            val discovery = withContext(Dispatchers.Main.immediate) {
                NsdDiscoveryManager(
                    context = appContext,
                    scope = scope,
                    localDeviceId = localIdentity.deviceId,
                    localDisplayName = localIdentity.displayName,
                    localPublicKey = localIdentity.publicKeyBase64,
                    localPort = port
                ).also(NsdDiscoveryManager::start)
            }
            discoveryManager = discovery
            withContext(Dispatchers.Main.immediate) {
                registerNetworkCallback()
            }
            startObserving(localIdentity, discovery, connections)
        } catch (cancellation: CancellationException) {
            throw cancellation
        } catch (exception: Exception) {
            mutableState.value = mutableState.value.copy(
                isInitializing = false,
                startupError = exception.message
                    ?: "LAN networking could not be initialized"
            )
        }
    }

    private fun registerNetworkCallback() {
        if (networkCallback != null) return
        val manager = connectivityManager ?: run {
            mutableState.value = mutableState.value.copy(
                environmentWarning = "Network change monitoring is unavailable"
            )
            return
        }
        val callback = object : ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: Network) {
                val previous = currentDefaultNetwork
                currentDefaultNetwork = network
                val switchedNetwork = previous != null && previous != network
                val networkChanged = networkLost || switchedNetwork
                networkLost = false
                if (switchedNetwork) {
                    Log.i(TAG, "Default network switched; closing stale LAN sessions")
                    scope.launch(Dispatchers.IO) {
                        connectionManager?.closeAllSessions("Network changed")
                    }
                }
                if (networkChanged) {
                    Log.i(TAG, "Network available; restarting LAN discovery")
                    scope.launch(Dispatchers.IO) { reconnectStoredPeers() }
                    scope.launch(Dispatchers.Main.immediate) {
                        discoveryManager?.onNetworkAvailable()
                    }
                }
            }

            override fun onLost(network: Network) {
                if (currentDefaultNetwork == network) {
                    currentDefaultNetwork = null
                    networkLost = true
                    Log.i(TAG, "Default network lost; closing LAN sessions and pausing discovery")
                    scope.launch(Dispatchers.IO) {
                        connectionManager?.closeAllSessions("Network lost")
                    }
                    scope.launch(Dispatchers.Main.immediate) {
                        discoveryManager?.onNetworkLost()
                    }
                }
            }
        }
        try {
            manager.registerDefaultNetworkCallback(callback)
            networkCallback = callback
        } catch (exception: Exception) {
            mutableState.value = mutableState.value.copy(
                environmentWarning = exception.message
                    ?: "Network change monitoring could not be started"
            )
        }
    }

    private fun unregisterNetworkCallback() {
        val callback = networkCallback ?: return
        networkCallback = null
        try {
            connectivityManager?.unregisterNetworkCallback(callback)
        } catch (_: IllegalArgumentException) {
        }
    }

    private suspend fun reconnectStoredPeers() {
        val connections = connectionManager ?: return
        val peers = try {
            messageRepository.getAutoReconnectConversations()
        } catch (exception: SQLiteException) {
            Log.w(TAG, "Could not read saved peers for immediate reconnect", exception)
            return
        }
        peers.forEach { saved ->
            for (attempt in 0 until STORED_RECONNECT_ATTEMPTS) {
                if (closed || connections.isConnected(saved.peerDeviceId)) break
                val connected = try {
                    connections.connect(
                        PeerAddress(
                            deviceId = saved.peerDeviceId,
                            displayName = saved.peerDisplayName,
                            host = saved.peerIp,
                            port = saved.peerPort,
                            publicKey = saved.peerPublicKey
                        )
                    )
                } catch (exception: Exception) {
                    if (exception is CancellationException) throw exception
                    Log.d(TAG, "Saved peer reconnect failed peer=${saved.peerDeviceId} attempt=${attempt + 1}")
                    false
                }
                if (connected) break
                kotlinx.coroutines.delay(
                    (STORED_RECONNECT_INITIAL_DELAY_MS * (1L shl attempt))
                        .coerceAtMost(STORED_RECONNECT_MAX_DELAY_MS)
                )
            }
        }
    }

    private companion object {
        const val STORED_RECONNECT_ATTEMPTS = 8
        const val STORED_RECONNECT_INITIAL_DELAY_MS = 250L
        const val STORED_RECONNECT_MAX_DELAY_MS = 2_000L
        const val LISTENING_PORT = 8888
        const val TAG = "LanChatRuntime"
    }
}
