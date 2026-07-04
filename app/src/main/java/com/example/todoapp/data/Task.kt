package com.example.todoapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Represents a single To-Do item persisted in the local Room database.
 */
@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String = "",
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
