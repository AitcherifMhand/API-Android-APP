package com.example.thedisneygallery.commun.features.presentation.view

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import com.example.thedisneygallery.commun.features.presentation.viewmodels.DisneyAPIViewModel
import kotlinx.coroutines.selects.select

@Composable
fun CharactersScreen(
    viewModel: DisneyAPIViewModel = viewModel(),
    onCharacterClicked: (DisneyCharacter) -> Unit = {},
    onMenuClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    Scaffold (topBar = {SearchBar(query = searchQuery, onQueryChanged = {newQuery -> viewModel.onSearchQueryChanged(newQuery)},onSortClick = { viewModel.sortCharactersAZ() },viewModel = viewModel,onMenuClick= onMenuClick)}, floatingActionButton = {ActionList(viewModel)}, floatingActionButtonPosition = FabPosition.End) {
        innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding).background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center
        ) {
            when (val state = uiState) {
                is DisneyUIState.Loading -> {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.tertiary, strokeWidth = 4.dp)
                }

                is DisneyUIState.Error -> {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = state.message,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }

                is DisneyUIState.Success -> {
                    if (state.characters.isEmpty()) {
                        Text("Aucune donnée disponible")
                    } else {
                        if (isLandscape) {
                            LazyVerticalGrid(

                                columns = GridCells.Fixed(2),
                                contentPadding = PaddingValues(8.dp)
                            ) {

                                items(state.characters) { character ->
                                    CharacterCard(
                                        character = character,
                                        onClick = { character -> viewModel.selectCharacter(character)
                                            onCharacterClicked(character)},
                                        onFavoriteClick = { char ->
                                            viewModel.favourite(char)
                                        },
                                        onDeleteClick = { char ->
                                            viewModel.deleteCharacter(char)
                                        }
                                    )
                                }
                            }

                        } else {
                            LazyColumn(
                                contentPadding = PaddingValues(8.dp)
                            ) {
                                items(state.characters) { character ->
                                    CharacterCard(
                                        character = character,
                                        onClick = { character -> viewModel.selectCharacter(character)
                                            onCharacterClicked(character)},
                                        onFavoriteClick = { char ->
                                            viewModel.favourite(char)
                                        },
                                        onDeleteClick = { char ->
                                            viewModel.deleteCharacter(char)
                                        }
                                    )
                                }
                            }
                        }

                    }
                }
            }
        }
    }
}
@Composable
fun FavouritesCharacterScreen(
    viewModel: DisneyAPIViewModel = viewModel(),
    onCharacterClicked: (DisneyCharacter) -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    Scaffold (floatingActionButton = {ActionList(viewModel)}, floatingActionButtonPosition = FabPosition.End) {
        innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding).background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center
        ) {
            when (val state = uiState) {
                is DisneyUIState.Loading -> {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.tertiary, strokeWidth = 4.dp)
                }

                is DisneyUIState.Error -> {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = state.message,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }

                is DisneyUIState.Success -> {
                    if (state.characters.isEmpty()) {
                        Text("Aucune donnée disponible")
                    } else {
                        if (isLandscape) {
                            LazyVerticalGrid(

                                columns = GridCells.Fixed(2),
                                contentPadding = PaddingValues(8.dp)
                            ) {
                                items(state.characters) { character ->
                                    favouritesCharacterCard(character = character)
                                }
                            }
                        } else {
                            LazyColumn(
                                contentPadding = PaddingValues(8.dp)
                            ) {
                                items(state.characters) { character ->
                                    favouritesCharacterCard(character = character)
                                }
                            }
                        }

                    }
                }
            }
        }
    }
}
@Composable
fun SearchBar(query: String, onQueryChanged: (String) -> Unit,onSortClick: () -> Unit,viewModel: DisneyAPIViewModel, onMenuClick: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onMenuClick) {
            Icon(Icons.Default.Menu, contentDescription = "Menu")
        }
        TextField(
            value = query,
            onValueChange = onQueryChanged,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search Icon"
                )
            },
            label = { Text("search") },
            modifier = Modifier.padding(16.dp),
            singleLine = true,
            shape = MaterialTheme.shapes.medium
        )
        filteringDropdownMenu(viewModel)
    }
}