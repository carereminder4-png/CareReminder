package com.carereminder.app.presentation.settings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.carereminder.app.data.local.PreferenceManager

@Composable
fun SettingsScreen(
    onLogoutSuccess: () -> Unit
) {

    val context = LocalContext.current
    val viewModel: SettingsViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return SettingsViewModel(PreferenceManager(context)) as T
            }
        }
    )

    val state by
    viewModel.uiState.collectAsState()

    SettingsContent(
        state = state,
        onNotificationChange =
            viewModel::updateNotifications,
        onVoiceChange =
            viewModel::updateVoiceReminders,
        onClearCache =
            viewModel::clearCache,
        onLogout = {
            viewModel.logout(
                onSuccess = onLogoutSuccess
            )
        }
    )
}
