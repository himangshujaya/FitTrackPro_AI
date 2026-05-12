package com.example.fittrackpro.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fittrackpro.data.ActivityLevel
import com.example.fittrackpro.data.FitnessGoal
import com.example.fittrackpro.data.FoodCatalogItem
import com.example.fittrackpro.data.Gender
import com.example.fittrackpro.data.MealType
import com.example.fittrackpro.ui.screens.Accent
import com.example.fittrackpro.ui.screens.Accent2
import com.example.fittrackpro.ui.screens.Accent3
import com.example.fittrackpro.ui.screens.AddFoodScreen
import com.example.fittrackpro.ui.screens.AiCoachScreen
import com.example.fittrackpro.ui.screens.AiLogo
import com.example.fittrackpro.ui.screens.AnimatedRing
import com.example.fittrackpro.ui.screens.BgTop
import com.example.fittrackpro.ui.screens.BottomNav
import com.example.fittrackpro.ui.screens.CardLight
import com.example.fittrackpro.ui.screens.ChatBubble
import com.example.fittrackpro.ui.screens.ChoiceRow
import com.example.fittrackpro.ui.screens.DashboardScreen
import com.example.fittrackpro.ui.screens.FoodResult
import com.example.fittrackpro.ui.screens.GlassCard
import com.example.fittrackpro.ui.screens.GoalImpactCard
import com.example.fittrackpro.ui.screens.Good
import com.example.fittrackpro.ui.screens.MacroBar
import com.example.fittrackpro.ui.screens.MealDropdown
import com.example.fittrackpro.ui.screens.MovingAura
import com.example.fittrackpro.ui.screens.OnboardingScreen
import com.example.fittrackpro.ui.screens.ProTextField
import com.example.fittrackpro.ui.screens.ProTopBar
import com.example.fittrackpro.ui.screens.ProfileForm
import com.example.fittrackpro.ui.screens.ProfileOverlay
import com.example.fittrackpro.ui.screens.ProgressScreen
import com.example.fittrackpro.ui.screens.SmallStat
import com.example.fittrackpro.ui.screens.Warn
import com.example.fittrackpro.viewmodel.ChatMessage
import com.example.fittrackpro.viewmodel.FitTrackUiState
import com.example.fittrackpro.viewmodel.FitTrackViewModel
import com.example.fittrackpro.viewmodel.FitTrackViewModelFactory
import kotlin.math.roundToInt

private val BgTop = Color(0xFF060A18)
private val BgBottom = Color(0xFF101B35)
private val Card = Color(0xCC17213B)
private val CardLight = Color(0x332D79FF)
private val Accent = Color(0xFF7C5CFF)
private val Accent2 = Color(0xFF12D8FA)
private val Accent3 = Color(0xFFFF7AC8)
private val Good = Color(0xFF39E58C)
private val Warn = Color(0xFFFFC857)

private enum class Tab(val title: String, val icon: String) {
    Dashboard("Dashboard", "✦"),
    AddFood("Add", "+"),
    AiCoach("AI Coach", "✧"),
    Progress("Progress", "⌁")
}

@Composable
fun FitTrackApp(factory: FitTrackViewModelFactory) {
    val vm: FitTrackViewModel = viewModel(factory = factory)
    val state by vm.uiState.collectAsState()
    var selectedTab by remember { mutableStateOf(Tab.Dashboard) }
    var showProfile by remember { mutableStateOf(false) }

    if (!state.profile.isComplete) {
        OnboardingScreen(vm)
        return
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(BgTop, BgBottom)))
    ) {
        MovingAura()
        Column(Modifier.fillMaxSize().padding(16.dp)) {
            ProTopBar(state = state, onProfileClick = { showProfile = true })
            Spacer(Modifier.height(14.dp))
            Box(Modifier.weight(1f)) {
                when (selectedTab) {
                    Tab.Dashboard -> DashboardScreen(state, vm, goAdd = { selectedTab = Tab.AddFood })
                    Tab.AddFood -> AddFoodScreen(vm)
                    Tab.AiCoach -> AiCoachScreen(state, vm)
                    Tab.Progress -> ProgressScreen(state)
                }
            }
            BottomNav(selectedTab) { selectedTab = it }
        }
        if (showProfile) ProfileOverlay(state, vm, onClose = { showProfile = false })
    }
}

