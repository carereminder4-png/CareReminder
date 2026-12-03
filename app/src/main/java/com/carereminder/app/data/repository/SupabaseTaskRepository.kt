package com.carereminder.app.data.repository

import com.carereminder.app.data.remote.BackendService
import com.carereminder.app.domain.model.Task
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

// Implementation of TaskRepository using Supabase backend service
class SupabaseTaskRepository : TaskRepository {

    private val client = BackendService.supabaseInstance

    // Insert task into Supabase table
    override suspend fun addTask(task: Task) {
        client.from("tasks").insert(task)
    }

    // Update existing task record in Supabase
    override suspend fun updateTask(task: Task) {
        client.from("tasks").update(task) {
            filter {
                eq("id", task.id)
            }
        }
    }

    // Delete task from Supabase table matching the task ID
    override suspend fun deleteTask(taskId: String) {
        client.from("tasks").delete {
            filter {
                eq("id", taskId)
            }
        }
    }

    // Fetch single task details by ID
    override suspend fun getTask(taskId: String): Task? {
        val taskResult = client.from("tasks").select {
            filter {
                eq("id", taskId)
            }
        }.decodeSingleOrNull<Task>()

        return taskResult
    }

    // Get tasks list once for given user ID
    override fun observeTasks(userId: String): Flow<List<Task>> = flow {
        val tasksList = client.from("tasks").select {
            filter {
                eq("user_id", userId)
            }
        }.decodeList<Task>()

        emit(tasksList)
    }

    // Fetch tasks periodically every 3 seconds to keep UI updated
    override fun observeTasksRealtime(userId: String): Flow<List<Task>> = flow {
        while (true) {
            val tasksList = client.from("tasks").select {
                filter {
                    eq("user_id", userId)
                }
            }.decodeList<Task>()

            emit(tasksList)
            delay(3000)
        }
    }
}