package com.saketh.lanchat.network

import com.saketh.lanchat.network.discovery.DiscoveredPeer
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class PeerAutoReconnectManager(
    scope: CoroutineScope,
    discoveredPeers: StateFlow<List<DiscoveredPeer>>,
    peerStates: StateFlow<Map<String, PeerConnectionState>>,
    eligiblePeerIds: Flow<Set<String>>,
    private val connect: suspend (PeerAddress) -> Boolean,
    private val initialRetryDelayMillis: Long = INITIAL_RETRY_DELAY_MS,
    private val maxRetryDelayMillis: Long = MAX_RETRY_DELAY_MS
) {
    private val job: Job = scope.launch {
        val reconnectJobs = mutableMapOf<String, Job>()
        combine(discoveredPeers, peerStates, eligiblePeerIds) { peers, states, eligible ->
            ReconnectSnapshot(peers, states, eligible)
        }.collect { snapshot ->
            val onlinePeers = snapshot.peers
                .filter(DiscoveredPeer::isOnline)
                .associateBy(DiscoveredPeer::deviceId)

            reconnectJobs.toMap().forEach { (peerId, reconnectJob) ->
                if (
                    peerId !in snapshot.eligiblePeerIds ||
                    peerId !in onlinePeers ||
                    snapshot.peerStates[peerId]?.status == PeerConnectionStatus.CONNECTED
                ) {
                    reconnectJob.cancel()
                    reconnectJobs.remove(peerId)
                }
            }

            onlinePeers.values.forEach { peer ->
                val state = snapshot.peerStates[peer.deviceId]
                if (
                    peer.deviceId in snapshot.eligiblePeerIds &&
                    state?.status != PeerConnectionStatus.CONNECTED &&
                    peer.deviceId !in reconnectJobs
                ) {
                    reconnectJobs[peer.deviceId] = launch {
                        reconnectUntilConnected(peer.deviceId, discoveredPeers, peerStates)
                    }
                }
            }
        }
    }

    fun close() {
        job.cancel()
    }

    private suspend fun reconnectUntilConnected(
        peerId: String,
        discoveredPeers: StateFlow<List<DiscoveredPeer>>,
        peerStates: StateFlow<Map<String, PeerConnectionState>>
    ) {
        var retryDelay = initialRetryDelayMillis
        while (currentCoroutineContext().isActive) {
            val peer = discoveredPeers.value.firstOrNull {
                it.deviceId == peerId && it.isOnline
            } ?: return
            if (peerStates.value[peerId]?.status == PeerConnectionStatus.CONNECTED) return

            try {
                if (
                    connect(
                        PeerAddress(
                            deviceId = peer.deviceId,
                            displayName = peer.displayName,
                            host = peer.hostAddress,
                            port = peer.port,
                            publicKey = peer.publicKeyBase64
                        )
                    )
                ) {
                    return
                }
            } catch (cancellation: CancellationException) {
                throw cancellation
            }

            delay(retryDelay)
            retryDelay = (retryDelay * 2).coerceAtMost(maxRetryDelayMillis)
        }
    }

    private data class ReconnectSnapshot(
        val peers: List<DiscoveredPeer>,
        val peerStates: Map<String, PeerConnectionState>,
        val eligiblePeerIds: Set<String>
    )

    private companion object {
        const val INITIAL_RETRY_DELAY_MS = 250L
        const val MAX_RETRY_DELAY_MS = 3_000L
    }
}
