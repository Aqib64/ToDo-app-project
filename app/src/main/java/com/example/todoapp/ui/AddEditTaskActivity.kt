package com.example.todoapp.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.todoapp.data.Task
import com.example.todoapp.data.TaskDatabase
import com.example.todoapp.data.TaskRepository
import com.example.todoapp.databinding.ActivityAddEditTaskBinding
import kotlinx.coroutines.launch

class AddEditTaskActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_TASK_ID = "extra_task_id"
    }

    private lateinit var binding: ActivityAddEditTaskBinding
    private lateinit var viewModel: TaskViewModel
    private var currentTask: Task? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val dao = TaskDatabase.getDatabase(applicationContext).taskDao()
        val repository = TaskRepository(dao)
        viewModel = ViewModelProvider(this, TaskViewModelFactory(repository))[TaskViewModel::class.java]

        val taskId = intent.getIntExtra(EXTRA_TASK_ID, -1)
        if (taskId != -1) {
            title = "Edit Task"
            loadTask(taskId)
        } else {
            title = "Add Task"
        }

        binding.btnSave.setOnClickListener { saveTask() }
    }

    private fun loadTask(taskId: Int) {
        lifecycleScope.launch {
            val task = viewModel.getTaskById(taskId)
            task?.let {
                currentTask = it
                binding.etTitle.setText(it.title)
                binding.etDescription.setText(it.description)
            }
        }
    }

    private fun saveTask() {
        val title = binding.etTitle.text.toString().trim()
        val description = binding.etDescription.text.toString().trim()

        // Basic input validation
        if (title.isEmpty()) {
            binding.tilTitle.error = "Title cannot be empty"
            return
        }
        if (title.length > 100) {
            binding.tilTitle.error = "Title is too long (max 100 characters)"
            return
        }
        binding.tilTitle.error = null

        val existing = currentTask
        if (existing != null) {
            viewModel.updateTask(existing.copy(title = title, description = description))
        } else {
            viewModel.addTask(title, description)
        }
        finish()
    }
}
