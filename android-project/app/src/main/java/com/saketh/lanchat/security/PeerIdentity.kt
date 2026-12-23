package com.saketh.lanchat.security

import android.content.Context
import android.os.Build
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.AtomicFile
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.DataInputStream
import java.io.DataOutputStream
import java.io.FileOutputStream
import java.io.File
import java.io.IOException
import java.security.KeyFactory
import java.security.KeyPair
import java.security.KeyPairGenerator
import java.security.KeyStore
import java.security.PrivateKey
import java.security.SecureRandom
import java.security.spec.ECGenParameterSpec
import java.security.spec.PKCS8EncodedKeySpec
import java.security.spec.X509EncodedKeySpec
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

class PeerIdentity internal constructor(
    val deviceId: String,
    val displayName: String,
    val publicKeyBase64: String,
    private val privateKey: PrivateKey
) {
    fun deriveSessionKey(peerPublicKeyBase64: String) =
        LegacyCryptoProtocol.deriveSessionKey(privateKey, peerPublicKeyBase64)
}

class PeerIdentityStore(context: Context) {
    private val appContext = context.applicationContext
    private val identityFile = AtomicFile(File(appContext.filesDir, IDENTITY_FILE))
    private val preferences = appContext.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)

    fun loadOrCreate(): PeerIdentity {
        val keyPair = if (identityFile.baseFile.exists()) {
            readKeyPair()
        } else {
            generateAndSaveKeyPair()
        }

        val deviceId = preferences.getString(KEY_DEVICE_ID, null)
            ?: java.util.UUID.randomUUID().toString().also {
                check(preferences.edit().putString(KEY_DEVICE_ID, it).commit()) {
                    "Unable to persist this device's LAN identity"
                }
            }
        val displayName = preferences.getString(KEY_DISPLAY_NAME, null)
            ?: defaultDisplayName().also {
                check(preferences.edit().putString(KEY_DISPLAY_NAME, it).commit()) {
                    "Unable to persist this device's display name"
                }
            }
        return PeerIdentity(
            deviceId = deviceId,
            displayName = displayName,
            publicKeyBase64 = LegacyCryptoProtocol.encodePublicKey(keyPair.public),
            privateKey = keyPair.private
        )
    }

    fun updateDisplayName(displayName: String): String {
        val sanitized = displayName
            .filter { it.isLetterOrDigit() || it == ' ' || it == '-' || it == '_' }
            .trim()
            .take(MAX_SERVICE_NAME_MODEL_CHARS)
            .trim()
            .ifBlank { "Android device" }
        check(
            preferences.edit()
                .putString(KEY_DISPLAY_NAME, sanitized)
                .commit()
        ) { "Unable to persist the LANCHAT display name" }
        return sanitized
    }

    private fun readKeyPair(): KeyPair {
        val encryptedPair = identityFile.openRead().use { it.readBytes() }
        require(encryptedPair.size > IV_LENGTH + GCM_TAG_BYTES) {
            "Stored peer identity is incomplete"
        }
        val iv = encryptedPair.copyOfRange(0, IV_LENGTH)
        val encryptedData = encryptedPair.copyOfRange(IV_LENGTH, encryptedPair.size)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.DECRYPT_MODE, loadOrCreateWrappingKey(), GCMParameterSpec(128, iv))
        val pairBytes = cipher.doFinal(encryptedData)
        val input = DataInputStream(ByteArrayInputStream(pairBytes))
        val privateKeyBytes = input.readBoundedBytes()
        val publicKeyBytes = input.readBoundedBytes()
        require(input.available() == 0) { "Stored peer identity has unexpected trailing data" }
        val keyFactory = KeyFactory.getInstance("EC")
        val privateKey = keyFactory.generatePrivate(PKCS8EncodedKeySpec(privateKeyBytes))
        val publicKey = keyFactory.generatePublic(X509EncodedKeySpec(publicKeyBytes))
        require(privateKey.algorithm.equals("EC", ignoreCase = true)) {
            "Stored peer identity uses an unsupported private key"
        }
        require(publicKey.algorithm.equals("EC", ignoreCase = true)) {
            "Stored peer identity uses an unsupported public key"
        }
        return KeyPair(publicKey, privateKey)
    }

    private fun generateAndSaveKeyPair(): KeyPair {
        val generator = KeyPairGenerator.getInstance("EC")
        generator.initialize(ECGenParameterSpec(CURVE_NAME), SecureRandom())
        val keyPair = generator.generateKeyPair()
        val pairBytes = ByteArrayOutputStream().use { bytes ->
            DataOutputStream(bytes).use { output ->
                output.writeBoundedBytes(keyPair.private.encoded)
                output.writeBoundedBytes(keyPair.public.encoded)
            }
            bytes.toByteArray()
        }
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, loadOrCreateWrappingKey())
        val encryptedPair = cipher.iv + cipher.doFinal(pairBytes)
        var output: FileOutputStream? = null
        try {
            output = identityFile.startWrite()
            output.write(encryptedPair)
            identityFile.finishWrite(output)
            output = null
        } catch (exception: Exception) {
            if (output != null) {
                identityFile.failWrite(output)
            }
            throw IOException("Unable to save the local peer identity", exception)
        } finally {
            pairBytes.fill(0)
        }
        return keyPair
    }

    private fun loadOrCreateWrappingKey(): SecretKey {
        val keyStore = KeyStore.getInstance(ANDROID_KEYSTORE).apply { load(null) }
        val existingKey = keyStore.getKey(WRAPPING_KEY_ALIAS, null)
        if (existingKey is SecretKey) return existingKey
        check(existingKey == null) { "Peer identity wrapping key has an unsupported type" }
        val generator = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, ANDROID_KEYSTORE)
        generator.init(
            KeyGenParameterSpec.Builder(
                WRAPPING_KEY_ALIAS,
                KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
            )
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setKeySize(256)
                .setRandomizedEncryptionRequired(true)
                .build()
        )
        return generator.generateKey()
    }

    private fun defaultDisplayName(): String {
        val sanitized = Build.MODEL
            .filter { it.isLetterOrDigit() || it == ' ' || it == '-' || it == '_' }
            .trim()
            .take(MAX_SERVICE_NAME_MODEL_CHARS)
            .trim()
        return sanitized.ifBlank { "Android device" }
    }

    private fun DataOutputStream.writeBoundedBytes(bytes: ByteArray) {
        require(bytes.isNotEmpty() && bytes.size <= MAX_KEY_BYTES)
        writeInt(bytes.size)
        write(bytes)
    }

    private fun DataInputStream.readBoundedBytes(): ByteArray {
        val length = readInt()
        require(length in 1..MAX_KEY_BYTES && length <= available()) {
            "Stored peer identity contains an invalid key length"
        }
        return ByteArray(length).also(::readFully)
    }

    private companion object {
        const val ANDROID_KEYSTORE = "AndroidKeyStore"
        const val CURVE_NAME = "secp256r1"
        const val IDENTITY_FILE = "lanchat_peer_identity.enc"
        const val KEY_DEVICE_ID = "device_id"
        const val KEY_DISPLAY_NAME = "display_name"
        const val MAX_KEY_BYTES = 4096
        const val MAX_SERVICE_NAME_MODEL_CHARS = 18
        const val PREFERENCES_NAME = "lanchat_network_identity"
        const val WRAPPING_KEY_ALIAS = "com.saketh.lanchat.rebuilt.peer-identity-wrapper"
        const val IV_LENGTH = 12
        const val GCM_TAG_BYTES = 16
    }
}
