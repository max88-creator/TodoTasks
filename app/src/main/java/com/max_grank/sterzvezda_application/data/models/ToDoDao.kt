package com.max_grank.sterzvezda_application.data.models

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ToDoDao {
    @Query("SELECT * FROM DATABASE_TABLE ORDER BY id ASC")
    fun getAllTasks(): Flow<List<TodoTask>>

    @Query("SELECT * FROM DATABASE_TABLE WHERE id = :taskId")
    fun getSelectedTask(taskId: Int): Flow<TodoTask>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addTask(todoTask: TodoTask)

    @Update
    suspend fun updateTask(todoTask: TodoTask)

    @Delete
    suspend fun deleteTask(todoTask: TodoTask)

    @Query(" DELETE FROM DATABASE_TABLE")
    fun deleteAllTasks()


    @Query(
        "SELECT * FROM DATABASE_TABLE WHERE" +
                " title LIKE :searchQuery OR description LIKE :searchQuery"
    )
    fun searchDataBase(searchQuery: String): Flow<List<TodoTask>>

    @Query(
        "SELECT * FROM DATABASE_TABLE ORDER BY CASE WHEN " +
                "priority LIKE 'L%' THEN 1 WHEN " +
                "priority LIKE 'M%' THEN 2 WHEN priority LIKE 'H%' THEN 3 END"
    )
    fun sortByLowPriority(): Flow<List<TodoTask>>

    @Query(
        "SELECT * FROM DATABASE_TABLE ORDER BY CASE WHEN " +
                "priority LIKE 'H%' THEN 1 WHEN " +
                "priority LIKE 'M%' THEN 2 WHEN priority LIKE 'L%' THEN 3 END"
    )
    fun sortByHighPriority(): Flow<List<TodoTask>>
}