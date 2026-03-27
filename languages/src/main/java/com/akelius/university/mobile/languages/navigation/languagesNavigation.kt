package com.akelius.university.mobile.languages.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.akelius.university.mobile.languages.ChapterDetailsView
import com.akelius.university.mobile.languages.LevelSelectView
import com.akelius.university.mobile.languages.SelectLearningLanguage
import com.akelius.university.mobile.languages.path.NewLearningPathView

fun NavGraphBuilder.languagesNavigation(
    navigateToConsumerKit: () -> Unit,
    navController: NavHostController
) {
    navigation<LanguagesDestinations.Root>(
        startDestination = LanguagesDestinations.LanguageSelect
    ) {
        composable<LanguagesDestinations.LanguageSelect> {
            SelectLearningLanguage(
                onSelectComplete = {
                    navController.navigate(LanguagesDestinations.LevelSelect)
                }
            )
        }
        composable<LanguagesDestinations.LevelSelect> {
            LevelSelectView(
                onLevelSelected = {
                    navController.navigate(LanguagesDestinations.LearningPath)
                }
            )
        }
        composable<LanguagesDestinations.LearningPath> {
            NewLearningPathView(
                navigateToConsumerKit = navigateToConsumerKit,
                navigateToChapter = {
                    navController.navigate(LanguagesDestinations.ChapterDetails)
                },
                navigateBakc = {
                    navController.popBackStack()
                },
            )
        }
        composable<LanguagesDestinations.ChapterDetails> {
            ChapterDetailsView(
                openCKW = navigateToConsumerKit
            )
        }
    }
}