package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.math.abs
import kotlin.math.pow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MathFormulaSolverScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    val topics = listOf("Percentage / प्रतिशत", "SI & CI / ब्याज", "Profit–Loss / लाभ-हानि", "Clock Angle / घड़ी", "Time–Work / समय-कार्य")
    var selected by remember { mutableIntStateOf(0) }
    var aText by remember { mutableStateOf("1000") }
    var bText by remember { mutableStateOf("10") }
    var cText by remember { mutableStateOf("2") }

    val a = aText.toDoubleOrNull() ?: 0.0
    val b = bText.toDoubleOrNull() ?: 0.0
    val c = cText.toDoubleOrNull() ?: 1.0

    val (formulaEn, formulaHi, stepEn, stepHi) = when (selected) {
        0 -> {
            val res = (a * b) / 100.0
            listOf(
                "Value = (Total × Rate%) / 100",
                "मान = (कुल संख्या × दर%) / 100",
                "($a × $b%) / 100 = %.2f  |  +%% = %.2f  |  −%% = %.2f".format(res, a + res, a - res),
                "प्रतिशत मान = %.2f  |  जोड़ने पर = %.2f  |  घटाने पर = %.2f".format(res, a + res, a - res)
            )
        }
        1 -> {
            val si = (a * b * c) / 100.0
            val ci = a * (1.0 + b / 100.0).pow(c) - a
            listOf(
                "SI = (P×R×T)/100  |  CI = P(1+R/100)^T − P",
                "साधारण ब्याज = (मू×द×स)/100  |  चक्रवृद्धि = मिश्रधन − मूलधन",
                "SI = ₹%.2f | CI = ₹%.2f | Diff (CI−SI) = ₹%.2f".format(si, ci, ci - si),
                "सा. ब्याज = ₹%.2f | च. ब्याज = ₹%.2f | अंतर = ₹%.2f".format(si, ci, ci - si)
            )
        }
        2 -> {
            val diff = b - a
            val pct = if (a != 0.0) (diff / a) * 100.0 else 0.0
            val kind = if (diff >= 0) "Profit / लाभ" else "Loss / हानि"
            listOf(
                "Profit% = ((SP − CP) / CP) × 100",
                "लाभ/हानि% = ((विक्रय − क्रय) / क्रय) × 100",
                "$kind = ₹%.2f  |  %.2f%%".format(abs(diff), abs(pct)),
                "CP = ₹$a, SP = ₹$b → $kind = %.2f%%".format(abs(pct))
            )
        }
        3 -> {
            val angleRaw = abs(30.0 * a - 5.5 * b) % 360.0
            val angle = if (angleRaw > 180.0) 360.0 - angleRaw else angleRaw
            listOf(
                "Angle θ = |30H − 5.5M| (use smaller of θ, 360−θ)",
                "कोण θ = |30×घंटा − 5.5×मिनट|",
                "At %02d:%02d → θ = %.2f° (Reflex: %.2f°)".format(a.toInt(), b.toInt(), angle, 360.0 - angle),
                "%02d:%02d बजे दोनों सुइयों के बीच छोटा कोण = %.2f°".format(a.toInt(), b.toInt(), angle)
            )
        }
        else -> {
            val days = if (a > 0 && b > 0) (a * b) / (a + b) else 0.0
            listOf(
                "Together = (A × B) / (A + B)",
                "दोनों मिलकर = (A × B) / (A + B)",
                "A ($a d) + B ($b d) → Together = %.2f days".format(days),
                "दोनों मिलकर कार्य पूरा करेंगे = %.2f दिन में".format(days)
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Math Formula & Step Solver", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("गणित सूत्र व त्वरित हल • Bilingual", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("math_solver_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    topics.forEachIndexed { idx, label ->
                        FilterChip(selected = selected == idx, onClick = {
                            selected = idx
                            when (idx) {
                                2 -> { aText = "500"; bText = "600" }
                                3 -> { aText = "3"; bText = "30" }
                                4 -> { aText = "10"; bText = "15" }
                                else -> { aText = "1000"; bText = "10"; cText = "2" }
                            }
                        }, label = { Text(label) }, modifier = Modifier.defaultMinSize(minHeight = 48.dp))
                    }
                }
            }
            item {
                val (lA, lB, lC) = when (selected) {
                    0 -> Triple("Base Value / मूल संख्या", "Rate % / प्रतिशत दर", "")
                    1 -> Triple("Principal (₹) / मूलधन", "Rate % / दर", "Time (yrs) / समय")
                    2 -> Triple("Cost Price (CP) / क्रय मूल्य", "Selling Price (SP) / विक्रय मूल्य", "")
                    3 -> Triple("Hour (H) / घंटा", "Minute (M) / मिनट", "")
                    else -> Triple("A's Days / A के दिन", "B's Days / B के दिन", "")
                }
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = aText, onValueChange = { aText = it }, label = { Text(lA) }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = bText, onValueChange = { bText = it }, label = { Text(lB) }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    if (lC.isNotEmpty()) {
                        OutlinedTextField(value = cText, onValueChange = { cText = it }, label = { Text(lC) }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    }
                }
            }
            item {
                Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f), border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Formula / सूत्र", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Text(formulaEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        Text(formulaHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        HorizontalDivider()
                        Text("Step-by-Step Result / चरणबद्ध उत्तर", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.tertiary)
                        Text(stepEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(stepHi, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}
