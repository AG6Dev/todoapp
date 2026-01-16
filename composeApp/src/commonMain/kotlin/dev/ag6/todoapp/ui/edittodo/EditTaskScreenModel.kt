package dev.ag6.todoapp.ui.edittodo

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import dev.ag6.todoapp.repository.TaskRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class EditTaskScreenModel(private val taskRepository: TaskRepository, taskId: Int) : ScreenModel {
    val task = taskRepository.getTask(taskId)

    fun updateTask() {
        screenModelScope.launch {
            task.first()?.let {
                taskRepository.updateTask(it)
            }
        }
    }
}