package com.example.thedisneygallery.commun.features.presentation.view

import android.content.Intent
import android.graphics.drawable.Icon
import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat.startActivity
import androidx.room.util.query
import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import com.example.thedisneygallery.commun.features.domain.usecases.updateCharacterUseCase
import com.example.thedisneygallery.commun.features.presentation.viewmodels.DisneyAPIViewModel
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory

/*
* Composable for an expandable floating action buttons list
* each button is responisble for it's own task such as exporting and importing favurites in json format
* and deleting and favouriting/unfavouriting multtiple selected elemnts from the character list
* takes a list of selected ids from the checked elements and a viewModel as parameters
* */
@Composable
fun ActionList(viewModel: DisneyAPIViewModel,selectedIds: List<Int>,onClearSelection: () -> Unit ) {
    var expanded by remember { mutableStateOf(false) }
    val context = LocalContext.current

    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let { viewModel.importFavouritesFromJSON(context, it) }
    }

    Column(
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (expanded) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(end = 4.dp)
            ) {
                Text(
                    text = "Export Favourites",
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .background(
                            MaterialTheme.colorScheme.surfaceVariant,
                            MaterialTheme.shapes.small
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                        .shadow(2.dp, MaterialTheme.shapes.medium)
                )
                SmallFloatingActionButton(
                    onClick = {
                        viewModel.exportFavouritesToJson(context)
                        expanded = false
                        Toast.makeText(context, "Favorites successfully exported", Toast.LENGTH_SHORT).show()

                    }
                ) {
                    Icon(Icons.Default.Share, contentDescription = "Export")
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(end = 4.dp)
            ) {
                Text(
                    text = "Import Favourites",
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .background(
                            MaterialTheme.colorScheme.surfaceVariant,
                            MaterialTheme.shapes.small
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                        .shadow(2.dp, MaterialTheme.shapes.medium)
                )
                SmallFloatingActionButton(
                    onClick = {
                        importLauncher.launch(arrayOf("application/json"))
                        expanded = false
                    },
                ) {
                    Icon(Icons.Default.KeyboardArrowUp, contentDescription = "Import")
                }
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(end = 4.dp)
            ) {
                Text(
                    text = "favourite/unfavourite Multiple",
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .background(
                            MaterialTheme.colorScheme.surfaceVariant,
                            MaterialTheme.shapes.small
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                        .shadow(2.dp, MaterialTheme.shapes.medium)
                )
                SmallFloatingActionButton(
                    onClick = {
                        viewModel.favouriteList(selectedIds)
                        onClearSelection()
                        expanded = false
                    }
                ) {
                    Icon(Icons.Default.Favorite, contentDescription = "Favourite")
                }
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(end = 4.dp)
            ) {
                Text(
                    text = "Delete Multiple",
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .background(
                            MaterialTheme.colorScheme.surfaceVariant,
                            MaterialTheme.shapes.small
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                        .shadow(2.dp, MaterialTheme.shapes.medium)
                )
                SmallFloatingActionButton(
                    onClick = {
                        viewModel.deleteCharacterList(selectedIds)
                        onClearSelection()
                        expanded = false
                    }
                ) {
                    Icon(Icons.Default.Clear, contentDescription = "Delete")
                }
            }
        }
        FloatingActionButton(
            onClick = { expanded = !expanded },
            containerColor = MaterialTheme.colorScheme.secondary,
            contentColor = MaterialTheme.colorScheme.onSecondary
        ) {
            Icon(
                imageVector = if (expanded) Icons.Default.Clear else Icons.Default.Add,
                contentDescription = "Actions",
                tint = MaterialTheme.colorScheme.onSecondary

            )
        }
    }
}
/*
* Container for three composables withh each one having a different functionnality
* */
@Composable
fun ButtonList(character: DisneyCharacter, onFavoriteClick: (DisneyCharacter) -> Unit,onDeleteClick: (DisneyCharacter) -> Unit) {
    favouriteBtn(favourite = character.favourite, onClick = {onFavoriteClick(character)})
    CopyandPaste(character.name)
    DeleteCharacter(onClick = { onDeleteClick(character) })
}
/*
* Composable for a button that handles the favourite/unfavourite task and logs the result
* */
@Composable
fun favouriteBtn(favourite: Boolean, onClick: () -> Unit) {
    Column() {
        Button(onClick = onClick) {
            Text(text = if (favourite) " Unfavourite" else "Favourite")
            Log.d("clicked it works ", "succesful favourite update")
        }

    }
}
/*
* Composable that copies the name of the character to the clipboard
* */
@Composable
fun CopyandPaste(characterName: String) {
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current
    Button(
        onClick = {
            val textToCopy = "$characterName (Disney character)"
            clipboardManager.setText(AnnotatedString(textToCopy))
            Toast.makeText(context, "Copié : $textToCopy", Toast.LENGTH_SHORT).show()
        }
        ) {
        Text(text = "Copy and paste")
    }
}
/*
* Composable that handles the deletion of a character from the list locally
* */
@Composable
fun DeleteCharacter(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
    ) {
        Text(text = "Delete")
    }
}
// intents composables
/*
* Share with Friends through messages Button composable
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

/*
Search in Browser Button, takes the name of the character as a parameter and search it on the web
 */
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

/*
* Sort by dropdown menu composable
* allows the user to sort the characters by name, number of films, games and parks
 * */
@Composable
fun filteringDropdownMenu(viewModel: DisneyAPIViewModel) {
    var expanded by remember { mutableStateOf(false) }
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
                text = { Text("Filter by :") },
                onClick = { /* no-op */}
            )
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
