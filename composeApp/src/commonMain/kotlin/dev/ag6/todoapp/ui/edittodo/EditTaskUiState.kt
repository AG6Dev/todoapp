package dev.ag6.todoapp.ui.edittodo

import dev.ag6.todoapp.model.Task

data class EditTaskUiState(
    val original: Task? = null,
    val task: Task? = null,
    val isLoading: Boolean = false,
    val isTaskSaved: Boolean = false,
    val isTaskDeleted: Boolean = false,
    val isError: Boolean = false,
)
