package com.example.thedisneygallery.commun.features.presentation.view

import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter

sealed interface DisneyUIState {
    object Loading : DisneyUIState
    data class Success(val characters: List<DisneyCharacter>) : DisneyUIState
    data class Error(val message: String) : DisneyUIState

}