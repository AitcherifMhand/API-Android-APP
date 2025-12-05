package com.example.thedisneygallery.commun.features.presentation.view

import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import com.example.thedisneygallery.commun.features.domain.model.DisneyJSON

sealed interface DisneyUIState {
    object Loading : DisneyUIState
    data class Success(val characters: List<DisneyCharacter>) : DisneyUIState
    data class Error(val message: String) : DisneyUIState

}
sealed interface DetailUiState {
    data object Loading : DetailUiState
    data class Success(val character: DisneyCharacter) : DetailUiState
    data class Error(val message: String) : DetailUiState
}