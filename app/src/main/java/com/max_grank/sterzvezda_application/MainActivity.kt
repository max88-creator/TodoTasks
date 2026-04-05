package com.max_grank.sterzvezda_application

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.max_grank.sterzvezda_application.navigation.SetUpNavigation
import com.max_grank.sterzvezda_application.ui.screens.list.DefaultListAppBar
import com.max_grank.sterzvezda_application.ui.screens.list.ListAppBar
import com.max_grank.sterzvezda_application.ui.screens.list.SearchAppBar
import com.max_grank.sterzvezda_application.ui.screens.list.SortAction
import com.max_grank.sterzvezda_application.ui.theme.Sterzvezda_applicationTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private lateinit var navController: NavHostController
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Sterzvezda_applicationTheme {
                ListAppBar()
//                navController = rememberNavController()
//                SetUpNavigation(navController = navController)
            }
        }
    }
}

