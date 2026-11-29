package com.example.todolist.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen
import com.example.todolist.presentation.viewmodel.TodoViewModel

object Routes {
    const val LIST = "list"
    const val DETAIL = "detail/{todoId}"
    fun detail(id: Int) = "detail/$id"
}

@Composable
fun TodoApp() {
    val context = LocalContext.current
    val viewModel: TodoViewModel = viewModel(factory = TodoViewModel.factory(context))
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.LIST) {
        composable(Routes.LIST) {
            val todos by viewModel.todos.collectAsState()
            val isLoading by viewModel.isLoading.collectAsState()
            TodoListScreen(
                todos = todos,
                isLoading = isLoading,
                onToggle = viewModel::onToggle,
                onOpen = { id -> navController.navigate(Routes.detail(id)) },
            )
        }
        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument("todoId") { type = NavType.IntType }),
        ) { entry ->
            val id = entry.arguments?.getInt("todoId") ?: 0
            val todos by viewModel.todos.collectAsState()
            TodoDetailScreen(
                todo = todos.find { it.id == id },
                onBack = { navController.popBackStack() },
                onToggle = { viewModel.onToggle(id) },
            )
        }
    }
}