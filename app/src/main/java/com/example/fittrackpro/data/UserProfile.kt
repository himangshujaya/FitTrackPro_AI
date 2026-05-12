package com.example.fittrackpro.data

import kotlin.math.roundToInt

enum class Gender(val label: String) { MALE("Male"), FEMALE("Female") }
enum class FitnessGoal(val label: String) { WEIGHT_LOSS("Weight Loss"), MAINTAIN("Maintain"), WEIGHT_GAIN("Weight Gain") }

enum class ActivityLevel(val label: String, val factor: Double) {
    SEDENTARY("Low activity", 1.2),
    LIGHT("Light exercise", 1.375),
    MODERATE("Gym 3-5 days", 1.55),
    ACTIVE("Hard training", 1.725)
}

data class UserProfile(
    val name: String = "",
    val email: String = "",
    val weightKg: Double = 70.0,
    val heightCm: Double = 170.0,
    val age: Int = 22,
    val gender: Gender = Gender.MALE,
    val activityLevel: ActivityLevel = ActivityLevel.MODERATE,
    val goal: FitnessGoal = FitnessGoal.MAINTAIN,
    val goalWeightKg: Double = 70.0,
    val isComplete: Boolean = false
) {
    val bmr: Int
        get() {
            val base = 10 * weightKg + 6.25 * heightCm - 5 * age
            val genderValue = if (gender == Gender.MALE) 5 else -161
            return (base + genderValue).roundToInt()
        }

    val maintenanceCalories: Int get() = (bmr * activityLevel.factor).roundToInt()

    val targetCalories: Int
        get() = when (goal) {
            FitnessGoal.WEIGHT_LOSS -> maintenanceCalories - 400
            FitnessGoal.MAINTAIN -> maintenanceCalories
            FitnessGoal.WEIGHT_GAIN -> maintenanceCalories + 300
        }.coerceAtLeast(1300)

    val proteinGoal: Int get() = (weightKg * 1.8).roundToInt()

    val bmi: Double get() = weightKg / ((heightCm / 100.0) * (heightCm / 100.0))
}
