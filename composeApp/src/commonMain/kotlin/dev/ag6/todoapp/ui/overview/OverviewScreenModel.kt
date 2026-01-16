package dev.ag6.todoapp.ui.overview

import cafe.adriel.voyager.core.model.ScreenModel
import dev.ag6.todoapp.repository.TaskRepository

class OverviewScreenModel(
    taskRepository: TaskRepository
) : ScreenModel {
    val tasks = taskRepository.getTasks()
}