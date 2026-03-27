package com.akelius.university.mobile.math.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface MathDestinations {
    @Serializable
    object Root: MathDestinations
    @Serializable
    object Main: MathDestinations
    @Serializable
    object Filter: MathDestinations
    @Serializable
    object ChaptersList: MathDestinations
    @Serializable
    data class ChapterDetails(val id: Long): MathDestinations
}