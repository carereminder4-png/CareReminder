package com.carereminder.app.presentation.addtask

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel

// Screen container for Add/Edit Task screen
@Composable
fun AddTaskScreen(
    taskId: String?,
    onTaskSaved: () -> Unit,
    onTaskDeleted: () -> Unit
) {

    val viewModel: AddTaskViewModel = viewModel()

    // Load task if editing existing task
    LaunchedEffect(taskId) {
        viewModel.loadTask(taskId)
    }

    val state by viewModel.uiState.collectAsState()

    val isEditMode = (taskId != null)

    AddTaskContent(
        state = state,
        isEditMode = isEditMode,
        onTitleChange = { title ->
            viewModel.updateTitle(title)
        },
        onTaskTypeChange = { type ->
            viewModel.updateTaskType(type)
        },
        onReminderTimeChange = { time ->
            viewModel.updateReminderTime(time)
        },
        onSave = {
            viewModel.saveTask(
                taskId = taskId,
                onSaved = onTaskSaved
            )
        },
        onDelete = {
            viewModel.deleteTask(
                taskId = taskId,
                onDeleted = onTaskDeleted
            )
        }
    )
}