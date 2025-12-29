package com.example.thedisneygallery.commun.features.presentation.view

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter

/**
 * Sealed interface representing the UI state for Disney characters(getall()).
 * Contains three states: Loading, Success, and Error.
 */
sealed interface DisneyUIState {
    object Loading : DisneyUIState
    data class Success(val characters: List<DisneyCharacter>,val isOffline: Boolean = false) : DisneyUIState
    data class Error(val message: String) : DisneyUIState

}

/**
 * Sealed interface representing the UI state for character details (getDetail(id)).
 * Contains three states: Loading, Success, and Error.
 */
sealed interface DetailUiState {
    data object Loading : DetailUiState
    data class Success(val character: DisneyCharacter) : DetailUiState
    data class Error(val message: String) : DetailUiState
}

/**
 * Composable function representing the drawer content for the Disney gallery app.
 * includes navigation items for all characters and favorites.
 */
@Composable
fun DisneyDrawerContent(
    onDestinationClicked: (String) -> Unit,
    currentRoute: String?
) {
    ModalDrawerSheet {
        Text(
            text = "Disney Gallery",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(24.dp)
        )
        HorizontalDivider()

        NavigationDrawerItem(
            label = { Text(text = "All Characters") },
            selected = currentRoute == Routes.CharacterList.route,
            onClick = { onDestinationClicked(Routes.CharacterList.route) },
            icon = { Icon(Icons.Default.Menu, contentDescription = null) },
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
        )

        NavigationDrawerItem(
            label = { Text(text = "My Favourites") },
            selected = currentRoute == Routes.Favorites.route,
            onClick = { onDestinationClicked(Routes.Favorites.route) },
            icon = { Icon(Icons.Default.Favorite, contentDescription = null) },
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
        )
    }
}