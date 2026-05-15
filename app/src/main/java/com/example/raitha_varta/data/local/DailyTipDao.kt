package com.example.raitha_varta.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DailyTipDao {

    @Query("SELECT * FROM daily_tips ORDER BY id ASC")
    fun getAllTips(): Flow<List<DailyTipEntity>>

    @Query("SELECT * FROM daily_tips WHERE cropCategory = :category ORDER BY id ASC")
    fun getTipsByCategory(category: String): Flow<List<DailyTipEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(tips: List<DailyTipEntity>)

    @Query("SELECT COUNT(*) FROM daily_tips")
    suspend fun count(): Int

    @Query("DELETE FROM daily_tips")
    suspend fun deleteAll()
}
