package com.max_grank.sterzvezda_application.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.max_grank.sterzvezda_application.navigation.destinations.listComposable
import com.max_grank.sterzvezda_application.navigation.destinations.taskComposable
import com.max_grank.sterzvezda_application.util.Constants.LIST_SCREEN
import com.max_grank.sterzvezda_application.view_models.SharedViewModel

@Composable
fun SetUpNavigation(
    navController: NavHostController,
    sharedViewModel: SharedViewModel
) {
    val screen = remember(navController) {
        Screens(navController = navController)
    }
    NavHost(
        navController = navController,
        startDestination = LIST_SCREEN
    ) {
        listComposable(
            navigateToTaskScreen = screen.task,
            sharedViewModel = sharedViewModel
        )
        taskComposable(
            navigateToListScreen = screen.list
        )
    }
}