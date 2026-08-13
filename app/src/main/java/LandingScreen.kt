package com.example.todolist.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist.data.Todo
import com.example.todolist.ui.components.TodoCard

@Composable
fun LandingScreen(
    todoList: List<Todo>,
    onAddClick: () -> Unit,
    onEditClick: (Todo) -> Unit = {},
    onDeleteClick: (Todo) -> Unit = {}
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(Icons.Default.Add, contentDescription = "Add Todo")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            item {
                Text(
                    text = "My Todos",
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
            items(todoList) { todo ->
                TodoCard(
                    todo = todo,
                    onEditClick = { onEditClick(todo) },
                    onDeleteClick = { onDeleteClick(todo) }
                )
            }
        }
    }
}
