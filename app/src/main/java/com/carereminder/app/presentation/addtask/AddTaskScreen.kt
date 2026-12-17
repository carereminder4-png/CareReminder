package com.carereminder.app.presentation.addtask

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
fun AddTaskScreen(
    taskId: String?,
    onTaskSaved: () -> Unit,
    onTaskDeleted: () -> Unit
) {
    val context = LocalContext.current
    val viewModel: AddTaskViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return AddTaskViewModel(PreferenceManager(context)) as T
            }
        }
    )

    LaunchedEffect(taskId) {
        viewModel.loadTask(taskId)
    }

    val state by viewModel.uiState.collectAsState()

    AddTaskContent(
        state = state,
        isEditMode = taskId != null,
        onTitleChange = viewModel::updateTitle,
        onTaskTypeChange = viewModel::updateTaskType,
        onReminderTimeChange = viewModel::updateReminderTime,
        onSave = {
            viewModel.saveTask(
                taskId = taskId,
                context = context,
                onSaved = onTaskSaved
            )
        },
        onDelete = {
            viewModel.deleteTask(
                taskId = taskId,
                context = context,
                onDeleted = onTaskDeleted
            )
        }
    )
}