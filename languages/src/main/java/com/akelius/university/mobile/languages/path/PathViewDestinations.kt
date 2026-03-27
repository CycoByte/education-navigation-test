package com.akelius.university.mobile.languages.path

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface PathViewDestinations: NavKey {
    @Serializable
    object PathView: PathViewDestinations

    @Serializable
    object IndexView: PathViewDestinations

    @Serializable
    object ProfileView: PathViewDestinations
}