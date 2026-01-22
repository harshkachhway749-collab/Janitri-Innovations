package com.example.janitri_inovation.ui.Data



data class VitalUiModel(
    val id: Int = 0,
    val heartRate: Int,
    val sysBp: Int,
    val diaBp: Int,
    val weight: Int,
    val babyKicks: Int?,
    val dateTime: String,
    val timestamp: Long=0L
)
