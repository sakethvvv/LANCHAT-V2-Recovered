package com.saketh.lanchat.network.protocol

import org.json.JSONException
import org.json.JSONObject
import java.nio.charset.StandardCharsets

data class PeerHandshake(
    val deviceId: String,
    val displayName: String,
    val publicKey: String,
    val port: Int,
    val protocolVersion: Int
)

data class PeerHandshakeAck(
    val deviceId: String,
    val displayName: String,
    val publicKey: String,
    val accepted: Boolean
)

object LegacyHandshakeCodec {
    fun encodeHandshake(
        deviceId: String,
        displayName: String,
        publicKey: String,
        port: Int
    ): ByteArray = JSONObject()
        .put("type", HANDSHAKE_TYPE)
        .put("deviceId", deviceId)
        .put("displayName", displayName)
        .put("publicKey", publicKey)
        .put("port", port)
        .put("protocolVersion", PROTOCOL_VERSION)
        .toString()
        .toByteArray(StandardCharsets.UTF_8)

    fun encodeHandshakeAck(
        deviceId: String,
        displayName: String,
        publicKey: String,
        accepted: Boolean
    ): ByteArray = JSONObject()
        .put("type", HANDSHAKE_ACK_TYPE)
        .put("deviceId", deviceId)
        .put("displayName", displayName)
        .put("publicKey", publicKey)
        .put("accepted", accepted)
        .toString()
        .toByteArray(StandardCharsets.UTF_8)

    @Throws(JSONException::class)
    fun decodeHandshake(payload: ByteArray): PeerHandshake {
        val json = JSONObject(String(payload, StandardCharsets.UTF_8))
        require(json.getInt("type") == HANDSHAKE_TYPE) { "Expected a peer handshake" }
        val deviceId = json.getString("deviceId").requireNonBlank("deviceId")
        val displayName = json.getString("displayName").requireNonBlank("displayName")
        val publicKey = json.getString("publicKey").requireNonBlank("publicKey")
        val port = json.optInt("port", DEFAULT_PORT)
        require(port in 1..MAX_PORT) { "Peer advertised an invalid listening port" }
        val protocolVersion = json.optInt("protocolVersion", PROTOCOL_VERSION)
        return PeerHandshake(deviceId, displayName, publicKey, port, protocolVersion)
    }

    @Throws(JSONException::class)
    fun decodeHandshakeAck(payload: ByteArray): PeerHandshakeAck {
        val json = JSONObject(String(payload, StandardCharsets.UTF_8))
        require(json.getInt("type") == HANDSHAKE_ACK_TYPE) { "Expected a handshake acknowledgement" }
        return PeerHandshakeAck(
            deviceId = json.getString("deviceId").requireNonBlank("deviceId"),
            displayName = json.getString("displayName").requireNonBlank("displayName"),
            publicKey = json.getString("publicKey").requireNonBlank("publicKey"),
            accepted = json.getBoolean("accepted")
        )
    }

    private fun String.requireNonBlank(field: String): String {
        require(isNotBlank()) { "Handshake field '$field' must not be blank" }
        return this
    }

    private const val HANDSHAKE_TYPE = 1
    private const val HANDSHAKE_ACK_TYPE = 2
    private const val PROTOCOL_VERSION = 1
    private const val DEFAULT_PORT = 8888
    private const val MAX_PORT = 65535
}
