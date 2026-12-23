package com.saketh.lanchat.network.protocol

import java.io.DataInputStream
import java.io.DataOutputStream
import java.io.IOException

data class NetworkFrame(
    val marker: Int,
    val payload: ByteArray
)

object FrameCodec {
    const val MAX_FRAME_BYTES = 1_048_576

    fun read(input: DataInputStream): NetworkFrame {
        val length = input.readInt()
        if (length !in 1..MAX_FRAME_BYTES) {
            throw IOException("Peer sent an invalid frame length")
        }
        val marker = input.readUnsignedByte()
        val payload = ByteArray(length)
        input.readFully(payload)
        return NetworkFrame(marker, payload)
    }

    fun write(output: DataOutputStream, marker: Int, payload: ByteArray) {
        require(marker in 0..255) { "Frame marker must fit in one byte" }
        require(payload.isNotEmpty() && payload.size <= MAX_FRAME_BYTES) {
            "Frame payload length is out of range"
        }
        output.writeInt(payload.size)
        output.writeByte(marker)
        output.write(payload)
        output.flush()
    }
}
