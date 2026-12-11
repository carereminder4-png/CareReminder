package com.carereminder.app.presentation.settings

data class SettingsUiState(
    val notificationsEnabled: Boolean = true,
    val voiceRemindersEnabled: Boolean = true
)
