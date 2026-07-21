package com.radman2222.dong.notifications

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

object NotificationScheduler {

    private const val WORK_NAME = "dong_notification_worker"

    /**
     * Starts the periodic notification worker.
     */
    fun enable(context: Context) {

        val workRequest =
            PeriodicWorkRequestBuilder<NotificationWorker>(
                3,
                TimeUnit.DAYS
            )
                .build()

        WorkManager.getInstance(context)
            .enqueueUniquePeriodicWork(
                WORK_NAME,
                ExistingPeriodicWorkPolicy.UPDATE,
                workRequest
            )
    }

    /**
     * Stops the periodic notification worker.
     */
    fun disable(context: Context) {

        WorkManager.getInstance(context)
            .cancelUniqueWork(WORK_NAME)
    }
}