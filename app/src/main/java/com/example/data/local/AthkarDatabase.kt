package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        ThikrProgressEntity::class,
        FavoriteThikrEntity::class,
        TasbeehDayEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AthkarDatabase : RoomDatabase() {
    abstract fun athkarDao(): AthkarDao

    companion object {
        @Volatile
        private var INSTANCE: AthkarDatabase? = null

        fun getInstance(context: Context): AthkarDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AthkarDatabase::class.java,
                    "athkari_local.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
