package dev.ag6.todoapp.ui.edittodo

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import dev.ag6.todoapp.model.Task
import dev.ag6.todoapp.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

import java.time.ZonedDateTime

class EditTaskScreenModel(
    private val taskRepository: TaskRepository,
    private val taskId: Int,
) : ScreenModel {

    private val _uiState = MutableStateFlow(EditTaskUiState())
    val uiState = _uiState.asStateFlow()

    init {
        _uiState.update { it.copy(isLoading = true) }

        screenModelScope.launch {
            val task = taskRepository.getTask(taskId).first()
            _uiState.update {
                it.copy(
                    original = task,
                    task = task,
                    isLoading = false
                )
            }
        }
    }

    fun onTitleChanged(title: String) {
        _uiState.update {
            it.copy(task = it.task?.copy(title = title))
        }
    }

    fun onDescriptionChanged(description: String) {
        _uiState.update {
            it.copy(task = it.task?.copy(description = description))
        }
    }

    fun onTimeChanged(time: ZonedDateTime) {
        _uiState.update {
            it.copy(task = it.task?.copy(dueDate = time))
        }
    }

    fun updateTask() {
        _uiState.value.task?.let { task ->
            screenModelScope.launch {
                taskRepository.updateTask(task)
                _uiState.update { it.copy(isTaskSaved = true) }
            }
        }
    }

    fun deleteTask() {
        _uiState.value.task?.let { task ->
            screenModelScope.launch {
                taskRepository.deleteTask(task)
                _uiState.update { it.copy(isTaskDeleted = true) }
            }
        }
    }
}