package com.saketh.lanchat.network.protocol

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class MessagePacketCodecTest {
    @Test
    fun encodesTheRecoveredChatMessageWireFields() {
        val encoded = MessagePacketCodec.encodeChatMessage(
            ChatMessagePacket(
                messageId = "message-1",
                conversationId = "device-a",
                senderDeviceId = "device-a",
                text = "hello LAN",
                timestamp = 1_700_000_000_123L
            )
        )
        val json = JSONObject(String(encoded, Charsets.UTF_8))

        assertEquals(5, json.getInt("type"))
        assertEquals("message-1", json.getString("messageId"))
        assertEquals("device-a", json.getString("conversationId"))
        assertEquals("device-a", json.getString("senderDeviceId"))
        assertEquals("hello LAN", json.getString("text"))
        assertEquals(1_700_000_000_123L, json.getLong("timestamp"))
        assertEquals(
            ChatMessagePacket(
                "message-1",
                "device-a",
                "device-a",
                "hello LAN",
                1_700_000_000_123L
            ),
            MessagePacketCodec.decodeChatMessage(encoded)
        )
    }

    @Test
    fun encodesAndDecodesDeliveredAcknowledgement() {
        val packet = MessageAckPacket("message-1", "device-a", "DELIVERED")
        val encoded = MessagePacketCodec.encodeMessageAck(packet)
        val json = JSONObject(String(encoded, Charsets.UTF_8))

        assertEquals(6, json.getInt("type"))
        assertEquals("message-1", json.getString("messageId"))
        assertEquals("device-a", json.getString("conversationId"))
        assertEquals("DELIVERED", json.getString("status"))
        assertEquals(packet, MessagePacketCodec.decodeMessageAck(encoded))
    }

    @Test
    fun rejectsMalformedOrUnexpectedPacketTypes() {
        assertThrows(IllegalArgumentException::class.java) {
            MessagePacketCodec.encodeMessageAck(
                MessageAckPacket("message-1", "device-a", "SENT")
            )
        }
        assertThrows(java.io.IOException::class.java) {
            MessagePacketCodec.decodeChatMessage("""{"type":6}""".toByteArray())
        }
        assertThrows(java.io.IOException::class.java) {
            MessagePacketCodec.decodeChatMessage(
                """{"type":5,"messageId":"m","conversationId":"a","senderDeviceId":"a","text":"x"}"""
                    .toByteArray()
            )
        }
    }
}
