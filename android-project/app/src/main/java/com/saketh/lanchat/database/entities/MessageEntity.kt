package com.saketh.lanchat.database.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "messages",
    indices = [
        Index(value = ["conversationId"]),
        Index(value = ["timestamp"])
    ]
)
data class MessageEntity(
    @PrimaryKey val id: String,
    val conversationId: String,
    val senderDeviceId: String,
    val isOutgoing: Boolean,
    val text: String,
    val timestamp: Long,
    val status: String,
    val type: String,
    val fileTransferId: String? = null,
    @ColumnInfo(defaultValue = "0")
    val deletedForEveryone: Boolean = false,
    @ColumnInfo(defaultValue = "0")
    val hiddenForMe: Boolean = false,
    @ColumnInfo(defaultValue = "0")
    val deletePending: Boolean = false,
    val deletionRequestId: String? = null
)
