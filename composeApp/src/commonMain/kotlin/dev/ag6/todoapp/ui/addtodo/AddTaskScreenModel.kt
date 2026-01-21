package dev.ag6.todoapp.ui.addtodo

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import dev.ag6.todoapp.model.Task
import dev.ag6.todoapp.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.ZonedDateTime

class AddTaskScreenModel(
    private val taskRepository: TaskRepository
) : ScreenModel {
    private val _uiState = MutableStateFlow(AddTaskUiState())
    val uiState = _uiState.asStateFlow()

    fun onTitleChanged(title: String) {
        _uiState.update { it.copy(title = title) }
    }

    fun onDescriptionChanged(description: String) {
        _uiState.update { it.copy(description = description) }
    }

    fun onDueDateChanged(dueDate: ZonedDateTime?) {
        _uiState.update { it.copy(dueDate = dueDate) }
    }

    fun addTask() {
        screenModelScope.launch {
            val currentState = uiState.value
            val task = Task(
                title = currentState.title,
                description = currentState.description,
                dueDate = currentState.dueDate ?: ZonedDateTime.now().plusDays(1)
            )
            taskRepository.insertItem(task)
        }
    }
}