package com.carereminder.app.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.carereminder.app.data.remote.BackendService
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// ViewModel for handling user authentication logic
class AuthViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    // Called when email input changes
    fun onEmailChanged(email: String) {
        val current = _uiState.value
        _uiState.value = current.copy(userEmail = email)
    }

    // Called when password input changes
    fun onPasswordChanged(password: String) {
        val current = _uiState.value
        _uiState.value = current.copy(userPassword = password)
    }

    // Toggle between Login mode and Register mode
    fun toggleAuthMode() {
        val current = _uiState.value
        var newMode = AuthMode.Register
        if (current.authMode == AuthMode.Register) {
            newMode = AuthMode.Login
        }

        _uiState.value = current.copy(
            authMode = newMode,
            errorMessage = null
        )
    }

    // Submit authentication request (Login or Register)
    fun submitAuth(onSuccess: () -> Unit) {
        val currentState = _uiState.value
        if (!currentState.canSubmit) {
            return
        }

        viewModelScope.launch {
            // Set loading indicator
            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                if (currentState.authMode == AuthMode.Login) {
                    // Perform user login
                    BackendService.supabaseInstance.auth.signInWith(Email) {
                        email = currentState.userEmail
                        password = currentState.userPassword
                    }
                } else {
                    // Perform user registration
                    BackendService.supabaseInstance.auth.signUpWith(Email) {
                        email = currentState.userEmail
                        password = currentState.userPassword
                    }
                }

                // Call success callback
                onSuccess()

            } catch (e: Exception) {
                // Set error message to display
                var message = e.message
                if (message == null) {
                    message = "Something went wrong"
                }
                _uiState.value = _uiState.value.copy(errorMessage = message)
            } finally {
                // Hide loading indicator
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }

    // Clear error message after showing snackbar
    fun clearErrorMessage() {
        val current = _uiState.value
        _uiState.value = current.copy(errorMessage = null)
    }

    // Sign out user from Supabase auth
    fun signOut(onComplete: () -> Unit) {
        viewModelScope.launch {
            BackendService.supabaseInstance.auth.signOut()
            onComplete()
        }
    }
}