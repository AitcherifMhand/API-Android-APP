package com.example.thedisneygallery

import DisneyCharacter
import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class DisneyAPIViewModel : ViewModel() {
    private val _results = mutableStateOf<List<DisneyCharacter>>(listOf())
    val results: State<List<DisneyCharacter>> = _results
    var errMessage = mutableStateOf("")

    init {
        getResults()
    }

    private fun getResults() {
        viewModelScope.launch {
            try {
                val service = APIService.retrofitPhotosService
                val response = service.getAllCharacters()

                _results.value = response.data

            } catch (e: Exception) {
                errMessage.value = "Error: ${e.message}"
                e.printStackTrace()
            }
        }
    }
}
private fun fetchResults() {
    viewModelScope.launch {
        val _results = mutableStateOf<List<DisneyCharacter>>(listOf())
        _results.value = Result.Success(AppError.ExternalServiceError)
        val repository = DisneyRepository(apiService = DisneyAPIService.getAllcharacters())
        when (val result = repository.getCharacters()) {
            is Result.Success -> {
                _results.value = result
                Log.d("DrinkViewModel", "Fetched drinks: ${result.data}")
              }
            is Result.Error -> {
                _results.value = result
                Log.e("DrinkViewModel", "Error fetching drinks: ${result.error}")
            }
        }
    }
}