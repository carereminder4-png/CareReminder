package com.carereminder.app

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.carereminder.app.navigation.CareReminderNavGraph
import com.carereminder.app.notifications.NotificationHelper
import com.carereminder.app.tts.TtsManager
import com.carereminder.app.ui.theme.CareReminderTheme

// Main Activity class which acts as the entry point of the app
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Enable edge to edge display layout
        enableEdgeToEdge()

        // Initialize notification channel for reminder alerts
        NotificationHelper.createNotificationChannel(this)

        // Request notification permission for Android 13 and above
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val permissionsArray = arrayOf(android.Manifest.permission.POST_NOTIFICATIONS)
            requestPermissions(permissionsArray, 100)
        }

        // Initialize Text To Speech engine
        TtsManager.initialize(this)

        // Set Compose UI content view
        setContent {
            CareReminderTheme {
                CareReminderNavGraph()
            }
        }
    }

    override fun onDestroy() {
        // Shutdown Text To Speech engine when activity is destroyed
        TtsManager.shutdown()
        super.onDestroy()
    }
}