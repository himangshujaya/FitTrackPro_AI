package com.example.fittrackpro.data

import android.content.Context

class UserPreferences(context: Context) {
    private val prefs = context.getSharedPreferences("fittrack_user", Context.MODE_PRIVATE)

    fun loadProfile(): UserProfile {
        val complete = prefs.getBoolean("isComplete", false)
        return UserProfile(
            name = prefs.getString("name", "") ?: "",
            email = prefs.getString("email", "") ?: "",
            weightKg = prefs.getFloat("weightKg", 70f).toDouble(),
            heightCm = prefs.getFloat("heightCm", 170f).toDouble(),
            age = prefs.getInt("age", 22),
            gender = runCatching { Gender.valueOf(prefs.getString("gender", Gender.MALE.name) ?: Gender.MALE.name) }.getOrDefault(Gender.MALE),
            activityLevel = runCatching { ActivityLevel.valueOf(prefs.getString("activity", ActivityLevel.MODERATE.name) ?: ActivityLevel.MODERATE.name) }.getOrDefault(ActivityLevel.MODERATE),
            goal = runCatching { FitnessGoal.valueOf(prefs.getString("goal", FitnessGoal.MAINTAIN.name) ?: FitnessGoal.MAINTAIN.name) }.getOrDefault(FitnessGoal.MAINTAIN),
            goalWeightKg = prefs.getFloat("goalWeightKg", 70f).toDouble(),
            isComplete = complete
        )
    }

    fun saveProfile(profile: UserProfile) {
        prefs.edit()
            .putString("name", profile.name)
            .putString("email", profile.email)
            .putFloat("weightKg", profile.weightKg.toFloat())
            .putFloat("heightCm", profile.heightCm.toFloat())
            .putInt("age", profile.age)
            .putString("gender", profile.gender.name)
            .putString("activity", profile.activityLevel.name)
            .putString("goal", profile.goal.name)
            .putFloat("goalWeightKg", profile.goalWeightKg.toFloat())
            .putBoolean("isComplete", profile.isComplete)
            .apply()
    }

    fun clear() = prefs.edit().clear().apply()
}
