package com.saketh.lanchat.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.saketh.lanchat.database.entities.MessageEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MessageDao {
    @Query(
        """
        SELECT * FROM messages
        WHERE conversationId = :conversationId AND hiddenForMe = 0
        ORDER BY timestamp ASC, id ASC
        """
    )
    fun observeMessages(conversationId: String): Flow<List<MessageEntity>>

    @Query("SELECT * FROM messages WHERE id = :messageId LIMIT 1")
    suspend fun getMessage(messageId: String): MessageEntity?

    @Query(
        """
        SELECT * FROM messages
        WHERE conversationId = :conversationId AND isOutgoing = 1
            AND deletedForEveryone = 0
            AND status IN ('QUEUED', 'SENT', 'FAILED')
        ORDER BY timestamp ASC, id ASC
        """
    )
    suspend fun getPendingOutgoingMessages(conversationId: String): List<MessageEntity>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertIfAbsent(message: MessageEntity): Long

    @Query(
        """
        UPDATE messages SET status = :status
        WHERE id = :messageId AND conversationId = :conversationId
            AND isOutgoing = 1 AND status != 'DELIVERED'
        """
    )
    suspend fun updateOutgoingStatusUnlessDelivered(
        messageId: String,
        conversationId: String,
        status: String
    ): Int

    @Query(
        """
        UPDATE messages SET status = 'DELIVERED'
        WHERE id = :messageId AND conversationId = :conversationId
            AND isOutgoing = 1
        """
    )
    suspend fun markOutgoingDelivered(messageId: String, conversationId: String): Int

    @Query("UPDATE messages SET status = 'QUEUED' WHERE isOutgoing = 1 AND status = 'SENDING'")
    suspend fun requeueInterruptedOutgoingMessages(): Int

    @Query("SELECT COUNT(*) FROM messages")
    fun observeTotalCount(): Flow<Int>

    @Query("DELETE FROM messages")
    suspend fun clearAll()
}
