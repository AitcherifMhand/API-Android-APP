package com.example.thedisneygallery.commun.features.presentation.view

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import androidx.navigation.NamedNavArgument
sealed class Routes(val route: String) {

    data object CharacterList : Routes("list")
    data object Favorites : Routes("favorites")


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