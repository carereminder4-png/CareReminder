package com.carereminder.app.navigation

import kotlinx.serialization.Serializable

// Navigation routes used in the app

// Route for splash screen
@Serializable
object SplashRoute

// Route for login / register screen
@Serializable
object AuthRoute

// Route for main home screen
@Serializable
object HomeRoute

// Route for add or edit task screen
@Serializable
data class AddTaskRoute(
    val taskId: String? = null
)