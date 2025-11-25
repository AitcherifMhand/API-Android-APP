package com.example.thedisneygallery

import DisneyJSON
import retrofit2.http.GET
import retrofit2.http.Path

public interface DisneyAPIService {
    @GET("character")
    suspend fun getAllCharacters(): DisneyJSON

    @GET("character/{id}")
    suspend fun getCharacterByID(@Path("id") id: Int): DisneyJSON
}