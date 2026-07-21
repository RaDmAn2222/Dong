package com.radman2222.dong.notifications

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.radman2222.dong.data.preferences.SettingsManager
import kotlinx.coroutines.flow.first

class NotificationWorker(
    appContext: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {

        val settingsManager = SettingsManager(applicationContext)

        if (!settingsManager.notifications.first()) {
            return Result.success()
        }

        val currentIndex =
            settingsManager.lastNotificationIndex.first()

        val notifications =
            NotificationMessages.notifications

        val notification =
            notifications[currentIndex]

        NotificationHelper(applicationContext).sendNotification(
            title = notification.title,
            message = notification.message
        )

        val nextIndex =
            (currentIndex + 1) % notifications.size

        settingsManager.setLastNotificationIndex(nextIndex)

        return Result.success()
    }
}