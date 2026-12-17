package com.carereminder.app.presentation.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.carereminder.app.data.local.PreferenceManager

@Composable
fun HomeScreen(
    onAddTaskClick: () -> Unit,
    onEditTask: (String) -> Unit,
    onSettingsClick: () -> Unit,
) {
    val context = LocalContext.current
    val viewModel: HomeViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return HomeViewModel(PreferenceManager(context)) as T
            }
        }
    )

    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.refreshTasks()
    }

    HomeContent(
        state = state,
        onAddTaskClick = onAddTaskClick,
        onToggleComplete = viewModel::toggleTaskCompletion,
        onEditTask = onEditTask,
        onSpeakTask = viewModel::speakTask,
        onSettingsClick = onSettingsClick
    )
}