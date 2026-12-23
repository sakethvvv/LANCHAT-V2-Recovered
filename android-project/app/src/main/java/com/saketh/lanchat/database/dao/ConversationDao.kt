package com.saketh.lanchat.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.saketh.lanchat.database.entities.ConversationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ConversationDao {
    @Query("SELECT * FROM conversations WHERE peerDeviceId = :peerDeviceId LIMIT 1")
    suspend fun getConversation(peerDeviceId: String): ConversationEntity?

    @Query("SELECT * FROM conversations WHERE peerDeviceId = :peerDeviceId LIMIT 1")
    fun observeConversation(peerDeviceId: String): Flow<ConversationEntity?>

    @Query("SELECT * FROM conversations ORDER BY lastMessageTimestamp DESC")
    fun observeConversations(): Flow<List<ConversationEntity>>

    @Query("SELECT peerDeviceId FROM conversations WHERE autoReconnect = 1")
    fun observeAutoReconnectPeerIds(): Flow<List<String>>

    @Query("SELECT * FROM conversations WHERE autoReconnect = 1")
    suspend fun getAutoReconnectConversations(): List<ConversationEntity>

    @Query("SELECT * FROM conversations WHERE contactStatus = 'PENDING_INCOMING' ORDER BY lastMessageTimestamp DESC")
    fun observeContactRequests(): Flow<List<ConversationEntity>>

    @Query("UPDATE conversations SET contactStatus = :status WHERE peerDeviceId = :peerDeviceId")
    suspend fun updateContactStatus(peerDeviceId: String, status: String): Int

    @Query("UPDATE conversations SET contactStatus = :status WHERE peerDeviceId = :peerDeviceId AND contactStatus = 'PENDING_OUTGOING'")
    suspend fun applyContactDecision(peerDeviceId: String, status: String): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(conversation: ConversationEntity)

    @Query(
        """
        UPDATE conversations SET
            lastMessageText = CASE
                WHEN :timestamp >= lastMessageTimestamp THEN :text
                ELSE lastMessageText
            END,
            lastMessageTimestamp = MAX(lastMessageTimestamp, :timestamp),
            unreadCount = unreadCount + :unreadIncrement
        WHERE peerDeviceId = :peerDeviceId
        """
    )
    suspend fun updateMessagePreview(
        peerDeviceId: String,
        text: String,
        timestamp: Long,
        unreadIncrement: Int
    )

    @Query("UPDATE conversations SET unreadCount = 0 WHERE peerDeviceId = :peerDeviceId")
    suspend fun resetUnreadCount(peerDeviceId: String)

    @Query("DELETE FROM conversations")
    suspend fun clearAll()
}
