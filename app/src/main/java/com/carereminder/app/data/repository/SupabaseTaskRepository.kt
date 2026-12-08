package com.carereminder.app.data.repository

import com.carereminder.app.data.local.TaskDao
import com.carereminder.app.data.local.toEntity
import com.carereminder.app.data.local.toTask
import com.carereminder.app.data.remote.BackendService
import com.carereminder.app.domain.model.Task
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlin.time.Duration.Companion.milliseconds

class SupabaseTaskRepository(
    private val taskDao: TaskDao
) : TaskRepository {

    private val client = BackendService.supabaseInstance

    override suspend fun addTask(task: Task) {
        client.from("tasks").insert(task)
    }

    override suspend fun updateTask(task: Task) {
        client.from("tasks")
            .update(task) {
                filter {
                    eq("id", task.id)
                }
            }
    }

    override suspend fun deleteTask(taskId: String) {
        client.from("tasks")
            .delete {
                filter {
                    eq("id", taskId)
                }
            }
    }

    override suspend fun getTask(taskId: String): Task? {
        return client.from("tasks")
            .select {
                filter {
                    eq("id", taskId)
                }
            }
            .decodeSingleOrNull<Task>()
    }

    override fun observeTasks(userId: String): Flow<List<Task>> = flow {
        val tasks = client.from("tasks")
            .select {
                filter {
                    eq("user_id", userId)
                }
            }
            .decodeList<Task>()

        emit(tasks)
    }

    override fun observeTasksRealtime(
        userId: String
    ): Flow<List<Task>> = flow {

        while (true) {

            val tasks = client
                .from("tasks")
                .select {
                    filter {
                        eq("user_id", userId)
                    }
                }
                .decodeList<Task>()

            taskDao.clearTasks()

            taskDao.insertTasks(
                tasks.map { it.toEntity() }
            )

            emit(tasks)

            delay(3000.milliseconds)
        }
    }

    override suspend fun getCachedTasks(): List<Task> {

        return taskDao
            .observeTasks()
            .first()
            .map { entity ->
                entity.toTask()
            }
    }
}