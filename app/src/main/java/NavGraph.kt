package com.example.todolist.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.todolist.viewmodel.TodoViewModel
import com.example.todolist.ui.screen.AddTodoScreen
import com.example.todolist.ui.screen.LandingScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object AddTodo : Screen("add_todo")
    object EditTodo : Screen("edit_todo/{todoId}") {
        fun passId(todoId: Int) = "edit_todo/$todoId"
    }
}

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: TodoViewModel
) {

    val todoList by viewModel.readAllData.collectAsState(initial = emptyList())

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {

        composable(Screen.Home.route) {

            LandingScreen(
                todoList = todoList,
                onAddClick = {
                    navController.navigate(Screen.AddTodo.route)
                },
                onEditClick = { todo ->
                    navController.navigate(Screen.EditTodo.passId(todo.id))
                },
                onDeleteClick = { todo ->
                    viewModel.deleteTodo(todo)
                }
            )

        }

        composable(Screen.AddTodo.route) {

            AddTodoScreen(
                onSaveClick = { todo ->
                    viewModel.insertTodo(todo)
                    navController.popBackStack()
                },
                onCancelClick = {
                    navController.popBackStack()
                }
            )

        }

        composable(
            route = Screen.EditTodo.route,
            arguments = listOf(navArgument("todoId") { type = NavType.IntType })
        ) { backStackEntry ->

            val todoId = backStackEntry.arguments?.getInt("todoId")
            val todo = todoList.find { it.id == todoId }

            AddTodoScreen(
                todo = todo,
                onSaveClick = { updatedTodo ->
                    viewModel.updateTodo(updatedTodo)
                    navController.popBackStack()
                },
                onCancelClick = {
                    navController.popBackStack()
                },
                onDeleteClick = { todoToDelete ->
                    viewModel.deleteTodo(todoToDelete)
                    navController.popBackStack()
                }
            )
        }

    }
}
