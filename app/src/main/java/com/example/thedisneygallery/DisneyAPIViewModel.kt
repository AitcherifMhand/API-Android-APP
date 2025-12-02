package com.example.thedisneygallery.commun.features.presentation.viewmodels

//private fun fetchResults() {
//    viewModelScope.launch {
//        val _results = mutableStateOf<List<com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter>>(listOf())
//        _results.value = Result.Success(AppError.ExternalServiceError)
//        val repository = DisneyRepository(apiService = DisneyAPIService.getAllcharacters())
//        when (val result = repository.getCharacters()) {
//            is Result.Success -> {
//                _results.value = result
//                Log.d("DrinkViewModel", "Fetched drinks: ${result.data}")
//              }
//            is Result.Error -> {
//                _results.value = result
//                Log.e("DrinkViewModel", "Error fetching drinks: ${result.error}")
//            }
//        }
//    }
//}