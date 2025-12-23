package com.example.thedisneygallery.commun.features.presentation.view

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import com.example.thedisneygallery.commun.features.domain.model.DisneyJSON
import com.example.thedisneygallery.commun.features.presentation.viewmodels.DisneyAPIViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterDetailScreen(
    viewModel: DisneyAPIViewModel,
    onBackClick: () -> Unit
) {

    val uiState by viewModel.detailUiState.collectAsState()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Character Details") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (val state = uiState) {
                is DetailUiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier
                        .background(Brush.sweepGradient(listOf(MaterialTheme.colorScheme.primary,MaterialTheme.colorScheme.secondary,MaterialTheme.colorScheme.tertiary)), CircleShape)
                        .padding(4.dp) )
                }

                is DetailUiState.Error -> {
                    Text(
                        text = state.message,
                        color = MaterialTheme.colorScheme.error,
                    )
                }

                is DetailUiState.Success -> {
                    CharacterDetailContent(state.character,viewModel,onBackClick = onBackClick)
                }
            }
        }
    }
}


@Composable
fun CharacterDetailContent(character: DisneyCharacter, viewModel: DisneyAPIViewModel,onBackClick: () -> Unit) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        AsyncImage(
            model = character.imageUrl,
            contentDescription = character.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .background(MaterialTheme.colorScheme.primary)
        )

        Column(modifier = Modifier.fillMaxSize().padding(16.dp).background(MaterialTheme.colorScheme.tertiary)) {
            Text(
                text = character.name,
                style = MaterialTheme.typography.headlineLarge,
            )

            Spacer(modifier = Modifier.height(16.dp))

            DetailSection("Films", character.films)
            DetailSection("TV Shows", character.tvShows)
            DetailSection("Video Games", character.videoGames)
            DetailSection("Park Attractions", character.parkAttractions)
            DetailSection("allies",character.allies)
            DetailSection("Short Films",character.shortFilms)
            DetailSection("enemies",character.enemies)
            ButtonList(
                character = character,
                onFavoriteClick = { character ->
                    viewModel.favourite(character)},
                onExportJsonClick = {
                    viewModel.exportDatabaseToJson(context)
                },
                onDeleteClick = { char ->
                    viewModel.deleteCharacter(char)
                    onBackClick()
                })
            moreInformation(character.name)
            shareWithFriends("https://api.disneyapi.dev/character/"+character._id)
        }


    }
}

@Composable
fun DetailSection(title: String, items: List<String>) {
    if (items.isNotEmpty()) {
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.inversePrimary
        )
        Text(
            text = items.joinToString(", "),
            style = MaterialTheme.typography.bodyMedium,
        )
    }else{
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.inversePrimary
        )
        Text(
            text = "No $title "
        )
    }
}