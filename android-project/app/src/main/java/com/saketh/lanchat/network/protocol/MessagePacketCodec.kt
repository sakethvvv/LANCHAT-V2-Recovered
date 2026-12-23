package com.saketh.lanchat.network.protocol

import org.json.JSONObject
import java.io.IOException

data class ChatMessagePacket(
    val messageId: String,
    val conversationId: String,
    val senderDeviceId: String,
    val text: String,
    val timestamp: Long
)

data class MessageAckPacket(
    val messageId: String,
    val conversationId: String,
    val status: String
)

object MessagePacketCodec {
    const val CHAT_MESSAGE_TYPE = 5
    const val MESSAGE_ACK_TYPE = 6
    const val DELIVERED_STATUS = "DELIVERED"

    fun encodeChatMessage(packet: ChatMessagePacket): ByteArray {
        require(packet.messageId.isNotBlank() && packet.messageId.length <= MAX_IDENTIFIER_CHARS)
        require(packet.conversationId.isNotBlank() && packet.conversationId.length <= MAX_IDENTIFIER_CHARS)
        require(packet.senderDeviceId.isNotBlank() && packet.senderDeviceId.length <= MAX_IDENTIFIER_CHARS)
        require(packet.text.isNotEmpty())
        require(packet.timestamp >= 0L)
        return JSONObject()
            .put("type", CHAT_MESSAGE_TYPE)
            .put("messageId", packet.messageId)
            .put("conversationId", packet.conversationId)
            .put("senderDeviceId", packet.senderDeviceId)
            .put("text", packet.text)
            .put("timestamp", packet.timestamp)
            .toString()
            .toByteArray(Charsets.UTF_8)
            .also(::requireValidPayloadSize)
    }

    fun decodeChatMessage(payload: ByteArray): ChatMessagePacket {
        val json = JSONObject(String(payload, Charsets.UTF_8))
        if (json.requiredInt("type") != CHAT_MESSAGE_TYPE) {
            throw IOException("Peer sent a non-message packet")
        }
        return try {
            ChatMessagePacket(
                messageId = json.requiredString("messageId"),
                conversationId = json.requiredString("conversationId"),
                senderDeviceId = json.requiredString("senderDeviceId"),
                text = json.requiredString("text", allowEmpty = false),
                timestamp = json.requiredLong("timestamp")
            ).also(::validateChatMessage)
        } catch (exception: IllegalArgumentException) {
            throw IOException("Peer sent an invalid chat message", exception)
        }
    }

    fun encodeMessageAck(packet: MessageAckPacket): ByteArray {
        require(packet.messageId.isNotBlank() && packet.messageId.length <= MAX_IDENTIFIER_CHARS)
        require(packet.conversationId.isNotBlank() && packet.conversationId.length <= MAX_IDENTIFIER_CHARS)
        require(packet.status == DELIVERED_STATUS)
        return JSONObject()
            .put("type", MESSAGE_ACK_TYPE)
            .put("messageId", packet.messageId)
            .put("conversationId", packet.conversationId)
            .put("status", packet.status)
            .toString()
            .toByteArray(Charsets.UTF_8)
            .also(::requireValidPayloadSize)
    }

    fun decodeMessageAck(payload: ByteArray): MessageAckPacket {
        val json = JSONObject(String(payload, Charsets.UTF_8))
        if (json.requiredInt("type") != MESSAGE_ACK_TYPE) {
            throw IOException("Peer sent a non-acknowledgement packet")
        }
        return try {
            MessageAckPacket(
                messageId = json.requiredString("messageId"),
                conversationId = json.requiredString("conversationId"),
                status = json.requiredString("status")
            ).also {
                require(it.messageId.length <= MAX_IDENTIFIER_CHARS)
                require(it.conversationId.length <= MAX_IDENTIFIER_CHARS)
                require(it.status == DELIVERED_STATUS)
            }
        } catch (exception: IllegalArgumentException) {
            throw IOException("Peer sent an invalid message acknowledgement", exception)
        }
    }

    private fun validateChatMessage(packet: ChatMessagePacket) {
        require(packet.messageId.isNotBlank() && packet.messageId.length <= MAX_IDENTIFIER_CHARS)
        require(packet.conversationId.isNotBlank() && packet.conversationId.length <= MAX_IDENTIFIER_CHARS)
        require(packet.senderDeviceId.isNotBlank() && packet.senderDeviceId.length <= MAX_IDENTIFIER_CHARS)
        require(packet.text.isNotEmpty())
        require(packet.timestamp >= 0L)
    }

    private fun requireValidPayloadSize(payload: ByteArray) {
        require(payload.isNotEmpty() && payload.size <= MAX_CLEAR_TEXT_BYTES) {
            "Message packet exceeds the supported LAN frame size"
        }
    }

    private fun JSONObject.requiredString(name: String, allowEmpty: Boolean = false): String {
        val value = opt(name) as? String ?: throw IllegalArgumentException("Missing $name")
        if (!allowEmpty && value.isBlank()) throw IllegalArgumentException("Empty $name")
        return value
    }

    private fun JSONObject.requiredInt(name: String): Int {
        val value = opt(name) as? Number ?: throw IllegalArgumentException("Missing $name")
        val intValue = value.toInt()
        require(value.toDouble() == intValue.toDouble())
        return intValue
    }

    private fun JSONObject.requiredLong(name: String): Long {
        val value = opt(name) as? Number ?: throw IllegalArgumentException("Missing $name")
        val longValue = value.toLong()
        require(value.toDouble() == longValue.toDouble())
        return longValue
    }

    private const val MAX_IDENTIFIER_CHARS = 128
    private const val MAX_CLEAR_TEXT_BYTES = FrameCodec.MAX_FRAME_BYTES - 64
}
