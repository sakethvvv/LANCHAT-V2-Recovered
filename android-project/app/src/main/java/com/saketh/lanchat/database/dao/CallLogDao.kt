package com.saketh.lanchat.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.saketh.lanchat.database.entities.CallLogEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CallLogDao {
    @Query("SELECT * FROM call_logs ORDER BY startedAt DESC")
    fun observeCallHistory(): Flow<List<CallLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(call: CallLogEntity)

    @Query("DELETE FROM call_logs WHERE callId = :callId")
    suspend fun delete(callId: String)

    @Query("DELETE FROM call_logs")
    suspend fun clearAll()
}
