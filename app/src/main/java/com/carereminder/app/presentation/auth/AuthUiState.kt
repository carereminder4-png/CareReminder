package com.carereminder.app.presentation.auth

import android.util.Patterns

// Enum for authentication modes
enum class AuthMode {
    Login,
    Register
}

// Data class to hold state of authentication UI
data class AuthUiState(
    val userEmail: String = "",
    val userPassword: String = "",
    val authMode: AuthMode = AuthMode.Login,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
) {

    // Check if entered email format is valid
    val emailValid: Boolean
        get() = isValidEmail(userEmail)

    // Check if entered password length is at least 6 characters
    val passwordValid: Boolean
        get() = userPassword.length >= 6

    // Check if overall form fields are valid
    val formValid: Boolean
        get() = emailValid && passwordValid

    // Check if form can be submitted right now
    val canSubmit: Boolean
        get() = formValid && !isLoading
}

// Helper function to check if string is a valid email
private fun isValidEmail(email: String): Boolean {
    if (email.isEmpty()) {
        return false
    }
    return Patterns.EMAIL_ADDRESS.matcher(email).matches()
}