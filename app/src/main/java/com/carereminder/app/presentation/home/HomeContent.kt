package com.carereminder.app.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.carereminder.app.domain.model.Task
import com.carereminder.app.domain.model.TaskType
import com.carereminder.app.ui.theme.CareReminderTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeContent(
    state: HomeUiState,
    onAddTaskClick: () -> Unit,
    onToggleComplete: (Task) -> Unit,
    onEditTask: (String) -> Unit,
    onSpeakTask: (Task) -> Unit,
    onSettingsClick: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "CareReminder",
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(onClick = onSettingsClick) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Settings"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddTaskClick,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Reminder"
                )
            }
        }
    ) { padding ->
        when {
            state.isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            state.tasks.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.NotificationsNone,
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "No reminders yet",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "Tap + to add your first reminder",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                        )
                    }
                }
            }

            else -> {
                val calendar = java.util.Calendar.getInstance()
                calendar.set(java.util.Calendar.HOUR_OF_DAY, 23)
                calendar.set(java.util.Calendar.MINUTE, 59)
                calendar.set(java.util.Calendar.SECOND, 59)
                val endOfToday = calendar.timeInMillis

                val completedTasks = state.tasks.filter { it.completed }
                val activeTasks = state.tasks.filter { !it.completed }
                val todayTasks = activeTasks.filter { it.reminderTime <= endOfToday || it.reminderTime == 0L }
                val upcomingTasks = activeTasks.filter { it.reminderTime > endOfToday && it.reminderTime != 0L }

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (todayTasks.isNotEmpty()) {
                        item {
                            Text(
                                text = "Today's Tasks",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "${todayTasks.size} active",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                        }

                        items(todayTasks) { task ->
                            TaskCard(
                                task = task,
                                onToggleComplete = { onToggleComplete(task) },
                                onEditClick = { onEditTask(task.id) },
                                onSpeakClick = { onSpeakTask(task) }
                            )
                        }
                    }

                    if (upcomingTasks.isNotEmpty()) {
                        item {
                            Divider(
                                modifier = Modifier.padding(vertical = 8.dp),
                                color = MaterialTheme.colorScheme.outlineVariant
                            )
                            Text(
                                text = "Upcoming Reminders",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "${upcomingTasks.size} upcoming",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                        }

                        items(upcomingTasks) { task ->
                            TaskCard(
                                task = task,
                                onToggleComplete = { onToggleComplete(task) },
                                onEditClick = { onEditTask(task.id) },
                                onSpeakClick = { onSpeakTask(task) }
                            )
                        }
                    }

                    if (completedTasks.isNotEmpty()) {
                        item {
                            Divider(
                                modifier = Modifier.padding(vertical = 8.dp),
                                color = MaterialTheme.colorScheme.outlineVariant
                            )
                            Text(
                                text = "Completed Tasks",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                        }

                        items(completedTasks) { task ->
                            TaskCard(
                                task = task,
                                onToggleComplete = { onToggleComplete(task) },
                                onEditClick = { onEditTask(task.id) },
                                onSpeakClick = { onSpeakTask(task) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(name = "Light Mode", showBackground = true)
@Composable
fun HomePreviewLight() {
    CareReminderTheme(darkTheme = false) {
        HomeContent(
            state = HomeUiState(
                isLoading = false,
                tasks = listOf(
                    Task(
                        title = "Take Morning Medicine",
                        type = TaskType.MEDICINE,
                        reminderTime = System.currentTimeMillis(),
                        completed = false
                    ),
                    Task(
                        title = "Drink Water",
                        type = TaskType.OTHER,
                        reminderTime = System.currentTimeMillis(),
                        completed = true
                    )
                )
            ),
            onAddTaskClick = {},
            onToggleComplete = {},
            onEditTask = {},
            onSpeakTask = {},
            onSettingsClick = {}
        )
    }
}

@Preview(name = "Dark Mode", showBackground = true)
@Composable
fun HomePreviewDark() {
    CareReminderTheme(darkTheme = true) {
        HomeContent(
            state = HomeUiState(
                isLoading = false,
                tasks = listOf(
                    Task(
                        title = "Take Morning Medicine",
                        type = TaskType.MEDICINE,
                        reminderTime = System.currentTimeMillis(),
                        completed = false
                    ),
                    Task(
                        title = "Drink Water",
                        type = TaskType.OTHER,
                        reminderTime = System.currentTimeMillis(),
                        completed = true
                    )
                )
            ),
            onAddTaskClick = {},
            onToggleComplete = {},
            onEditTask = {},
            onSpeakTask = {},
            onSettingsClick = {}
        )
    }
}

@Preview(name = "Empty State", showBackground = true)
@Composable
fun HomeEmptyPreview() {
    CareReminderTheme(darkTheme = false) {
        HomeContent(
            state = HomeUiState(isLoading = false),
            onAddTaskClick = {},
            onToggleComplete = {},
            onEditTask = {},
            onSpeakTask = {},
            onSettingsClick = {}
        )
    }
}

@Preview(name = "Loading", showBackground = true)
@Composable
fun HomeLoadingPreview() {
    CareReminderTheme {
        HomeContent(
            state = HomeUiState(isLoading = true),
            onAddTaskClick = {},
            onToggleComplete = {},
            onEditTask = {},
            onSpeakTask = {},
            onSettingsClick = {}
        )
    }
}