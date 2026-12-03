package com.carereminder.app.presentation.addtask

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.carereminder.app.data.remote.BackendService
import com.carereminder.app.di.RepositoryProvider
import com.carereminder.app.domain.model.Task
import com.carereminder.app.domain.model.TaskType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// ViewModel for managing Add Task and Edit Task screen operations
class AddTaskViewModel : ViewModel() {

    private val repository = RepositoryProvider.taskRepository

    private val _uiState = MutableStateFlow(AddTaskUiState())
    val uiState: StateFlow<AddTaskUiState> = _uiState.asStateFlow()

    private var loadedTaskId: String? = null

    // Load existing task details if in edit mode
    fun loadTask(taskId: String?) {
        if (taskId == null) {
            return
        }

        if (loadedTaskId == taskId) {
            return
        }

        loadedTaskId = taskId

        viewModelScope.launch {
            val task = repository.getTask(taskId)
            if (task != null) {
                _uiState.value = _uiState.value.copy(
                    title = task.title,
                    taskType = task.type,
                    reminderTime = task.reminderTime
                )
            }
        }
    }

    // Update title string in UI state
    fun updateTitle(value: String) {
        _uiState.value = _uiState.value.copy(
            title = value
        )
    }

    // Update selected task type in UI state
    fun updateTaskType(type: TaskType) {
        _uiState.value = _uiState.value.copy(
            taskType = type
        )
    }

    // Update reminder timestamp in UI state
    fun updateReminderTime(time: Long) {
        _uiState.value = _uiState.value.copy(
            reminderTime = time
        )
    }

    // Save task (add new task or update existing task)
    fun saveTask(
        taskId: String?,
        onSaved: () -> Unit
    ) {
        viewModelScope.launch {
            var userId = BackendService.currentUserId()
            if (userId == null) {
                userId = ""
            }

            if (taskId == null) {
                // Add new task
                val newTask = Task(
                    userId = userId,
                    title = uiState.value.title,
                    type = uiState.value.taskType,
                    reminderTime = uiState.value.reminderTime
                )
                repository.addTask(newTask)
            } else {
                // Update existing task
                val updatedTask = Task(
                    id = taskId,
                    userId = userId,
                    title = uiState.value.title,
                    type = uiState.value.taskType,
                    reminderTime = uiState.value.reminderTime
                )
                repository.updateTask(updatedTask)
            }

            // Call saved callback to go back
            onSaved()
        }
    }

    // Delete task by ID
    fun deleteTask(
        taskId: String?,
        onDeleted: () -> Unit
    ) {
        if (taskId == null) {
            return
        }

        viewModelScope.launch {
            repository.deleteTask(taskId)
            onDeleted()
        }
    }
}