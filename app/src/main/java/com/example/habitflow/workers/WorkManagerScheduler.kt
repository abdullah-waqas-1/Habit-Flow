package com.example.habitflow.workers

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class WorkManagerScheduler @Inject constructor(
    private val context: Context
) {
    fun scheduleDailyReminder() {
        val workRequest = PeriodicWorkRequestBuilder<HabitReminderWorker>(
            24, TimeUnit.HOURS
        ).setInitialDelay(5, TimeUnit.SECONDS)
            .addTag("daily_reminder")
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "HabitReminderWork",
            ExistingPeriodicWorkPolicy.KEEP,
            workRequest
        )
    }
}