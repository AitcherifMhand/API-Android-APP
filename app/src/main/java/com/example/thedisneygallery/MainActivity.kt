package com.example.thedisneygallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.thedisneygallery.commun.features.presentation.view.CharactersScreen
import com.example.thedisneygallery.commun.features.presentation.viewmodels.DisneyAPIViewModel
import com.example.thedisneygallery.commun.features.presentation.viewmodels.DisneyViewModelFactory
import com.example.thedisneygallery.ui.theme.TheDisneyGalleryTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val disneyViewModel: DisneyAPIViewModel by viewModels {
            DisneyViewModelFactory(applicationContext)
        }

        setContent {
            TheDisneyGalleryTheme {
                CharactersScreen(viewModel = disneyViewModel)
            }
        }
    }
}
