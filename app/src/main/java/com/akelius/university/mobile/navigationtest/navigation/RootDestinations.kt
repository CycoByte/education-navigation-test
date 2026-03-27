package com.akelius.university.mobile.navigationtest.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface RootDestinations {

    @Serializable
    data object PlatformSelect: RootDestinations
    @Serializable
    data object ConsumerKitWrapper: RootDestinations
}