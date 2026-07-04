package com.example.todoapp.data

import androidx.lifecycle.LiveData

/**
 * Repository pattern: mediates between the ViewModel and the data source (Room).
 * Keeps ViewModel free of database-specific code.
 */
class TaskRepository(private val taskDao: TaskDao) {

    val allTasks: LiveData<List<Task>> = taskDao.getAllTasks()

    suspend fun insert(task: Task) = taskDao.insert(task)

    suspend fun update(task: Task) = taskDao.update(task)

    suspend fun delete(task: Task) = taskDao.delete(task)

    suspend fun getTaskById(taskId: Int) = taskDao.getTaskById(taskId)
}
