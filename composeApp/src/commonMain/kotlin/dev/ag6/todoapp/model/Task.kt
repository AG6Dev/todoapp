package dev.ag6.todoapp.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String = "",
    val description: String = "",
    val dueDate: Long? = null,
    val isCompleted: Boolean = false
)