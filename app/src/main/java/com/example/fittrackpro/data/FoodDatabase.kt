package com.example.fittrackpro.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(entities = [FoodEntry::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class FoodDatabase : RoomDatabase() {
    abstract fun foodDao(): FoodDao

    companion object {
        @Volatile private var INSTANCE: FoodDatabase? = null
        fun getDatabase(context: Context): FoodDatabase = INSTANCE ?: synchronized(this) {
            Room.databaseBuilder(context.applicationContext, FoodDatabase::class.java, "fittrack_db").build().also { INSTANCE = it }
        }
    }
}
