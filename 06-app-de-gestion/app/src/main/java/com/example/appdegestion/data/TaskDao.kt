package com.example.appdegestion.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/**
 * DAO (Data Access Object) de Room.
 * Define las operaciones CRUD sobre la tabla "tasks".
 * Room genera automáticamente la implementación de esta interfaz.
 */
@Dao
interface TaskDao {

    // Inserta una tarea nueva. Si hay conflicto de id, la reemplaza.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: Task)

    // Actualiza una tarea existente (edición o cambio de estado "completed").
    @Update
    suspend fun updateTask(task: Task)

    // Elimina una tarea.
    @Delete
    suspend fun deleteTask(task: Task)

    // Devuelve todas las tareas como Flow, ordenadas por id descendente.
    // Room emite automáticamente una nueva lista cada vez que la tabla cambia.
    @Query("SELECT * FROM tasks ORDER BY id DESC")
    fun getAllTasks(): Flow<List<Task>>

    // Devuelve una tarea puntual por su id (útil para precargar el formulario de edición).
    @Query("SELECT * FROM tasks WHERE id = :taskId")
    suspend fun getTaskById(taskId: Int): Task?
}
