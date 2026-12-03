package com.carereminder.app.presentation.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel

// Screen container for Home screen displaying tasks list
@Composable
fun HomeScreen(
    onAddTaskClick: () -> Unit,
    onEditTask: (String) -> Unit,
    viewModel: HomeViewModel = viewModel()
) {

    val state by viewModel.uiState.collectAsState()

    // Refresh tasks when home screen is opened
    LaunchedEffect(Unit) {
        viewModel.refreshTasks()
    }

    HomeContent(
        state = state,
        onAddTaskClick = onAddTaskClick,
        onToggleComplete = { task ->
            viewModel.toggleTaskCompletion(task)
        },
        onEditTask = onEditTask,
        onSpeakTask = { task ->
            viewModel.speakTask(task)
        }
    )
}