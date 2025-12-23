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

    override suspend fun getCharacters(): Result<List<DisneyCharacter>> {
        return try {
            val response = apiService.getAllCharacters()
            val remoteCharacters = response.data
            daoCharacter.insertAllCharacters(remoteCharacters)
            Log.d("Response", response.toString())
            Result.success(response.data)
        } catch (e: Exception) {
            var localCharacters = daoCharacter.getAllCharacters()
            if (localCharacters.isNotEmpty()) {
                Log.d("Error fetching characters remotely, using local data", e.toString())
                Result.success(localCharacters)
            } else {
                Log.e("Error fetching characters", e.toString())
                Result.failure(e)
            }
        }
    }

    override suspend fun getCharacterById(id: Int): Result<DisneyCharacter> {
        return try {
            val localChar = daoCharacter.getCharacterByID(id)
            if (localChar != null) {
                Result.success(localChar)
            } else {
                val response = apiService.getCharacterByID(id)
                Result.success(response.data)
            }
        } catch (e: Exception) {
            Result.failure(e)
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
    suspend fun importFavourites(importedCharacters: List<DisneyCharacter>): Result<Unit> {
        return try {
            val charsToUpdate = importedCharacters.map { it.copy(favourite = true) }
            daoCharacter.insertAllCharacters(charsToUpdate)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
