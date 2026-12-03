package com.carereminder.app.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

// Helper object to create notification channel for the app
object NotificationHelper {

    const val CHANNEL_ID = "care_reminder_channel"

    // Function to set up notification channel for Android 8.0 and above
    fun createNotificationChannel(context: Context) {

        // Notification channels are only required on Android Oreo (API 26) and above
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channelName = "Care Reminders"
            val channelDescription = "Reminder notifications for daily tasks"
            val importance = NotificationManager.IMPORTANCE_HIGH

            val channel = NotificationChannel(
                CHANNEL_ID,
                channelName,
                importance
            )
            channel.description = channelDescription

            val manager = context.getSystemService(NotificationManager::class.java)
            if (manager != null) {
                manager.createNotificationChannel(channel)
            }
        }
    }
}