package com.carereminder.app.presentation.auth

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

// Screen container for authentication features
@Composable
fun AuthScreen(
    viewModel: AuthViewModel = viewModel(),
    onAuthSuccess: () -> Unit
) {

    val authState by viewModel.uiState.collectAsStateWithLifecycle()

    AuthContent(
        state = authState,
        onEmailChange = { email ->
            viewModel.onEmailChanged(email)
        },
        onPasswordChange = { password ->
            viewModel.onPasswordChanged(password)
        },
        onSubmit = {
            viewModel.submitAuth(onAuthSuccess)
        },
        onToggleMode = {
            viewModel.toggleAuthMode()
        },
        onErrorShown = {
            viewModel.clearErrorMessage()
        }
    )
}