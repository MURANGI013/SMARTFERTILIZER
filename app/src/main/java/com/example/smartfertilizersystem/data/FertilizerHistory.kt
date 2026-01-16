package com.example.smartfertilizersystem.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "fertilizer_history")
data class FertilizerHistory(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val crop: String,
    val nitrogen: Float,
    val phosphorus: Float,
    val potassium: Float,
    val rainfall: Float,
    val fertilizer: String,
    val timestamp: Long = System.currentTimeMillis()
)
