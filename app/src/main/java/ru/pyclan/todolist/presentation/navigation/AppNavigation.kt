package ru.pyclan.todolist.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ru.pyclan.todolist.presentation.todoedit.TodoEditRoute
import ru.pyclan.todolist.presentation.todolist.TodoListRoute

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
) {
    val navController = rememberNavController()

    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = TodoListDestination,
    ) {
        composable<TodoListDestination> {
            TodoListRoute(
                onEditClick = { todoId ->
                    navController.navigate(
                        TodoDetailsDestination(todoId = todoId)
                    )
                },
                onAddClick = {
                    navController.navigate(
                        TodoDetailsDestination(todoId = null)
                    )
                }
            )
        }

        composable<TodoDetailsDestination> {
            TodoEditRoute(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}