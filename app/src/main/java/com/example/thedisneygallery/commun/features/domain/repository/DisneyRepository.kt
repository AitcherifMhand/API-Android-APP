package com.example.thedisneygallery.commun.features.domain.repository

import com.example.thedisneygallery.commun.features.characters.data.remote.DisneyAPIService


import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import android.util.Log
import com.example.thedisneygallery.commun.features.domain.model.DisneyJSON
import java.io.IOException
import java.net.UnknownHostException


class DisneyRepository(private val apiService: DisneyAPIService) : CharactersRepository {
    init {
        Log.d("Creation de DisneyRepository", "Successfully Created")
    }

    override suspend fun getCharacters(): Result<List<DisneyCharacter>> {
        return try {
            val response = apiService.getAllCharacters()
            Log.d("Response", response.toString())
            Result.success(response.data)
        } catch (e: Exception) {
            Log.e("Error fetching characters", e.toString())
            Result.failure(e)
        }
    }
}

//    override suspend fun getCharacterById(id: Int): Result<DisneyJSON> {
////        return try {
////            val response = apiService.getCharacterByID(id)
////            Result.Success(response.data)
////        } catch (e: Exception) {
////            val appError = when (e) {
////                is UnknownHostException -> AppError.NetworkError
////                is IOException -> AppError.ServerError
////                else -> AppError.ExternalServiceError
////            }
////            Result.Error(appError)
////        }
////    }
//
//    }
//val db = Room.databaseBuilder(
//    applicationContext,
//    AppDataBase::class.java, "database-name"
//).build()

