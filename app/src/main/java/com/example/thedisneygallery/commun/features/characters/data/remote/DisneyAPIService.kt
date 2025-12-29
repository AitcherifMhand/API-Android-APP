package com.example.thedisneygallery.commun.features.characters.data.remote

import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import com.example.thedisneygallery.commun.features.domain.model.DisneyIDJSON
import com.example.thedisneygallery.commun.features.domain.model.DisneyJSON
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Interface defining the API service for fetching Disney characters.
 */
public interface DisneyAPIService {
    @GET("character")
    suspend fun getAllCharacters(): DisneyJSON
    @GET("character/{id}")
    suspend fun getCharacterByID(@Path("id") id: Int): DisneyIDJSON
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
