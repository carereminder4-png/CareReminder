package com.carereminder.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class TaskEntity(

    @PrimaryKey
    val id: String,

    val userId: String,
    val title: String,
    val type: String,
    val reminderTime: Long,
    val completed: Boolean,
    val createdAt: Long,
    val pendingSync: Boolean = false,
    val isDeleted: Boolean = false
)
