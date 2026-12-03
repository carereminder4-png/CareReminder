package com.carereminder.app.data.repository

import com.carereminder.app.domain.model.Task
import kotlinx.coroutines.flow.Flow

// Interface defining repository functions for task operations
interface TaskRepository {

    // Add a new task to repository
    suspend fun addTask(task: Task)

    // Update an existing task
    suspend fun updateTask(task: Task)

    // Delete task using taskId
    suspend fun deleteTask(taskId: String)

    // Get single task by taskId
    suspend fun getTask(taskId: String): Task?

    // Fetch list of tasks for given user
    fun observeTasks(userId: String): Flow<List<Task>>

    // Continuously observe task list updates for given user
    fun observeTasksRealtime(userId: String): Flow<List<Task>>
}