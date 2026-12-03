package com.carereminder.app.notifications

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent

// Object to schedule alarm notification for reminders
object ReminderScheduler {

    // Function to schedule exact alarm for a specific time
    fun scheduleReminder(
        context: Context,
        taskId: String,
        title: String,
        triggerTime: Long
    ) {

        // Create intent for broadcast receiver
        val intent = Intent(context, ReminderReceiver::class.java)
        intent.putExtra("title", title)

        // Create pending intent for alarm manager
        val requestCode = taskId.hashCode()
        val flags = PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            requestCode,
            intent,
            flags
        )

        // Get system alarm manager and set exact alarm
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            triggerTime,
            pendingIntent
        )
    }
}