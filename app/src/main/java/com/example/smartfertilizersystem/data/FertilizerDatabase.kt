package com.example.smartfertilizersystem.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [FertilizerEntity::class],
    version = 1,
    exportSchema = false
)
abstract class FertilizerDatabase : RoomDatabase() {

    abstract fun dao(): FertilizerDao

    companion object {
        @Volatile
        private var INSTANCE: FertilizerDatabase? = null

        fun get(context: Context): FertilizerDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    FertilizerDatabase::class.java,
                    "fertilizer_db"
                ).build().also { INSTANCE = it }
            }
    }
}
