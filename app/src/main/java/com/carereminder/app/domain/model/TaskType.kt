package com.carereminder.app.domain.model

import kotlinx.serialization.Serializable

// Enum class to define different types of care tasks
@Serializable
enum class TaskType {
    MEDICINE,
    MEAL,
    EXERCISE,
    OTHER
}