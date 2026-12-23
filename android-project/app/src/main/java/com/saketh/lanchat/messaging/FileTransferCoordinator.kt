package com.saketh.lanchat.messaging

import android.content.ContentResolver
import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import android.util.Base64
import android.util.Log
import com.saketh.lanchat.data.repository.MessageRepository
import com.saketh.lanchat.database.dao.FileTransferDao
import com.saketh.lanchat.database.entities.FileTransferEntity
import com.saketh.lanchat.network.PeerConnectionManager
import com.saketh.lanchat.network.protocol.FileChunkPacket
import com.saketh.lanchat.network.protocol.FileCompletePacket
import com.saketh.lanchat.network.protocol.FileOfferPacket
import com.saketh.lanchat.network.protocol.FilePacket
import com.saketh.lanchat.network.protocol.FilePacketCodec
import com.saketh.lanchat.network.protocol.FileResponsePacket
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import java.io.File
import java.io.IOException
import java.io.RandomAccessFile
import java.security.MessageDigest
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

class FileTransferCoordinator(
    context: Context,
    private val localDeviceId: String,
    private val connections: PeerConnectionManager,
    private val repository: MessageRepository,
    private val transfers: FileTransferDao
) {
    private val resolver = context.applicationContext.contentResolver
    private val receivedDirectory = File(context.applicationContext.filesDir, "received").apply { mkdirs() }
    private val activeOutgoing = ConcurrentHashMap<String, Boolean>()

    fun observeTransfers(peerDeviceId: String): Flow<List<FileTransferEntity>> =
        transfers.observeTransfers(peerDeviceId)

    suspend fun sendFile(peerDeviceId: String, uri: Uri): String = withContext(Dispatchers.IO) {
        val conversation = repository.getConversation(peerDeviceId)
            ?: throw IOException("Contact is not available")
        check(conversation.contactStatus == MessageRepository.CONTACT_ACCEPTED) {
            "Accept this contact before sharing files"
        }
        val metadata = readMetadata(resolver, uri)
        require(metadata.size in 0..FilePacketCodec.MAX_FILE_SIZE) { "File exceeds the 2 GB limit" }
        val hash = hashContent(resolver, uri)
        val id = UUID.randomUUID().toString()
        val entity = FileTransferEntity(
            transferId = id,
            conversationId = peerDeviceId,
            fileName = metadata.name,
            fileSize = metadata.size,
            mimeType = resolver.getType(uri) ?: "application/octet-stream",
            sha256 = hash,
            localUri = uri.toString(),
            isOutgoing = true,
            status = STATUS_WAITING
        )
        transfers.upsert(entity)
        sendOffer(peerDeviceId, entity)
        id
    }

    suspend fun accept(transferId: String) {
        val entity = checkNotNull(transfers.getTransfer(transferId)) { "File offer no longer exists" }
        require(!entity.isOutgoing && entity.status == STATUS_OFFERED)
        val part = partFile(entity.transferId)
        if (part.exists()) part.delete()
        part.parentFile?.mkdirs()
        part.createNewFile()
        transfers.upsert(entity.copy(localUri = part.absolutePath, bytesTransferred = 0, status = STATUS_RECEIVING))
        connections.sendApplicationPacket(
            entity.conversationId,
            FilePacketCodec.encode(FileResponsePacket(entity.transferId, entity.conversationId, true))
        )
    }

    suspend fun decline(transferId: String) {
        val entity = checkNotNull(transfers.getTransfer(transferId))
        require(!entity.isOutgoing && entity.status == STATUS_OFFERED)
        transfers.updateStatus(entity.transferId, STATUS_DECLINED, entity.localUri, null)
        connections.sendApplicationPacket(
            entity.conversationId,
            FilePacketCodec.encode(FileResponsePacket(entity.transferId, entity.conversationId, false))
        )
    }

    suspend fun handlePacket(peerDeviceId: String, payload: ByteArray) {
        val packet = FilePacketCodec.decode(payload)
        when (packet) {
            is FileOfferPacket -> handleOffer(peerDeviceId, packet)
            is FileResponsePacket -> handleResponse(peerDeviceId, packet)
            is FileChunkPacket -> handleChunk(peerDeviceId, packet)
            is FileCompletePacket -> handleComplete(peerDeviceId, packet)
        }
    }

    suspend fun resumePeer(peerDeviceId: String) {
        transfers.getTransfers(peerDeviceId)
            .filter { it.isOutgoing && it.status in setOf(STATUS_WAITING, STATUS_PAUSED, STATUS_SENDING) }
            .forEach { sendOffer(peerDeviceId, it.copy(status = STATUS_WAITING, bytesTransferred = 0)) }
    }

    private suspend fun handleOffer(peerDeviceId: String, packet: FileOfferPacket) {
        if (packet.senderDeviceId != peerDeviceId || packet.conversationId != peerDeviceId) {
            throw IOException("File offer identity does not match the connected contact")
        }
        val contact = repository.getConversation(peerDeviceId)
        if (contact?.contactStatus != MessageRepository.CONTACT_ACCEPTED) {
            sendResponse(peerDeviceId, packet, false)
            return
        }
        val existing = transfers.getTransfer(packet.transferId)
        if (existing?.status == STATUS_COMPLETE) {
            sendResponse(peerDeviceId, packet, true)
            connections.sendApplicationPacket(peerDeviceId, FilePacketCodec.encode(FileCompletePacket(packet.transferId, packet.sha256, true)))
            return
        }
        val incoming = FileTransferEntity(
            transferId = packet.transferId,
            conversationId = peerDeviceId,
            fileName = packet.fileName,
            fileSize = packet.fileSize,
            mimeType = packet.mimeType,
            sha256 = packet.sha256,
            localUri = existing?.localUri,
            isOutgoing = false,
            bytesTransferred = existing?.bytesTransferred ?: 0,
            status = existing?.status ?: STATUS_OFFERED
        )
        transfers.upsert(incoming)
        if (incoming.status in setOf(STATUS_RECEIVING, STATUS_PAUSED)) {
            acceptAfterReconnect(peerDeviceId, incoming)
        } else if (contact.autoAcceptFiles) {
            accept(packet.transferId)
        }
    }

    private suspend fun acceptAfterReconnect(peerDeviceId: String, transfer: FileTransferEntity) {
        val part = partFile(transfer.transferId)
        if (part.exists()) part.delete()
        transfers.upsert(transfer.copy(localUri = part.absolutePath, bytesTransferred = 0, status = STATUS_RECEIVING))
        part.parentFile?.mkdirs()
        part.createNewFile()
        sendResponse(peerDeviceId, FileOfferPacket(
            transfer.transferId, peerDeviceId, peerDeviceId, transfer.fileName,
            transfer.fileSize, transfer.mimeType, transfer.sha256
        ), true)
    }

    private suspend fun handleResponse(peerDeviceId: String, packet: FileResponsePacket) {
        require(packet.conversationId == localDeviceId) { "File response addressed to another device" }
        val entity = transfers.getTransfer(packet.transferId) ?: return
        require(entity.isOutgoing && entity.conversationId == peerDeviceId)
        if (!packet.accepted) {
            transfers.updateStatus(entity.transferId, STATUS_DECLINED, entity.localUri, "Recipient declined the file")
            return
        }
        if (activeOutgoing.putIfAbsent(entity.transferId, true) == null) {
            try {
                sendChunks(peerDeviceId, entity)
            } finally {
                activeOutgoing.remove(entity.transferId)
            }
        }
    }

    private suspend fun sendChunks(peerDeviceId: String, entity: FileTransferEntity) = withContext(Dispatchers.IO) {
        val uri = Uri.parse(entity.localUri ?: throw IOException("Original file is unavailable"))
        val output = resolver.openInputStream(uri) ?: throw IOException("Original file cannot be opened")
        try {
            transfers.updateProgress(entity.transferId, 0L, STATUS_SENDING)
            var index = 0L
            var total = 0L
            val buffer = ByteArray(CHUNK_BYTES)
            while (true) {
                val count = output.read(buffer)
                if (count < 0) break
                val last = total + count >= entity.fileSize
                val chunk = buffer.copyOf(count)
                val sent = connections.sendApplicationPacket(
                    peerDeviceId,
                    FilePacketCodec.encode(
                        FileChunkPacket(entity.transferId, index, last, Base64.encodeToString(chunk, Base64.NO_WRAP))
                    )
                )
                chunk.fill(0)
                if (!sent) {
                    transfers.updateProgress(entity.transferId, total, STATUS_PAUSED)
                    return@withContext
                }
                total += count
                index++
                transfers.updateProgress(entity.transferId, total, STATUS_SENDING)
            }
            if (total != entity.fileSize) {
                transfers.updateStatus(entity.transferId, STATUS_FAILED, entity.localUri, "File size changed during transfer")
                return@withContext
            }
            connections.sendApplicationPacket(
                peerDeviceId,
                FilePacketCodec.encode(FileCompletePacket(entity.transferId, entity.sha256, true))
            )
            transfers.updateProgress(entity.transferId, total, STATUS_SENT)
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Exception) {
            transfers.updateStatus(entity.transferId, STATUS_PAUSED, entity.localUri, "Transfer paused: ${exception.message ?: "connection interrupted"}")
        } finally {
            output.close()
        }
    }

    private suspend fun handleChunk(peerDeviceId: String, packet: FileChunkPacket) = withContext(Dispatchers.IO) {
        val entity = transfers.getTransfer(packet.transferId) ?: throw IOException("Unknown file transfer")
        require(!entity.isOutgoing && entity.conversationId == peerDeviceId && entity.status == STATUS_RECEIVING)
        val bytes = try { Base64.decode(packet.chunkBase64, Base64.DEFAULT) }
        catch (exception: IllegalArgumentException) { throw IOException("Invalid file chunk encoding", exception) }
        require(bytes.size <= CHUNK_BYTES && packet.chunkIndex * CHUNK_BYTES + bytes.size <= entity.fileSize)
        val expectedIndex = entity.bytesTransferred / CHUNK_BYTES
        if (packet.chunkIndex < expectedIndex) return@withContext
        require(packet.chunkIndex == expectedIndex) { "File chunks arrived out of order" }
        val part = File(entity.localUri ?: partFile(entity.transferId).absolutePath)
        part.parentFile?.mkdirs()
        RandomAccessFile(part, "rw").use { file ->
            file.seek(entity.bytesTransferred)
            file.write(bytes)
        }
        val transferred = entity.bytesTransferred + bytes.size
        bytes.fill(0)
        transfers.updateProgress(entity.transferId, transferred, STATUS_RECEIVING)
    }

    private suspend fun handleComplete(peerDeviceId: String, packet: FileCompletePacket) = withContext(Dispatchers.IO) {
        val entity = transfers.getTransfer(packet.transferId) ?: return@withContext
        require(entity.conversationId == peerDeviceId)
        if (entity.isOutgoing) {
            if (packet.success && packet.sha256.equals(entity.sha256, ignoreCase = true)) {
                transfers.updateStatus(entity.transferId, STATUS_COMPLETE, entity.localUri, null)
            } else {
                transfers.updateStatus(entity.transferId, STATUS_FAILED, entity.localUri, "Recipient reported an integrity failure")
            }
            return@withContext
        }
        val part = File(entity.localUri ?: partFile(entity.transferId).absolutePath)
        val valid = packet.success && entity.bytesTransferred == entity.fileSize &&
            packet.sha256.equals(entity.sha256, ignoreCase = true) &&
            part.length() == entity.fileSize && sha256(part).equals(entity.sha256, ignoreCase = true)
        val destination = File(receivedDirectory, safeName(entity.fileName, entity.transferId))
        if (valid && part.renameTo(destination)) {
            transfers.updateStatus(entity.transferId, STATUS_COMPLETE, destination.absolutePath, null)
        } else {
            transfers.updateStatus(entity.transferId, STATUS_FAILED, part.absolutePath, "File integrity check failed")
        }
        connections.sendApplicationPacket(
            peerDeviceId,
            FilePacketCodec.encode(FileCompletePacket(entity.transferId, entity.sha256, valid))
        )
    }

    private suspend fun sendOffer(peerDeviceId: String, entity: FileTransferEntity) {
        val payload = FilePacketCodec.encode(
            FileOfferPacket(entity.transferId, localDeviceId, localDeviceId, entity.fileName, entity.fileSize, entity.mimeType, entity.sha256)
        )
        if (!connections.sendApplicationPacket(peerDeviceId, payload)) {
            transfers.updateStatus(entity.transferId, STATUS_WAITING, entity.localUri, null)
        } else {
            transfers.updateStatus(entity.transferId, STATUS_WAITING, entity.localUri, null)
        }
    }

    private suspend fun sendResponse(peerDeviceId: String, packet: FileOfferPacket, accepted: Boolean) {
        connections.sendApplicationPacket(
            peerDeviceId,
            FilePacketCodec.encode(FileResponsePacket(packet.transferId, packet.conversationId, accepted))
        )
    }

    private fun partFile(transferId: String) = File(receivedDirectory, "$transferId.part")

    private fun safeName(name: String, id: String): String {
        val cleaned = name.replace(Regex("[^A-Za-z0-9._ -]"), "_").take(180).ifBlank { "received-file" }
        val target = File(receivedDirectory, cleaned)
        return if (target.exists()) "$id-$cleaned" else cleaned
    }

    private fun hashContent(resolver: ContentResolver, uri: Uri): String {
        val digest = MessageDigest.getInstance("SHA-256")
        resolver.openInputStream(uri)?.use { input ->
            val buffer = ByteArray(CHUNK_BYTES)
            while (true) {
                val count = input.read(buffer)
                if (count < 0) break
                digest.update(buffer, 0, count)
            }
            buffer.fill(0)
        } ?: throw IOException("Selected file cannot be opened")
        return digest.digest().joinToString("") { "%02x".format(it) }
    }

    private fun sha256(file: File): String {
        val digest = MessageDigest.getInstance("SHA-256")
        file.inputStream().use { input ->
            val buffer = ByteArray(CHUNK_BYTES)
            while (true) {
                val count = input.read(buffer)
                if (count < 0) break
                digest.update(buffer, 0, count)
            }
            buffer.fill(0)
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }

    private fun readMetadata(resolver: ContentResolver, uri: Uri): Metadata {
        var name = uri.lastPathSegment?.substringAfterLast('/') ?: "shared-file"
        var size = -1L
        resolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME, OpenableColumns.SIZE), null, null, null)?.use { cursor ->
            if (cursor.moveToFirst()) {
                val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                val sizeIndex = cursor.getColumnIndex(OpenableColumns.SIZE)
                if (nameIndex >= 0) name = cursor.getString(nameIndex) ?: name
                if (sizeIndex >= 0 && !cursor.isNull(sizeIndex)) size = cursor.getLong(sizeIndex)
            }
        }
        if (size < 0L) {
            resolver.openInputStream(uri)?.use { input ->
                val buffer = ByteArray(CHUNK_BYTES)
                size = 0
                while (true) {
                    val count = input.read(buffer)
                    if (count < 0) break
                    size += count
                }
                buffer.fill(0)
            } ?: throw IOException("Selected file cannot be opened")
        }
        return Metadata(name.take(255).ifBlank { "shared-file" }, size)
    }

    private data class Metadata(val name: String, val size: Long)

    companion object {
        const val STATUS_OFFERED = "OFFERED"
        const val STATUS_WAITING = "WAITING"
        const val STATUS_SENDING = "SENDING"
        const val STATUS_RECEIVING = "RECEIVING"
        const val STATUS_PAUSED = "PAUSED"
        const val STATUS_SENT = "SENT"
        const val STATUS_COMPLETE = "COMPLETE"
        const val STATUS_DECLINED = "DECLINED"
        const val STATUS_FAILED = "FAILED"
        const val CHUNK_BYTES = 256 * 1024
        private const val TAG = "LanChatFiles"
    }
}
