package com.carereminder.app.di

import com.carereminder.app.data.repository.SupabaseTaskRepository
import com.carereminder.app.data.repository.TaskRepository

// Simple provider to access the repository instance throughout the app
object RepositoryProvider {

    // Main repository for handling task data operations
    val taskRepository: TaskRepository = SupabaseTaskRepository()
}