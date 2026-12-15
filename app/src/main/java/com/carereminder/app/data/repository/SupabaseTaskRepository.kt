package com.carereminder.app.data.repository

import com.carereminder.app.data.local.TaskDao
import com.carereminder.app.data.local.toEntity
import com.carereminder.app.data.local.toTask
import com.carereminder.app.data.remote.BackendService
import com.carereminder.app.domain.model.Task
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

class SupabaseTaskRepository(
    private val taskDao: TaskDao
) : TaskRepository {

    private val client = BackendService.supabaseInstance

    override suspend fun addTask(task: Task) {
        taskDao.insertTask(task.toEntity(pendingSync = true, isDeleted = false))
        try {
            client.from("tasks").insert(task)
            taskDao.insertTask(task.toEntity(pendingSync = false, isDeleted = false))
        } catch (e: Exception) {
        }
    }

    override suspend fun updateTask(task: Task) {
        taskDao.insertTask(task.toEntity(pendingSync = true, isDeleted = false))
        try {
            client.from("tasks")
                .update(task) {
                    filter {
                        eq("id", task.id)
                    }
                }
            taskDao.insertTask(task.toEntity(pendingSync = false, isDeleted = false))
        } catch (e: Exception) {
        }
    }

    override suspend fun deleteTask(taskId: String) {
        val existing = taskDao.getTaskById(taskId)
        if (existing != null) {
            taskDao.insertTask(existing.copy(pendingSync = false, isDeleted = true))
        }
        try {
            client.from("tasks")
                .delete {
                    filter {
                        eq("id", taskId)
                    }
                }
            taskDao.deleteById(taskId)
        } catch (e: Exception) {
        }
    }

    override suspend fun getTask(taskId: String): Task? {
        val localTask = taskDao.getTaskById(taskId)
        if (localTask != null && !localTask.isDeleted) {
            return localTask.toTask()
        }
        return try {
            client.from("tasks")
                .select {
                    filter {
                        eq("id", taskId)
                    }
                }
                .decodeSingleOrNull<Task>()
        } catch (e: Exception) {
            null
        }
    }

    override fun observeTasks(userId: String): Flow<List<Task>> {
        return taskDao.observeTasks().map { entities ->
            entities.map { it.toTask() }.filter { it.userId == userId }
        }
    }

    override fun observeTasksRealtime(
        userId: String
    ): Flow<List<Task>> = channelFlow {
        launch {
            fetchRealtime(userId)
        }
        
        taskDao.observeTasks()
            .distinctUntilChanged()
            .collect { entities ->
            val tasks = entities.map { it.toTask() }.filter { it.userId == userId }
            send(tasks)
        }
    }

    suspend fun fetchRealtime(userId: String) {
        while (true) {
            try {
                syncPendingChanges()

                val tasks = client
                    .from("tasks")
                    .select {
                        filter {
                            eq("user_id", userId)
                        }
                    }
                    .decodeList<Task>()

                val pendingTasks = taskDao.getPendingSyncTasks()
                val deletedTasks = taskDao.getDeletedTasks()

                val pendingIds = pendingTasks.map { it.id }.toSet()
                val deletedIds = deletedTasks.map { it.id }.toSet()

                val serverTasksEntities = tasks.map { it.toEntity(pendingSync = false, isDeleted = false) }

                val tasksToInsert = serverTasksEntities.filter { it.id !in pendingIds && it.id !in deletedIds }
                taskDao.replaceServerTasks(pendingTasks, deletedTasks, tasksToInsert)

            } catch (e: Exception) {
            }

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

    override suspend fun syncPendingChanges() {
        val pendingTasks = taskDao.getPendingSyncTasks()
        for (entity in pendingTasks) {
            try {
                client.from("tasks").upsert(entity.toTask())
                taskDao.insertTask(entity.copy(pendingSync = false))
            } catch (e: Exception) {
            }
        }

        val deletedTasks = taskDao.getDeletedTasks()
        for (entity in deletedTasks) {
            try {
                client.from("tasks").delete {
                    filter {
                        eq("id", entity.id)
                    }
                }
                taskDao.deleteById(entity.id)
            } catch (e: Exception) {
            }
        }
    }

    override suspend fun clearCache() {

        taskDao.clearTasks()
    }
}