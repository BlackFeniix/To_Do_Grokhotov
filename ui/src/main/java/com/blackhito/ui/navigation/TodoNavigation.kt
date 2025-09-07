package com.blackhito.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.blackhito.ui.screens.detail.DetailScreen
import com.blackhito.ui.screens.list.ListScreen
import kotlinx.coroutines.flow.MutableStateFlow

@Composable
fun TodoNavigation() {
    val navController = rememberNavController()
    val topBarViewState = remember { MutableStateFlow(TopBarViewState()) }

    Scaffold(
        topBar = {
            when (topBarViewState.collectAsState().value.isVisible) {
                true ->
                    TopBar(
                        topBarViewState = topBarViewState,
                        navController = navController,
                    )

                else -> Unit
            }
        }
    ) { innerPadding ->
        NavHost(
            navController,
            startDestination = Screen.ListScreen,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            composable<Screen.ListScreen> {
                ListScreen(
                    topBarViewState = topBarViewState,
                    onNoteClick = { id: Long ->
                        navController.navigate(Screen.DetailScreen(id))
                    },
                    onAddNewNote = {
                        navController.navigate(Screen.DetailScreen(0))
                    }
                )
            }

            composable<Screen.DetailScreen> { backStackEntry ->
                val noteId = backStackEntry.toRoute<Screen.DetailScreen>()
                DetailScreen(
                    topBarViewState = topBarViewState,
                    onBack = { navController.popBackStack() })
            }
        }
    }
}
