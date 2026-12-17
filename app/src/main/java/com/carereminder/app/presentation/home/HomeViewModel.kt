package com.carereminder.app.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.carereminder.app.data.local.PreferenceManager
import com.carereminder.app.data.remote.BackendService
import com.carereminder.app.di.RepositoryProvider
import com.carereminder.app.domain.model.Task
import com.carereminder.app.tts.TtsManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val preferenceManager: PreferenceManager
) : ViewModel() {

    private val repository = RepositoryProvider.taskRepository

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        refreshTasks()
    }

    fun refreshTasks() {

        val userId = BackendService.currentUserId() ?: return

        viewModelScope.launch {

            try {

                repository.observeTasksRealtime(userId)
                    .collect { tasks ->

                        _uiState.update {

                            it.copy(
                                isLoading = false,
                                tasks = tasks,
                                lastUpdated = System.currentTimeMillis()
                            )
                        }
                    }

            } catch (_: Exception) {

                val cachedTasks =
                    repository.getCachedTasks()

                _uiState.update {

                    it.copy(
                        isLoading = false,
                        tasks = cachedTasks,
                        lastUpdated = System.currentTimeMillis()
                    )
                }
            }
        }
    }

    fun toggleTaskCompletion(task: Task) {

        viewModelScope.launch {

            repository.updateTask(
                task.copy(
                    completed = !task.completed
                )
            )
        }
    }

    fun speakTask(task: Task) {

        if (task.completed) return

        viewModelScope.launch {
            val voiceEnabled = preferenceManager.voiceEnabled.first()
            if (voiceEnabled) {
                TtsManager.speak("Reminder. ${task.title}")
            }
        }
    }
}