@Composable
private fun MovingAura() {
    val transition = rememberInfiniteTransition(label = "aura")
    val rotation by transition.animateFloat(
        0f, 360f,
        animationSpec = infiniteRepeatable(tween(12000, easing = FastOutSlowInEasing), RepeatMode.Restart),
        label = "rotation"
    )
    Canvas(Modifier.fillMaxSize().rotate(rotation)) {
        drawCircle(
            brush = Brush.radialGradient(listOf(Accent.copy(.35f), Color.Transparent)),
            radius = size.minDimension * .45f,
            center = Offset(size.width * .15f, size.height * .20f)
        )
        drawCircle(
            brush = Brush.radialGradient(listOf(Accent2.copy(.25f), Color.Transparent)),
            radius = size.minDimension * .40f,
            center = Offset(size.width * .85f, size.height * .72f)
        )
    }
}

@Composable
private fun ProTopBar(state: FitTrackUiState, onProfileClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "FitTrack AI Pro",
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.Black
            )

            Text(
                text = "${state.profile.goal.label} • ${state.targetSummary}",
                color = Color.White.copy(.65f),
                fontSize = 12.sp
            )
        }

        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(Brush.linearGradient(listOf(Accent, Accent3)))
                .border(1.dp, Color.White.copy(.35f), CircleShape)
                .clickable { onProfileClick() },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = state.profile.name.firstOrNull()?.uppercase() ?: "U",
                color = Color.White,
                fontWeight = FontWeight.Black,
                fontSize = 22.sp
            )
        }
    }
}

@Composable
private fun DashboardScreen(state: FitTrackUiState, vm: FitTrackViewModel, goAdd: () -> Unit) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            GlassCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AnimatedRing(progress = state.calorieProgress, label = "kcal", value = state.calories.toString())
                    Spacer(Modifier.width(16.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Today’s nutrition", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        Text("Remaining: ${state.remainingCalories} kcal", color = Color.White.copy(.65f))
                        Spacer(Modifier.height(10.dp))
                        MacroBar("Protein", state.protein, state.proteinGoal, Accent2)
                        MacroBar("Carbs", state.carbs, 280, Accent3)
                        MacroBar("Fat", state.fat, 80, Warn)
                    }
                }
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SmallStat("Calories", "${state.calories}/${state.calorieGoal}", "⚡", Modifier.weight(1f))
                SmallStat("Protein", "${state.protein}g", "◆", Modifier.weight(1f))
                SmallStat("Prediction", state.trendText.replace("Estimated ", ""), "⌁", Modifier.weight(1f))
            }
        }
        item {
            GlassCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AiLogo(44.dp)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Live AI suggestions", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("Updated from today’s calories, macros and goal", color = Color.White.copy(.55f), fontSize = 12.sp)
                    }
                }
                Spacer(Modifier.height(12.dp))
                state.aiTips.forEach { tip ->
                    Text("• $tip", color = Color.White.copy(.88f), fontSize = 14.sp, modifier = Modifier.padding(vertical = 3.dp))
                }
            }
        }
        item {
            Button(
                onClick = goAdd,
                colors = ButtonDefaults.buttonColors(containerColor = Accent),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth().height(54.dp)
            ) { Text("+ Add food with auto macro calculation", fontWeight = FontWeight.Bold) }
        }
        items(state.entries) { entry ->
            GlassCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(entry.name, color = Color.White, fontWeight = FontWeight.SemiBold)
                        Text("${entry.mealType.label} • ${entry.calories} kcal • P ${entry.protein}g C ${entry.carbs}g F ${entry.fat}g", color = Color.White.copy(.6f), fontSize = 12.sp)
                    }
                    Text("Delete", color = Accent3, modifier = Modifier.clickable { vm.deleteFood(entry) })
                }
            }
        }
    }
}

