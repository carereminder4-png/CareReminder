package com.carereminder.app.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "settings"
)

class PreferenceManager(
    private val context: Context
) {

    companion object {

        val NOTIFICATIONS =
            booleanPreferencesKey(
                "notifications_enabled"
            )

        val VOICE_REMINDERS =
            booleanPreferencesKey(
                "voice_reminders_enabled"
            )
    }

    val notificationsEnabled =
        context.dataStore.data.map {

            it[NOTIFICATIONS] ?: true
        }

    val voiceEnabled =
        context.dataStore.data.map {

            it[VOICE_REMINDERS] ?: true
        }

    suspend fun setNotificationsEnabled(
        enabled: Boolean
    ) {

        context.dataStore.edit {

            it[NOTIFICATIONS] = enabled
        }
    }

    suspend fun setVoiceEnabled(
        enabled: Boolean
    ) {

        context.dataStore.edit {

            it[VOICE_REMINDERS] = enabled
        }
    }
}
