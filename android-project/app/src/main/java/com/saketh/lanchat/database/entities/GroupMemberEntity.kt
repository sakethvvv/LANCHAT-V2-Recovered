package com.saketh.lanchat.database.entities

import androidx.room.Entity
import androidx.room.Index

@Entity(
    tableName = "group_members",
    primaryKeys = ["groupId", "deviceId"],
    indices = [Index(value = ["groupId"])]
)
data class GroupMemberEntity(
    val groupId: String,
    val deviceId: String,
    val displayName: String,
    val ipAddress: String,
    val port: Int,
    val publicKey: String,
    val role: String
)
