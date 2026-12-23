package com.saketh.lanchat.network

import com.saketh.lanchat.network.discovery.DiscoveredPeer
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.concurrent.atomic.AtomicInteger

class PeerAutoReconnectManagerTest {
    @Test
    fun retriesKnownOnlinePeersButDoesNotConnectPeersWithoutPriorSession() = runBlocking {
        val peers = MutableStateFlow(listOf(onlinePeer()))
        val states = MutableStateFlow<Map<String, PeerConnectionState>>(emptyMap())
        val eligible = MutableStateFlow(emptySet<String>())
        val attempts = AtomicInteger()
        val reconnectedPeer = CompletableDeferred<PeerAddress>()
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
        val manager = PeerAutoReconnectManager(
            scope = scope,
            discoveredPeers = peers,
            peerStates = states,
            eligiblePeerIds = eligible,
            initialRetryDelayMillis = 5L,
            maxRetryDelayMillis = 20L,
            connect = { address ->
                if (attempts.incrementAndGet() == 2) {
                    reconnectedPeer.complete(address)
                    true
                } else {
                    false
                }
            }
        )
        try {
            delay(50L)
            assertEquals(0, attempts.get())

            eligible.value = setOf("device-b")
            val address = withTimeout(2_000L) { reconnectedPeer.await() }
            assertEquals("device-b", address.deviceId)
            assertEquals("192.168.1.8", address.host)
            assertTrue(attempts.get() >= 2)
        } finally {
            manager.close()
            scope.cancel()
        }
    }

    private fun onlinePeer() = DiscoveredPeer(
        deviceId = "device-b",
        displayName = "Device B",
        hostAddress = "192.168.1.8",
        port = 8888,
        publicKeyBase64 = "public-key",
        isOnline = true,
        lastSeenMillis = 1L,
        serviceName = "LANCHAT-Device B"
    )
}
