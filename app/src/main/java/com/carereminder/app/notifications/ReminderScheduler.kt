package com.carereminder.app.notifications

import android.content.Context
import androidx.work.Data
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

object ReminderScheduler {

    fun scheduleReminder(
        context: Context,
        taskId: String,
        title: String,
        triggerTime: Long
    ) {
        val delayMillis = triggerTime - System.currentTimeMillis()
        if (delayMillis <= 0) return

        val inputData = Data.Builder()
            .putString(ReminderWorker.KEY_TITLE, title)
            .putInt(ReminderWorker.KEY_NOTIFICATION_ID, taskId.hashCode())
            .build()

        val workRequest = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInitialDelay(delayMillis, TimeUnit.MILLISECONDS)
            .setInputData(inputData)
            .addTag(taskId)
            .build()

        WorkManager.getInstance(context).enqueueUniqueWork(
            taskId,
            ExistingWorkPolicy.REPLACE,
            workRequest
        )
    }

    fun cancelReminder(context: Context, taskId: String) {
        WorkManager.getInstance(context).cancelUniqueWork(taskId)
    }
}