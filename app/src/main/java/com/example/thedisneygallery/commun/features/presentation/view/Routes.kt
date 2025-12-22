package com.example.thedisneygallery.commun.features.presentation.view

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.thedisneygallery.commun.features.presentation.viewmodels.DisneyAPIViewModel
import kotlinx.coroutines.launch

@Composable
fun Routing(viewModel: DisneyAPIViewModel) {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Spacer(Modifier.height(12.dp))
                NavigationDrawerItem(
                    label = { Text("Home") },
                    selected = currentRoute == "home",
                    onClick = {
                        scope.launch { drawerState.close() }

                        navController.navigate("home")
                    }
                )

                NavigationDrawerItem(
                    label = { Text("Favourites") },
                    selected = currentRoute == "favourites",
                    onClick = {
                        scope.launch { drawerState.close() }
                        viewModel.showFavouritesOnly()
                        navController.navigate("favourites")
                    }
                )
            }
        }
    ) {
        Scaffold() { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = "home",
                modifier = Modifier.padding(innerPadding)
            ) {
                composable("home") {
                    CharactersScreen(viewModel = viewModel, onCharacterClicked = {
                        navController.navigate("details/${it._id}")
                    })
                }

                composable("favourites") {
                    CharactersScreen(viewModel = viewModel, onCharacterClicked = {
                        navController.navigate("details/${it._id}")
                    })
                }

                composable(
                    route = "details/{characterId}",
                    arguments = listOf(navArgument("characterId") { type = NavType.IntType })
                ) {
                    CharacterDetailScreen(
                        viewModel = viewModel,
                        onBackClick = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}