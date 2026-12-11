package com.carereminder.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.carereminder.app.di.DatabaseProvider
import com.carereminder.app.di.RepositoryProvider
import com.carereminder.app.navigation.CareReminderNavGraph
import com.carereminder.app.notifications.NotificationHelper
import com.carereminder.app.tts.TtsManager
import com.carereminder.app.ui.theme.CareReminderTheme
import com.carereminder.app.util.SyncManager

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        NotificationHelper.createNotificationChannel(this)

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {

            requestPermissions(
                arrayOf(
                    android.Manifest.permission.POST_NOTIFICATIONS
                ),
                100
            )
        }

        TtsManager.initialize(this)

        val database =
            DatabaseProvider.provideDatabase(this)

        RepositoryProvider.initialize(
            database.taskDao()
        )

        SyncManager.initialize(this)

        setContent {
            CareReminderTheme {
                CareReminderNavGraph()
            }
        }
    }

    override fun onDestroy() {

        TtsManager.shutdown()

        super.onDestroy()
    }
}
