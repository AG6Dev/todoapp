package dev.ag6.todoapp.data

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import dev.ag6.todoapp.model.Task
import dev.ag6.todoapp.data.TaskDao

@Database(entities = [Task::class], version = 1)
@ConstructedBy(DatabaseFactory::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun getTaskDao(): TaskDao
}

expect object DatabaseFactory : RoomDatabaseConstructor<AppDatabase> {
    override fun initialize(): AppDatabase
}