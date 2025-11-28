package com.example.thedisneygallery

import androidx.lifecycle.ViewModel

import androidx.lifecycle.ViewModelProvider

class DisneyViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DisneyAPIViewModel::class.java)) {
            val apiService = APIService.retrofitPhotosService
            val repository = DisneyRepository(apiService)
            val useCase = GetCharactersUseCase(repository)

            @Suppress("UNCHECKED_CAST")
            return DisneyAPIViewModel(useCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}