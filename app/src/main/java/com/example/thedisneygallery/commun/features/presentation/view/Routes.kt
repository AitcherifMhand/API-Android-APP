package com.example.thedisneygallery.commun.features.presentation.view

import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.NamedNavArgument
sealed class Routes(val route: String) {
    /// Route for the character list screen

    data object CharacterList : Routes("list")
    // Route for the favorites screen
    data object Favorites : Routes("favorites")

    /**
     * Route for character details with a  argument for the character ID.
     */
    data class Details(val id: Int) : Routes("details/$id") {
        companion object {
            const val ARG_ID = "characterId"
            const val routePattern = "details/{$ARG_ID}"

            fun getIdFromEntry(entry: NavBackStackEntry): Int {
                return entry.arguments?.getInt(ARG_ID) ?: 0
            }

            val arguments: List<NamedNavArgument> = listOf(
                navArgument(ARG_ID) { type = NavType.IntType }
            )
        }
    }
}