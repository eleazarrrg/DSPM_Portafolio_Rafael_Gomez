package com.example.appdegestion.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

private const val ROUTE_LIST = "task_list"
private const val ROUTE_FORM = "task_form"
private const val ARG_TASK_ID = "taskId"

/**
 * Grafo de navegación con dos destinos:
 *  - task_list: listado de tareas
 *  - task_form?taskId={taskId}: formulario de alta/edición
 */
@Composable
fun TaskNavHost(viewModel: TaskViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = ROUTE_LIST) {
        composable(ROUTE_LIST) {
            TaskListScreen(
                viewModel = viewModel,
                onAddTask = { navController.navigate(ROUTE_FORM) },
                onEditTask = { id -> navController.navigate("$ROUTE_FORM?$ARG_TASK_ID=$id") }
            )
        }
        composable(
            route = "$ROUTE_FORM?$ARG_TASK_ID={$ARG_TASK_ID}",
            arguments = listOf(
                navArgument(ARG_TASK_ID) {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) { backStackEntry ->
            val rawId = backStackEntry.arguments?.getInt(ARG_TASK_ID) ?: -1
            val taskId = if (rawId == -1) null else rawId
            TaskFormScreen(
                viewModel = viewModel,
                taskId = taskId,
                onDone = { navController.popBackStack() }
            )
        }
    }
}
