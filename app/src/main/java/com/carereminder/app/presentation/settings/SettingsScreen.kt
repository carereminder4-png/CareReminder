package com.carereminder.app.presentation.settings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun SettingsScreen(
    onLogoutSuccess: () -> Unit
) {

    val viewModel: SettingsViewModel =
        viewModel()

    val state by
    viewModel.uiState.collectAsState()

    SettingsContent(
        state = state,
        onNotificationChange =
            viewModel::updateNotifications,
        onVoiceChange =
            viewModel::updateVoiceReminders,
        onLogout = {

            viewModel.logout(
                onSuccess =
                    onLogoutSuccess
            )
        }
    )
}