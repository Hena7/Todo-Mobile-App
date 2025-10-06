package com.example.todo


import android.app.Application

class TodoApplication : Application() {

    // Lazy initialization
    val database by lazy { TodoDatabase.getDatabase(this) }
    val repository by lazy { TodoRepository(database.todoDao()) }
}
