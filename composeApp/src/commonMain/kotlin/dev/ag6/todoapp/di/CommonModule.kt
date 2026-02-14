package dev.ag6.todoapp.di

import dev.ag6.todoapp.data.AppDatabase
import dev.ag6.todoapp.repository.TaskRepository
import dev.ag6.todoapp.repository.TaskRepositoryImpl
import dev.ag6.todoapp.ui.addtodo.AddTaskScreenModel
import dev.ag6.todoapp.ui.edittodo.EditTaskScreenModel
import dev.ag6.todoapp.ui.overview.OverviewScreenModel
import dev.ag6.todoapp.ui.taskdetails.TaskDetailsScreenModel
import org.koin.core.module.Module
import org.koin.dsl.module

fun commonModule(): Module = module {
    single { get<AppDatabase>().getTaskDao() }
    single<TaskRepository> { TaskRepositoryImpl(get()) }
    factory { OverviewScreenModel(get()) }
    factory { AddTaskScreenModel(get()) }

    factory { (taskId: Int) -> TaskDetailsScreenModel(get(), taskId) }
    factory { (taskId: Int) -> EditTaskScreenModel(get(), taskId) }
}
