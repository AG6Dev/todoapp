package dev.ag6.todoapp.di

import dev.ag6.todoapp.data.AppDatabase
import dev.ag6.todoapp.data.getDatabase
import dev.ag6.todoapp.getDatabaseBuilder
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    single<AppDatabase> {
        val builder = getDatabaseBuilder(context = get())
        getDatabase(builder)
    }
}