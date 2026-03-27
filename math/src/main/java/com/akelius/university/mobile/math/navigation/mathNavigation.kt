package com.akelius.university.mobile.math.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.akelius.university.mobile.math.ChapterDetailsView
import com.akelius.university.mobile.math.ChaptersListView
import com.akelius.university.mobile.math.SearchFilterView
import com.akelius.university.mobile.math.main.MainView

fun NavGraphBuilder.mathNavigation(
    navigateToConsumerKit: () -> Unit,
    navController: NavHostController
) {
    navigation<MathDestinations.Root>(
        startDestination = MathDestinations.Main
    ) {
        composable<MathDestinations.Main> {
            MainView(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToConsumerKit = navigateToConsumerKit,
                navigateToFilter = {
                    navController.navigate(MathDestinations.Filter)
                },
                navigateToChapterList = {
                    navController.navigate(MathDestinations.ChaptersList)
                },
            )
        }
        composable<MathDestinations.Filter> {
            SearchFilterView()
        }
        composable<MathDestinations.ChaptersList> {
            ChaptersListView(
                openChapter = { id ->
                    navController.navigate(MathDestinations.ChapterDetails(id))
                }
            )
        }
        composable<MathDestinations.ChapterDetails> { backstack ->
            ChapterDetailsView(
                chapterId = backstack.arguments?.getLong("id") ?: 0,
                onOpenCKW = navigateToConsumerKit
            )
        }
    }
}