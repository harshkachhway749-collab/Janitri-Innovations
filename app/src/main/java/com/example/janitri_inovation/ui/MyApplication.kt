package com.example.janitri_inovation.ui

import android.content.Context
import androidx.work.*
import java.util.concurrent.TimeUnit


fun scheduleVitalsReminder(context: Context) {
    val workRequest = PeriodicWorkRequestBuilder<ReminderWorker>(5, TimeUnit.HOURS)
        .setConstraints(
            Constraints.Builder()
                .setRequiresBatteryNotLow(true) // optional
                .build()
        )
        .build()

    WorkManager.getInstance(context).enqueueUniquePeriodicWork(
        "vitals_reminder_work",
        ExistingPeriodicWorkPolicy.KEEP,
        workRequest
    )
}
