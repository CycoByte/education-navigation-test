package com.akelius.university.mobile.languages.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface LanguagesDestinations {
    @Serializable
    object Root: LanguagesDestinations
    @Serializable
    object LanguageSelect: LanguagesDestinations
    @Serializable
    object LevelSelect: LanguagesDestinations
    @Serializable
    object LearningPath: LanguagesDestinations

    @Serializable
    object ChapterDetails: LanguagesDestinations
}