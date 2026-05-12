package com.example.fittrackpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.fittrackpro.data.FoodDatabase
import com.example.fittrackpro.data.FoodRepository
import com.example.fittrackpro.data.UserPreferences
import com.example.fittrackpro.ui.screens.FitTrackApp
import com.example.fittrackpro.ui.theme.FitTrackTheme
import com.example.fittrackpro.viewmodel.FitTrackViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = FoodDatabase.getDatabase(applicationContext)
        val repository = FoodRepository(database.foodDao())
        val userPreferences = UserPreferences(applicationContext)
        val factory = FitTrackViewModelFactory(repository, userPreferences)

        setContent {
            FitTrackTheme {
                FitTrackApp(factory)
            }
        }
    }
}