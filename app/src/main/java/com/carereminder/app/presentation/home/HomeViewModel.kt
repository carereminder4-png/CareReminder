package com.carereminder.app.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.carereminder.app.data.remote.BackendService
import com.carereminder.app.di.RepositoryProvider
import com.carereminder.app.domain.model.Task
import com.carereminder.app.tts.TtsManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// ViewModel for Home screen managing task list state
class HomeViewModel : ViewModel() {

    private val repository = RepositoryProvider.taskRepository

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        refreshTasks()
    }

    // Function to load and observe tasks from repository
    fun refreshTasks() {
        val userId = BackendService.currentUserId()
        if (userId == null) {
            return
        }

        viewModelScope.launch {
            repository.observeTasksRealtime(userId).collect { tasksList ->
                val currentState = _uiState.value
                _uiState.value = currentState.copy(
                    isLoading = false,
                    tasks = tasksList,
                    lastUpdated = System.currentTimeMillis()
                )
            }
        }
    }

    // Toggle completed status of task
    fun toggleTaskCompletion(task: Task) {
        viewModelScope.launch {
            val updatedTask = task.copy(
                completed = !task.completed
            )
            repository.updateTask(updatedTask)
            refreshTasks()
        }
    }

    // Read task title aloud using Text to Speech
    fun speakTask(task: Task) {
        val speechText = "Reminder. " + task.title
        TtsManager.speak(speechText)
    }
}