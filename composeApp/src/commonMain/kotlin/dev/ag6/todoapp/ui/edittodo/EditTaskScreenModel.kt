package dev.ag6.todoapp.ui.edittodo

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import dev.ag6.todoapp.model.Task
import dev.ag6.todoapp.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class EditTaskScreenModel(private val taskRepository: TaskRepository, taskId: Int) : ScreenModel {
    private val _task = MutableStateFlow<Task?>(null)
    val task = _task.asStateFlow()

    init {
        screenModelScope.launch {
            _task.value = taskRepository.getTask(taskId).first()
        }
    }

    fun onTaskChanged(task: Task) {
        _task.value = task
    }

    fun updateTask() {
        screenModelScope.launch {
            _task.value?.let {
                taskRepository.updateTask(it)
            }
        }
    }
}