package com.example.todo

class TodoRepository(private val dao: TodoDao) {

    val allTodos = dao.getAllTodos()

    suspend fun insert(todo: Todo) {
        dao.insertTodo(todo)
    }

    suspend fun update(todo: Todo) {
        dao.update(todo)
    }

    suspend fun delete(todo: Todo) {
        dao.deleteTodo(todo)
    }
}
