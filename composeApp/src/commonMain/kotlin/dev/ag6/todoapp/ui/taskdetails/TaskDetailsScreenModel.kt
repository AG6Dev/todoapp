package dev.ag6.todoapp.ui.taskdetails

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import dev.ag6.todoapp.repository.TaskRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class TaskDetailsScreenModel(
    private val taskRepository: TaskRepository,
    taskId: Int
) : ScreenModel {
    val task = taskRepository.getTask(taskId)

    fun deleteTask(onTaskDeleted: () -> Unit) {
        screenModelScope.launch {
            task.first()?.let {
                taskRepository.deleteTask(it)
                onTaskDeleted()
            }
        }
    }

    fun toggleCompletion() {
        screenModelScope.launch {
            task.first()?.let {
                val updatedTask = it.copy(isCompleted = !it.isCompleted)
                taskRepository.updateTask(updatedTask)
            }
        }
    }
}
