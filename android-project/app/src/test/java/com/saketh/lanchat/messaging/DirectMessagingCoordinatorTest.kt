package com.saketh.lanchat.messaging

import androidx.room.Room
import com.saketh.lanchat.data.repository.MessageRepository
import com.saketh.lanchat.database.LanChatDatabase
import com.saketh.lanchat.network.PeerAddress
import com.saketh.lanchat.network.PeerConnectionManager
import com.saketh.lanchat.network.PeerConnectionStatus
import com.saketh.lanchat.network.discovery.DiscoveredPeer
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
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import java.security.KeyPair
import java.security.KeyPairGenerator
import java.security.spec.ECGenParameterSpec

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class DirectMessagingCoordinatorTest {
    @Test
    fun offlineMessageQueuesThenDeliversAndCanBeRetriedAfterReconnect() = runBlocking {
        val context = RuntimeEnvironment.getApplication()
        val firstDatabase = Room.inMemoryDatabaseBuilder(
            context,
            LanChatDatabase::class.java
        ).build()
        val secondDatabase = Room.inMemoryDatabaseBuilder(
            context,
            LanChatDatabase::class.java
        ).build()
        val firstRepository = MessageRepository(firstDatabase)
        val secondRepository = MessageRepository(secondDatabase)
        val firstIdentity = newIdentity("device-a")
        val secondIdentity = newIdentity("device-b")
        val firstScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        val secondScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        val firstConnections = PeerConnectionManager(firstIdentity, firstScope)
        val secondConnections = PeerConnectionManager(secondIdentity, secondScope)
        val firstCoordinator = DirectMessagingCoordinator(
            firstIdentity.deviceId,
            firstConnections,
            firstRepository,
            firstScope
        )
        val secondCoordinator = DirectMessagingCoordinator(
            secondIdentity.deviceId,
            secondConnections,
            secondRepository,
            secondScope
        )
        try {
            val secondPort = secondConnections.startServer(port = 0)
            val firstPort = firstConnections.startServer(port = 0)
            val firstPeer = peer(firstIdentity, firstPort)
            val secondPeer = peer(secondIdentity, secondPort)
            firstRepository.upsertDiscoveredPeer(discovered(secondIdentity, secondPort))
            secondRepository.upsertDiscoveredPeer(discovered(firstIdentity, firstPort))
            firstRepository.decideContact(secondIdentity.deviceId, true)
            secondRepository.decideContact(firstIdentity.deviceId, true)

            val messageId = firstCoordinator.sendMessage("device-b", "queued until connected")
            assertEquals(
                "QUEUED",
                firstRepository.observeMessages("device-b").first().single().status
            )

            coroutineScope {
                val firstConnect = async { firstConnections.connect(secondPeer) }
                val secondConnect = async { secondConnections.connect(firstPeer) }
                assertTrue(firstConnect.await())
                assertTrue(secondConnect.await())
            }
            awaitConnected(firstConnections, "device-b")
            awaitConnected(secondConnections, "device-a")

            val received = withTimeout(5_000L) {
                secondRepository.observeMessages("device-a").first { it.isNotEmpty() }.single()
            }
            assertEquals(messageId, received.id)
            assertEquals("queued until connected", received.text)
            assertEquals("DELIVERED", received.status)
            assertEquals(
                "DELIVERED",
                withTimeout(5_000L) {
                    firstRepository.observeMessages("device-b")
                        .first { it.singleOrNull()?.status == "DELIVERED" }
                        .single()
                        .status
                }
            )

            firstConnections.disconnect("device-b")
            awaitDisconnected(firstConnections, "device-b")
            awaitDisconnected(secondConnections, "device-a")

            val reconnectedMessageId = firstCoordinator.sendMessage(
                "device-b",
                "queued during disconnect"
            )
            assertTrue(secondConnections.connect(firstPeer))
            awaitConnected(firstConnections, "device-b")
            awaitConnected(secondConnections, "device-a")

            val receivedAfterReconnect = withTimeout(5_000L) {
                secondRepository.observeMessages("device-a")
                    .first { messages -> messages.any { it.id == reconnectedMessageId } }
            }
            assertEquals("queued during disconnect", receivedAfterReconnect.last().text)
            assertEquals(2, receivedAfterReconnect.size)
            assertEquals(2, secondRepository.getConversation("device-a")?.unreadCount)
            assertEquals(
                "DELIVERED",
                firstRepository.observeMessages("device-b").first {
                    messages -> messages.any {
                        it.id == reconnectedMessageId && it.status == "DELIVERED"
                    }
                }.first { it.id == reconnectedMessageId }.status
            )

            // Retrying an already delivered message is a no-op and preserves receiver state.
            firstCoordinator.retryMessage("device-b", reconnectedMessageId)
            assertEquals(2, secondRepository.observeMessages("device-a").first().size)
            assertEquals(2, secondRepository.getConversation("device-a")?.unreadCount)

            // Verify retry preserves original message ID and skips active SENDING records.
            firstConnections.disconnect("device-b")
            awaitDisconnected(firstConnections, "device-b")
            awaitDisconnected(secondConnections, "device-a")
            val retriedId = firstCoordinator.sendMessage("device-b", "retry same id")
            firstRepository.updateOutgoingStatusUnlessDelivered(
                retriedId,
                "device-b",
                MessageRepository.STATUS_SENDING
            )
            firstCoordinator.retryMessage("device-b", retriedId)
            assertEquals(
                MessageRepository.STATUS_SENDING,
                firstRepository.getMessage(retriedId)?.status
            )
            firstRepository.updateOutgoingStatusUnlessDelivered(
                retriedId,
                "device-b",
                MessageRepository.STATUS_FAILED
            )
            firstCoordinator.retryMessage("device-b", retriedId)
            assertEquals(
                MessageRepository.STATUS_QUEUED,
                firstRepository.getMessage(retriedId)?.status
            )
            assertTrue(secondConnections.connect(firstPeer))
            awaitConnected(firstConnections, "device-b")
            awaitConnected(secondConnections, "device-a")
            val afterRetry = withTimeout(5_000L) {
                secondRepository.observeMessages("device-a")
                    .first { messages -> messages.any { it.id == retriedId } }
            }
            assertEquals(3, afterRetry.size)
            assertEquals("retry same id", afterRetry.first { it.id == retriedId }.text)
            assertEquals(
                "DELIVERED",
                withTimeout(5_000L) {
                    firstRepository.observeMessages("device-b")
                        .first { messages ->
                            messages.any { it.id == retriedId && it.status == "DELIVERED" }
                        }
                        .first { it.id == retriedId }
                        .status
                }
            )
        } finally {
            firstCoordinator.close()
            secondCoordinator.close()
            firstConnections.close()
            secondConnections.close()
            firstScope.cancel()
            secondScope.cancel()
            firstDatabase.close()
            secondDatabase.close()
        }
    }

    @Test
    fun boundedEventChannelDeliversBurstWithoutDroppingMessages() = runBlocking {
        val context = RuntimeEnvironment.getApplication()
        val firstDatabase = Room.inMemoryDatabaseBuilder(
            context,
            LanChatDatabase::class.java
        ).build()
        val secondDatabase = Room.inMemoryDatabaseBuilder(
            context,
            LanChatDatabase::class.java
        ).build()
        val firstRepository = MessageRepository(firstDatabase)
        val secondRepository = MessageRepository(secondDatabase)
        val firstIdentity = newIdentity("device-a")
        val secondIdentity = newIdentity("device-b")
        val firstScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        val secondScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        val firstConnections = PeerConnectionManager(firstIdentity, firstScope)
        val secondConnections = PeerConnectionManager(secondIdentity, secondScope)
        val firstCoordinator = DirectMessagingCoordinator(
            firstIdentity.deviceId,
            firstConnections,
            firstRepository,
            firstScope
        )
        val secondCoordinator = DirectMessagingCoordinator(
            secondIdentity.deviceId,
            secondConnections,
            secondRepository,
            secondScope
        )
        try {
            val secondPort = secondConnections.startServer(port = 0)
            val firstPort = firstConnections.startServer(port = 0)
            val firstPeer = peer(firstIdentity, firstPort)
            firstRepository.upsertDiscoveredPeer(discovered(secondIdentity, secondPort))
            secondRepository.upsertDiscoveredPeer(discovered(firstIdentity, firstPort))
            firstRepository.decideContact(secondIdentity.deviceId, true)
            secondRepository.decideContact(firstIdentity.deviceId, true)
            assertTrue(secondConnections.connect(firstPeer))
            awaitConnected(firstConnections, "device-b")
            awaitConnected(secondConnections, "device-a")

            val burstCount = 72
            val sentIds = (1..burstCount).map { index ->
                firstCoordinator.sendMessage("device-b", "burst-$index")
            }

            val received = withTimeout(15_000L) {
                secondRepository.observeMessages("device-a").first { it.size == burstCount }
            }
            assertEquals(sentIds.toSet(), received.map { it.id }.toSet())
            assertEquals(burstCount, secondRepository.getConversation("device-a")?.unreadCount)

            val delivered = withTimeout(15_000L) {
                firstRepository.observeMessages("device-b").first { messages ->
                    messages.size == burstCount && messages.all { it.status == "DELIVERED" }
                }
            }
            assertEquals(burstCount, delivered.size)
        } finally {
            firstCoordinator.close()
            secondCoordinator.close()
            firstConnections.close()
            secondConnections.close()
            firstScope.cancel()
            secondScope.cancel()
            firstDatabase.close()
            secondDatabase.close()
        }
    }

    @Test
    fun failedMessageRecoversAcrossStaleSessionReconnectWithoutDuplicates() = runBlocking {
        val context = RuntimeEnvironment.getApplication()
        val firstDatabase = Room.inMemoryDatabaseBuilder(
            context,
            LanChatDatabase::class.java
        ).build()
        val secondDatabase = Room.inMemoryDatabaseBuilder(
            context,
            LanChatDatabase::class.java
        ).build()
        val firstRepository = MessageRepository(firstDatabase)
        val secondRepository = MessageRepository(secondDatabase)
        val firstIdentity = newIdentity("device-a")
        val secondIdentity = newIdentity("device-z")
        val firstScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        val secondScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        val firstConnections = PeerConnectionManager(
            firstIdentity,
            firstScope,
            staleSessionReplaceMs = 50L
        )
        val secondConnections = PeerConnectionManager(
            secondIdentity,
            secondScope,
            staleSessionReplaceMs = 50L
        )
        val firstCoordinator = DirectMessagingCoordinator(
            firstIdentity.deviceId,
            firstConnections,
            firstRepository,
            firstScope
        )
        val secondCoordinator = DirectMessagingCoordinator(
            secondIdentity.deviceId,
            secondConnections,
            secondRepository,
            secondScope
        )
        try {
            val secondPort = secondConnections.startServer(port = 0)
            val firstPort = firstConnections.startServer(port = 0)
            val firstPeer = peer(firstIdentity, firstPort)
            val secondPeer = peer(secondIdentity, secondPort)
            firstRepository.upsertDiscoveredPeer(discovered(secondIdentity, secondPort))
            secondRepository.upsertDiscoveredPeer(discovered(firstIdentity, firstPort))
            firstRepository.decideContact(secondIdentity.deviceId, true)
            secondRepository.decideContact(firstIdentity.deviceId, true)

            // Initial preferred connection (device-z -> device-a).
            assertTrue(secondConnections.connect(firstPeer))
            awaitConnected(firstConnections, "device-z")
            awaitConnected(secondConnections, "device-a")
            val initialFirstGen = firstConnections.peerStates.value["device-z"]!!.generation
            val initialSecondGen = secondConnections.peerStates.value["device-a"]!!.generation

            // Disconnect Phone A so the outgoing message remains undelivered and can be marked
            // FAILED with its original ID.
            firstConnections.closeAllSessions("Simulated Wi-Fi drop")
            awaitDisconnected(firstConnections, "device-z")
            val failedId = firstCoordinator.sendMessage("device-z", "recover me")
            firstRepository.updateOutgoingStatusUnlessDelivered(
                failedId,
                "device-z",
                MessageRepository.STATUS_FAILED
            )
            assertEquals(
                MessageRepository.STATUS_FAILED,
                firstRepository.getMessage(failedId)?.status
            )

            // Reconnect from Phone A (non-preferred initiator) after the stale grace window.
            delay(80L)
            assertTrue(firstConnections.connect(secondPeer))
            withTimeout(5_000L) {
                firstConnections.peerStates.first {
                    val state = it["device-z"]
                    state?.status == PeerConnectionStatus.CONNECTED &&
                        state.generation > initialFirstGen
                }
            }
            withTimeout(5_000L) {
                secondConnections.peerStates.first {
                    val state = it["device-a"]
                    state?.status == PeerConnectionStatus.CONNECTED &&
                        state.generation > initialSecondGen
                }
            }

            // Explicit retry uses the new session generation and preserves original messageId.
            firstCoordinator.retryMessage("device-z", failedId)
            val received = withTimeout(5_000L) {
                secondRepository.observeMessages("device-a")
                    .first { messages -> messages.any { it.id == failedId } }
            }
            assertEquals(1, received.size)
            assertEquals(failedId, received.single().id)
            assertEquals("recover me", received.single().text)
            assertEquals(
                MessageRepository.STATUS_DELIVERED,
                withTimeout(5_000L) {
                    firstRepository.observeMessages("device-z")
                        .first { messages ->
                            messages.any {
                                it.id == failedId && it.status == MessageRepository.STATUS_DELIVERED
                            }
                        }
                        .single()
                        .status
                }
            )

            // Multiple retries must not duplicate the delivered message or inflate unreadCount.
            firstCoordinator.retryMessage("device-z", failedId)
            firstCoordinator.retryMessage("device-z", failedId)
            assertEquals(1, secondRepository.observeMessages("device-a").first().size)
            assertEquals(1, secondRepository.getConversation("device-a")?.unreadCount)

            // Re-sending the same packet over the live connection exercises incoming dedup
            // directly without creating a second row.
            val dupResult = secondRepository.storeIncomingMessage(
                peerDeviceId = "device-a",
                peerDisplayName = "device-a",
                peerHost = "127.0.0.1",
                peerPort = firstPort,
                peerPublicKey = firstIdentity.publicKeyBase64,
                packet = com.saketh.lanchat.network.protocol.ChatMessagePacket(
                    messageId = failedId,
                    conversationId = "device-a",
                    senderDeviceId = "device-a",
                    text = "recover me",
                    timestamp = received.single().timestamp
                )
            )
            assertEquals(MessageRepository.IncomingMessageResult.DUPLICATE, dupResult)
            assertEquals(1, secondRepository.observeMessages("device-a").first().size)
            assertEquals(1, secondRepository.getConversation("device-a")?.unreadCount)
        } finally {
            firstCoordinator.close()
            secondCoordinator.close()
            firstConnections.close()
            secondConnections.close()
            firstScope.cancel()
            secondScope.cancel()
            firstDatabase.close()
            secondDatabase.close()
        }
    }

    private suspend fun awaitConnected(manager: PeerConnectionManager, deviceId: String) {
        withTimeout(5_000L) {
            manager.peerStates.first {
                it[deviceId]?.status == PeerConnectionStatus.CONNECTED
            }
        }
    }

    private suspend fun awaitDisconnected(manager: PeerConnectionManager, deviceId: String) {
        withTimeout(5_000L) {
            manager.peerStates.first {
                it[deviceId]?.status == PeerConnectionStatus.DISCONNECTED
            }
        }
    }

    private fun peer(identity: PeerIdentity, port: Int) = PeerAddress(
        deviceId = identity.deviceId,
        displayName = identity.displayName,
        host = "127.0.0.1",
        port = port,
        publicKey = identity.publicKeyBase64
    )

    private fun discovered(identity: PeerIdentity, port: Int) = DiscoveredPeer(
        deviceId = identity.deviceId,
        displayName = identity.displayName,
        hostAddress = "127.0.0.1",
        port = port,
        publicKeyBase64 = identity.publicKeyBase64,
        isOnline = true,
        lastSeenMillis = 1L,
        serviceName = "LANCHAT"
    )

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
}
