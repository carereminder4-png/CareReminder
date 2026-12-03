package com.carereminder.app.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.carereminder.app.domain.model.Task
import java.text.SimpleDateFormat
import java.util.Locale

// Composable UI for individual task card item in list
@Composable
fun TaskCard(
    task: Task,
    onToggleComplete: () -> Unit,
    onEditClick: () -> Unit,
    onSpeakClick: () -> Unit
) {
    // Format reminder time to readable string
    val dateFormat = SimpleDateFormat("MMM dd, yyyy h:mm a", Locale.getDefault())
    val formattedTime = dateFormat.format(task.reminderTime)

    // Strike through text if task is completed
    val titleDecoration = if (task.completed) {
        TextDecoration.LineThrough
    } else {
        TextDecoration.None
    }

    // Status label text
    val statusText = if (task.completed) {
        "Completed"
    } else {
        "Pending"
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onEditClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Column {
                // Task Title
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        textDecoration = titleDecoration
                    )
                )

                // Task Status Chip
                AssistChip(
                    onClick = {},
                    label = {
                        Text(text = statusText)
                    }
                )

                // Task Type
                Text(text = "Type: ${task.type}")

                // Task Reminder Time
                Text(text = "Time: $formattedTime")

                // Button to listen title aloud
                Button(
                    onClick = onSpeakClick
                ) {
                    Text("Listen")
                }
            }

            // Checkbox to toggle task completion status
            Checkbox(
                checked = task.completed,
                onCheckedChange = {
                    onToggleComplete()
                }
            )
        }
    }
}