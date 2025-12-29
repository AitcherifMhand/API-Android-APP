package com.example.thedisneygallery.commun.features.presentation.view

import android.content.res.Configuration
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import com.example.thedisneygallery.commun.features.presentation.viewmodels.DisneyAPIViewModel
import com.example.thedisneygallery.ui.theme.GoldenWish
import com.example.thedisneygallery.ui.theme.MidnightKingdomBlue
import kotlinx.coroutines.selects.select

/*
* Banner that tells the user if he is online or not
* Green if yes, otherwise red
* */
@Composable
fun OnlineMode(isOffline: Boolean) {
    val backgroundColor = if (isOffline) MaterialTheme.colorScheme.error else Color(0xFF4CAF50)
    val statusText = if (isOffline) "No Internet connection" else "Connected (Data fetched)"
    Surface(
        color = backgroundColor.copy(alpha = 0.9f),
        modifier = Modifier
            .fillMaxWidth()
            .height(24.dp)
    ) {
        Text(
            text = statusText,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            color = Color.White,
            textAlign = TextAlign.Center
        )
    }
}
/*
* Main screen that turns the data into a list of character cards according to the screeen rotation in either grid or list mode
* takes a searchbar and a floating action button list
* takes the viewmodel as a parameter
* */
@Composable
fun CharactersScreen(
    viewModel: DisneyAPIViewModel = viewModel(),
    onCharacterClicked: (DisneyCharacter) -> Unit = {},
    onMenuClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val isOffline by viewModel.isOffline.collectAsState()
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    val selectedIds = remember { mutableStateListOf<Int>() }
        Scaffold(
            topBar = {
                Column(modifier = Modifier
                    .background(MaterialTheme.colorScheme.primary)
                    .statusBarsPadding(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center

                ) {
                    SearchBar(
                        query = searchQuery,
                        onQueryChanged = { newQuery -> viewModel.onSearchQueryChanged(newQuery) },
                        onSortClick = { viewModel.sortCharactersAZ() },
                        viewModel = viewModel,
                        onMenuClick = onMenuClick
                    )
                    OnlineMode(isOffline = isOffline)
                }
            },
            floatingActionButton = {
                ActionList(viewModel, selectedIds) {
                    selectedIds.clear()
                }
            },
            floatingActionButtonPosition = FabPosition.End
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding).background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                when (val state = uiState) {
                    is DisneyUIState.Loading -> {
                        CircularProgressIndicator(
                            color = MaterialTheme.colorScheme.tertiary,
                            strokeWidth = 4.dp
                        )
                    }

                    is DisneyUIState.Error -> {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = state.message,
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(
                                onClick = { viewModel.getResults() },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = GoldenWish,
                                    contentColor = MidnightKingdomBlue
                                ),
                                shape = CircleShape
                            ) {
                                Text(
                                    text = "Réessayer",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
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
                                            isSelected = selectedIds.contains(character._id),
                                            onCheckedChange = { isChecked ->
                                                if (isChecked) selectedIds.add(character._id)
                                                else selectedIds.remove(character._id)
                                            },
                                            onClick = {
                                                onCharacterClicked(character)
                                            },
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
                                            isSelected = selectedIds.contains(character._id),
                                            onCheckedChange = { isChecked ->
                                                if (isChecked) selectedIds.add(character._id)
                                                else selectedIds.remove(character._id)
                                            },
                                            onClick = {
                                                onCharacterClicked(character)
                                            },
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


/*
* composable of a search bar amongside a filtering dropdown menu to filter and search accurately the data through a query passed in the parameters
* */
@Composable
fun SearchBar(query: String, onQueryChanged: (String) -> Unit,onSortClick: () -> Unit,viewModel: DisneyAPIViewModel, onMenuClick: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 4.dp)
            .clip(CircleShape),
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
            modifier = Modifier
                .padding(16.dp)
                .weight(1f),
            singleLine = true,
            shape = MaterialTheme.shapes.medium
        )
        Box(modifier = Modifier.padding(start = 4.dp)) {
            filteringDropdownMenu(viewModel)
        }
    }
}
