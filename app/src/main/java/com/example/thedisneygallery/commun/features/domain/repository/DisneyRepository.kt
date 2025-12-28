package com.example.thedisneygallery.commun.features.domain.repository

import com.example.thedisneygallery.commun.features.characters.data.remote.DisneyAPIService


import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import android.util.Log
import com.example.thedisneygallery.commun.features.characters.data.local.dao.DisneyCharacterDao
import com.example.thedisneygallery.commun.features.domain.model.DisneyIDJSON
import com.example.thedisneygallery.commun.features.domain.model.DisneyJSON
import java.io.IOException
import java.net.UnknownHostException


class DisneyRepository(
    private val apiService: DisneyAPIService,
    private val daoCharacter: DisneyCharacterDao
) : CharactersRepository {
    init {
        Log.d("Creation de DisneyRepository", "Successfully Created")
    }

    override suspend fun getCharacters(): Result<Pair<List<DisneyCharacter>, Boolean>> {
        return try {
            val response = apiService.getAllCharacters()
            val remoteCharacters = response.data
            val favoriteIds = daoCharacter.getFavouriteCharacters().map { it._id }.toSet()
            val mergedCharacters = remoteCharacters.map { character ->
                if (character._id in favoriteIds) {
                    character.copy(favourite = true)
                } else {
                    character
                }
            }
            daoCharacter.insertAllCharacters(mergedCharacters)
            Result.success(Pair(mergedCharacters, false))

        } catch (e: Exception) {
            val localCharacters = daoCharacter.getAllCharacters()
            if (localCharacters.isNotEmpty()) {
                Log.d("Repository", "Mode Offline activé")
                Result.success(Pair(localCharacters, true))
            } else {
                Result.failure(e)
            }
        }
    }

    override suspend fun getCharacterById(id: Int): Result<DisneyCharacter> {
        return try {
            val response = apiService.getCharacterByID(id)
            val apiCharacter = response.data

            val localCharacter = daoCharacter.getCharacterByID(id)
            val isFavorite = localCharacter?.favourite ?: false
            val finalCharacter = apiCharacter.copy(favourite = isFavorite)
            daoCharacter.insertAllCharacters(listOf(finalCharacter))
            Result.success(finalCharacter)
        } catch (e: Exception) {
            Log.e("Repository", "API fetch failed, falling back to local DB: ${e.message}")
            val localChar = daoCharacter.getCharacterByID(id)
            if (localChar != null) {
                Result.success(localChar)
            } else {
                Result.failure(e)
            }
        }
    }


    override suspend fun updateCharacter(character: DisneyCharacter,favourite: Boolean): Result<List<DisneyCharacter>> {
        return try {
            daoCharacter.updateCharacterFavourite(character._id,favourite)
            Log.d("updatedCharacter", "updated successfully")
            val response = daoCharacter.getAllCharacters()
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
   override suspend fun searchCharacter(query: String): Result<List<DisneyCharacter>> {
       return try {
           val result = daoCharacter.searchCharacter(query)
           Log.d("updatedCharacter", "updated successfully")
           Result.success(result)
       }catch (e: Exception) {
           Result.failure(e)
       }
   }
    override suspend fun getFavouriteCharacters(): Result<List<DisneyCharacter>> {
        return try {
            val result = daoCharacter.getFavouriteCharacters()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    override suspend fun deleteCharacter(character: DisneyCharacter): Result<Unit> {
        return try {
            daoCharacter.deleteCharacter(character)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
