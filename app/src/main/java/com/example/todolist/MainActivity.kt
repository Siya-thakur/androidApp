package com.example.todolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.todolist.ui.navigation.NavGraph
import com.example.todolist.ui.theme.TodoListTheme

import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todolist.viewmodel.TodoViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            TodoListTheme {

                val navController = rememberNavController()
                val viewModel: TodoViewModel = viewModel(factory = TodoViewModel.Factory)

                NavGraph(
                    navController = navController,
                    viewModel = viewModel
                )

            }

        }
    }
}
