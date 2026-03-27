package com.akelius.university.mobile.languages.path

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.akelius.university.mobile.core.ui.AppTopBar
import com.akelius.university.mobile.core.ui.MainContentHolder
import com.akelius.university.mobile.core.ui.UserProfileView

@Composable
fun NewLearningPathView(
    navigateBakc: () -> Unit,
    navigateToConsumerKit: ()-> Unit,
    navigateToChapter: () -> Unit
) {

    val navController = rememberNavController()
    val currentBackstack by navController.currentBackStackEntryFlow.collectAsState(null)

    BackHandler {
        if (!navController.popBackStack()) {
            navigateBakc()
        }
    }

    MainContentHolder(
        topBar = {
            AppTopBar("Akelius Languages")
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = currentBackstack?.destination?.hasRoute(PathViewDestinations.PathView::class) == true,
                    onClick = {
                        navController.popBackStack(PathViewDestinations.PathView::class, inclusive = false)
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Call,
                            contentDescription = null
                        )
                    },
                    label = {
                        Text("path")
                    },
                    alwaysShowLabel = false
                )
                NavigationBarItem(
                    selected = currentBackstack?.destination?.hasRoute(PathViewDestinations.IndexView::class) == true,
                    onClick = {
                        navController.navigate(PathViewDestinations.IndexView) {
                            popUpTo<PathViewDestinations.PathView>() {
                                inclusive = false
                            }
                        }
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = null
                        )
                    },
                    label = {
                        Text("index")
                    },
                    alwaysShowLabel = false
                )
                NavigationBarItem(
                    selected = currentBackstack?.destination?.hasRoute(PathViewDestinations.ProfileView::class) == true,
                    onClick = {
                        navController.navigate(PathViewDestinations.ProfileView) {
                            popUpTo<PathViewDestinations.PathView> {
                                inclusive = false
                            }
                        }
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = null
                        )
                    },
                    label = {
                        Text("profile")
                    },
                    alwaysShowLabel = false
                )
            }
        }
    ) {
        NavHost(
            navController = navController,
            startDestination = PathViewDestinations.PathView
        ) {
            composable<PathViewDestinations.PathView> {
                PathView(
                    openChapter = navigateToChapter
                )
            }
            composable<PathViewDestinations.IndexView> {
                IndexView()
            }
            composable<PathViewDestinations.ProfileView> {
                UserProfileView()
            }
        }
    }
}

@Composable
private fun PathView(
    openChapter: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("This is languages new learning path")

        Button(
            onClick = {
                openChapter()
            }
        ) {
            Text("open chapter")
        }
    }
}

@Composable
private fun IndexView() {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("This is languages  index")
    }
}