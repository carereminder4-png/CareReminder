package com.carereminder.app.data.local

import com.carereminder.app.domain.model.Task
import com.carereminder.app.domain.model.TaskType

fun Task.toEntity(pendingSync: Boolean = false, isDeleted: Boolean = false) =
    TaskEntity(
        id = id,
        userId = userId,
        title = title,
        type = type.name,
        reminderTime = reminderTime,
        completed = completed,
        createdAt = createdAt,
        pendingSync = pendingSync,
        isDeleted = isDeleted
    )

fun TaskEntity.toTask() =
    Task(
        id = id,
        userId = userId,
        title = title,
        type = TaskType.valueOf(type),
        reminderTime = reminderTime,
        completed = completed,
        createdAt = createdAt
    )