@Composable
private fun AddFoodScreen(vm: FitTrackViewModel) {
    var query by remember { mutableStateOf("") }
    var grams by remember { mutableStateOf("100") }
    var meal by remember { mutableStateOf(MealType.BREAKFAST) }
    var selected by remember { mutableStateOf<FoodCatalogItem?>(null) }
    val results = vm.searchFoods(query)
    val quantity = grams.toIntOrNull() ?: 0
    val calc = selected?.let { vm.calculateFood(it, quantity) }

    LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            GlassCard {
                Text("Smart food search", color = Color.White, fontWeight = FontWeight.Black, fontSize = 22.sp)
                Text("Type food, select item, enter grams. Macros calculate automatically.", color = Color.White.copy(.6f))
                Spacer(Modifier.height(12.dp))
                ProTextField(query, { query = it; selected = null }, "Search: chicken, rice, paneer, oats…")
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ProTextField(grams, { grams = it.filter(Char::isDigit).take(4) }, "Grams", Modifier.weight(1f), KeyboardType.Number)
                    MealDropdown(meal, { meal = it }, Modifier.weight(1f))
                }
            }
        }
        item {
            AnimatedVisibility(calc != null) {
                GlassCard {
                    Text("Auto calculated macros", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    if (calc != null) {
                        Text("${calc.item.name} • ${calc.quantityGrams}g", color = Color.White.copy(.65f))
                        Spacer(Modifier.height(10.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            SmallStat("kcal", calc.calories.toString(), "⚡", Modifier.weight(1f))
                            SmallStat("Protein", "${calc.protein}g", "◆", Modifier.weight(1f))
                            SmallStat("Carbs", "${calc.carbs}g", "◒", Modifier.weight(1f))
                            SmallStat("Fat", "${calc.fat}g", "●", Modifier.weight(1f))
                        }
                        Spacer(Modifier.height(12.dp))
                        Button(
                            onClick = { vm.addCalculatedFood(calc, meal); query = ""; selected = null },
                            modifier = Modifier.fillMaxWidth().height(52.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Good)
                        ) { Text("Add to diary", color = Color(0xFF05120A), fontWeight = FontWeight.Black) }
                    }
                }
            }
        }
        items(results) { food ->
            FoodResult(food, selected?.name == food.name) { selected = food; query = food.name }
        }
    }
}

@Composable
private fun FoodResult(food: FoodCatalogItem, active: Boolean, onClick: () -> Unit) {
    val border = if (active) Accent2 else Color.White.copy(.08f)
    GlassCard(modifier = Modifier.border(1.dp, border, RoundedCornerShape(24.dp)).clickable { onClick() }) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(42.dp).clip(CircleShape).background(Brush.linearGradient(listOf(Accent.copy(.7f), Accent2.copy(.7f)))), contentAlignment = Alignment.Center) {
                Text(food.name.take(1), color = Color.White, fontWeight = FontWeight.Black)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(food.name, color = Color.White, fontWeight = FontWeight.Bold)
                Text("per 100g: ${food.caloriesPer100g.roundToInt()} kcal • P ${food.proteinPer100g.roundToInt()}g C ${food.carbsPer100g.roundToInt()}g F ${food.fatPer100g.roundToInt()}g", color = Color.White.copy(.55f), fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun AiCoachScreen(state: FitTrackUiState, vm: FitTrackViewModel) {
    var question by remember { mutableStateOf("") }
    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxSize()) {
        item {
            GlassCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AiLogo(62.dp)
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text("AI Nutrition Coach", color = Color.White, fontWeight = FontWeight.Black, fontSize = 22.sp)
                        Text("Situation-aware answers based on today’s intake", color = Color.White.copy(.6f))
                    }
                }
            }
        }
        items(state.chatMessages) { msg -> ChatBubble(msg) }
        item {
            GlassCard {
                ProTextField(question, { question = it }, "Ask: How can I improve my diet?")
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Increase protein", "Weight loss", "Bulking", "Improve today").forEach { quick ->
                        Text(quick, color = Color.White, fontSize = 12.sp, modifier = Modifier.clip(RoundedCornerShape(50)).background(Color.White.copy(.08f)).clickable { question = quick }.padding(horizontal = 10.dp, vertical = 7.dp))
                    }
                }
                Spacer(Modifier.height(10.dp))
                Button(onClick = { vm.askAi(question); question = "" }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                    Text("Ask AI Coach")
                }
            }
        }
    }
}

