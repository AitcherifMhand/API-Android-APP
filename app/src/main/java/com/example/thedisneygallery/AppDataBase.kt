package com.example.thedisneygallery

//import android.content.Context
//import androidx.databinding.adapters.Converters
//import androidx.room.Database
//import androidx.room.Room
//import androidx.room.RoomDatabase
//import androidx.room.TypeConverters
//class Converters {
//    @TypeConverter
//    fun fromString(value: String): List<String> {
//        val listType = object : TypeToken<List<String>>() {}.type
//        return Gson().fromJson(value, listType)
//    }
//
//    @TypeConverter
//    fun fromList(list: List<String>): String {
//        return Gson().toJson(list)
//    }
//
//}
//@Database(entities = [com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter::class], version = 1, exportSchema = false)
//@TypeConverters(Converters::class)
//abstract class AppDataBase : RoomDatabase() {
//
//    abstract fun disneyDao(): DisneyCharacterDAO
//
//    companion object {
//        @Volatile
//        private var INSTANCE: AppDataBase? = null
//
//        fun getDatabase(context: Context): AppDataBase {
//            return INSTANCE ?: synchronized(this) {
//                val instance = Room.databaseBuilder(
//                    context.applicationContext,
//                    AppDataBase::class.java,
//                    "disney_database"
//                )
//                    .fallbackToDestructiveMigration()
//                    .build()
//                INSTANCE = instance
//                instance
//            }
//        }
//    }
//}