package com.example.thedisneygallery
import androidx.room.Room
import com.example.thedisneygallery.DisneyAPIService
import java.io.IOException
import java.net.UnknownHostException



import DisneyCharacter

sealed class AppError : Exception() {
    object NetworkError : AppError()
    object ServerError : AppError()
    object ExternalServiceError : AppError()
    object NoWifi : AppError()
    object InvalidDNS : AppError()
}

sealed class Result<out S, out E> {
    data class Success<out S>(val data: S) : Result<S, Nothing>()
    data class Error<out E>(val error: E) : Result<Nothing,E>()
}
class DisneyRepository(private val apiService: DisneyAPIService) {
    suspend fun getCharacters(): Result<List<DisneyCharacter>,AppError> {
        return try {
            val response = apiService.getAllCharacters()

            Result.Success(response.data)

        } catch (e: Exception) {
            when (e) {
                is UnknownHostException -> Result.Error(AppError.NetworkError)
                is IOException -> Result.Error(AppError.ServerError)
                else -> Result.Error(AppError.ExternalServiceError)
            }
        } as Result<List<DisneyCharacter>, AppError>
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