@Composable
private fun ChatBubble(msg: ChatMessage) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = if (msg.fromUser) Arrangement.End else Arrangement.Start) {
        Box(
            Modifier
                .fillMaxWidth(.82f)
                .clip(RoundedCornerShape(22.dp))
                .background(if (msg.fromUser) Accent.copy(.85f) else Card)
                .border(1.dp, Color.White.copy(.08f), RoundedCornerShape(22.dp))
                .padding(14.dp)
        ) {
            Text(msg.text, color = Color.White, lineHeight = 20.sp)
        }
    }
}

@Composable
private fun ProgressScreen(state: FitTrackUiState) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            GlassCard {
                Text("Progress forecast", color = Color.White, fontWeight = FontWeight.Black, fontSize = 24.sp)
                Text(state.trendText, color = if (state.estimatedWeeklyWeightChangeKg < 0) Good else Warn, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(14.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    SmallStat("Current", "${state.profile.weightKg} kg", "H", Modifier.weight(1f))
                    SmallStat("Goal", "${state.profile.goalWeightKg} kg", "◎", Modifier.weight(1f))
                    SmallStat("BMI", String.format("%.1f", state.bmi), "⌁", Modifier.weight(1f))
                }
            }
        }
        item { GoalImpactCard(state) }
        item {
            GlassCard {
                Text("How prediction works", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("If daily intake is above maintenance, weight trends upward. If below maintenance, weight trends downward. Rough estimate uses 7700 kcal ≈ 1 kg body-weight change.", color = Color.White.copy(.7f), lineHeight = 20.sp)
            }
        }
    }
}

@Composable
private fun GoalImpactCard(state: FitTrackUiState) {
    val diff = state.dailyCalorieDifference
    val color = when {
        diff < -150 -> Good
        diff > 150 -> Warn
        else -> Accent2
    }
    GlassCard {
        Text("Maintenance vs today", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Spacer(Modifier.height(10.dp))
        MacroBar("Maintenance", state.calories, state.maintenanceCalories, color)
        Spacer(Modifier.height(8.dp))
        Text("Difference: ${if (diff > 0) "+" else ""}$diff kcal", color = color, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ProfileOverlay(state: FitTrackUiState, vm: FitTrackViewModel, onClose: () -> Unit) {
    Box(Modifier.fillMaxSize().background(Color.Black.copy(.72f)).clickable { onClose() }, contentAlignment = Alignment.Center) {
        var edit by remember { mutableStateOf(false) }
        Box(Modifier.padding(16.dp).clickable(enabled = false) {}) {
            GlassCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(58.dp).clip(CircleShape).background(Brush.linearGradient(listOf(Accent, Accent3))), contentAlignment = Alignment.Center) {
                        Text(
                            state.profile.name.firstOrNull()?.uppercase() ?: "U",
                            color = Color.White,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Black
                        )
                    }
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f)) {
                        Text(state.profile.name.ifBlank { "Himangshu" }, color = Color.White, fontWeight = FontWeight.Black, fontSize = 22.sp)
                        Text(state.profile.email.ifBlank { "local profile" }, color = Color.White.copy(.6f))
                    }
                    Text("✕", color = Color.White, fontSize = 22.sp, modifier = Modifier.clickable { onClose() })
                }
                Spacer(Modifier.height(16.dp))
                if (!edit) {
                    SmallStat("Weight", "${state.profile.weightKg} kg", "H", Modifier.fillMaxWidth())
                    Spacer(Modifier.height(8.dp))
                    SmallStat("Height", "${state.profile.heightCm} cm", "↕", Modifier.fillMaxWidth())
                    Spacer(Modifier.height(8.dp))
                    SmallStat("Goal", state.profile.goal.label, "◎", Modifier.fillMaxWidth())
                    Spacer(Modifier.height(14.dp))
                    Button(onClick = { edit = true }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Accent), shape = RoundedCornerShape(16.dp)) { Text("Edit profile") }
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = { vm.logout(); onClose() }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF4D6D)), shape = RoundedCornerShape(16.dp)) { Text("Log out") }
                } else {
                    ProfileForm(state, vm, onSaved = { edit = false })
                }
            }
        }
    }
}

@Composable
private fun OnboardingScreen(vm: FitTrackViewModel) {
    Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(BgTop, BgBottom))).padding(18.dp)) {
        MovingAura()
        LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp), modifier = Modifier.fillMaxSize()) {
            item {
                Spacer(Modifier.height(28.dp))
                AiLogo(82.dp)
                Spacer(Modifier.height(16.dp))
                Text("Welcome to FitTrack AI Pro", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Black)
                Text("Create your profile once. The app calculates maintenance calories and target macros automatically.", color = Color.White.copy(.65f))
            }
            item { ProfileForm(null, vm, onSaved = {}) }
        }
    }
}

