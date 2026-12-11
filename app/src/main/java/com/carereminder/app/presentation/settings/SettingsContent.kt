package com.carereminder.app.presentation.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.carereminder.app.ui.theme.CareReminderTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsContent(
    state: SettingsUiState,
    onNotificationChange: (Boolean) -> Unit,
    onVoiceChange: (Boolean) -> Unit,
    onClearCache: () -> Unit,
    onLogout: () -> Unit
) {

    Scaffold(

        topBar = {

            CenterAlignedTopAppBar(

                title = {
                    Text("Settings")
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            ElevatedCard(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Text(
                        text = "Preferences",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Text("Notifications")

                        Switch(
                            checked = state.notificationsEnabled,
                            onCheckedChange = onNotificationChange
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Text("Voice Reminders")

                        Switch(
                            checked = state.voiceRemindersEnabled,
                            onCheckedChange = onVoiceChange
                        )
                    }
                }
            }

            ElevatedCard(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Text(
                        text = "Storage",
                        style = MaterialTheme.typography.titleLarge
                    )

                    OutlinedButton(
                        onClick = onClearCache,
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Text("Clear Local Cache")
                    }
                }
            }

            Spacer(
                modifier = Modifier.weight(1f)
            )

            Button(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth()
            ) {

                Text("Logout")
            }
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
            onClearCache = {},
            onLogout = {}
        )
    }
}
