package com.max_grank.sterzvezda_application.navigation

import androidx.navigation.NavHostController
import com.max_grank.sterzvezda_application.util.Action
import com.max_grank.sterzvezda_application.util.Constants.LIST_SCREEN

class Screens(navController: NavHostController) {

    val list: (Action) -> Unit = {action ->
        navController.navigate(route = "list/${action.name}") {
            popUpTo(LIST_SCREEN) { inclusive = true }
        }
    }
    val task: (Int) -> Unit = {taskId ->
        navController.navigate(route = "task/$taskId")
    }
}