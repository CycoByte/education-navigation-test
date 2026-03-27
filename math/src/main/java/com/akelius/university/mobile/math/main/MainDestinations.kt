package com.akelius.university.mobile.math.main

import kotlinx.serialization.Serializable

@Serializable
sealed interface MainDestinations {
    @Serializable
    data object Search: MainDestinations
    @Serializable
    data object Progress: MainDestinations
    @Serializable
    data object UserProfile: MainDestinations
}