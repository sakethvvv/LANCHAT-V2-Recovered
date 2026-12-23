package com.saketh.lanchat.security

import java.security.KeyFactory
import java.security.MessageDigest
import java.security.PrivateKey
import java.security.PublicKey
import java.util.Base64
import javax.crypto.Cipher
import javax.crypto.KeyAgreement
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec

object LegacyCryptoProtocol {
    fun encodePublicKey(publicKey: PublicKey): String =
        Base64.getEncoder().encodeToString(publicKey.encoded)

    fun decodePublicKey(encoded: String): PublicKey {
        val keyBytes = Base64.getDecoder().decode(encoded)
        return KeyFactory.getInstance("EC")
            .generatePublic(java.security.spec.X509EncodedKeySpec(keyBytes))
    }

    fun deriveSessionKey(privateKey: PrivateKey, peerPublicKeyBase64: String): SecretKey {
        val agreement = KeyAgreement.getInstance("ECDH")
        agreement.init(privateKey)
        agreement.doPhase(decodePublicKey(peerPublicKeyBase64), true)
        val sharedSecret = agreement.generateSecret()
        val keyBytes = MessageDigest.getInstance("SHA-256").digest(sharedSecret)
        sharedSecret.fill(0)
        return SecretKeySpec(keyBytes, "AES")
    }

    fun encrypt(sessionKey: SecretKey, plainBytes: ByteArray): ByteArray {
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, sessionKey)
        val encrypted = cipher.doFinal(plainBytes)
        return cipher.iv + encrypted
    }

    fun decrypt(sessionKey: SecretKey, cipherBytesWithIv: ByteArray): ByteArray {
        require(cipherBytesWithIv.size >= IV_LENGTH + TAG_LENGTH_BYTES) {
            "Encrypted frame is too short"
        }
        val iv = cipherBytesWithIv.copyOfRange(0, IV_LENGTH)
        val ciphertext = cipherBytesWithIv.copyOfRange(IV_LENGTH, cipherBytesWithIv.size)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(
            Cipher.DECRYPT_MODE,
            sessionKey,
            GCMParameterSpec(TAG_LENGTH_BITS, iv)
        )
        return cipher.doFinal(ciphertext)
    }

    private const val IV_LENGTH = 12
    private const val TAG_LENGTH_BITS = 128
    private const val TAG_LENGTH_BYTES = TAG_LENGTH_BITS / 8
}
