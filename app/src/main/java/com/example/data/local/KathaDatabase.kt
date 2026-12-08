package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        EpisodeStateEntity::class,
        BookmarkedStoryEntity::class,
        TransactionEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class KathaDatabase : RoomDatabase() {
    abstract fun kathaDao(): KathaDao

    companion object {
        @Volatile
        private var INSTANCE: KathaDatabase? = null

        fun getInstance(context: Context): KathaDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    KathaDatabase::class.java,
                    "katha_fm_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
