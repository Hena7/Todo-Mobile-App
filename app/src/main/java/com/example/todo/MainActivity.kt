package com.example.todo


import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val todoViewModel: TodoViewModel by viewModels {
        TodoViewModelFactory((application as TodoApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Setup RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val adapter = TodoAdapter(
            onCheckChanged = { updatedTodo -> todoViewModel.insert(updatedTodo) },
            onDelete = { todoToDelete ->
                AlertDialog.Builder(this)
                    .setTitle("Delete Task")
                    .setMessage("Are you sure?")
                    .setPositiveButton("Yes") { _, _ -> todoViewModel.delete(todoToDelete) }
                    .setNegativeButton("No", null)
                    .show()
            },
            onItemClick = { todoToEdit ->
                val editText = EditText(this)
                editText.setText(todoToEdit.task)

                AlertDialog.Builder(this)
                    .setTitle("Edit Task")
                    .setView(editText)
                    .setPositiveButton("Save") { _, _ ->
                        val updatedText = editText.text.toString()
                        if (updatedText.isNotBlank()) {
                            val updatedTodo = todoToEdit.copy(task = updatedText)
                            todoViewModel.insert(updatedTodo)
                        }
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
            }
        )



        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Observe LiveData
        todoViewModel.allTodos.observe(this) { todos ->
            adapter.submitList(todos.toList()) // force copy
        }


        // Add button listener
        val editTextTask = findViewById<EditText>(R.id.editTextTask)
        val buttonAdd = findViewById<Button>(R.id.buttonAdd)



        buttonAdd.setOnClickListener {
            val taskText = editTextTask.text.toString()
            if (taskText.isNotBlank()) {
                val newTodo = Todo(task = taskText)
                todoViewModel.insert(newTodo)
                editTextTask.setText("")
            }
        }
    }
}
