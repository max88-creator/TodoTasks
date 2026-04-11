package com.max_grank.sterzvezda_application.navigation.destinations

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.max_grank.sterzvezda_application.ui.screens.list.ListScreen
import com.max_grank.sterzvezda_application.util.Constants.LIST_ARGUMENT_KEY
import com.max_grank.sterzvezda_application.util.Constants.LIST_SCREEN
import com.max_grank.sterzvezda_application.view_models.SharedViewModel

fun NavGraphBuilder.listComposable(
    navigateToTaskScreen: (taskId: Int) -> Unit,
    sharedViewModel: SharedViewModel
) {
    composable(
        route = LIST_SCREEN,
        arguments = listOf(navArgument(LIST_ARGUMENT_KEY) {
            type = NavType.StringType
        })
    ) {
        ListScreen(
            navigateToTaskScreen = navigateToTaskScreen,
            sharedViewModel = sharedViewModel
        )
    }
}