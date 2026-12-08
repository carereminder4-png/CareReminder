package com.carereminder.app.data.local

import com.carereminder.app.domain.model.Task
import com.carereminder.app.domain.model.TaskType

fun Task.toEntity() =
    TaskEntity(
        id = id,
        userId = userId,
        title = title,
        type = type.name,
        reminderTime = reminderTime,
        completed = completed,
        createdAt = createdAt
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