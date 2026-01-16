package com.example.smartfertilizersystem.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FertilizerDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: FertilizerEntity)

    @Query("SELECT * FROM fertilizer_history ORDER BY id DESC")
    fun getHistory(): Flow<List<FertilizerEntity>>
}
