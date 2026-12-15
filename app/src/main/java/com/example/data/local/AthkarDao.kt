package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AthkarDao {

    @Query("SELECT * FROM thikr_progress WHERE dateKey = :dateKey")
    fun observeProgressForDate(dateKey: String): Flow<List<ThikrProgressEntity>>

    @Query("SELECT * FROM thikr_progress ORDER BY dateKey DESC")
    fun observeAllProgress(): Flow<List<ThikrProgressEntity>>

    @Query("SELECT * FROM thikr_progress WHERE compositeId = :compositeId LIMIT 1")
    suspend fun getProgressById(compositeId: String): ThikrProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProgress(entity: ThikrProgressEntity)

    @Query("DELETE FROM thikr_progress WHERE dateKey = :dateKey AND categoryKey = :categoryKey")
    suspend fun resetCategoryForDate(dateKey: String, categoryKey: String)

    @Query("DELETE FROM thikr_progress WHERE compositeId = :compositeId")
    suspend fun deleteProgressById(compositeId: String)

    @Query("DELETE FROM thikr_progress")
    suspend fun clearAllProgress()

    @Query("SELECT thikrId FROM favorite_athkar ORDER BY addedAt DESC")
    fun observeFavoriteIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(entity: FavoriteThikrEntity)

    @Query("DELETE FROM favorite_athkar WHERE thikrId = :thikrId")
    suspend fun deleteFavorite(thikrId: String)

    @Query("SELECT * FROM tasbeeh_daily_stats ORDER BY dateKey DESC")
    fun observeTasbeehHistory(): Flow<List<TasbeehDayEntity>>

    @Query("SELECT * FROM tasbeeh_daily_stats WHERE dateKey = :dateKey LIMIT 1")
    suspend fun getTasbeehDay(dateKey: String): TasbeehDayEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTasbeehDay(entity: TasbeehDayEntity)

    @Query("DELETE FROM tasbeeh_daily_stats")
    suspend fun clearTasbeehHistory()
}