@Composable
private fun ProfileForm(state: FitTrackUiState?, vm: FitTrackViewModel, onSaved: () -> Unit) {
    val p = state?.profile
    var name by remember { mutableStateOf(p?.name?.ifBlank { "Himangshu" } ?: "Himangshu") }
    var email by remember { mutableStateOf(p?.email ?: "") }
    var weight by remember { mutableStateOf((p?.weightKg ?: 70.0).toString()) }
    var height by remember { mutableStateOf((p?.heightCm ?: 170.0).toString()) }
    var age by remember { mutableStateOf((p?.age ?: 22).toString()) }
    var goalWeight by remember { mutableStateOf((p?.goalWeightKg ?: 70.0).toString()) }
    var gender by remember { mutableStateOf(p?.gender ?: Gender.MALE) }
    var activity by remember { mutableStateOf(p?.activityLevel ?: ActivityLevel.MODERATE) }
    var goal by remember { mutableStateOf(p?.goal ?: FitnessGoal.MAINTAIN) }

    ProTextField(name, { name = it }, "Name")
    Spacer(Modifier.height(8.dp))
    ProTextField(email, { email = it }, "Email")
    Spacer(Modifier.height(8.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        ProTextField(weight, { weight = it }, "Weight kg", Modifier.weight(1f), KeyboardType.Number)
        ProTextField(height, { height = it }, "Height cm", Modifier.weight(1f), KeyboardType.Number)
    }
    Spacer(Modifier.height(8.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        ProTextField(age, { age = it.filter(Char::isDigit) }, "Age", Modifier.weight(1f), KeyboardType.Number)
        ProTextField(goalWeight, { goalWeight = it }, "Goal kg", Modifier.weight(1f), KeyboardType.Number)
    }
    Spacer(Modifier.height(8.dp))
    ChoiceRow("Gender", Gender.entries.toList(), gender, { gender = it }) { it.label }
    ChoiceRow("Activity", ActivityLevel.entries.toList(), activity, { activity = it }) { it.label }
    ChoiceRow("Goal", FitnessGoal.entries.toList(), goal, { goal = it }) { it.label }
    Spacer(Modifier.height(12.dp))
    Button(
        onClick = {
            vm.saveProfile(
                name = name,
                email = email,
                weightKg = weight.toDoubleOrNull() ?: 70.0,
                heightCm = height.toDoubleOrNull() ?: 170.0,
                age = age.toIntOrNull() ?: 22,
                gender = gender,
                activityLevel = activity,
                goal = goal,
                goalWeightKg = goalWeight.toDoubleOrNull() ?: (weight.toDoubleOrNull() ?: 70.0)
            )
            onSaved()
        },
        modifier = Modifier.fillMaxWidth().height(52.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Accent)
    ) { Text("Save & continue", fontWeight = FontWeight.Bold) }
}

@Composable
private fun <T> ChoiceRow(title: String, values: List<T>, selected: T, onSelect: (T) -> Unit, label: (T) -> String) {
    Text(title, color = Color.White.copy(.7f), fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp, bottom = 6.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        values.take(4).forEach { value ->
            val active = value == selected
            Text(
                label(value),
                color = if (active) Color.White else Color.White.copy(.65f),
                fontSize = 11.sp,
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (active) Accent.copy(.75f) else Color.White.copy(.07f))
                    .clickable { onSelect(value) }
                    .padding(8.dp),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun BottomNav(selected: Tab, onSelect: (Tab) -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(Color.White.copy(.08f))
            .border(1.dp, Color.White.copy(.10f), RoundedCornerShape(28.dp))
            .padding(6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Tab.entries.forEach { tab ->
            val active = selected == tab
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(22.dp))
                    .background(if (active) Brush.linearGradient(listOf(Accent.copy(.85f), Accent2.copy(.55f))) else Brush.linearGradient(listOf(Color.Transparent, Color.Transparent)))
                    .clickable { onSelect(tab) }
                    .padding(vertical = 9.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (tab == Tab.AiCoach) AiLogo(26.dp) else Text(tab.icon, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Black)
                Text(tab.title, color = Color.White, fontSize = 10.sp, fontWeight = if (active) FontWeight.Bold else FontWeight.Normal)
            }
        }
    }
}

@Composable
private fun AiLogo(size: androidx.compose.ui.unit.Dp) {
    val transition = rememberInfiniteTransition(label = "ai")
    val scale by transition.animateFloat(.75f, 1.0f, infiniteRepeatable(tween(900), RepeatMode.Reverse), label = "pulse")
    Canvas(Modifier.size(size)) {
        val r = this.size.minDimension / 2
        drawCircle(Brush.radialGradient(listOf(Accent3.copy(.9f), Accent.copy(.55f), Accent2.copy(.4f))), radius = r * scale)
        drawArc(Color.White.copy(.85f), startAngle = 20f, sweepAngle = 100f, useCenter = false, topLeft = Offset(r*.55f, r*.55f), size = Size(r*1.0f, r*1.0f), style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))
        drawCircle(Color.White, radius = r*.10f, center = Offset(r*.72f, r*.76f))
        drawCircle(Color.White, radius = r*.10f, center = Offset(r*1.28f, r*1.24f))
        drawCircle(Color.White, radius = r*.07f, center = Offset(r*1.25f, r*.62f))
    }
}

@Composable
private fun AnimatedRing(progress: Float, label: String, value: String) {
    val animated by animateFloatAsState(progress, tween(900), label = "ring")
    Box(Modifier.size(118.dp), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            drawArc(Color.White.copy(.12f), -90f, 360f, false, style = Stroke(12.dp.toPx(), cap = StrokeCap.Round))
            drawArc(Brush.linearGradient(listOf(Accent2, Accent3)), -90f, 360f * animated, false, style = Stroke(12.dp.toPx(), cap = StrokeCap.Round))
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, color = Color.White, fontWeight = FontWeight.Black, fontSize = 22.sp)
            Text(label, color = Color.White.copy(.6f), fontSize = 12.sp)
        }
    }
}

@Composable
private fun MacroBar(name: String, value: Int, target: Int, color: Color) {
    val progress = (value.toFloat() / target.coerceAtLeast(1)).coerceIn(0f, 1f)
    Text("$name  $value/$target", color = Color.White.copy(.75f), fontSize = 12.sp)
    LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50)), color = color, trackColor = Color.White.copy(.09f))
}

