package com.example.thedisneygallery.commun.features.domain.usecases

import com.example.thedisneygallery.commun.features.domain.repository.AppError
import com.example.thedisneygallery.commun.features.domain.repository.DisneyRepository
import com.example.thedisneygallery.commun.features.domain.repository.Result
import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter

class GetCharactersUseCase(private val repository: DisneyRepository) {
    suspend operator fun invoke(): Result<List<DisneyCharacter>, AppError> {
        return repository.getCharacters()
    }
}