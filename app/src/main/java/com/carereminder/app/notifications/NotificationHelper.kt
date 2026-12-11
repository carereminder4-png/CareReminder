package com.carereminder.app.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

object NotificationHelper {

    const val CHANNEL_ID = "care_reminder_channel"

    fun createNotificationChannel(
        context: Context
    ) {

        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            return
        }

        val channel = NotificationChannel(
            CHANNEL_ID,
            "Care Reminders",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {

            description =
                "Reminder notifications for daily tasks"
        }

        val manager =
            context.getSystemService(
                NotificationManager::class.java
            )

        manager.createNotificationChannel(channel)
    }
}
