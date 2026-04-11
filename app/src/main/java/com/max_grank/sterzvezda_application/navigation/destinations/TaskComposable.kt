package com.max_grank.sterzvezda_application.navigation.destinations

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.max_grank.sterzvezda_application.util.Action
import com.max_grank.sterzvezda_application.util.Constants
import com.max_grank.sterzvezda_application.util.Constants.LIST_ARGUMENT_KEY
import com.max_grank.sterzvezda_application.util.Constants.TASK_SCREEN

fun NavGraphBuilder.taskComposable(
    navigateToListScreen: (Action) -> Unit
) {
    composable(
        route = TASK_SCREEN,
        arguments = listOf(navArgument(Constants.TASK_ARGUMENT_KEY){
            type = NavType.IntType
        })
    ) {

    }
}