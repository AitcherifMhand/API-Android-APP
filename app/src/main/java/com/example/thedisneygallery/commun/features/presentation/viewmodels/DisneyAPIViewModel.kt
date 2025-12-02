package com.example.thedisneygallery.commun.features.presentation.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.thedisneygallery.commun.features.domain.repository.AppError
import com.example.thedisneygallery.commun.features.domain.repository.Result
import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import com.example.thedisneygallery.commun.features.domain.usecases.GetCharactersUseCase
import kotlinx.coroutines.launch

class DisneyAPIViewModel(
    private val getCharactersUseCase: GetCharactersUseCase
) : ViewModel() {

    private val _results = mutableStateOf<List<DisneyCharacter>>(listOf())
    val results: State<List<DisneyCharacter>> = _results

    var errMessage = mutableStateOf("")

    init {
        getResults()
    }

    private fun getResults() {
        viewModelScope.launch {
            val result = getCharactersUseCase()

            when (result) {
                is Result.Success -> {
                    _results.value = result.data
                    errMessage.value = ""
                }
                is Result.Error -> {
                    errMessage.value = when(result.error) {
                        is AppError.NetworkError -> "No Internet Connection"
                        is AppError.ServerError -> "Server Error"
                        else -> "An unexpected error occurred"
                    }
                }
            }
        }
    }
}