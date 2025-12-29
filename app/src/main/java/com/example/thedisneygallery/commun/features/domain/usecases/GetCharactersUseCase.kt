package com.example.thedisneygallery.commun.features.domain.usecases

import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import com.example.thedisneygallery.commun.features.domain.repository.CharactersRepository

/**
 * Use case to fetch the initial list of Disney characters.
 * Returns a Pair containing the list of characters and a boolean indicating if there is more data (pagination).
 */
class GetCharactersUseCase(private val repository: CharactersRepository) {
    suspend operator fun invoke(): Result<Pair<List<DisneyCharacter>, Boolean>> {
        return repository.getCharacters()
    }
}
/**
 * Use case to fetch specific details for a single character using their unique ID.
 */
class GetCharacterDetailsUseCase(private val repository: CharactersRepository) {
    suspend operator fun invoke(id: Int): Result<DisneyCharacter> {
        return repository.getCharacterById(id)
    }
}
/**
 * Use case to modify a character's data, primarily used for toggling favorite status.
 * Returns the updated list of characters after the modification.
 */
class updateCharacterUseCase(private val repository: CharactersRepository){
    suspend operator fun invoke(character: DisneyCharacter,favourite: Boolean):Result<List<DisneyCharacter>>{
        return repository.updateCharacter(character,favourite)
    }
}
/**
 * Use case to search for characters based on a given query.
 */
class searchCharacterUseCase(private val repository: CharactersRepository){
    suspend operator fun invoke(character: String):Result<List<DisneyCharacter>> {
        return repository.searchCharacter(character)
    }
}
/**
 * Use case to get the characters if they are favourited in the database
 */
class  GetFavouriteCharactersUseCase(private val repository: CharactersRepository){
    suspend operator fun invoke():Result<List<DisneyCharacter>>{
        return repository.getFavouriteCharacters()
    }
}
/**
 * Use case to remove a character from the local database or the current session.
 */
class DeleteCharacterUseCase(private val repository: CharactersRepository){
    suspend operator fun invoke(character: DisneyCharacter):Result<Unit> {
        return repository.deleteCharacter(character)
    }
}