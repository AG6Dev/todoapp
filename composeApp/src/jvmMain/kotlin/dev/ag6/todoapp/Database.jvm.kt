package dev.ag6.todoapp

import androidx.room.Room
import androidx.room.RoomDatabase
import dev.ag6.todoapp.data.AppDatabase
import java.io.File

fun getDatabaseBuilder(): RoomDatabase.Builder<AppDatabase> {
    val dbFile = File(System.getProperty("java.io.tmpdir"), "todoapp.db")
    return Room.databaseBuilder<AppDatabase>(
        name = dbFile.absolutePath,
    )
}