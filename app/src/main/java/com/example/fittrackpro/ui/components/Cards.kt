package com.example.fittrackpro.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fittrackpro.data.FoodEntry

@Composable
fun SummaryCard(title: String, value: String, subtitle: String, progress: Float) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp)) {
        Column(Modifier.padding(18.dp)) {
            Text(title, fontSize = 14.sp, color = MaterialTheme.colorScheme.secondary)
            Spacer(Modifier.height(6.dp))
            Text(value, fontSize = 30.sp, fontWeight = FontWeight.Bold)
            Text(subtitle, fontSize = 13.sp)
            Spacer(Modifier.height(12.dp))
            LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth().height(8.dp))
        }
    }
}

@Composable
fun MacroRow(protein: Int, carbs: Int, fat: Int) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        MacroPill("Protein", "${protein}g", Modifier.weight(1f))
        MacroPill("Carbs", "${carbs}g", Modifier.weight(1f))
        MacroPill("Fat", "${fat}g", Modifier.weight(1f))
    }
}

@Composable
private fun MacroPill(label: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.padding(14.dp)) {
            Text(label, fontSize = 12.sp, color = MaterialTheme.colorScheme.secondary)
            Text(value, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        }
    }
}

@Composable
fun FoodItemCard(entry: FoodEntry, onDelete: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp)) {
        Row(Modifier.padding(14.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Column(Modifier.weight(1f)) {
                Text(entry.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(entry.mealType.label, color = MaterialTheme.colorScheme.secondary)
                Text("P ${entry.protein}g • C ${entry.carbs}g • F ${entry.fat}g", fontSize = 13.sp)
            }
            Column {
                Text("${entry.calories}", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text("kcal", fontSize = 12.sp)
                TextButton(onClick = onDelete) { Text("Delete") }
            }
        }
    }
}

@Composable
fun AiAdviceCard(tips: List<String>) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp)) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("AI Nutrition Coach", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text("Personalized suggestions based on today's intake", color = MaterialTheme.colorScheme.secondary, fontSize = 13.sp)
            tips.forEach { tip ->
                Text("• $tip", fontSize = 14.sp)
            }
        }
    }
}
