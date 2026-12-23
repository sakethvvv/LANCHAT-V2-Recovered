package com.saketh.lanchat.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.saketh.lanchat.database.entities.FileTransferEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FileTransferDao {
    @Query("SELECT * FROM file_transfers ORDER BY transferId DESC")
    fun observeTransfers(): Flow<List<FileTransferEntity>>

    @Query("SELECT * FROM file_transfers WHERE conversationId = :conversationId ORDER BY transferId DESC")
    fun observeTransfers(conversationId: String): Flow<List<FileTransferEntity>>

    @Query("SELECT * FROM file_transfers WHERE conversationId = :conversationId ORDER BY transferId DESC")
    suspend fun getTransfers(conversationId: String): List<FileTransferEntity>

    @Query("SELECT * FROM file_transfers WHERE transferId = :transferId LIMIT 1")
    suspend fun getTransfer(transferId: String): FileTransferEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(transfer: FileTransferEntity)

    @Query("UPDATE file_transfers SET bytesTransferred = :bytes, status = :status WHERE transferId = :transferId")
    suspend fun updateProgress(transferId: String, bytes: Long, status: String)

    @Query("UPDATE file_transfers SET status = :status, localUri = :localUri, errorMessage = :error WHERE transferId = :transferId")
    suspend fun updateStatus(
        transferId: String,
        status: String,
        localUri: String?,
        error: String?
    )

    @Query("DELETE FROM file_transfers")
    suspend fun clearAll()

    @Query("SELECT COUNT(*) FROM file_transfers")
    fun observeTotalCount(): Flow<Int>
}
