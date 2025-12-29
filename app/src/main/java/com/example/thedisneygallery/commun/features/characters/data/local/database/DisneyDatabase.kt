package com.example.thedisneygallery.commun.features.characters.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.thedisneygallery.commun.features.characters.data.local.converters.StringListConverter
import com.example.thedisneygallery.commun.features.characters.data.local.dao.DisneyCharacterDao
import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter

/**
 * Room database class for the Disney characters to save them in local storage
 */
@Database(entities = [DisneyCharacter::class], version = 1, exportSchema = false)
@TypeConverters(StringListConverter::class)
abstract class DisneyDatabase : RoomDatabase() {
    abstract fun getCharacterDao(): DisneyCharacterDao

    companion object {
        @Volatile
        private var Instance: DisneyDatabase? = null

        fun getDatabase(context: Context): DisneyDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context,
                    DisneyDatabase::class.java,
                    "disney_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}