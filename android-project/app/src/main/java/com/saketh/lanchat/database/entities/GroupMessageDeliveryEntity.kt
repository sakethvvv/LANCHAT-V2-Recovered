package com.saketh.lanchat.database.entities

import androidx.room.Entity
import androidx.room.Index

@Entity(
    tableName = "group_message_deliveries",
    primaryKeys = ["messageId", "recipientDeviceId"],
    indices = [Index(value = ["groupId", "status"])]
)
data class GroupMessageDeliveryEntity(
    val messageId: String,
    val groupId: String,
    val recipientDeviceId: String,
    val status: String = "QUEUED",
    val lastAttemptAt: Long = 0L
)
