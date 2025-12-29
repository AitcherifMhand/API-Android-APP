package com.example.thedisneygallery.commun.features.domain.repository

import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import com.example.thedisneygallery.commun.features.domain.model.DisneyJSON

/**
 * Interface defining the repository contract for fetching and managing Disney characters.
 */
interface CharactersRepository {
    suspend fun getCharacters(): Result<Pair<List<DisneyCharacter>, Boolean>>
    suspend fun getCharacterById(id: Int): Result<DisneyCharacter>
    suspend fun updateCharacter(character: DisneyCharacter,favourite : Boolean): Result<List<DisneyCharacter>>
    suspend fun searchCharacter(query: String): Result<List<DisneyCharacter>>
    suspend fun getFavouriteCharacters(): Result<List<DisneyCharacter>>
    suspend fun deleteCharacter(character: DisneyCharacter): Result<Unit>
}
