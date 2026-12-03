package com.carereminder.app.presentation.addtask

import com.carereminder.app.domain.model.TaskType

// Data class to store UI state for Add / Edit task screen
data class AddTaskUiState(
    val title: String = "",
    val taskType: TaskType = TaskType.MEDICINE,
    val reminderTime: Long = System.currentTimeMillis(),
    val isSaving: Boolean = false
)