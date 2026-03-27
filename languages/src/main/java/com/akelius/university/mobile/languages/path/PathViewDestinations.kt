package com.akelius.university.mobile.languages.path

import kotlinx.serialization.Serializable

@Serializable
sealed interface PathViewDestinations {
    @Serializable
    object PathView: PathViewDestinations

    @Serializable
    object IndexView: PathViewDestinations

    @Serializable
    object ProfileView: PathViewDestinations
}