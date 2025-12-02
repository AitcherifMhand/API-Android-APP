package com.example.thedisneygallery.commun.features.domain.repository

import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter

interface CharactersRepository {
    suspend fun getCharacters(): Result<List<DisneyCharacter>, AppError>
}