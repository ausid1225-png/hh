package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "thikr_progress")
data class ThikrProgressEntity(
    @PrimaryKey val compositeId: String,
    val dateKey: String,
    val thikrId: String,
    val categoryKey: String,
    val currentCount: Int,
    val targetCount: Int,
    val isCompleted: Boolean,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "favorite_athkar")
data class FavoriteThikrEntity(
    @PrimaryKey val thikrId: String,
    val addedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "tasbeeh_daily_stats")
data class TasbeehDayEntity(
    @PrimaryKey val dateKey: String,
    val totalCount: Int
)
