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
import androidx.navigation.compose.rememberNavController
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.akelius.university.mobile.core.ui.AppTopBar
import com.akelius.university.mobile.core.ui.MainContentHolder
import com.akelius.university.mobile.core.ui.UserProfileView

@Composable
fun NewLearningPathView(
    navigateBakc: () -> Unit,
    navigateToConsumerKit: ()-> Unit,
    navigateToChapter: () -> Unit
) {

    val backStack = rememberNavBackStack(elements = arrayOf(PathViewDestinations.PathView))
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
                    selected = backStack.last() is PathViewDestinations.PathView,//currentBackstack?.destination?.hasRoute(PathViewDestinations.PathView::class) == true,
                    onClick = {
                        backStack.removeIf {
                            it !is PathViewDestinations.PathView
                        }
                        //navController.popBackStack(PathViewDestinations.PathView::class, inclusive = false)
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
                    selected = backStack.last() is PathViewDestinations.IndexView,
                    onClick = {
                        backStack.removeIf {
                            it !is PathViewDestinations.PathView
                        }
                        backStack.add(PathViewDestinations.IndexView)
//                        navController.navigate(PathViewDestinations.IndexView) {
//                            popUpTo<PathViewDestinations.PathView>() {
//                                inclusive = false
//                            }
//                        }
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
                    selected = backStack.last() is PathViewDestinations.ProfileView,
                    onClick = {
                        backStack.removeIf {
                            it !is PathViewDestinations.PathView
                        }
                        backStack.add(PathViewDestinations.ProfileView)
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

        NavDisplay(
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                //rememberViewModelStoreNavEntryDecorator()
            ),
            entryProvider = entryProvider {
                entry<PathViewDestinations.PathView> {
                    PathView(
                        openChapter = navigateToChapter
                    )
                }
                entry<PathViewDestinations.IndexView> { key ->
                    IndexView()
                }
                entry<PathViewDestinations.ProfileView> {
                    UserProfileView()
                }
            }
        )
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