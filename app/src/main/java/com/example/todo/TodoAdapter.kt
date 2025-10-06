package com.example.todo

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class TodoAdapter(
    private val onCheckChanged: (Todo) -> Unit,
    private val onDelete: (Todo) -> Unit,
    private val onItemClick: (Todo) -> Unit
) : ListAdapter<Todo, TodoAdapter.TodoViewHolder>(DiffCallback()) {

    class TodoViewHolder(private val view: View) : RecyclerView.ViewHolder(view) {
        fun bind(todo: Todo, onCheckChanged: (Todo) -> Unit, onItemClick: (Todo) -> Unit, onDelete: (Todo) -> Unit) {
            val checkBox = view.findViewById<CheckBox>(R.id.checkboxDone)
            val textView = view.findViewById<TextView>(R.id.textTask)

            textView.text = todo.task

            checkBox.setOnCheckedChangeListener(null)  // 🚫 prevent previous listener from firing
            checkBox.isChecked = todo.isDone           // ✅ set current state
            checkBox.setOnCheckedChangeListener { _, isChecked ->
                onCheckChanged(todo.copy(isDone = isChecked)) // 🔄 update state
            }

            view.setOnClickListener {
                onItemClick(todo)
            }

            view.setOnLongClickListener {
                onDelete(todo)
                true
            }
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_todo, parent, false)
        return TodoViewHolder(view)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        holder.bind(getItem(position), onCheckChanged, onItemClick, onDelete)
    }

    class DiffCallback : DiffUtil.ItemCallback<Todo>() {
        override fun areItemsTheSame(oldItem: Todo, newItem: Todo): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Todo, newItem: Todo): Boolean = oldItem == newItem
    }
}
