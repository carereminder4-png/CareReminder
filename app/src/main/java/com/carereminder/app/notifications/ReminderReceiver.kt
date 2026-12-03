package com.carereminder.app.notifications

import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import com.carereminder.app.R

// BroadcastReceiver to receive scheduled alarm intents and show notification
class ReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {

        // Get the task title passed from alarm scheduler intent
        var title = intent.getStringExtra("title")
        if (title == null) {
            title = "Reminder"
        }

        // Build notification layout and content
        val notificationBuilder = NotificationCompat.Builder(
            context,
            NotificationHelper.CHANNEL_ID
        )
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(title)
            .setContentText("Time to complete your task")
            .setAutoCancel(true)

        val notification = notificationBuilder.build()

        // Get notification manager service and display notification
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val notificationId = System.currentTimeMillis().toInt()
        manager.notify(notificationId, notification)
    }
}