package com.saketh.lanchat.database.entities

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "file_transfers",
    indices = [Index(value = ["conversationId"])]
)
data class FileTransferEntity(
    @PrimaryKey val transferId: String,
    val conversationId: String,
    val fileName: String,
    val fileSize: Long,
    val mimeType: String,
    val sha256: String,
    val localUri: String? = null,
    val isOutgoing: Boolean,
    val bytesTransferred: Long = 0L,
    val status: String,
    val errorMessage: String? = null
)
