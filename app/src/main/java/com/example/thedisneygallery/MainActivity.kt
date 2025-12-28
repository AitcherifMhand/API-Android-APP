package com.example.thedisneygallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.thedisneygallery.commun.features.presentation.view.CharacterDetailScreen
import com.example.thedisneygallery.commun.features.presentation.view.CharactersScreen
import com.example.thedisneygallery.commun.features.presentation.view.DisneyDrawerContent
import com.example.thedisneygallery.commun.features.presentation.view.Routes
import com.example.thedisneygallery.commun.features.presentation.viewmodels.DisneyAPIViewModel
import com.example.thedisneygallery.commun.features.presentation.viewmodels.DisneyViewModelFactory
import com.example.thedisneygallery.ui.theme.TheDisneyGalleryTheme
import kotlinx.coroutines.launch


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val disneyViewModel: DisneyAPIViewModel by viewModels {
            DisneyViewModelFactory(applicationContext)
        }

        setContent {
            TheDisneyGalleryTheme() {
                val navController = rememberNavController()
                val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
                val scope = rememberCoroutineScope()

                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        DisneyDrawerContent(
                            currentRoute = currentRoute,
                            onDestinationClicked = { route ->
                                scope.launch { drawerState.close() }

                                when (route) {
                                    Routes.CharacterList.route -> {
                                        disneyViewModel.setDisplayMode(DisneyAPIViewModel.DisplayMode.ALL)
                                        disneyViewModel.getResults()
                                        navController.navigate(Routes.CharacterList.route) {
                                            popUpTo(Routes.CharacterList.route) { inclusive = true }
                                        }
                                    }
                                    Routes.Favorites.route -> {
                                        disneyViewModel.setDisplayMode(DisneyAPIViewModel.DisplayMode.FAVORITES)
                                        disneyViewModel.showFavouritesOnly()
                                        navController.navigate(Routes.Favorites.route) {
                                            popUpTo(Routes.CharacterList.route)
                                        }
                                    }
                                }
                            }
                        )
                    }
                ) {
                    NavHost(navController = navController, startDestination = Routes.CharacterList.route) {

                        // ROUTE 1 : CharacterList
                        composable(Routes.CharacterList.route) {
                            CharactersScreen(
                                viewModel = disneyViewModel,
                                onCharacterClicked = { character ->
                                    navController.navigate(Routes.Details(character._id).route)
                                },
                                onMenuClick = { scope.launch { drawerState.open() } }
                            )
                        }

                        // ROUTE 2 : FAVORIS
                        composable(Routes.Favorites.route) {
                            CharactersScreen(
                                viewModel = disneyViewModel,
                                onCharacterClicked = { character ->
                                    navController.navigate(Routes.Details(character._id).route)
                                },
                                onMenuClick = { scope.launch { drawerState.open() } }
                            )
                        }

                        // ROUTE 3 : DETAILS
                        composable(
                            route = Routes.Details.routePattern,
                            arguments = Routes.Details.arguments
                        ) { backStackEntry ->
                            val charId = Routes.Details.getIdFromEntry(backStackEntry)

                            LaunchedEffect(charId) {
                                disneyViewModel.loadCharacterDetail(charId)
                            }

                            CharacterDetailScreen(
                                viewModel = disneyViewModel,
                                onBackClick = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
