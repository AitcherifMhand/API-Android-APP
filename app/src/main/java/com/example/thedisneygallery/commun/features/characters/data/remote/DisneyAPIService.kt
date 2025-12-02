package com.example.thedisneygallery.commun.features.characters.data.remote

import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import com.example.thedisneygallery.commun.features.domain.model.DisneyJSON
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

public interface DisneyAPIService {
    @GET("character")
    suspend fun getAllCharacters(): DisneyJSON

    @GET("character")
    suspend fun getCharacterId(): Int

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

object APIService {
    val retrofitDisneyService: DisneyAPIService by lazy {
        retrofit.create(DisneyAPIService::class.java)
    }
}
//@Dao
//interface DisneyCharacterDAO{
//    @Query("SELECT * FROM $Disney_Character")
//    suspend fun getAllCharacters(): List<com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter>
//
//    @Query("SELECT * FROM $Disney_Character WHERE id = :id")
//    suspend fun getCharacterByID(id: Int): com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
//
//    @Insert(onConflict = OnConflictStrategy.IGNORE)
//    suspend fun insertCharacter(character: com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter)
//    @Update
//    suspend fun updateCharacter(character: com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter)
//    @Delete
//    suspend fun deleteCharacter(character: com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter)
//    @Query("DELETE FROM $Disney_Character")
//    fun deleteAll()
//}