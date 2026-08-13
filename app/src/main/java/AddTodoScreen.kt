package com.example.todolist.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.todolist.data.Priority
import com.example.todolist.data.Todo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTodoScreen(
    todo: Todo? = null,
    onSaveClick: (Todo) -> Unit = {},
    onCancelClick: () -> Unit = {},
    onDeleteClick: (Todo) -> Unit = {}
) {

    var title by remember { mutableStateOf(todo?.title ?: "") }
    var description by remember { mutableStateOf(todo?.description ?: "") }
    var priority by remember { mutableStateOf(todo?.priority ?: Priority.Low) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = if (todo == null) "Add Todo" else "Edit Todo",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text("Priority")

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Row(
                modifier = Modifier.selectable(
                    selected = priority == Priority.High,
                    onClick = { priority = Priority.High }
                )
            ) {
                RadioButton(
                    selected = priority == Priority.High,
                    onClick = { priority = Priority.High }
                )
                Text("High")
            }

            Row(
                modifier = Modifier.selectable(
                    selected = priority == Priority.Medium,
                    onClick = { priority = Priority.Medium }
                )
            ) {
                RadioButton(
                    selected = priority == Priority.Medium,
                    onClick = { priority = Priority.Medium }
                )
                Text("Medium")
            }

            Row(
                modifier = Modifier.selectable(
                    selected = priority == Priority.Low,
                    onClick = { priority = Priority.Low }
                )
            ) {
                RadioButton(
                    selected = priority == Priority.Low,
                    onClick = { priority = Priority.Low }
                )
                Text("Low")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {

                val newTodo = Todo(
                    id = todo?.id ?: 0,
                    title = title,
                    description = description,
                    priority = priority,
                    createdAt = todo?.createdAt ?: System.currentTimeMillis()
                )

                onSaveClick(newTodo)

            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (todo == null) "Save Todo" else "Update Todo")
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = onCancelClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cancel")
        }

        if (todo != null) {
            Spacer(modifier = Modifier.height(10.dp))
            Button(
                onClick = {
                    onDeleteClick(todo)
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) {
                Text("Delete Todo")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddTodoScreenPreview() {
    AddTodoScreen()
}