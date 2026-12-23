package com.saketh.lanchat.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.saketh.lanchat.database.entities.GroupEntity
import com.saketh.lanchat.database.entities.GroupMemberEntity
import com.saketh.lanchat.database.entities.GroupMessageDeliveryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GroupDao {
    @Query("SELECT * FROM chat_groups ORDER BY lastMessageTimestamp DESC")
    fun observeGroups(): Flow<List<GroupEntity>>

    @Query("SELECT * FROM chat_groups WHERE groupId = :groupId LIMIT 1")
    suspend fun getGroup(groupId: String): GroupEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertGroup(group: GroupEntity)

    @Query("SELECT * FROM group_members WHERE groupId = :groupId AND role != 'REMOVED'")
    fun observeMembers(groupId: String): Flow<List<GroupMemberEntity>>

    @Query("SELECT * FROM group_members WHERE groupId = :groupId")
    suspend fun getMembers(groupId: String): List<GroupMemberEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMember(member: GroupMemberEntity)

    @Query("DELETE FROM group_members WHERE groupId = :groupId AND deviceId = :deviceId")
    suspend fun removeMember(groupId: String, deviceId: String)

    @Query("UPDATE group_members SET role = 'REMOVED' WHERE groupId = :groupId AND deviceId = :deviceId")
    suspend fun markMemberRemoved(groupId: String, deviceId: String)

    @Query("DELETE FROM group_members WHERE groupId = :groupId")
    suspend fun removeAllMembers(groupId: String)

    @Query("DELETE FROM chat_groups WHERE groupId = :groupId")
    suspend fun deleteGroup(groupId: String)

    @Query("DELETE FROM chat_groups")
    suspend fun clearAll()

    @Query("DELETE FROM group_members")
    suspend fun clearMembers()

    @Query("DELETE FROM group_message_deliveries")
    suspend fun clearDeliveries()

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDelivery(delivery: GroupMessageDeliveryEntity)

    @Query("SELECT * FROM group_message_deliveries WHERE recipientDeviceId = :peerId AND status IN ('QUEUED', 'SENT')")
    suspend fun getPendingDeliveries(peerId: String): List<GroupMessageDeliveryEntity>

    @Query("UPDATE group_message_deliveries SET status = :status, lastAttemptAt = :at WHERE messageId = :messageId AND recipientDeviceId = :peerId")
    suspend fun updateDelivery(messageId: String, peerId: String, status: String, at: Long)

    @Query("SELECT COUNT(*) FROM group_message_deliveries WHERE messageId = :messageId AND status IN ('QUEUED', 'SENT')")
    suspend fun countUndelivered(messageId: String): Int
}
