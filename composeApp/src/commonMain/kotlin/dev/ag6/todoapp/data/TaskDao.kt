package dev.ag6.todoapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import dev.ag6.todoapp.model.Task
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Insert
    suspend fun insertItem(item: Task): Long

    @Query("SELECT * FROM Task")
    fun getTasks(): Flow<List<Task>>

    @Query("SELECT * FROM Task WHERE id = :id")
    fun getTask(id: Int): Flow<Task?>

    @Update
    suspend fun updateTask(item: Task)

    @Delete
    suspend fun deleteTask(item: Task)
}