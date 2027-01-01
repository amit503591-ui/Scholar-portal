package com.example.ui.screens

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudyCountdownPlannerScreen(onBack: () -> Unit, onShowMessage: (String) -> Unit) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("scholardesk_planner_v1", Context.MODE_PRIVATE) }
    var targetExam by remember { mutableStateOf(prefs.getString("exam", "RSSB CET 2026") ?: "RSSB CET 2026") }
    var daysLeftStr by remember { mutableStateOf(prefs.getInt("days", 45).toString()) }
    val units = remember {
        listOf(
            "raj_hist" to "Rajasthan History & Culture / राजस्थान इतिहास व संस्कृति",
            "raj_dist" to "41 Districts & Fact Bank / 41 जिले व तथ्य कोष",
            "india_gk" to "India Static GK / भारत स्टैटिक जीके",
            "science" to "General Science (Phy/Chem/Bio) / सामान्य विज्ञान",
            "computer" to "General Computer & MS Office / कंप्यूटर ज्ञान",
            "maths" to "Quantitative Aptitude & Reasoning / गणित व तर्कशक्ति",
            "grammar" to "Hindi & English Grammar + Letters / हिंदी व अंग्रेज़ी",
            "ca" to "Current Affairs & The Hindu / समसामयिकी",
            "mocks" to "Full-Length & Custom Mocks / पूर्ण मॉक टेस्ट"
        )
    }
    var doneSet by remember {
        mutableStateOf(prefs.getStringSet("done_units", emptySet())?.toSet() ?: emptySet())
    }
    val daysLeft = daysLeftStr.toIntOrNull()?.coerceAtLeast(1) ?: 1
    val remainingUnits = units.count { it.first !in doneSet }
    val unitsPerWeek = ((remainingUnits.toFloat() / daysLeft.toFloat()) * 7f)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Study Countdown Planner", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("परीक्षा समय-सारणी व लक्ष्य • Bilingual", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("planner_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                OutlinedTextField(value = targetExam, onValueChange = { targetExam = it; prefs.edit().putString("exam", it).apply() }, label = { Text("Target Exam / लक्ष्य परीक्षा") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(value = daysLeftStr, onValueChange = { daysLeftStr = it.filter(Char::isDigit); prefs.edit().putInt("days", daysLeftStr.toIntOrNull() ?: 30).apply() }, label = { Text("Days Remaining / शेष दिन") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            }
            item {
                Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("$targetExam • $daysLeft Days Left / $daysLeft दिन शेष", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text("Remaining Units / शेष इकाइयाँ: $remainingUnits / ${units.size}", style = MaterialTheme.typography.bodySmall)
                        Text("Recommended Pace / आवश्यक गति: %.1f units/week".format(unitsPerWeek), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    }
                }
            }
            items(units, key = { it.first }) { (id, label) ->
                val checked = id in doneSet
                Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)), modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = checked, onCheckedChange = {
                            val next = if (checked) doneSet - id else doneSet + id
                            doneSet = next
                            prefs.edit().putStringSet("done_units", next).apply()
                            onShowMessage(if (!checked) "Unit marked done / पूर्ण!" else "Reopened / पुनः सक्रिय")
                        })
                        Text(label, style = MaterialTheme.typography.bodySmall, fontWeight = if (checked) FontWeight.Normal else FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}
