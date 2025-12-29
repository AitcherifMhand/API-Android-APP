package com.example.thedisneygallery.commun.features.characters.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter

/**
 * Data access object (DAO) interface for the Disney character entity.
 * Provides SQL queries to get, insert, update, and delete data with the local database.
 */
@Dao
interface DisneyCharacterDao{
    @Query("SELECT * FROM Disney_Character")
    suspend fun getAllCharacters(): List<DisneyCharacter>

    @Query("SELECT * FROM Disney_Character WHERE _id = :id")
    suspend fun getCharacterByID(id: Int): DisneyCharacter
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAllCharacters(character: List<DisneyCharacter>)
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertCharacter(character: DisneyCharacter)
    @Update
    suspend fun updateCharacter(character: DisneyCharacter)
    @Query("UPDATE Disney_Character SET favourite = :favourite WHERE _id = :id")
    suspend fun updateCharacterFavourite(id: Int,favourite: Boolean)
    @Delete
    suspend fun deleteCharacter(character: DisneyCharacter)
    @Query("DELETE FROM Disney_Character")
    fun deleteAll()
    @Query("SELECT * FROM Disney_Character WHERE name LIKE '%'|| :text ||'%'")
    suspend fun searchCharacter(text:String): List<DisneyCharacter>
    @Query("SELECT * FROM Disney_Character WHERE favourite = 1")
    suspend fun getFavouriteCharacters(): List<DisneyCharacter>

}