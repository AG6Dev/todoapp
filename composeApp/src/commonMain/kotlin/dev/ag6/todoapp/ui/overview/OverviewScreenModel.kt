package dev.ag6.todoapp.ui.overview

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import dev.ag6.todoapp.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class OverviewScreenModel(
    private val taskRepository: TaskRepository
) : ScreenModel {
    private val _uiState = MutableStateFlow(OverviewScreenUiState())
    val uiState = _uiState.asStateFlow()

    init {
        _uiState.update { it.copy(isLoading = true) }
        observeTasks()
    }

    private fun observeTasks() {
        screenModelScope.launch {
            taskRepository.getTasks().collect { tasks ->
                _uiState.update {
                    it.copy(
                        tasks = tasks,
                        isLoading = false,
                        isError = false
                    )
                }
            }
        }
    }
}
