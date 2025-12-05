package com.example.thedisneygallery.commun.features.presentation.viewmodels

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.thedisneygallery.commun.features.characters.data.local.database.DisneyDatabase
import com.example.thedisneygallery.commun.features.characters.data.remote.APIService
import com.example.thedisneygallery.commun.features.domain.repository.DisneyRepository
import com.example.thedisneygallery.commun.features.domain.usecases.GetCharacterDetailsUseCase
import com.example.thedisneygallery.commun.features.domain.usecases.GetCharactersUseCase


class DisneyViewModelFactory(private  val applicationContext: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DisneyAPIViewModel::class.java)) {
            val apiService = APIService.retrofitDisneyService
            val database = DisneyDatabase.getDatabase(applicationContext)
            val daoCharacter = database.getCharacterDao()
            val repositoryImpl = DisneyRepository(apiService, daoCharacter)

            val useCase = GetCharactersUseCase(repositoryImpl)
            val DetailUseCase = GetCharacterDetailsUseCase(repositoryImpl)
            @Suppress("UNCHECKED_CAST")
            return DisneyAPIViewModel(useCase,DetailUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}