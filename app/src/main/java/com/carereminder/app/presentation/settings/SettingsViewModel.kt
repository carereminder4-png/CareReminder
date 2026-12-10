package com.carereminder.app.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.carereminder.app.data.remote.BackendService
import io.github.jan.supabase.auth.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SettingsViewModel : ViewModel() {

    private val _uiState =
        MutableStateFlow(SettingsUiState())

    val uiState: StateFlow<SettingsUiState> =
        _uiState.asStateFlow()

    fun updateNotifications(
        enabled: Boolean
    ) {

        _uiState.update {
            it.copy(
                notificationsEnabled = enabled
            )
        }
    }

    fun updateVoiceReminders(
        enabled: Boolean
    ) {

        _uiState.update {
            it.copy(
                voiceRemindersEnabled = enabled
            )
        }
    }

    fun logout(
        onSuccess: () -> Unit
    ) {

        viewModelScope.launch {

            BackendService.supabaseInstance.auth.signOut()

            onSuccess()
        }
    }
}