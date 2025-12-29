package com.example.thedisneygallery.commun.features.characters.data.local.converters

import androidx.room.TypeConverter

/**
 * Type converter class for Room database.
 * Converts a list of strings to a comma-separated string
 */
class StringListConverter {
    @TypeConverter
    fun fromString(value: String?): List<String> {
        return value?.split(",")?.map { it.trim() } ?: emptyList()
    }

    @TypeConverter
    fun fromList(list: List<String>?): String {
        return list?.joinToString(",") ?: ""
    }
}