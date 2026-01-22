package com.example.janitri_inovation.ui

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "vitals",
    indices = [Index(value = ["timestamp"])]
)
data class VitalEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val heartRate: Int,   // bpm
    val sysBp: Int,       // mmHg
    val diaBp: Int,       // mmHg
    val weight: Int,      // kg
    val babyKicks: Int?,  // optional

    val timestamp: Long
)
