package com.example.appdegestion.data

import kotlinx.coroutines.flow.Flow

/**
 * Repository: capa intermedia entre el ViewModel y el DAO.
 * Aísla a las capas superiores de la fuente de datos concreta (Room),
 * lo que facilita el testing y un eventual cambio de fuente de datos.
 */
class TaskRepository(private val taskDao: TaskDao) {

    val allTasks: Flow<List<Task>> = taskDao.getAllTasks()

    suspend fun insertTask(task: Task) = taskDao.insertTask(task)

    suspend fun updateTask(task: Task) = taskDao.updateTask(task)

    suspend fun deleteTask(task: Task) = taskDao.deleteTask(task)

    suspend fun getTaskById(taskId: Int): Task? = taskDao.getTaskById(taskId)
}
