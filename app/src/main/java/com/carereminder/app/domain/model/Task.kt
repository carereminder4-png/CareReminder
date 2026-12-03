package com.carereminder.app.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.util.UUID

// Data class representing a task in the application
@Serializable
data class Task(

    // Unique identifier for the task
    val id: String = UUID.randomUUID().toString(),

    // User id of the person who owns this task
    @SerialName("user_id")
    val userId: String = "",

    // Title or name of the task
    val title: String = "",

    // Category or type of the task
    val type: TaskType = TaskType.OTHER,

    // Time in milliseconds when reminder should trigger
    @SerialName("reminder_time")
    val reminderTime: Long = 0L,

    // Status whether the task is completed or not
    val completed: Boolean = false,

    // Timestamp when task was created
    @SerialName("created_at")
    val createdAt: Long = System.currentTimeMillis()
)