@Composable
private fun SmallStat(title: String, value: String, icon: String, modifier: Modifier = Modifier) {
    Box(modifier.clip(RoundedCornerShape(20.dp)).background(Color.White.copy(.07f)).border(1.dp, Color.White.copy(.08f), RoundedCornerShape(20.dp)).padding(12.dp)) {
        Column {
            Text(icon, color = Accent2, fontSize = 18.sp, fontWeight = FontWeight.Black)
            Text(title, color = Color.White.copy(.55f), fontSize = 11.sp)
            Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp, maxLines = 2)
        }
    }
}

@Composable
private fun GlassCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(Brush.linearGradient(listOf(Card, CardLight)))
            .border(1.dp, Color.White.copy(.10f), RoundedCornerShape(28.dp))
            .padding(16.dp),
        content = content
    )
}

@Composable
private fun ProTextField(value: String, onValueChange: (String) -> Unit, label: String, modifier: Modifier = Modifier, keyboardType: KeyboardType = KeyboardType.Text) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, color = Color.White.copy(.65f)) },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        singleLine = true,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp)
    )
}

@Composable
private fun MealDropdown(meal: MealType, onMeal: (MealType) -> Unit, modifier: Modifier = Modifier) {
    var open by remember { mutableStateOf(false) }
    Box(modifier) {
        Box(Modifier.fillMaxWidth().height(56.dp).clip(RoundedCornerShape(18.dp)).border(1.dp, Color.White.copy(.35f), RoundedCornerShape(18.dp)).clickable { open = true }.padding(16.dp), contentAlignment = Alignment.CenterStart) {
            Text(meal.label, color = Color.White)
        }
        DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
            MealType.entries.forEach { item ->
                DropdownMenuItem(text = { Text(item.label) }, onClick = { onMeal(item); open = false })
            }
        }
    }
}
