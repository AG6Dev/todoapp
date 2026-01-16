package dev.ag6.todoapp

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import dev.ag6.todoapp.data.AppDatabase

fun getDatabaseBuilder(context: Context): RoomDatabase.Builder<AppDatabase> {
    val appCtx = context.applicationContext
    val dbFile = appCtx.getDatabasePath("todoapp.db")
    return Room.databaseBuilder<AppDatabase>(
        context = appCtx,
        name = dbFile.absolutePath
    )
}