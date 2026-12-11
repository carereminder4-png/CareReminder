package com.carereminder.app.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.carereminder.app.data.local.PreferenceManager
import com.carereminder.app.data.remote.BackendService
import com.carereminder.app.di.RepositoryProvider
import io.github.jan.supabase.auth.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val preferenceManager: PreferenceManager
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(SettingsUiState())

    val uiState: StateFlow<SettingsUiState> =
        _uiState.asStateFlow()

    init {

        viewModelScope.launch {

            preferenceManager
                .notificationsEnabled
                .collectLatest { enabled ->

                    _uiState.update {

                        it.copy(
                            notificationsEnabled = enabled
                        )
                    }
                }
        }

        viewModelScope.launch {

            preferenceManager
                .voiceEnabled
                .collectLatest { enabled ->

                    _uiState.update {

                        it.copy(
                            voiceRemindersEnabled = enabled
                        )
                    }
                }
        }
    }

    fun updateNotifications(
        enabled: Boolean
    ) {

        viewModelScope.launch {

            preferenceManager
                .setNotificationsEnabled(enabled)

            _uiState.update {

                it.copy(
                    notificationsEnabled = enabled
                )
            }
        }
    }

    fun updateVoiceReminders(
        enabled: Boolean
    ) {

        viewModelScope.launch {

            preferenceManager
                .setVoiceEnabled(enabled)

            _uiState.update {

                it.copy(
                    voiceRemindersEnabled = enabled
                )
            }
        }
    }

    fun logout(
        onSuccess: () -> Unit
    ) {

        viewModelScope.launch {

            BackendService
                .supabaseInstance
                .auth
                .signOut()

            onSuccess()
        }
    }

    fun clearCache() {

        viewModelScope.launch {

            RepositoryProvider
                .taskRepository
                .clearCache()
        }
    }
}
