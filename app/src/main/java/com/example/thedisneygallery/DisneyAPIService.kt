package com.example.thedisneygallery

import DisneyCharacter
import DisneyJSON
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

public interface DisneyAPIService {
    @GET("character")
    suspend fun getAllCharacters(): DisneyJSON

    @GET("character/{id}")
    suspend fun getCharacterByID(@Path("id") id: Int): DisneyJSON
}
const val BASE_URL = "https://api.disneyapi.dev/"
val moshiBuilder = Moshi.Builder()
    .add(KotlinJsonAdapterFactory())
    .build()
private val retrofit = Retrofit.Builder()
    .baseUrl(BASE_URL)
    .addConverterFactory(MoshiConverterFactory.create(moshiBuilder))
    .build()
object APIService{
    val retrofitPhotosService : DisneyAPIService by lazy {
        retrofit.create(DisneyAPIService::class.java) }
}
@Dao
interface DisneyCharacterDAO{
//    @Query("SELECT * FROM $Disney_Character")
//    suspend fun getAllCharacters(): List<DisneyCharacter>
//
//    @Query("SELECT * FROM $Disney_Character WHERE id = :id")
//    suspend fun getCharacterByID(id: Int): DisneyCharacter
//
//    @Insert(onConflict = OnConflictStrategy.IGNORE)
//    suspend fun insertCharacter(character: DisneyCharacter)
//    @Update
//    suspend fun updateCharacter(character: DisneyCharacter)
//    @Delete
//    suspend fun deleteCharacter(character: DisneyCharacter)
//    @Query("DELETE FROM $Disney_Character")
//    fun deleteAll()
}