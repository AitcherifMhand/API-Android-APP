package com.example.thedisneygallery.commun.features.domain.repository
import com.example.thedisneygallery.commun.features.characters.data.remote.DisneyAPIService


import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import android.util.Log
import java.io.IOException
import java.net.UnknownHostException

sealed class AppError : Exception() {
    object NetworkError : AppError()
    object ServerError : AppError()
    object ExternalServiceError : AppError()
    object UnknownError : AppError()
}

sealed class Result<out S, out E> {
    data class Success<out S>(val data: S) : Result<S, Nothing>()
    data class Error<out E>(val error: E) : Result<Nothing, E>()
}
class DisneyRepository(private val apiService: DisneyAPIService) {
    init {
        Log.d("Creation de DisneyRepository", "Successfully Created")
    }
    suspend fun getCharacters(): Result<List<DisneyCharacter>, AppError> {
        return try {
            val response = apiService.getAllCharacters()
            Result.Success(response.data)
        } catch (e: Exception) {
            val appError = when (e) {
                is UnknownHostException -> AppError.NetworkError
                is IOException -> AppError.ServerError
                else -> AppError.ExternalServiceError
            }
            Result.Error(appError)
        }
    }
}
//val db = Room.databaseBuilder(
//    applicationContext,
//    AppDataBase::class.java, "database-name"
//).build()

//private fun ERROR.build() {
//    TODO("Not yet implemented")
//}
