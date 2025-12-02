package com.example.thedisneygallery.commun.features.domain.usecases

import com.example.thedisneygallery.commun.features.domain.repository.DisneyRepository
import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import com.example.thedisneygallery.commun.features.domain.repository.CharactersRepository

class GetCharactersUseCase(private val repository: CharactersRepository) {
    suspend operator fun invoke(): Result<List<DisneyCharacter>> {
        return repository.getCharacters()
    }
}