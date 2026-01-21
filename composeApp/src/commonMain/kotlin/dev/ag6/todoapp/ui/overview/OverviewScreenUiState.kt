package dev.ag6.todoapp.ui.overview

import dev.ag6.todoapp.model.Task

data class OverviewScreenUiState(
    var tasks: List<Task> = emptyList(),
    var isLoading: Boolean = false,
    var isError: Boolean = false
)
