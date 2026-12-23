package com.saketh.lanchat.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chat_groups")
data class GroupEntity(
    @PrimaryKey val groupId: String,
    val name: String,
    val createdByDeviceId: String,
    val isAdmin: Boolean,
    val onlyAdminsCanSend: Boolean = true,
    val lastMessageText: String = "",
    val lastMessageTimestamp: Long = System.currentTimeMillis(),
    val unreadCount: Int = 0,
    val invitationPending: Boolean = false,
    val invitedByDeviceId: String? = null,
    val invitationId: String? = null,
    val invitationDeclined: Boolean = false
)
