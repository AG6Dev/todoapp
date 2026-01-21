package dev.ag6.todoapp.repository

import dev.ag6.todoapp.data.TaskDao
import dev.ag6.todoapp.model.Task
import kotlinx.coroutines.flow.Flow

class TaskRepositoryImpl(private val taskDao: TaskDao) : TaskRepository {
    override suspend fun insertItem(item: Task): Long {
        return taskDao.insertItem(item)
    }

    override fun getTasks(): Flow<List<Task>> {
        return taskDao.getTasks()
    }

    override fun getCompletedTasks(): Flow<List<Task>> {
        return taskDao.getCompletedTasks()
    }

    override fun getPendingTasks(): Flow<List<Task>> {
        return taskDao.getPendingTasks()
    }

    override fun getTask(id: Int): Flow<Task?> {
        return taskDao.getTask(id)
    }

    override suspend fun updateTask(task: Task) {
        return taskDao.updateTask(task)
    }

    override suspend fun deleteTask(task: Task) {
        return taskDao.deleteTask(task)
    }
}