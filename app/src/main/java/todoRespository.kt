package com.example.todolist.repository

import com.example.todolist.data.Todo
import com.example.todolist.data.TodoDao
import kotlinx.coroutines.flow.Flow

class TodoRepository(
    private val todoDao: TodoDao
) {

    // Read All Todos
    val readAllData: Flow<List<Todo>> = todoDao.getAllTodos()

    // Insert Todo
    suspend fun insertTodo(todo: Todo) {
        todoDao.insertTodo(todo)
    }

    // Update Todo
    suspend fun updateTodo(todo: Todo) {
        todoDao.updateTodo(todo)
    }

    // Delete Todo
    suspend fun deleteTodo(todo: Todo) {
        todoDao.deleteTodo(todo)
    }

    // Delete All Todos
    suspend fun deleteAllTodos() {
        todoDao.deleteAllTodos()
    }

    // Get Todo by ID
    suspend fun getTodoById(id: Int): Todo? {
        return todoDao.getTodoById(id)
    }
}
