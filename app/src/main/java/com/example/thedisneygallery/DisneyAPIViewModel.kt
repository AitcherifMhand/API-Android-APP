package com.example.thedisneygallery

import DisneyCharacter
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