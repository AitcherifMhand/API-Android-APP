package com.example.thedisneygallery.commun.features.presentation.view

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.databinding.DataBindingUtil.setContentView


@Composable
fun favouritesCharacterCard(    character: DisneyCharacter,
                                modifier: Modifier = Modifier){
    Card() {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {

            AsyncImage(
                model = character.imageUrl,
                contentDescription = character.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(80.dp)
                    .background(color = MaterialTheme.colorScheme.primary)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {

                Text(
                    text = character.name,
                    style = MaterialTheme.typography.titleMedium,
                )
                Icon(imageVector = Icons.Default.Favorite,
                    contentDescription = "favorite")

            }
        }
    }
    }
@Composable
fun CharacterCard(
    character: DisneyCharacter,
    modifier: Modifier = Modifier,
    onCheckedChange: ((Boolean) -> Unit)? = null,
    onClick: (DisneyCharacter) -> Unit,
    onFavoriteClick: (DisneyCharacter) -> Unit,
    onDeleteClick: (DisneyCharacter) -> Unit
) {
    var isChecked by remember { mutableStateOf(false) }
    Card(
        modifier = modifier
            .padding(8.dp)
            .fillMaxWidth()
            .clickable { onClick(character) },
    ) {

        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Checkbox(
                checked = isChecked,
                onCheckedChange = { newStatus ->
                    isChecked = newStatus
                    onCheckedChange?.invoke(newStatus)
                }
            )
            AsyncImage(
                model = character.imageUrl,
                contentDescription = character.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(80.dp)
                    .background(color = MaterialTheme.colorScheme.primary)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {

                Text(
                    text = character.name,
                    style = MaterialTheme.typography.titleMedium,
                )
                if (character.films.isNotEmpty()) {
                    Text(
                        text = "Films: ${character.films.joinToString(", ")}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary,
                        maxLines = 2
                    )
                }
                if (character.tvShows.isNotEmpty()) {
                    Text(
                        text = "TV Shows: ${character.tvShows.joinToString(", ")}",
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 2
                    )
                }

            }
            // Favorite Button
            IconButton(onClick = { onFavoriteClick(character) }) {
                Icon(
                    imageVector = if (character.favourite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (character.favourite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Delete Button
            IconButton(onClick = { onDeleteClick(character) }) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

