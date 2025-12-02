package com.example.thedisneygallery.commun.features.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.thedisneygallery.commun.features.characters.data.remote.APIService
import com.example.thedisneygallery.commun.features.domain.repository.DisneyRepository
import com.example.thedisneygallery.commun.features.domain.usecases.GetCharactersUseCase

class DisneyViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DisneyAPIViewModel::class.java)) {
            val apiService = APIService.retrofitPhotosService

            val repositoryImpl = DisneyRepository(apiService)

            val useCase = GetCharactersUseCase(repositoryImpl)
            @Suppress("UNCHECKED_CAST")
            return DisneyAPIViewModel(useCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}