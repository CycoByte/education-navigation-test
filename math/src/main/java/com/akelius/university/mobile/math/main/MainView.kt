package com.akelius.university.mobile.math.main

import androidx.activity.compose.BackHandler
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.akelius.university.mobile.core.ui.AppTopBar
import com.akelius.university.mobile.core.ui.MainContentHolder
import com.akelius.university.mobile.core.ui.UserProfileView
import com.akelius.university.mobile.math.MyProgressView
import com.akelius.university.mobile.math.SearchView

@Composable
fun MainView(
    onNavigateBack: () -> Unit,
    onNavigateToConsumerKit: () -> Unit,
    navigateToFilter: () -> Unit
) {
    val navController = rememberNavController()
    val currentBackstack by navController.currentBackStackEntryFlow.collectAsState(null)

    BackHandler {
        if (!navController.popBackStack()) {
            onNavigateBack()
        }
    }

    MainContentHolder(
        topBar = {
            AppTopBar("Akelius Math")
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = currentBackstack?.destination?.hasRoute(MainDestinations.UserProfile::class) == true,
                    onClick = {
                        navController.popBackStack(MainDestinations.Search::class, inclusive = false)
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Call,
                            contentDescription = null
                        )
                    },
                    label = {
                        Text("search")
                    },
                    alwaysShowLabel = false
                )
                NavigationBarItem(
                    selected = currentBackstack?.destination?.hasRoute(MainDestinations.Progress::class) == true,
                    onClick = {
                        navController.navigate(MainDestinations.Progress) {
                            popUpTo<MainDestinations.Search>() {
                                inclusive = false
                            }
                        }
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.DateRange,
                            contentDescription = null
                        )
                    },
                    label = {
                        Text("my progress")
                    },
                    alwaysShowLabel = false
                )
                NavigationBarItem(
                    selected = currentBackstack?.destination?.hasRoute(MainDestinations.UserProfile::class) == true,
                    onClick = {
                        navController.navigate(MainDestinations.UserProfile) {
                            popUpTo<MainDestinations.Search> {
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
            startDestination = MainDestinations.Search
        ) {
            composable<MainDestinations.Search> {
                SearchView(
                    onOpenFilter = navigateToFilter
                )
            }
            composable<MainDestinations.Progress> {
                MyProgressView(
                    onOpenConsumerKit = onNavigateToConsumerKit
                )
            }
            composable<MainDestinations.UserProfile> {
                UserProfileView()
            }
        }
    }
}