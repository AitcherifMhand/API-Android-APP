package com.example.thedisneygallery.commun.features.domain.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Data class representing a Disney character.
 * used to fetch characters more accurately
 * used as entity for the local database and as data model for the API response
 */
@Entity(tableName = "Disney_Character")
data class DisneyCharacter(
    @PrimaryKey(autoGenerate = false)
    val _id: Int,
    @ColumnInfo(name = "allies")
    val allies: List<String>,
    @ColumnInfo(name = "enemies")
    val enemies: List<String>,
    @ColumnInfo(name = "films")
    val films: List<String>,
    @ColumnInfo(name = "imageUrl")
    val imageUrl: String?,
    @ColumnInfo(name = "name")
    val name: String,
    @ColumnInfo(name = "parkAttractions")
    val parkAttractions: List<String>,
    @ColumnInfo(name = "shortFilms")
    val shortFilms: List<String>,
    @ColumnInfo(name = "tvShows")
    val tvShows: List<String>,
    @ColumnInfo(name = "url")
    val url: String,
    @ColumnInfo(name = "videoGames")
    val videoGames: List<String>,
    @ColumnInfo(name = "favourite")
    var favourite: Boolean=false

)