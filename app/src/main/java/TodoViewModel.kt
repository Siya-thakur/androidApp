package com.example.todolist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolist.data.Todo
import com.example.todolist.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras

class TodoViewModel(
    private val repository: TodoRepository
) : ViewModel() {

    // Factory to create ViewModel
    companion object {
        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(
                modelClass: Class<T>,
                extras: CreationExtras
            ): T {
                val application = checkNotNull(extras[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY])
                val database = com.example.todolist.data.TodoDatabase.getDatabase(application)
                val repository = com.example.todolist.repository.TodoRepository(database.todoDao())
                return TodoViewModel(repository) as T
            }
        }
    }

    // Read All Todos
    val readAllData: Flow<List<Todo>> = repository.readAllData

    // Insert Todo
    fun insertTodo(todo: Todo) {
        viewModelScope.launch {
            repository.insertTodo(todo)
        }
    }

    // Update Todo
    fun updateTodo(todo: Todo) {
        viewModelScope.launch {
            repository.updateTodo(todo)
        }
    }

    // Delete Todo
    fun deleteTodo(todo: Todo) {
        viewModelScope.launch {
            repository.deleteTodo(todo)
        }
    }

    // Delete All Todos
    fun deleteAllTodos() {
        viewModelScope.launch {
            repository.deleteAllTodos()
        }
    }
    // Get Todo By Id
    suspend fun getTodoById(id: Int): Todo? {
        return repository.getTodoById(id)
    }
}