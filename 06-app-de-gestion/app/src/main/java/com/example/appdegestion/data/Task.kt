package com.example.appdegestion.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad que representa la tabla "tasks" en la base de datos Room.
 * Cada instancia de esta clase corresponde a una fila de la tabla.
 */
@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val completed: Boolean = false
)
