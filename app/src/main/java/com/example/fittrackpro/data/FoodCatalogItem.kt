package com.example.fittrackpro.data

import kotlin.math.roundToInt

data class FoodCatalogItem(
    val name: String,
    val aliases: List<String> = emptyList(),
    val caloriesPer100g: Double,
    val proteinPer100g: Double,
    val carbsPer100g: Double,
    val fatPer100g: Double
)

data class CalculatedFood(
    val item: FoodCatalogItem,
    val quantityGrams: Int,
    val calories: Int,
    val protein: Int,
    val carbs: Int,
    val fat: Int
)

object FoodCatalog {
    val foods = listOf(
        FoodCatalogItem("Chicken Breast", listOf("chicken", "boiled chicken", "grilled chicken"), 165.0, 31.0, 0.0, 3.6),
        FoodCatalogItem("Cooked Rice", listOf("rice", "white rice", "chawal"), 130.0, 2.7, 28.0, 0.3),
        FoodCatalogItem("Egg", listOf("egg", "boiled egg", "whole egg"), 155.0, 13.0, 1.1, 11.0),
        FoodCatalogItem("Egg White", listOf("egg white", "anda white"), 52.0, 11.0, 0.7, 0.2),
        FoodCatalogItem("Oats", listOf("oats", "rolled oats", "protein oats"), 389.0, 16.9, 66.3, 6.9),
        FoodCatalogItem("Banana", listOf("banana", "kela"), 89.0, 1.1, 22.8, 0.3),
        FoodCatalogItem("Paneer", listOf("paneer", "cottage cheese"), 265.0, 18.3, 1.2, 20.8),
        FoodCatalogItem("Low Fat Paneer", listOf("low fat paneer"), 180.0, 22.0, 3.0, 8.0),
        FoodCatalogItem("Curd", listOf("curd", "yogurt", "dahi"), 61.0, 3.5, 4.7, 3.3),
        FoodCatalogItem("Greek Yogurt", listOf("greek yogurt", "hung curd"), 73.0, 10.0, 3.9, 1.9),
        FoodCatalogItem("Roti", listOf("roti", "chapati"), 297.0, 9.8, 46.0, 7.5),
        FoodCatalogItem("Dal", listOf("dal", "lentils"), 116.0, 9.0, 20.0, 0.4),
        FoodCatalogItem("Rajma", listOf("rajma", "kidney beans"), 127.0, 8.7, 22.8, 0.5),
        FoodCatalogItem("Chickpeas", listOf("chole", "chickpeas", "chana"), 164.0, 8.9, 27.4, 2.6),
        FoodCatalogItem("Soy Chunks", listOf("soybean", "soya chunks", "soy chunks"), 345.0, 52.0, 33.0, 0.5),
        FoodCatalogItem("Tofu", listOf("tofu"), 76.0, 8.0, 1.9, 4.8),
        FoodCatalogItem("Sattu", listOf("sattu"), 413.0, 22.4, 58.0, 5.2),
        FoodCatalogItem("Milk", listOf("milk", "doodh"), 60.0, 3.2, 4.8, 3.3),
        FoodCatalogItem("Apple", listOf("apple"), 52.0, 0.3, 14.0, 0.2),
        FoodCatalogItem("Orange", listOf("orange", "santra"), 47.0, 0.9, 12.0, 0.1),
        FoodCatalogItem("Peanut Butter", listOf("peanut butter"), 588.0, 25.0, 20.0, 50.0),
        FoodCatalogItem("Whey Protein", listOf("whey", "protein powder"), 400.0, 80.0, 8.0, 6.0),
        FoodCatalogItem("Potato", listOf("potato", "boiled potato"), 87.0, 1.9, 20.0, 0.1),
        FoodCatalogItem("Sweet Potato", listOf("sweet potato", "shakarkandi"), 86.0, 1.6, 20.0, 0.1),
        FoodCatalogItem("Fish", listOf("fish", "rohu", "salmon"), 206.0, 22.0, 0.0, 12.0),
        FoodCatalogItem("Mutton", listOf("mutton", "goat meat"), 294.0, 25.0, 0.0, 21.0),
        FoodCatalogItem("Bread", listOf("bread", "brown bread"), 265.0, 9.0, 49.0, 3.2),
        FoodCatalogItem("Cheese", listOf("cheese"), 402.0, 25.0, 1.3, 33.0),
        FoodCatalogItem("Butter", listOf("butter"), 717.0, 0.9, 0.1, 81.0),
        FoodCatalogItem("Almonds", listOf("almonds", "badam"), 579.0, 21.0, 22.0, 50.0),
        FoodCatalogItem("Walnuts", listOf("walnuts", "akhrot"), 654.0, 15.0, 14.0, 65.0),
        FoodCatalogItem("Pasta", listOf("pasta"), 131.0, 5.0, 25.0, 1.1),
        FoodCatalogItem("Noodles", listOf("noodles", "maggi"), 138.0, 4.5, 25.0, 2.1),
        FoodCatalogItem("Coffee", listOf("coffee", "black coffee"), 2.0, 0.1, 0.0, 0.0),
        FoodCatalogItem("Tea", listOf("tea", "chai without sugar"), 35.0, 1.0, 4.0, 1.5),
        FoodCatalogItem("Olive Oil", listOf("oil", "olive oil"), 884.0, 0.0, 0.0, 100.0),
        FoodCatalogItem("Brown Rice", listOf("brown rice"), 111.0, 2.6, 23.0, 0.9),
        FoodCatalogItem("Quinoa", listOf("quinoa"), 120.0, 4.4, 21.3, 1.9),
        FoodCatalogItem("Poha", listOf("poha", "flattened rice"), 130.0, 2.6, 27.0, 1.0),
        FoodCatalogItem("Upma", listOf("upma"), 120.0, 3.0, 20.0, 3.0),
        FoodCatalogItem("Idli", listOf("idli"), 128.0, 4.0, 26.0, 0.7),
        FoodCatalogItem("Dosa", listOf("dosa"), 168.0, 4.0, 29.0, 4.0),
        FoodCatalogItem("Sprouts", listOf("sprouts", "moong sprouts"), 30.0, 3.0, 6.0, 0.2),
        FoodCatalogItem("Avocado", listOf("avocado"), 160.0, 2.0, 8.5, 14.7),
        FoodCatalogItem("Broccoli", listOf("broccoli"), 34.0, 2.8, 7.0, 0.4),
        FoodCatalogItem("Spinach", listOf("spinach", "palak"), 23.0, 2.9, 3.6, 0.4),
        FoodCatalogItem("Cucumber", listOf("cucumber", "kheera"), 15.0, 0.7, 3.6, 0.1),
        FoodCatalogItem("Tomato", listOf("tomato"), 18.0, 0.9, 3.9, 0.2),
        FoodCatalogItem("Onion", listOf("onion"), 40.0, 1.1, 9.3, 0.1),
        FoodCatalogItem("Chicken Curry", listOf("chicken curry"), 190.0, 24.0, 3.0, 9.0),
        FoodCatalogItem("Biryani", listOf("biryani", "chicken biryani"), 170.0, 8.0, 22.0, 6.0),
        FoodCatalogItem("Khichdi", listOf("khichdi"), 110.0, 4.0, 20.0, 2.0),
        FoodCatalogItem("Peanuts", listOf("peanut", "moongfali"), 567.0, 26.0, 16.0, 49.0),
        FoodCatalogItem("Cashews", listOf("cashew", "kaju"), 553.0, 18.0, 30.0, 44.0),
        FoodCatalogItem("Dates", listOf("dates", "khajur"), 282.0, 2.5, 75.0, 0.4),
        FoodCatalogItem("Honey", listOf("honey"), 304.0, 0.3, 82.0, 0.0),
        FoodCatalogItem("Sugar", listOf("sugar"), 387.0, 0.0, 100.0, 0.0),
        FoodCatalogItem("Dark Chocolate", listOf("dark chocolate"), 546.0, 4.9, 61.0, 31.0),
        FoodCatalogItem("Protein Bar", listOf("protein bar"), 350.0, 30.0, 35.0, 10.0),
        FoodCatalogItem("Lassi", listOf("lassi"), 75.0, 3.0, 12.0, 2.0),
        FoodCatalogItem("Coconut Water", listOf("coconut water"), 19.0, 0.7, 3.7, 0.2)
    )

    fun search(query: String): List<FoodCatalogItem> {
        val clean = query.trim().lowercase()
        if (clean.isBlank()) return foods.take(10)
        return foods.filter { food ->
            food.name.lowercase().contains(clean) || food.aliases.any { it.contains(clean) || clean.contains(it) }
        }.take(10)
    }

    fun calculate(item: FoodCatalogItem, grams: Int): CalculatedFood {
        val multiplier = grams / 100.0
        return CalculatedFood(
            item = item,
            quantityGrams = grams,
            calories = (item.caloriesPer100g * multiplier).roundToInt(),
            protein = (item.proteinPer100g * multiplier).roundToInt(),
            carbs = (item.carbsPer100g * multiplier).roundToInt(),
            fat = (item.fatPer100g * multiplier).roundToInt()
        )
    }
}
