package com.example.appdegestion.ui

import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.appdegestion.data.AppDatabase
import com.example.appdegestion.data.Task
import com.example.appdegestion.data.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import android.app.Application

/**
 * ViewModel: hace de puente entre la UI (Compose) y el Repository.
 * Expone la lista de tareas como StateFlow (sobrevive a recomposiciones
 * y cambios de configuración) y ofrece funciones suspendidas dentro de
 * viewModelScope para no bloquear el hilo principal.
 */
class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: TaskRepository

    init {
        val dao = AppDatabase.getDatabase(application).taskDao()
        repository = TaskRepository(dao)
    }

    // StateFlow expuesto a la UI. stateIn convierte el Flow "frío" del
    // repository en un StateFlow "caliente" con valor inicial vacío.
    val tasks: StateFlow<List<Task>> = repository.allTasks.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addTask(title: String) {
        if (title.isBlank()) return
        viewModelScope.launch {
            repository.insertTask(Task(title = title.trim()))
        }
    }

    fun updateTask(task: Task) {
        viewModelScope.launch {
            repository.updateTask(task)
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            repository.deleteTask(task)
        }
    }

    fun toggleCompleted(task: Task) {
        viewModelScope.launch {
            repository.updateTask(task.copy(completed = !task.completed))
        }
    }

    suspend fun getTaskById(id: Int): Task? = repository.getTaskById(id)

    // Factory necesaria porque el ViewModel recibe Application en el constructor.
    class Factory(private val application: Application) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return TaskViewModel(application) as T
        }
    }
}
