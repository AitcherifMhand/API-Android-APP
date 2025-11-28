package com.example.thedisneygallery
import androidx.room.Room
import com.example.thedisneygallery.DisneyAPIService
import java.io.IOException
import java.net.UnknownHostException



import DisneyCharacter
import android.util.Log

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
                is java.net.UnknownHostException -> AppError.NetworkError
                is java.io.IOException -> AppError.ServerError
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
//
//private fun ERROR.build() {
//    TODO("Not yet implemented")
//}
