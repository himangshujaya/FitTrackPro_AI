package com.example.fittrackpro.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "food_entries")
data class FoodEntry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val mealType: MealType,
    val calories: Int,
    val protein: Int,
    val carbs: Int,
    val fat: Int,
    val date: String
)
