package com.saketh.lanchat.security

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import java.security.KeyPair
import java.security.KeyPairGenerator
import java.security.spec.ECGenParameterSpec

class LegacyCryptoProtocolTest {
    @Test
    fun peersDeriveCompatibleSessionKeysAndAuthenticateCiphertext() {
        val first = generateKeyPair()
        val second = generateKeyPair()
        val firstKey = LegacyCryptoProtocol.deriveSessionKey(
            first.private,
            LegacyCryptoProtocol.encodePublicKey(second.public)
        )
        val secondKey = LegacyCryptoProtocol.deriveSessionKey(
            second.private,
            LegacyCryptoProtocol.encodePublicKey(first.public)
        )
        val plaintext = "LANCHAT ECDH/AES-GCM compatibility".toByteArray()

        val encrypted = LegacyCryptoProtocol.encrypt(firstKey, plaintext)

        assertArrayEquals(plaintext, LegacyCryptoProtocol.decrypt(secondKey, encrypted))
        encrypted[encrypted.lastIndex] = (encrypted.last().toInt() xor 1).toByte()
        assertThrows(Exception::class.java) {
            LegacyCryptoProtocol.decrypt(secondKey, encrypted)
        }
    }

    private fun generateKeyPair(): KeyPair =
        KeyPairGenerator.getInstance("EC").apply {
            initialize(ECGenParameterSpec("secp256r1"))
        }.generateKeyPair()
}
