package com.example.todoapp.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todoapp.adapter.TaskAdapter
import com.example.todoapp.data.Task
import com.example.todoapp.data.TaskDatabase
import com.example.todoapp.data.TaskRepository
import com.example.todoapp.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: TaskViewModel
    private lateinit var adapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Manual dependency wiring: DB -> Repository -> ViewModel (via factory)
        val dao = TaskDatabase.getDatabase(applicationContext).taskDao()
        val repository = TaskRepository(dao)
        viewModel = ViewModelProvider(this, TaskViewModelFactory(repository))[TaskViewModel::class.java]

        setupRecyclerView()
        setupFab()
        observeTasks()
    }

    private fun setupRecyclerView() {
        adapter = TaskAdapter(
            onItemClick = { task -> openEditScreen(task) },
            onCheckToggle = { task -> viewModel.toggleCompleted(task) },
            onDeleteClick = { task -> confirmDelete(task) }
        )
        binding.recyclerViewTasks.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewTasks.adapter = adapter
    }

    private fun setupFab() {
        binding.fabAddTask.setOnClickListener {
            startActivity(Intent(this, AddEditTaskActivity::class.java))
        }
    }

    private fun observeTasks() {
        viewModel.allTasks.observe(this) { tasks ->
            adapter.submitList(tasks)
            binding.tvEmptyState.visibility =
                if (tasks.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
        }
    }

    private fun openEditScreen(task: Task) {
        val intent = Intent(this, AddEditTaskActivity::class.java).apply {
            putExtra(AddEditTaskActivity.EXTRA_TASK_ID, task.id)
        }
        startActivity(intent)
    }

    private fun confirmDelete(task: Task) {
        // Delete immediately but give the user an "Undo" option via Snackbar
        viewModel.deleteTask(task)
        Snackbar.make(binding.root, "Task deleted", Snackbar.LENGTH_LONG)
            .setAction("UNDO") { viewModel.addTask(task.title, task.description) }
            .show()
    }
}
