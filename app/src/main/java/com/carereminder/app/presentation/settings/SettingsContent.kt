package com.carereminder.app.presentation.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.carereminder.app.ui.theme.CareReminderTheme

@Composable
fun SettingsContent(
    state: SettingsUiState,
    onNotificationChange: (Boolean) -> Unit,
    onVoiceChange: (Boolean) -> Unit,
    onLogout: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement =
            Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Settings",
            style =
                MaterialTheme.typography.headlineMedium
        )

        Row(
            horizontalArrangement =
                Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Notifications")

            Switch(
                checked =
                    state.notificationsEnabled,
                onCheckedChange =
                    onNotificationChange
            )
        }

        Row(
            horizontalArrangement =
                Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Voice Reminders")

            Switch(
                checked =
                    state.voiceRemindersEnabled,
                onCheckedChange =
                    onVoiceChange
            )
        }

        Button(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Logout")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsPreview() {

    CareReminderTheme {

        SettingsContent(
            state = SettingsUiState(),
            onNotificationChange = {},
            onVoiceChange = {},
            onLogout = {}
        )
    }
}