package dev.ag6.todoapp.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.ZonedDateTime

@Entity
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String = "",
    val description: String = "",
    val dueDate: ZonedDateTime = ZonedDateTime.now().plusDays(1),
    val isCompleted: Boolean = false
)
