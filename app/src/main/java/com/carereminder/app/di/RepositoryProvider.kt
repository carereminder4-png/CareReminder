package com.carereminder.app.di

import com.carereminder.app.data.local.TaskDao
import com.carereminder.app.data.repository.SupabaseTaskRepository
import com.carereminder.app.data.repository.TaskRepository

object RepositoryProvider {

    lateinit var taskRepository: TaskRepository

    fun initialize(
        taskDao: TaskDao
    ) {
        taskRepository =
            SupabaseTaskRepository(taskDao)
    }
}
