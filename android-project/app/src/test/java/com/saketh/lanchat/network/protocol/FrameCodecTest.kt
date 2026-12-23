package com.saketh.lanchat.network.protocol

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.DataInputStream
import java.io.DataOutputStream
import java.io.IOException

class FrameCodecTest {
    @Test
    fun frameRoundTripPreservesLengthMarkerAndPayload() {
        val payload = byteArrayOf(1, 2, 3, 4)
        val bytes = ByteArrayOutputStream()
        FrameCodec.write(DataOutputStream(bytes), marker = 1, payload = payload)

        val frame = FrameCodec.read(DataInputStream(ByteArrayInputStream(bytes.toByteArray())))

        assertEquals(1, frame.marker)
        assertArrayEquals(payload, frame.payload)
    }

    @Test
    fun rejectsFramesOutsideOriginalLengthBounds() {
        val bytes = ByteArrayOutputStream()
        DataOutputStream(bytes).writeInt(FrameCodec.MAX_FRAME_BYTES + 1)

        assertThrows(IOException::class.java) {
            FrameCodec.read(DataInputStream(ByteArrayInputStream(bytes.toByteArray())))
        }
    }

    @Test
    fun rejectsTruncatedFrames() {
        val bytes = ByteArrayOutputStream()
        DataOutputStream(bytes).apply {
            writeInt(2)
            writeByte(0)
            writeByte(1)
        }

        assertThrows(IOException::class.java) {
            FrameCodec.read(DataInputStream(ByteArrayInputStream(bytes.toByteArray())))
        }
    }
}
