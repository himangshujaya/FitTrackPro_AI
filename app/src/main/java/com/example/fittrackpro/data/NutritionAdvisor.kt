package com.example.fittrackpro.data

import kotlin.math.abs

data class FitTrackSnapshot(
    val calories: Int,
    val protein: Int,
    val carbs: Int,
    val fat: Int,
    val calorieGoal: Int,
    val proteinGoal: Int,
    val profile: UserProfile
)

object NutritionAdvisor {
    fun analyze(
        calories: Int,
        protein: Int,
        carbs: Int,
        fat: Int,
        calorieGoal: Int,
        proteinGoal: Int,
        maintenanceCalories: Int
    ): List<String> {
        val tips = mutableListOf<String>()
        val proteinGap = proteinGoal - protein
        val calorieGap = calorieGoal - calories

        when {
            calories == 0 -> tips += "Start by logging your first meal. I’ll adapt suggestions as your day fills up."
            calorieGap > 500 -> tips += "You still have $calorieGap kcal left. Add a balanced meal with protein + carbs."
            calorieGap in 1..500 -> tips += "You are close to your calorie target. Keep the next snack light and protein-focused."
            calorieGap < -250 -> tips += "You crossed your target by ${abs(calorieGap)} kcal. Reduce oils, sweets, or extra snacks tomorrow."
            else -> tips += "Great calorie control today. Your intake is close to target."
        }

        when {
            proteinGap > 45 -> tips += "Protein is low by ${proteinGap}g. Add chicken, eggs, paneer, tofu, dal, soy chunks, or whey."
            proteinGap > 15 -> tips += "You need around ${proteinGap}g more protein. One protein-rich snack can fix this."
            else -> tips += "Protein target is looking strong. Keep meals consistent."
        }

        if (fat > 90) tips += "Fat intake is high. Watch peanut butter, cheese, butter, fried foods, and excess oil."
        if (calories > maintenanceCalories + 250) tips += "Today is a surplus day, so weight gain is likely if this repeats."
        if (calories in 1 until maintenanceCalories - 350) tips += "Today is a deficit day, so weight loss is likely if repeated consistently."

        return tips.distinct().take(4)
    }

    fun answerQuestion(question: String, snapshot: FitTrackSnapshot): String {
        val q = question.lowercase()
        val profile = snapshot.profile
        val calorieGap = snapshot.calorieGoal - snapshot.calories
        val proteinGap = snapshot.proteinGoal - snapshot.protein
        val surplus = snapshot.calories - profile.maintenanceCalories

        return when {
            q.contains("protein") || q.contains("muscle") -> {
                val foods = listOf("chicken breast", "eggs", "soy chunks", "paneer", "tofu", "dal", "whey", "Greek yogurt").shuffled().take(4)
                if (proteinGap > 0) {
                    "You are short by about ${proteinGap}g protein today. Best move: add ${foods.joinToString(", ")}. Try to keep protein spread across 3–4 meals instead of only one meal."
                } else {
                    "Protein is already on track today. Now improve meal quality: keep fiber high, add vegetables, and avoid adding unnecessary fats just to increase calories."
                }
            }

            q.contains("weight loss") || q.contains("cut") || q.contains("fat loss") || q.contains("lose") -> {
                when {
                    surplus > 150 -> "For weight loss, today is not ideal because you are about ${surplus} kcal above maintenance. Tomorrow, reduce oil, sweets, fried foods, and keep protein high."
                    calorieGap > 700 -> "You are in a big deficit right now. For sustainable fat loss, avoid going too low; add a high-protein meal if you feel weak or hungry."
                    else -> "Your current intake is close to a good cutting range. Maintain a 300–500 kcal deficit, hit protein, and track your weekly average weight."
                }
            }

            q.contains("weight gain") || q.contains("bulk") || q.contains("gain") -> {
                if (surplus < 150) {
                    "For lean weight gain, increase calories by 250–350 above maintenance. Add rice, oats, milk, banana, peanut butter, paneer, or extra roti with protein."
                } else {
                    "You are already in a surplus. Keep it controlled so you gain muscle without too much fat. Aim for slow gain: about 0.25–0.5 kg per week."
                }
            }

            q.contains("carb") || q.contains("energy") || q.contains("workout") -> {
                "For gym energy, place carbs around workout time. Good options: banana, rice, oats, potato, roti, or bread. Keep protein steady and avoid heavy fats just before training."
            }

            q.contains("fat") || q.contains("oil") -> {
                "Fat is important, but easy to overeat. Control butter, cheese, peanut butter, fried food, and cooking oil. Prefer measured portions instead of guessing."
            }

            q.contains("improve") || q.contains("better") || q.contains("suggest") -> {
                val focus = when {
                    proteinGap > 25 -> "increase protein first"
                    snapshot.calories > snapshot.calorieGoal + 200 -> "reduce calorie-dense foods"
                    snapshot.calories < snapshot.calorieGoal - 600 -> "avoid under-eating too much"
                    else -> "keep consistency and improve food quality"
                }
                "Based on today’s intake, your main improvement is to $focus. Add vegetables/fiber, keep water intake high, and make your last meal match your remaining calories."
            }

            else -> {
                val options = listOf(
                    "Looking at your day: ${snapshot.calories}/${snapshot.calorieGoal} kcal and ${snapshot.protein}/${snapshot.proteinGoal}g protein. The best next meal should be chosen based on the remaining gap.",
                    "Your nutrition strategy should match your goal: ${profile.goal.label}. Keep calories near target and protein near ${snapshot.proteinGoal}g.",
                    "Small improvement: log meals consistently for 7 days. Weekly averages matter more than one perfect day."
                )
                options[(question.length + snapshot.calories + snapshot.protein) % options.size]
            }
        }
    }
}
