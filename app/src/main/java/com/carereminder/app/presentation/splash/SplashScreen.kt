package com.carereminder.app.presentation.splash

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle

// Splash screen component that listens for destination state change
@Composable
fun SplashScreen(
    viewModel: SplashViewModel,
    onNavigateToHome: () -> Unit,
    onNavigateToAuth: () -> Unit
) {

    val destination = viewModel.destination.collectAsStateWithLifecycle().value

    LaunchedEffect(destination) {
        if (destination != null) {
            if (destination == SplashDestination.Dashboard) {
                onNavigateToHome()
            } else if (destination == SplashDestination.Login) {
                onNavigateToAuth()
            }
        }
    }

    SplashContent()
}