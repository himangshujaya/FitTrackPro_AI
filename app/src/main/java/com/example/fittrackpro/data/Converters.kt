package com.example.fittrackpro.data

import androidx.room.TypeConverter

class Converters {
    @TypeConverter fun fromMealType(value: MealType): String = value.name
    @TypeConverter fun toMealType(value: String): MealType = MealType.valueOf(value)
}
