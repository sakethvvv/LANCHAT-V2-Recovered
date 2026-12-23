package com.saketh.lanchat.network.protocol

import org.json.JSONObject
import java.io.IOException

data class ContactRequestPacket(
    val messageId: String,
    val senderDeviceId: String,
    val displayName: String,
    val text: String,
    val timestamp: Long
)

data class ContactDecisionPacket(val senderDeviceId: String, val accepted: Boolean)

object ContactPacketCodec {
    const val CONTACT_REQUEST_TYPE = 15
    const val CONTACT_DECISION_TYPE = 16
    private const val MAX_TEXT_CHARS = 512

    fun encodeRequest(packet: ContactRequestPacket): ByteArray {
        require(packet.messageId.isNotBlank() && packet.messageId.length <= 128)
        require(packet.senderDeviceId.isNotBlank() && packet.senderDeviceId.length <= 128)
        require(packet.displayName.isNotBlank() && packet.displayName.length <= 80)
        require(packet.text.length <= MAX_TEXT_CHARS && packet.timestamp >= 0)
        return JSONObject().put("type", CONTACT_REQUEST_TYPE)
            .put("messageId", packet.messageId)
            .put("senderDeviceId", packet.senderDeviceId)
            .put("displayName", packet.displayName)
            .put("text", packet.text)
            .put("timestamp", packet.timestamp)
            .toString().toByteArray(Charsets.UTF_8)
    }

    fun decodeRequest(payload: ByteArray): ContactRequestPacket = try {
        val json = JSONObject(String(payload, Charsets.UTF_8))
        require(json.getInt("type") == CONTACT_REQUEST_TYPE)
        ContactRequestPacket(
            json.getString("messageId"), json.getString("senderDeviceId"),
            json.optString("displayName", "LANCHAT peer"), json.getString("text"),
            json.getLong("timestamp")
        ).also {
            require(it.messageId.isNotBlank() && it.messageId.length <= 128)
            require(it.senderDeviceId.isNotBlank() && it.senderDeviceId.length <= 128)
            require(it.displayName.isNotBlank() && it.displayName.length <= 80)
            require(it.text.length <= MAX_TEXT_CHARS && it.timestamp >= 0)
        }
    } catch (exception: Exception) {
        throw IOException("Peer sent an invalid contact request", exception)
    }

    fun encodeDecision(packet: ContactDecisionPacket): ByteArray {
        require(packet.senderDeviceId.isNotBlank() && packet.senderDeviceId.length <= 128)
        return JSONObject().put("type", CONTACT_DECISION_TYPE)
            .put("senderDeviceId", packet.senderDeviceId)
            .put("accepted", packet.accepted)
            .toString().toByteArray(Charsets.UTF_8)
    }

    fun decodeDecision(payload: ByteArray): ContactDecisionPacket = try {
        val json = JSONObject(String(payload, Charsets.UTF_8))
        require(json.getInt("type") == CONTACT_DECISION_TYPE)
        ContactDecisionPacket(json.getString("senderDeviceId"), json.getBoolean("accepted"))
            .also { require(it.senderDeviceId.isNotBlank() && it.senderDeviceId.length <= 128) }
    } catch (exception: Exception) {
        throw IOException("Peer sent an invalid contact decision", exception)
    }
}
