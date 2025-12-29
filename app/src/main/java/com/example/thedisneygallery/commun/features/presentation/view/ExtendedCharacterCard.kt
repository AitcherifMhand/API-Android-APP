package com.example.thedisneygallery.commun.features.presentation.view

import android.R
import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBarDefaults.colors
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import com.example.thedisneygallery.commun.features.domain.model.DisneyJSON
import com.example.thedisneygallery.commun.features.presentation.viewmodels.DisneyAPIViewModel
import com.example.thedisneygallery.ui.theme.GlowGold
import com.example.thedisneygallery.ui.theme.MidnightKingdomBlue
/*
* Main detail screen that shows the details of a character and possible actions on it
* handles the case of data being successfully loaded ,failing and loading
* */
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
                },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = GlowGold,
                        titleContentColor = MaterialTheme.colorScheme.tertiary,
                        navigationIconContentColor = MaterialTheme.colorScheme.tertiary
                    ),

            )
        },
        containerColor = MidnightKingdomBlue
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

/*
* Composable that shows the details of a character in a scrollable column
* handles rotation
* */
@Composable
fun CharacterDetailContent(character: DisneyCharacter, viewModel: DisneyAPIViewModel,onBackClick: () -> Unit) {
    val context = LocalContext.current
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    if (isLandscape) {
        // Landscape Layout:
        Row(
            modifier = Modifier
                .fillMaxSize()
                .background(GlowGold)
        ) {
            AsyncImage(
                model = character.imageUrl,
                contentDescription = character.name,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(MidnightKingdomBlue)
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                DetailBody(character, viewModel, onBackClick)
            }
        }
    } else {
        // Portrait Layout
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(GlowGold)
        ) {
            AsyncImage(
                model = character.imageUrl,
                contentDescription = character.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .background(MidnightKingdomBlue)
            )
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
                color = GlowGold,
                tonalElevation = 8.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                        .background(GlowGold)
                ) {
                    DetailBody(character, viewModel, onBackClick)
                }
            }
        }
    }
}
/*
* Compsosable that shows the body of the detail screen
* */
@Composable
fun DetailBody(character: DisneyCharacter,viewModel: DisneyAPIViewModel,onBackClick: () -> Unit){
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
            .background(GlowGold)
    ) {
        Text(
            text = character.name,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 0.5.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        DetailSection("Films", character.films)
        DetailSection("TV Shows", character.tvShows)
        DetailSection("Video Games", character.videoGames)
        DetailSection("Park Attractions", character.parkAttractions)
        DetailSection("allies", character.allies)
        DetailSection("Short Films", character.shortFilms)
        DetailSection("enemies", character.enemies)
        ButtonList(
            character = character,
            onFavoriteClick = { character ->
                viewModel.favourite(character)
            },
            onDeleteClick = { char ->
                viewModel.deleteCharacter(char)
                onBackClick()
            })
        Column(modifier = Modifier.padding(vertical = 16.dp)) {
            moreInformation(character.name)
            Spacer(modifier = Modifier.height(8.dp))
            shareWithFriends("https://api.disneyapi.dev/character/" + character._id)
        }
    }
}
/*
* Reusable composable to show the different data details of a character
* */
@Composable
fun DetailSection(title: String, items: List<String>) {
    val items = items.filter { it.isNotBlank() }
    if (items.isNotEmpty()) {
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = title.uppercase(),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.1.sp
        )
        Text(
            text = items.joinToString("  •  "),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.tertiary,
            modifier = Modifier.padding(top = 4.dp),
            lineHeight = 24.sp
        )
    }else {
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = title.uppercase(),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.1.sp
        )
        Text(
            text = "No $title",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.error,
            modifier = Modifier.padding(top = 4.dp),
            lineHeight = 24.sp
        )
    }
}