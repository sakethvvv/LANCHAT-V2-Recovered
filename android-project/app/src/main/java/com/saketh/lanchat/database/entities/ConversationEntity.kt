package com.saketh.lanchat.database.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "conversations")
data class ConversationEntity(
    @PrimaryKey val peerDeviceId: String,
    val peerDisplayName: String,
    val peerIp: String,
    val peerPort: Int,
    val peerPublicKey: String,
    val isVerified: Boolean,
    val lastMessageText: String,
    val lastMessageTimestamp: Long,
    val unreadCount: Int,
    val isOnline: Boolean,
    @ColumnInfo(defaultValue = "'NONE'")
    val contactStatus: String = "NONE",
    @ColumnInfo(defaultValue = "0")
    val autoAcceptFiles: Boolean = false,
    @ColumnInfo(defaultValue = "0")
    val autoReconnect: Boolean = false
)
