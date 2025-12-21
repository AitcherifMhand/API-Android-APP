package com.example.thedisneygallery.commun.features.presentation.view

import android.content.Intent
import android.graphics.drawable.Icon
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat.startActivity
import androidx.room.util.query
import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import com.example.thedisneygallery.commun.features.domain.usecases.updateCharacterUseCase
import com.example.thedisneygallery.commun.features.presentation.viewmodels.DisneyAPIViewModel
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory


@Composable
fun ActionList(onExportJsonClick: () -> Unit) {
    FavouriteMulti()
    ExportToJSON(onExportJsonClick)
}

@Composable
fun ExportToJSON(onExportClick: () -> Unit) {
    Button(onClick = onExportClick) {
        Text(text = "Export to JSON")
    }
}

@Composable
fun FavouriteMulti() {
}

@Composable
fun SelectMultiple() {
    FloatingActionButton(
        onClick = {/*TODO*/ },
        modifier = Modifier.offset(x = (-16).dp, y = (-24).dp)
    ) {
        Icon(imageVector = Icons.Default.CheckCircle, contentDescription = "Select")
    }
    //ActionList()
}

@Composable
fun ButtonList(character: DisneyCharacter, onFavoriteClick: (DisneyCharacter) -> Unit,onExportJsonClick: () -> Unit,onDeleteClick: (DisneyCharacter) -> Unit) {
    favouriteBtn(favourite = character.favourite, onClick = {onFavoriteClick(character)})
    CopyandPaste()
    CharacterDetailScreen()
    DeleteCharacter(onClick = { onDeleteClick(character) })
    ExportToJSON(onExportJsonClick)
}

@Composable
fun favouriteBtn(favourite: Boolean, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.tertiary)
    ) {
        Button(onClick = onClick) {
            Text(text = if (favourite) " Unfavourite" else "Favourite")
            Log.d("clicked it works ", "succesful favourite update")
        }

    }
}

@Composable
fun CopyandPaste() {
    Button(onClick = { /*TODO*/ }) {
        Text(text = "Copy and Paste")
    }
}

@Composable
fun CharacterDetailScreen() {
    Button(onClick = { /*TODO*/ }) {
        Text(text = "Character Detail Screen")
    }
}

@Composable
fun DeleteCharacter(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
    ) {
        Text(text = "Delete")
    }
}

// Sorting composable
@Composable
fun sortCharacters() {
    Button(onClick = { /*TODO*/ }) {
        Text(text = "Sort Characters")
    }
}

// intents composables
/*
* Share with Friends through messages
 */
@Composable
fun shareWithFriends(query: String) {
    val context = LocalContext.current
    Button(onClick = {
        val sendIntent: Intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, query)
        }
        val apps = Intent.createChooser(sendIntent,"Share The character with your friends")
        try {
            context.startActivity(apps)
        }catch (e: Exception){
            Log.d("ERROR", "no app found to share ${e.message}")
        }
    }) {
        Text(text = "Share with Friends")
    }
}

/* Search in Browser
* */
@Composable
fun moreInformation(query: String) {
    val context = LocalContext.current.applicationContext
    Button(onClick = {
        val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/search?q=${query}"))
        webIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        try {
            context.startActivity(webIntent)
        } catch (e: Exception) {
            Log.d("ERROR", "page non ouverte ${e.message}")
        }
    }) {
        Text(text = "More Information on the web")
    }

}
@Composable
fun filteringDropdownMenu(viewModel: DisneyAPIViewModel) {
    var expanded by remember { mutableStateOf(false) }
    val context = LocalContext.current
    Box(
        modifier = Modifier
            .padding(16.dp)
    ) {
        IconButton(onClick = { expanded = !expanded }) {
            Icon(Icons.Default.MoreVert, contentDescription = "Filter by")
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            DropdownMenuItem(
                text = { Text("Name") },
                onClick = {
                    viewModel.sortCharactersAZ()
                    expanded = false
                }
            )
            DropdownMenuItem(
                text = { Text("Movies") },
                onClick = { viewModel.sortCharactersfilms() }
            )
            DropdownMenuItem(
                text = { Text("Games") },
                onClick = { viewModel.sortCharactersByGames() }
            )
            DropdownMenuItem(
                text = { Text("Parks") },
                onClick = { viewModel.sortCharactersByParks() }
            )
        }
    }
}
