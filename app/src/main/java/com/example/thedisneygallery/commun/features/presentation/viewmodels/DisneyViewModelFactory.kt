package com.example.thedisneygallery.commun.features.presentation.viewmodels

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.thedisneygallery.commun.features.characters.data.local.database.DisneyDatabase
import com.example.thedisneygallery.commun.features.characters.data.remote.APIService
import com.example.thedisneygallery.commun.features.domain.repository.DisneyRepository
import com.example.thedisneygallery.commun.features.domain.usecases.DeleteCharacterUseCase
import com.example.thedisneygallery.commun.features.domain.usecases.GetCharacterDetailsUseCase
import com.example.thedisneygallery.commun.features.domain.usecases.GetCharactersUseCase
import com.example.thedisneygallery.commun.features.domain.usecases.GetFavouriteCharactersUseCase
import com.example.thedisneygallery.commun.features.domain.usecases.searchCharacterUseCase
import com.example.thedisneygallery.commun.features.domain.usecases.updateCharacterUseCase

/*
* ViewModelFactory class to create the ViewModel with the useCases and the applicationContext as parameters.
 * This factory handles the manual dependency injection for the ViewModel
 *
* */
class DisneyViewModelFactory(private  val applicationContext: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DisneyAPIViewModel::class.java)) {
            val apiService = APIService.retrofitDisneyService
            val database = DisneyDatabase.getDatabase(applicationContext)
            val daoCharacter = database.getCharacterDao()
            val repositoryImpl = DisneyRepository(apiService, daoCharacter)

            val useCase = GetCharactersUseCase(repositoryImpl)
            val detailUseCase = GetCharacterDetailsUseCase(repositoryImpl)
            val updateCharacterUseCase = updateCharacterUseCase(repositoryImpl)
            val searchCharacterUseCase = searchCharacterUseCase(repositoryImpl)
            val favouritesUseCase = GetFavouriteCharactersUseCase(repositoryImpl)
            val deleteCharacterUseCase = DeleteCharacterUseCase(repositoryImpl)
            @Suppress("UNCHECKED_CAST")
            return DisneyAPIViewModel(applicationContext ,useCase,detailUseCase, searchCharacterUseCase,updateCharacterUseCase,favouritesUseCase,deleteCharacterUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}