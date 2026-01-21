package dev.ag6.todoapp.ui.taskdetails

import dev.ag6.todoapp.model.Task

data class TaskDetailsUiState(val task: Task = Task(), val isLoading: Boolean = false, val isError: Boolean = false)
