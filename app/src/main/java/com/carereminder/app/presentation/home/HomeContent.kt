package com.carereminder.app.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.carereminder.app.domain.model.Task
import com.carereminder.app.domain.model.TaskType
import com.carereminder.app.ui.theme.CareReminderTheme
import java.util.Calendar

// Composable UI layout for Home screen displaying list of reminders
@Composable
fun HomeContent(
    state: HomeUiState,
    onAddTaskClick: () -> Unit,
    onToggleComplete: (Task) -> Unit,
    onEditTask: (String) -> Unit,
    onSpeakTask: (Task) -> Unit
) {
    Scaffold(
        floatingActionButton = {
            // Floating action button to add a new task
            FloatingActionButton(
                onClick = onAddTaskClick
            ) {
                Text("+")
            }
        }
    ) { padding ->

        if (state.isLoading) {
            // Display loading progress indicator
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else if (state.tasks.isEmpty()) {
            // Display message when task list is empty
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("No reminders added yet")
            }
        } else {
            // Calculate timestamp for the end of current day (23:59:59)
            val calendar = Calendar.getInstance()
            calendar.set(Calendar.HOUR_OF_DAY, 23)
            calendar.set(Calendar.MINUTE, 59)
            calendar.set(Calendar.SECOND, 59)
            val endOfToday = calendar.timeInMillis

            val completedTasks = ArrayList<Task>()
            val activeTasks = ArrayList<Task>()
            val todayTasks = ArrayList<Task>()
            val upcomingTasks = ArrayList<Task>()

            for (task in state.tasks) {
                if (task.completed) {
                    completedTasks.add(task)
                } else {
                    activeTasks.add(task)
                    if (task.reminderTime <= endOfToday || task.reminderTime == 0L) {
                        todayTasks.add(task)
                    } else {
                        upcomingTasks.add(task)
                    }
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                // Today's Tasks Section
                if (todayTasks.isNotEmpty()) {
                    item {
                        Text(
                            text = "Today's Tasks",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Text(
                            text = "${activeTasks.size} Active Tasks"
                        )
                    }

                    items(todayTasks) { task ->
                        TaskCard(
                            task = task,
                            onToggleComplete = {
                                onToggleComplete(task)
                            },
                            onEditClick = {
                                onEditTask(task.id)
                            },
                            onSpeakClick = {
                                onSpeakTask(task)
                            }
                        )
                    }
                }

                // Upcoming Reminders Section
                if (upcomingTasks.isNotEmpty()) {
                    item {
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Upcoming Reminders",
                            style = MaterialTheme.typography.headlineSmall
                        )
                    }

                    items(upcomingTasks) { task ->
                        TaskCard(
                            task = task,
                            onToggleComplete = {
                                onToggleComplete(task)
                            },
                            onEditClick = {
                                onEditTask(task.id)
                            },
                            onSpeakClick = {
                                onSpeakTask(task)
                            }
                        )
                    }
                }

                // Completed Tasks Section
                if (completedTasks.isNotEmpty()) {
                    item {
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Completed Tasks",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Text(
                            text = "${completedTasks.size} Completed Tasks"
                        )
                    }

                    items(completedTasks) { task ->
                        TaskCard(
                            task = task,
                            onToggleComplete = {
                                onToggleComplete(task)
                            },
                            onEditClick = {
                                onEditTask(task.id)
                            },
                            onSpeakClick = {
                                onSpeakTask(task)
                            }
                        )
                    }
                }
            }
        }
    }
}

// Preview functions for Home screen
@Preview(showBackground = true)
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
            onSpeakTask = {}
        )
    }
}

@Preview(showBackground = true)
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
            onSpeakTask = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HomeLoadingPreview() {
    CareReminderTheme {
        HomeContent(
            state = HomeUiState(
                isLoading = true
            ),
            onAddTaskClick = {},
            onToggleComplete = {},
            onEditTask = {},
            onSpeakTask = {}
        )
    }
}