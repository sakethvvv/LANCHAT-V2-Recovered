package com.saketh.lanchat.network

import com.saketh.lanchat.security.LegacyCryptoProtocol
import com.saketh.lanchat.security.PeerIdentity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.cancel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.security.KeyPair
import java.security.KeyPairGenerator
import java.security.spec.ECGenParameterSpec

class PeerConnectionManagerTest {
    @Test
    fun peersEstablishEncryptedConnectionDisconnectAndReconnect() = runBlocking {
        val firstIdentity = newIdentity("device-a")
        val secondIdentity = newIdentity("device-z")
        val firstScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        val secondScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        val first = PeerConnectionManager(firstIdentity, firstScope)
        val second = PeerConnectionManager(secondIdentity, secondScope)
        try {
            val secondPort = second.startServer(port = 0)
            val firstPort = first.startServer(port = 0)
            val firstPeer = PeerAddress(
                deviceId = firstIdentity.deviceId,
                displayName = firstIdentity.displayName,
                host = "127.0.0.1",
                port = firstPort,
                publicKey = firstIdentity.publicKeyBase64
            )
            val secondPeer = PeerAddress(
                deviceId = secondIdentity.deviceId,
                displayName = secondIdentity.displayName,
                host = "127.0.0.1",
                port = secondPort,
                publicKey = secondIdentity.publicKeyBase64
            )

            coroutineScope {
                val firstConnect = async { first.connect(secondPeer) }
                val secondConnect = async { second.connect(firstPeer) }
                assertTrue(firstConnect.await())
                assertTrue(secondConnect.await())
            }
            awaitState(first, secondIdentity.deviceId, PeerConnectionStatus.CONNECTED)
            awaitState(second, firstIdentity.deviceId, PeerConnectionStatus.CONNECTED)

            first.disconnect(secondIdentity.deviceId)
            awaitState(first, secondIdentity.deviceId, PeerConnectionStatus.DISCONNECTED)
            awaitState(second, firstIdentity.deviceId, PeerConnectionStatus.DISCONNECTED)

            assertTrue(first.connect(secondPeer))
            awaitState(first, secondIdentity.deviceId, PeerConnectionStatus.CONNECTED)
            awaitState(second, firstIdentity.deviceId, PeerConnectionStatus.CONNECTED)
            assertEquals(1, first.peerStates.value.values.count {
                it.status == PeerConnectionStatus.CONNECTED
            })
            assertEquals(1, second.peerStates.value.values.count {
                it.status == PeerConnectionStatus.CONNECTED
            })
        } finally {
            first.close()
            second.close()
            firstScope.cancel()
            secondScope.cancel()
        }
    }

    @Test
    fun closeAllSessionsDisconnectsPeersOnNetworkLoss() = runBlocking {
        val firstIdentity = newIdentity("device-a")
        val secondIdentity = newIdentity("device-z")
        val firstScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        val secondScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        val first = PeerConnectionManager(firstIdentity, firstScope)
        val second = PeerConnectionManager(secondIdentity, secondScope)
        try {
            val secondPort = second.startServer(port = 0)
            first.startServer(port = 0)
            val secondPeer = PeerAddress(
                deviceId = secondIdentity.deviceId,
                displayName = secondIdentity.displayName,
                host = "127.0.0.1",
                port = secondPort,
                publicKey = secondIdentity.publicKeyBase64
            )
            assertTrue(first.connect(secondPeer))
            awaitState(first, secondIdentity.deviceId, PeerConnectionStatus.CONNECTED)
            awaitState(second, firstIdentity.deviceId, PeerConnectionStatus.CONNECTED)

            second.closeAllSessions("Network lost")
            awaitState(second, firstIdentity.deviceId, PeerConnectionStatus.DISCONNECTED)
            awaitState(first, secondIdentity.deviceId, PeerConnectionStatus.DISCONNECTED)
        } finally {
            first.close()
            second.close()
            firstScope.cancel()
            secondScope.cancel()
        }
    }

