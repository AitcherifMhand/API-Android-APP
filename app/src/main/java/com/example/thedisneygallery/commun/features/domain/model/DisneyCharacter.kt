package com.example.thedisneygallery.commun.features.domain.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Disney_Character")
data class DisneyCharacter(
    @ColumnInfo(name = "id")
    val _id: Int,
    @ColumnInfo(name = "allies")
    val allies: List<String>,
    @ColumnInfo(name = "enemies")
    val enemies: List<String>,

    val films: List<String>,
    val imageUrl: String?,
    @PrimaryKey(autoGenerate = false)
    val name: String,
    val parkAttractions: List<String>,
    val shortFilms: List<String>,
    val tvShows: List<String>,
    val url: String,
    val videoGames: List<String>
)