package com.example.fittrackpro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.fittrackpro.data.ActivityLevel
import com.example.fittrackpro.data.CalculatedFood
import com.example.fittrackpro.data.FitTrackSnapshot
import com.example.fittrackpro.data.FitnessGoal
import com.example.fittrackpro.data.FoodCatalog
import com.example.fittrackpro.data.FoodCatalogItem
import com.example.fittrackpro.data.FoodEntry
import com.example.fittrackpro.data.FoodRepository
import com.example.fittrackpro.data.Gender
import com.example.fittrackpro.data.MealType
import com.example.fittrackpro.data.NutritionAdvisor
import com.example.fittrackpro.data.UserPreferences
import com.example.fittrackpro.data.UserProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import kotlin.math.abs
import kotlin.math.roundToInt

@Suppress("OPT_IN_USAGE")
class FitTrackViewModel(
    private val repository: FoodRepository,
    private val userPreferences: UserPreferences
) : ViewModel() {
    private val selectedDate = MutableStateFlow(LocalDate.now().toString())
    private val profileFlow = MutableStateFlow(userPreferences.loadProfile())
    private val chatFlow = MutableStateFlow(
        listOf(ChatMessage("AI Coach", "Ask me about protein, weight loss, weight gain, meal balance, or calories.", false))
    )

    val uiState = selectedDate.flatMapLatest { date ->
        repository.getEntriesForDate(date).map { entries -> Pair(date, entries) }
    }.combine(profileFlow) { pair, profile ->
        val entries = pair.second
        val calories = entries.sumOf { it.calories }
        val protein = entries.sumOf { it.protein }
        val carbs = entries.sumOf { it.carbs }
        val fat = entries.sumOf { it.fat }
        FitTrackUiState(
            date = pair.first,
            entries = entries,
            profile = profile,
            calories = calories,
            protein = protein,
            carbs = carbs,
            fat = fat,
            calorieGoal = profile.targetCalories,
            proteinGoal = profile.proteinGoal,
            aiTips = NutritionAdvisor.analyze(
                calories = calories,
                protein = protein,
                carbs = carbs,
                fat = fat,
                calorieGoal = profile.targetCalories,
                proteinGoal = profile.proteinGoal,
                maintenanceCalories = profile.maintenanceCalories
            )
        )
    }.combine(chatFlow) { state, chat -> state.copy(chatMessages = chat) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), FitTrackUiState(profile = profileFlow.value))

    fun searchFoods(query: String): List<FoodCatalogItem> = FoodCatalog.search(query)

    fun calculateFood(item: FoodCatalogItem, grams: Int): CalculatedFood = FoodCatalog.calculate(item, grams)

    fun addCalculatedFood(calculatedFood: CalculatedFood, mealType: MealType) {
        if (calculatedFood.quantityGrams <= 0) return
        viewModelScope.launch {
            repository.addEntry(
                FoodEntry(
                    name = "${calculatedFood.item.name} (${calculatedFood.quantityGrams}g)",
                    mealType = mealType,
                    calories = calculatedFood.calories,
                    protein = calculatedFood.protein,
                    carbs = calculatedFood.carbs,
                    fat = calculatedFood.fat,
                    date = selectedDate.value
                )
            )
        }
    }

    fun deleteFood(entry: FoodEntry) = viewModelScope.launch { repository.deleteEntry(entry) }

    fun saveProfile(
        name: String,
        email: String,
        weightKg: Double,
        heightCm: Double,
        age: Int,
        gender: Gender,
        activityLevel: ActivityLevel,
        goal: FitnessGoal,
        goalWeightKg: Double
    ) {
        val profile = UserProfile(
            name = name.trim().ifBlank { "Athlete" },
            email = email.trim(),
            weightKg = weightKg,
            heightCm = heightCm,
            age = age,
            gender = gender,
            activityLevel = activityLevel,
            goal = goal,
            goalWeightKg = goalWeightKg,
            isComplete = true
        )
        userPreferences.saveProfile(profile)
        profileFlow.value = profile
    }

    fun logout() {
        userPreferences.clear()
        profileFlow.value = UserProfile()
    }

    fun askAi(question: String) {
        if (question.isBlank()) return
        val current = uiState.value
        val snapshot = FitTrackSnapshot(
            calories = current.calories,
            protein = current.protein,
            carbs = current.carbs,
            fat = current.fat,
            calorieGoal = current.calorieGoal,
            proteinGoal = current.proteinGoal,
            profile = current.profile
        )
        val answer = NutritionAdvisor.answerQuestion(question, snapshot)
        chatFlow.value = chatFlow.value + ChatMessage("You", question.trim(), true) + ChatMessage("AI Coach", answer, false)
    }
}

data class ChatMessage(
    val sender: String,
    val text: String,
    val fromUser: Boolean
)

data class FitTrackUiState(
    val date: String = LocalDate.now().toString(),
    val entries: List<FoodEntry> = emptyList(),
    val profile: UserProfile = UserProfile(),
    val calories: Int = 0,
    val protein: Int = 0,
    val carbs: Int = 0,
    val fat: Int = 0,
    val calorieGoal: Int = 2500,
    val proteinGoal: Int = 140,
    val aiTips: List<String> = emptyList(),
    val chatMessages: List<ChatMessage> = emptyList()
) {
    val remainingCalories: Int get() = calorieGoal - calories
    val calorieProgress: Float get() = (calories.toFloat() / calorieGoal).coerceIn(0f, 1f)
    val proteinProgress: Float get() = (protein.toFloat() / proteinGoal).coerceIn(0f, 1f)
    val maintenanceCalories: Int get() = profile.maintenanceCalories
    val bmi: Double get() = profile.bmi
    val dailyCalorieDifference: Int get() = calories - maintenanceCalories
    val estimatedWeeklyWeightChangeKg: Double get() = (dailyCalorieDifference * 7.0 / 7700.0)
    val trendText: String
        get() = when {
            calories == 0 -> "Log meals to see prediction"
            estimatedWeeklyWeightChangeKg > 0.05 -> "Estimated gain: +${String.format("%.2f", estimatedWeeklyWeightChangeKg)} kg/week"
            estimatedWeeklyWeightChangeKg < -0.05 -> "Estimated loss: ${String.format("%.2f", estimatedWeeklyWeightChangeKg)} kg/week"
            else -> "Likely maintaining weight"
        }
    val goalDistanceKg: Double get() = abs(profile.goalWeightKg - profile.weightKg)
    val targetSummary: String get() = "Maintenance ${maintenanceCalories} kcal • Target ${calorieGoal} kcal"
}

class FitTrackViewModelFactory(
    private val repository: FoodRepository,
    private val userPreferences: UserPreferences
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FitTrackViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FitTrackViewModel(repository, userPreferences) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
