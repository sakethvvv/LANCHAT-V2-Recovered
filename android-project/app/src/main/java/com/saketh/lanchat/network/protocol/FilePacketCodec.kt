package com.saketh.lanchat.network.protocol

import org.json.JSONObject
import java.io.IOException

sealed interface FilePacket { val transferId: String }
data class FileOfferPacket(
    override val transferId: String,
    val conversationId: String,
    val senderDeviceId: String,
    val fileName: String,
    val fileSize: Long,
    val mimeType: String,
    val sha256: String
) : FilePacket
data class FileResponsePacket(override val transferId: String, val conversationId: String, val accepted: Boolean) : FilePacket
data class FileChunkPacket(override val transferId: String, val chunkIndex: Long, val isLastChunk: Boolean, val chunkBase64: String) : FilePacket
data class FileCompletePacket(override val transferId: String, val sha256: String, val success: Boolean) : FilePacket

object FilePacketCodec {
    const val FILE_OFFER = 7
    const val FILE_RESPONSE = 8
    const val FILE_CHUNK = 9
    const val FILE_COMPLETE = 10
    const val MAX_FILE_SIZE = 2_147_483_648L

    fun encode(packet: FilePacket): ByteArray {
        val json = when (packet) {
            is FileOfferPacket -> JSONObject().put("type", FILE_OFFER)
                .put("transferId", packet.transferId).put("conversationId", packet.conversationId)
                .put("senderDeviceId", packet.senderDeviceId).put("fileName", packet.fileName)
                .put("fileSize", packet.fileSize).put("mimeType", packet.mimeType).put("sha256", packet.sha256)
            is FileResponsePacket -> JSONObject().put("type", FILE_RESPONSE)
                .put("transferId", packet.transferId).put("conversationId", packet.conversationId)
                .put("accepted", packet.accepted)
            is FileChunkPacket -> JSONObject().put("type", FILE_CHUNK)
                .put("transferId", packet.transferId).put("chunkIndex", packet.chunkIndex)
                .put("isLastChunk", packet.isLastChunk).put("chunkBase64", packet.chunkBase64)
            is FileCompletePacket -> JSONObject().put("type", FILE_COMPLETE)
                .put("transferId", packet.transferId).put("sha256", packet.sha256).put("success", packet.success)
        }
        return json.toString().toByteArray(Charsets.UTF_8).also {
            require(it.size <= FrameCodec.MAX_FRAME_BYTES - 64) { "File packet exceeds supported frame size" }
        }
    }

    fun decode(payload: ByteArray): FilePacket = try {
        val json = JSONObject(String(payload, Charsets.UTF_8))
        val id = json.getString("transferId").also { require(it.isNotBlank() && it.length <= 128) }
        when (json.getInt("type")) {
            FILE_OFFER -> FileOfferPacket(
                id,
                json.getString("conversationId"),
                json.getString("senderDeviceId"),
                json.getString("fileName").also { require(it.isNotBlank() && it.length <= 255 && '/' !in it && '\\' !in it) },
                json.getLong("fileSize").also { require(it in 0..MAX_FILE_SIZE) },
                json.optString("mimeType", "application/octet-stream").take(128),
                json.getString("sha256").also { require(it.matches(Regex("[0-9a-fA-F]{64}"))) }
            )
            FILE_RESPONSE -> FileResponsePacket(id, json.getString("conversationId"), json.getBoolean("accepted"))
            FILE_CHUNK -> FileChunkPacket(
                id,
                json.getLong("chunkIndex").also { require(it >= 0) },
                json.getBoolean("isLastChunk"),
                json.getString("chunkBase64").also { require(it.length <= MAX_CHUNK_BASE64_CHARS) }
            )
            FILE_COMPLETE -> FileCompletePacket(
                id,
                json.getString("sha256").also { require(it.matches(Regex("[0-9a-fA-F]{64}"))) },
                json.getBoolean("success")
            )
            else -> throw IllegalArgumentException("Unknown file packet type")
        }
    } catch (exception: Exception) {
        throw IOException("Peer sent an invalid file packet", exception)
    }

    private const val MAX_CHUNK_BASE64_CHARS = 370_000
}
