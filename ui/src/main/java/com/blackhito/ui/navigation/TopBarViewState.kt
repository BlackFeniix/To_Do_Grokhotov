package com.blackhito.ui.navigation

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavHostController
import com.blackhito.ui.R
import kotlinx.coroutines.flow.MutableStateFlow

data class TopBarViewState(
    val isNavigationIconActive: Boolean = true,
    val content: @Composable () -> Unit = {},
    val actions: @Composable RowScope.() -> Unit = {},
    val isVisible: Boolean = true,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    topBarViewState: MutableStateFlow<TopBarViewState>,
    navController: NavHostController,
) {
    val topBarViewState by topBarViewState.collectAsState(TopBarViewState())

    TopAppBar(
        title = topBarViewState.content,
        navigationIcon = {
            when (topBarViewState.isNavigationIconActive) {
                true -> {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            painter = painterResource(id = R.drawable.icon_back),
                            tint = MaterialTheme.colorScheme.primary,
                            contentDescription = null,
                        )
                    }
                }

                else -> {}
            }
        },
        actions = topBarViewState.actions,
    )
}
