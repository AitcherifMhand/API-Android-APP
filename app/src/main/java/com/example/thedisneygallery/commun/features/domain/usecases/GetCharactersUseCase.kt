package com.example.thedisneygallery.commun.features.domain.usecases

import com.example.thedisneygallery.commun.features.domain.repository.DisneyRepository
import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import com.example.thedisneygallery.commun.features.domain.model.DisneyJSON
import com.example.thedisneygallery.commun.features.domain.repository.CharactersRepository

class GetCharactersUseCase(private val repository: CharactersRepository) {
    suspend operator fun invoke(): Result<Pair<List<DisneyCharacter>, Boolean>> {
        return repository.getCharacters()
    }
}
class GetCharacterDetailsUseCase(private val repository: CharactersRepository) {
    suspend operator fun invoke(id: Int): Result<DisneyCharacter> {
        return repository.getCharacterById(id)
    }
}

class updateCharacterUseCase(private val repository: CharactersRepository){
    suspend operator fun invoke(character: DisneyCharacter,favourite: Boolean):Result<List<DisneyCharacter>>{
        return repository.updateCharacter(character,favourite)
    }
}
class searchCharacterUseCase(private val repository: CharactersRepository){
    suspend operator fun invoke(character: String):Result<List<DisneyCharacter>> {
        return repository.searchCharacter(character)
    }
}
class  GetFavouriteCharactersUseCase(private val repository: CharactersRepository){
    suspend operator fun invoke():Result<List<DisneyCharacter>>{
        return repository.getFavouriteCharacters()
    }
}
class DeleteCharacterUseCase(private val repository: CharactersRepository){
    suspend operator fun invoke(character: DisneyCharacter):Result<Unit> {
        return repository.deleteCharacter(character)
    }
}