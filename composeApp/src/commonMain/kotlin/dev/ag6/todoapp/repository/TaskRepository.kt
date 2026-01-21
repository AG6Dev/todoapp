package dev.ag6.todoapp.repository

import dev.ag6.todoapp.model.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    suspend fun insertItem(item: Task): Long
    fun getTasks(): Flow<List<Task>>
    fun getTask(id: Int): Flow<Task?>
    fun getCompletedTasks(): Flow<List<Task>>
    fun getPendingTasks(): Flow<List<Task>>
    suspend fun updateTask(task: Task)
    suspend fun deleteTask(task: Task)
}