    @Test
    fun incomingReconnectReplacesStalePreferredSessionForNonPreferredInitiator() = runBlocking {
        // device-z > device-a, so device-z holds a preferred outgoing session after initial connect.
        val firstIdentity = newIdentity("device-a")
        val secondIdentity = newIdentity("device-z")
        val firstScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        val secondScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        val first = PeerConnectionManager(firstIdentity, firstScope, staleSessionReplaceMs = 50L)
        val second = PeerConnectionManager(secondIdentity, secondScope, staleSessionReplaceMs = 50L)
        try {
            val secondPort = second.startServer(port = 0)
            val firstPort = first.startServer(port = 0)
            val firstPeer = PeerAddress(
                deviceId = firstIdentity.deviceId,
                displayName = firstIdentity.displayName,
                host = "127.0.0.1",
                port = firstPort,
                publicKey = firstIdentity.publicKeyBase64
            )
            val secondPeer = PeerAddress(
                deviceId = secondIdentity.deviceId,
                displayName = secondIdentity.displayName,
                host = "127.0.0.1",
                port = secondPort,
                publicKey = secondIdentity.publicKeyBase64
            )

            assertTrue(second.connect(firstPeer))
            awaitState(first, secondIdentity.deviceId, PeerConnectionStatus.CONNECTED)
            awaitState(second, firstIdentity.deviceId, PeerConnectionStatus.CONNECTED)
            val initialSecondGen = second.peerStates.value[firstIdentity.deviceId]!!.generation

            // Reconnect from the non-preferred initiator (device-a) after the stale window
            // even while device-z still holds the earlier preferred outgoing session.
            delay(80L)
            assertTrue(first.connect(secondPeer))
            withTimeout(CONNECTION_TIMEOUT_MS) {
                second.peerStates.first {
                    val state = it[firstIdentity.deviceId]
                    state?.status == PeerConnectionStatus.CONNECTED &&
                        state.generation > initialSecondGen
                }
            }
            val replacedSecondGen = second.peerStates.value[firstIdentity.deviceId]!!.generation
            assertTrue(replacedSecondGen > initialSecondGen)
        } finally {
            first.close()
            second.close()
            firstScope.cancel()
            secondScope.cancel()
        }
    }

    @Test
    fun preferredReconnectReplacesEarlierPreferredSession() = runBlocking {
        // device-z > device-a, so device-z -> device-a is preferred on both ends.
        val firstIdentity = newIdentity("device-a")
        val secondIdentity = newIdentity("device-z")
        val firstScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        val secondScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        val first = PeerConnectionManager(firstIdentity, firstScope, staleSessionReplaceMs = 60_000L)
        val second = PeerConnectionManager(secondIdentity, secondScope, staleSessionReplaceMs = 60_000L)
        try {
            val firstPort = first.startServer(port = 0)
            val firstPeer = PeerAddress(
                deviceId = firstIdentity.deviceId,
                displayName = firstIdentity.displayName,
                host = "127.0.0.1",
                port = firstPort,
                publicKey = firstIdentity.publicKeyBase64
            )
            assertTrue(second.connect(firstPeer))
            awaitState(first, secondIdentity.deviceId, PeerConnectionStatus.CONNECTED)
            val initialFirstGen = first.peerStates.value[secondIdentity.deviceId]!!.generation

            // Force a fresh outgoing connection from device-z while device-a still tracks gen 1.
            second.closeAllSessions("Simulated network change")
            awaitState(second, firstIdentity.deviceId, PeerConnectionStatus.DISCONNECTED)
            assertTrue(second.connect(firstPeer))
            withTimeout(CONNECTION_TIMEOUT_MS) {
                first.peerStates.first {
                    val state = it[secondIdentity.deviceId]
                    state?.status == PeerConnectionStatus.CONNECTED &&
                        state.generation > initialFirstGen
                }
            }
            assertTrue(first.peerStates.value[secondIdentity.deviceId]!!.generation > initialFirstGen)
        } finally {
            first.close()
            second.close()
            firstScope.cancel()
            secondScope.cancel()
        }
    }

    private suspend fun awaitState(
        manager: PeerConnectionManager,
        deviceId: String,
        status: PeerConnectionStatus
    ) {
        withTimeout(CONNECTION_TIMEOUT_MS) {
            manager.peerStates.first { it[deviceId]?.status == status }
        }
    }

    private fun newIdentity(deviceId: String): PeerIdentity {
        val generator = KeyPairGenerator.getInstance("EC").apply {
            initialize(ECGenParameterSpec("secp256r1"))
        }
        val pair: KeyPair = generator.generateKeyPair()
        return PeerIdentity(
            deviceId = deviceId,
            displayName = deviceId,
            publicKeyBase64 = LegacyCryptoProtocol.encodePublicKey(pair.public),
            privateKey = pair.private
        )
    }

    private companion object {
        const val CONNECTION_TIMEOUT_MS = 5_000L
    }
}
