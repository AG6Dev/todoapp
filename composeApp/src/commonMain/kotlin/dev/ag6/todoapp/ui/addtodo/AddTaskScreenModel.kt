package dev.ag6.todoapp.ui.addtodo

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import dev.ag6.todoapp.model.Task
import dev.ag6.todoapp.repository.TaskRepository
import kotlinx.coroutines.launch

class AddTaskScreenModel(
    private val taskRepository: TaskRepository
) : ScreenModel {
    fun addTask(title: String, description: String, dueDate: Long?) {
        screenModelScope.launch {
            taskRepository.insertItem(
                Task(
                    title = title,
                    description = description,
                    dueDate = dueDate
                )
            )
        }
    }
}