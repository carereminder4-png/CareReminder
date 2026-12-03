package com.carereminder.app.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.carereminder.app.data.remote.BackendService
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.status.SessionStatus
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

// Enum for splash screen destinations
enum class SplashDestination {
    Dashboard,
    Login
}

// ViewModel to check user session status when opening the app
class SplashViewModel : ViewModel() {

    private val _destination = MutableStateFlow<SplashDestination?>(null)
    val destination: StateFlow<SplashDestination?> = _destination

    init {
        monitorUserSession()
    }

    // Function to check if user is authenticated or needs to login
    private fun monitorUserSession() {
        viewModelScope.launch {
            BackendService.supabaseInstance.auth.sessionStatus.collect { sessionState ->
                delay(SPLASH_SCREEN_DURATION)

                if (sessionState is SessionStatus.Authenticated) {
                    _destination.value = SplashDestination.Dashboard
                } else if (sessionState is SessionStatus.NotAuthenticated) {
                    _destination.value = SplashDestination.Login
                } else {
                    _destination.value = null
                }
            }
        }
    }

    companion object {
        private const val SPLASH_SCREEN_DURATION = 1000L
    }
}