package com.carereminder.app.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    @Query("SELECT * FROM tasks WHERE isDeleted = 0")
    fun observeTasks(): Flow<List<TaskEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTasks(
        tasks: List<TaskEntity>
    )

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(
        task: TaskEntity
    )

    @Query("DELETE FROM tasks")
    suspend fun clearTasks()

    @Query("SELECT * FROM tasks WHERE pendingSync = 1")
    suspend fun getPendingSyncTasks(): List<TaskEntity>

    @Query("SELECT * FROM tasks WHERE isDeleted = 1")
    suspend fun getDeletedTasks(): List<TaskEntity>

    @Query("DELETE FROM tasks WHERE id = :taskId")
    suspend fun deleteById(taskId: String)

    @Query("SELECT * FROM tasks WHERE id = :taskId LIMIT 1")
    suspend fun getTaskById(taskId: String): TaskEntity?

    @Transaction
    suspend fun replaceServerTasks(
        pendingTasks: List<TaskEntity>,
        deletedTasks: List<TaskEntity>,
        serverTasks: List<TaskEntity>
    ) {
        clearTasks()
        insertTasks(pendingTasks)
        insertTasks(deletedTasks)
        insertTasks(serverTasks)
    }
}