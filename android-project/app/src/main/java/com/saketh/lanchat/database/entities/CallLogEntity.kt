package com.saketh.lanchat.database.entities

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "call_logs",
    indices = [
        Index(value = ["startedAt"]),
        Index(value = ["peerDeviceId"])
    ]
)
data class CallLogEntity(
    @PrimaryKey val callId: String,
    val peerDeviceId: String,
    val peerDisplayName: String,
    val direction: String,
    val startedAt: Long,
    val answeredAt: Long? = null,
    val endedAt: Long? = null,
    val durationMillis: Long = 0L,
    val status: String,
    val bytesSent: Long = 0L,
    val bytesReceived: Long = 0L
)
