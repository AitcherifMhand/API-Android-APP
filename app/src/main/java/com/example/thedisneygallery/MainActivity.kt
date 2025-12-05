package com.example.thedisneygallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.thedisneygallery.commun.features.presentation.view.CharacterDetailScreen
import com.example.thedisneygallery.commun.features.presentation.view.CharactersScreen
import com.example.thedisneygallery.commun.features.presentation.viewmodels.DisneyAPIViewModel
import com.example.thedisneygallery.commun.features.presentation.viewmodels.DisneyViewModelFactory
import com.example.thedisneygallery.ui.theme.TheDisneyGalleryTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val disneyViewModel: DisneyAPIViewModel by viewModels {
            DisneyViewModelFactory(applicationContext)
        }

        setContent {

            TheDisneyGalleryTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "list") {

                    composable("list") {
                        CharactersScreen(
                            viewModel = disneyViewModel,
                            onCharacterClicked = { character ->
                                navController.navigate("details/${character._id}")
                            }
                        )
                    }

                    composable(
                        route = "details/{characterId}",
                        arguments = listOf(navArgument("characterId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val characterId = backStackEntry.arguments?.getInt("characterId") ?: 0

                        CharacterDetailScreen(
                            characterId = characterId,
                            viewModel = disneyViewModel,
                            onBackClick = { navController.popBackStack() }
                        )
                    }
                }            }
        }
    }
}
