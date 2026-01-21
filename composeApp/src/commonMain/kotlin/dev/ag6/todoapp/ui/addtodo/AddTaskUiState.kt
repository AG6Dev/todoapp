package dev.ag6.todoapp.ui.addtodo

import java.time.ZonedDateTime

data class AddTaskUiState(
    val title: String = "",
    val description: String = "",
    val dueDate: ZonedDateTime? = null,
    val isLoading: Boolean = false
)
