package com.saketh.lanchat.network.protocol

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class ContactPacketCodecTest {
    @Test
    fun requestUsesRecoveredPacketTypeAndRoundTripsFields() {
        val packet = ContactRequestPacket("request-id", "device-a", "Pixel", "Hello", 42L)
        val encoded = ContactPacketCodec.encodeRequest(packet)
        assertTrue(String(encoded).contains("\"type\":15"))
        assertEquals(packet, ContactPacketCodec.decodeRequest(encoded))
    }

    @Test
    fun decisionUsesRecoveredPacketTypeAndRoundTrips() {
        val packet = ContactDecisionPacket("device-b", true)
        val encoded = ContactPacketCodec.encodeDecision(packet)
        assertTrue(String(encoded).contains("\"type\":16"))
        assertEquals(packet, ContactPacketCodec.decodeDecision(encoded))
        assertFalse(ContactPacketCodec.decodeDecision(
            ContactPacketCodec.encodeDecision(packet.copy(accepted = false))
        ).accepted)
    }

    @Test
    fun malformedRequestIsRejected() {
        assertThrows(java.io.IOException::class.java) {
            ContactPacketCodec.decodeRequest("{\"type\":15}".toByteArray())
        }
    }
}
