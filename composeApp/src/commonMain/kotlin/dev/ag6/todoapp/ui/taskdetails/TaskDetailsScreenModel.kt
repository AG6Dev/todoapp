package dev.ag6.todoapp.ui.taskdetails

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import dev.ag6.todoapp.model.Task
import dev.ag6.todoapp.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TaskDetailsScreenModel(
    private val taskRepository: TaskRepository, taskId: Int
) : ScreenModel {
    private val _uiState = MutableStateFlow(TaskDetailsUiState())
    val uiState = _uiState.asStateFlow()

    init {
        _uiState.update { it.copy(isLoading = true) }

        screenModelScope.launch {
            taskRepository.getTask(taskId).collect { task ->
                if (task == null) {
                    _uiState.update {
                        it.copy(
                            isLoading = false, isError = true
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(
                            task = task, isLoading = false
                        )
                    }
                }
            }
        }
    }

    fun deleteTask(task: Task, onTaskDeleted: () -> Unit) {
        screenModelScope.launch {
            taskRepository.deleteTask(task)
            onTaskDeleted()

        }
    }

    fun toggleCompletion(task: Task) {
        screenModelScope.launch {
            val updatedTask = task.copy(isCompleted = !task.isCompleted)
            taskRepository.updateTask(updatedTask)
        }
    }
}
