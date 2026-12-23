package com.saketh.lanchat.data.repository

import androidx.room.withTransaction
import com.saketh.lanchat.database.LanChatDatabase
import com.saketh.lanchat.database.entities.ConversationEntity
import com.saketh.lanchat.database.entities.MessageEntity
import com.saketh.lanchat.network.PeerAddress
import com.saketh.lanchat.network.discovery.DiscoveredPeer
import com.saketh.lanchat.network.protocol.ChatMessagePacket
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MessageRepository(private val database: LanChatDatabase) {
    private val conversations = database.conversationDao()
    private val messages = database.messageDao()

    fun observeConversations(): Flow<List<ConversationEntity>> =
        conversations.observeConversations()

    fun observeAutoReconnectPeerIds(): Flow<Set<String>> =
        conversations.observeAutoReconnectPeerIds().map { it.toSet() }

    fun observeContactRequests(): Flow<List<ConversationEntity>> = conversations.observeContactRequests()

    fun observeConversation(peerDeviceId: String): Flow<ConversationEntity?> =
        conversations.observeConversation(peerDeviceId)

    fun observeMessages(peerDeviceId: String): Flow<List<MessageEntity>> =
        messages.observeMessages(peerDeviceId)

    suspend fun getConversation(peerDeviceId: String): ConversationEntity? =
        conversations.getConversation(peerDeviceId)

    suspend fun getAutoReconnectConversations(): List<ConversationEntity> =
        conversations.getAutoReconnectConversations()

    suspend fun getMessage(messageId: String): MessageEntity? =
        messages.getMessage(messageId)

    suspend fun getPendingOutgoingMessages(peerDeviceId: String): List<MessageEntity> =
        messages.getPendingOutgoingMessages(peerDeviceId)

    suspend fun upsertDiscoveredPeer(peer: DiscoveredPeer): ConversationEntity =
        database.withTransaction {
            val existing = conversations.getConversation(peer.deviceId)
            val updated = if (existing == null) {
                ConversationEntity(
                    peerDeviceId = peer.deviceId,
                    peerDisplayName = peer.displayName,
                    peerIp = peer.hostAddress,
                    peerPort = peer.port,
                    peerPublicKey = peer.publicKeyBase64,
                    isVerified = false,
                    lastMessageText = "",
                    lastMessageTimestamp = 0L,
                    unreadCount = 0,
                    isOnline = peer.isOnline
                )
            } else {
                existing.copy(
                    peerDisplayName = peer.displayName,
                    peerIp = peer.hostAddress,
                    peerPort = peer.port,
                    peerPublicKey = peer.publicKeyBase64,
                    isOnline = peer.isOnline
                )
            }
            conversations.upsert(updated)
            updated
        }

    suspend fun rememberConnectedPeer(peer: PeerAddress) = database.withTransaction {
        val existing = conversations.getConversation(peer.deviceId)
        val updated = if (existing == null) {
            ConversationEntity(
                peerDeviceId = peer.deviceId,
                peerDisplayName = peer.displayName,
                peerIp = peer.host,
                peerPort = peer.port,
                peerPublicKey = peer.publicKey,
                isVerified = false,
                lastMessageText = "",
                lastMessageTimestamp = 0L,
                unreadCount = 0,
                isOnline = true,
                autoReconnect = true
            )
        } else {
            existing.copy(
                peerDisplayName = peer.displayName,
                peerIp = peer.host,
                peerPort = peer.port,
                peerPublicKey = peer.publicKey,
                isOnline = true,
                autoReconnect = true
            )
        }
        conversations.upsert(updated)
    }

    suspend fun createOutgoingMessage(
        peerDeviceId: String,
        localDeviceId: String,
        messageId: String,
        text: String,
        timestamp: Long
    ): MessageEntity = database.withTransaction {
        require(text.isNotBlank())
        require(messageId.isNotBlank())
        require(localDeviceId.isNotBlank())
        val conversation = checkNotNull(conversations.getConversation(peerDeviceId)) {
            "Conversation must be prepared before sending a message"
        }
        check(conversation.contactStatus == CONTACT_ACCEPTED) { "Accept this contact before sending messages" }
        val message = MessageEntity(
            id = messageId,
            conversationId = peerDeviceId,
            senderDeviceId = localDeviceId,
            isOutgoing = true,
            text = text,
            timestamp = timestamp,
            status = STATUS_QUEUED,
            type = TYPE_TEXT
        )
        check(messages.insertIfAbsent(message) != -1L) {
            "Generated message identifier already exists"
        }
        conversations.updateMessagePreview(
            peerDeviceId = conversation.peerDeviceId,
            text = text,
            timestamp = timestamp,
            unreadIncrement = 0
        )
        message
    }

    @Throws(IncomingMessageConflictException::class)
    suspend fun storeIncomingMessage(
        peerDeviceId: String,
        peerDisplayName: String,
        peerHost: String,
        peerPort: Int,
        peerPublicKey: String,
        packet: ChatMessagePacket
    ): IncomingMessageResult {
        if (
            packet.conversationId != peerDeviceId ||
            packet.senderDeviceId != peerDeviceId
        ) {
            throw IncomingMessageConflictException(
                "Incoming message identity does not match the connected peer"
            )
        }
        return database.withTransaction {
            val existing = messages.getMessage(packet.messageId)
            if (existing != null) {
                validateDuplicate(existing, peerDeviceId, packet)
                return@withTransaction IncomingMessageResult.DUPLICATE
            }

            val conversation = conversations.getConversation(peerDeviceId)
            if (conversation?.contactStatus != CONTACT_ACCEPTED) {
                throw IncomingMessageConflictException("Message received from a peer who is not an accepted contact")
            }
            conversations.upsert(
                conversation!!.copy(
                    peerDisplayName = peerDisplayName,
                    peerIp = peerHost,
                    peerPort = peerPort,
                    peerPublicKey = peerPublicKey,
                    isOnline = true
                )
            )

            val message = MessageEntity(
                id = packet.messageId,
                conversationId = peerDeviceId,
                senderDeviceId = peerDeviceId,
                isOutgoing = false,
                text = packet.text,
                timestamp = packet.timestamp,
                status = STATUS_DELIVERED,
                type = TYPE_TEXT
            )
            val rowId = messages.insertIfAbsent(message)
            if (rowId == -1L) {
                val insertedByOtherTransaction = messages.getMessage(packet.messageId)
                    ?: throw IncomingMessageConflictException("Message could not be deduplicated")
                validateDuplicate(insertedByOtherTransaction, peerDeviceId, packet)
                return@withTransaction IncomingMessageResult.DUPLICATE
            }
            conversations.updateMessagePreview(
                peerDeviceId = peerDeviceId,
                text = packet.text,
                timestamp = packet.timestamp,
                unreadIncrement = 1
            )
            IncomingMessageResult.INSERTED
        }
    }

    suspend fun updateOutgoingStatusUnlessDelivered(
        messageId: String,
        peerDeviceId: String,
        status: String
    ): Int = messages.updateOutgoingStatusUnlessDelivered(
        messageId = messageId,
        conversationId = peerDeviceId,
        status = status
    )

    suspend fun markOutgoingDelivered(messageId: String, peerDeviceId: String): Int =
        messages.markOutgoingDelivered(messageId, peerDeviceId)

    suspend fun requeueInterruptedOutgoingMessages(): Int =
        messages.requeueInterruptedOutgoingMessages()

    suspend fun resetUnreadCount(peerDeviceId: String) {
        conversations.resetUnreadCount(peerDeviceId)
    }

    suspend fun requestContact(peerDeviceId: String): Boolean {
        val current = conversations.getConversation(peerDeviceId) ?: error("Peer not found")
        if (current.contactStatus == CONTACT_ACCEPTED || current.contactStatus == CONTACT_PENDING_OUTGOING) return false
        conversations.updateContactStatus(peerDeviceId, CONTACT_PENDING_OUTGOING)
        return true
    }

    suspend fun receiveContactRequest(peer: DiscoveredPeer) = database.withTransaction {
        val old = conversations.getConversation(peer.deviceId)
        val conversation = old ?: ConversationEntity(
            peerDeviceId = peer.deviceId, peerDisplayName = peer.displayName,
            peerIp = peer.hostAddress, peerPort = peer.port,
            peerPublicKey = peer.publicKeyBase64, isVerified = false,
            lastMessageText = "", lastMessageTimestamp = 0L,
            unreadCount = 0, isOnline = peer.isOnline
        )
        if (conversation.contactStatus != CONTACT_ACCEPTED) {
            conversations.upsert(conversation.copy(contactStatus = CONTACT_PENDING_INCOMING))
        }
    }

    suspend fun decideContact(peerDeviceId: String, accepted: Boolean): Boolean =
        conversations.updateContactStatus(
            peerDeviceId,
            if (accepted) CONTACT_ACCEPTED else CONTACT_REJECTED
        ) == 1

    suspend fun applyContactDecision(peerDeviceId: String, accepted: Boolean): Boolean =
        conversations.applyContactDecision(
            peerDeviceId,
            if (accepted) CONTACT_ACCEPTED else CONTACT_REJECTED
        ) == 1

    private fun validateDuplicate(
        existing: MessageEntity,
        peerDeviceId: String,
        packet: ChatMessagePacket
    ) {
        if (
            existing.isOutgoing ||
            existing.conversationId != peerDeviceId ||
            existing.senderDeviceId != peerDeviceId ||
            existing.text != packet.text ||
            existing.timestamp != packet.timestamp
        ) {
            throw IncomingMessageConflictException(
                "Message identifier conflicts with an existing message"
            )
        }
    }

    enum class IncomingMessageResult {
        INSERTED,
        DUPLICATE
    }

    class IncomingMessageConflictException(message: String) : Exception(message)

    companion object {
        const val CONTACT_NONE = "NONE"
        const val CONTACT_PENDING_OUTGOING = "PENDING_OUTGOING"
        const val CONTACT_PENDING_INCOMING = "PENDING_INCOMING"
        const val CONTACT_ACCEPTED = "ACCEPTED"
        const val CONTACT_REJECTED = "REJECTED"
        const val STATUS_QUEUED = "QUEUED"
        const val STATUS_SENDING = "SENDING"
        const val STATUS_SENT = "SENT"
        const val STATUS_DELIVERED = "DELIVERED"
        const val STATUS_FAILED = "FAILED"
        const val TYPE_TEXT = "TEXT"
    }
}
