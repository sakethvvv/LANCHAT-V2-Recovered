package com.saketh.lanchat.data.repository

import androidx.room.Room
import com.saketh.lanchat.database.LanChatDatabase
import com.saketh.lanchat.network.PeerAddress
import com.saketh.lanchat.network.discovery.DiscoveredPeer
import com.saketh.lanchat.network.protocol.ChatMessagePacket
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class MessageRepositoryTest {
    private lateinit var database: LanChatDatabase
    private lateinit var repository: MessageRepository

    @Before
    fun setUp() {
        database = Room.inMemoryDatabaseBuilder(
            RuntimeEnvironment.getApplication(),
            LanChatDatabase::class.java
        ).build()
        repository = MessageRepository(database)
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun discoveryDoesNotAuthorizeMessagesAndContactRequestsAreIdempotent(): Unit = runBlocking {
        repository.upsertDiscoveredPeer(peer())
        assertEquals(MessageRepository.CONTACT_NONE, repository.getConversation("device-b")?.contactStatus)
        assertEquals(true, repository.requestContact("device-b"))
        assertEquals(false, repository.requestContact("device-b"))
        assertThrows(MessageRepository.IncomingMessageConflictException::class.java) {
            runBlocking {
                repository.storeIncomingMessage(
                    "device-b", "Device B", "192.168.1.8", 8888, "public-key",
                    incomingPacket(text = "must be blocked")
                )
            }
        }
        Unit
    }

    @Test
    fun incomingMessageIsDeduplicatedAndUpdatesTheConversationOnce() = runBlocking {
        repository.upsertDiscoveredPeer(peer())
        repository.decideContact("device-b", true)
        val packet = incomingPacket(text = "persisted once")

        assertEquals(
            MessageRepository.IncomingMessageResult.INSERTED,
            repository.storeIncomingMessage(
                "device-b",
                "Device B",
                "192.168.1.8",
                8888,
                "public-key",
                packet
            )
        )
        assertEquals(
            MessageRepository.IncomingMessageResult.DUPLICATE,
            repository.storeIncomingMessage(
                "device-b",
                "Device B",
                "192.168.1.8",
                8888,
                "public-key",
                packet
            )
        )

        val messages = repository.observeMessages("device-b").first()
        val conversation = repository.getConversation("device-b")
        assertEquals(1, messages.size)
        assertEquals("persisted once", messages.single().text)
        assertEquals(1, conversation?.unreadCount)
        assertEquals("persisted once", conversation?.lastMessageText)
    }

    @Test
    fun messageIdentifierCannotBeReusedForDifferentContent() = runBlocking {
        repository.upsertDiscoveredPeer(peer())
        repository.decideContact("device-b", true)
        repository.storeIncomingMessage(
            "device-b",
            "Device B",
            "192.168.1.8",
            8888,
            "public-key",
            incomingPacket(text = "original")
        )

        assertThrows(MessageRepository.IncomingMessageConflictException::class.java) {
            runBlocking {
                repository.storeIncomingMessage(
                    "device-b",
                    "Device B",
                    "192.168.1.8",
                    8888,
                    "public-key",
                    incomingPacket(text = "altered")
                )
            }
        }
        assertEquals(1, repository.observeMessages("device-b").first().size)
    }

    @Test
    fun conversationMessagesAreOrderedByTimestampThenIdentifier() = runBlocking {
        repository.upsertDiscoveredPeer(peer())
        repository.decideContact("device-b", true)
        repository.createOutgoingMessage("device-b", "device-a", "later", "later", 300L)
        repository.createOutgoingMessage("device-b", "device-a", "earlier", "earlier", 100L)
        repository.storeIncomingMessage(
            "device-b",
            "Device B",
            "192.168.1.8",
            8888,
            "public-key",
            incomingPacket(messageId = "middle", text = "middle", timestamp = 200L)
        )

        assertEquals(
            listOf("earlier", "middle", "later"),
            repository.observeMessages("device-b").first().map { it.id }
        )
    }

    @Test
    fun interruptedSendingMessagesReturnToTheRetryableQueue() = runBlocking {
        repository.upsertDiscoveredPeer(peer())
        repository.decideContact("device-b", true)
        repository.createOutgoingMessage("device-b", "device-a", "sending", "retry me", 100L)
        repository.updateOutgoingStatusUnlessDelivered(
            "sending",
            "device-b",
            MessageRepository.STATUS_SENDING
        )

        assertEquals(1, repository.requeueInterruptedOutgoingMessages())
        assertEquals(
            MessageRepository.STATUS_QUEUED,
            repository.observeMessages("device-b").first().single().status
        )
    }

    @Test
    fun successfulPeerConnectionEnablesPersistentAutomaticReconnect() = runBlocking {
        repository.upsertDiscoveredPeer(peer())
        assertEquals(emptySet<String>(), repository.observeAutoReconnectPeerIds().first())

        repository.rememberConnectedPeer(
            PeerAddress(
                deviceId = "device-b",
                displayName = "Device B",
                host = "192.168.1.8",
                port = 8888,
                publicKey = "public-key"
            )
        )

        assertEquals(setOf("device-b"), repository.observeAutoReconnectPeerIds().first())
        assertEquals(true, repository.getConversation("device-b")?.autoReconnect)
    }

    private fun peer() = DiscoveredPeer(
        deviceId = "device-b",
        displayName = "Device B",
        hostAddress = "192.168.1.8",
        port = 8888,
        publicKeyBase64 = "public-key",
        isOnline = true,
        lastSeenMillis = 1L,
        serviceName = "LANCHAT"
    )

    private fun incomingPacket(
        messageId: String = "message-1",
        text: String,
        timestamp: Long = 100L
    ) = ChatMessagePacket(
        messageId = messageId,
        conversationId = "device-b",
        senderDeviceId = "device-b",
        text = text,
        timestamp = timestamp
    )
}
