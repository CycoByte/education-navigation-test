package com.akelius.university.mobile.navigationtest

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.akelius.university.mobile.core.domain.LearningPlatform
import com.akelius.university.mobile.core.ui.AppTopBar
import com.akelius.university.mobile.core.ui.MainContentHolder
import com.akelius.university.mobile.languages.navigation.LanguagesDestinations
import com.akelius.university.mobile.languages.navigation.languagesNavigation
import com.akelius.university.mobile.math.navigation.MathDestinations
import com.akelius.university.mobile.math.navigation.mathNavigation
import com.akelius.university.mobile.navigationtest.navigation.RootDestinations
import com.akelius.university.mobile.navigationtest.platform.PlatformSelectView

@Composable
fun EducationApp() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = RootDestinations.PlatformSelect
    ) {
        composable<RootDestinations.PlatformSelect> {
            PlatformSelectView(
                onPlatformSelected = {
                    when (it) {
                        LearningPlatform.LANGUAGES -> navController.navigate(LanguagesDestinations.Root)
                        LearningPlatform.MATH -> navController.navigate(MathDestinations.Root)
                    }
                }
            )
        }

        composable<RootDestinations.ConsumerKitWrapper> {
            MainContentHolder(
                topBar = {
                    AppTopBar("Consumer kit wrapper")
                }
            ) {
                Text("CKW view - can also be another activity, doens have to be composabel")
            }
        }

        languagesNavigation(
            navController = navController,
            navigateToConsumerKit = {
                // or launch activity
                navController.navigate(RootDestinations.ConsumerKitWrapper)
            }
        )

        mathNavigation(
            navController = navController,
            navigateToConsumerKit = {
                navController.navigate(RootDestinations.ConsumerKitWrapper)
            }
        )
    }

}