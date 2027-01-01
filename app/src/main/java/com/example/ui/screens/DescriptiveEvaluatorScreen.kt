package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DescriptiveEvaluatorScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    val prompts = listOf(
        "Digital India & Rural Growth / डिजिटल इंडिया व ग्रामीण विकास" to listOf("digital", "upi", "bharatnet", "ग्रामीण", "इंटरनेट"),
        "Water Conservation in Rajasthan / राजस्थान में जल संरक्षण" to listOf("water", "stepwell", "rain", "जल", "बावड़ी", "संरक्षण"),
        "AI in Public Administration / लोक प्रशासन में एआई" to listOf("ai", "efficiency", "privacy", "प्रशासन", "गोपनीयता")
    )
    var promptIdx by remember { mutableIntStateOf(0) }
    var draft by remember { mutableStateOf("") }
    var evaluated by remember { mutableStateOf(false) }

    val words = remember(draft) { draft.trim().split(Regex("\\s+")).count { it.isNotBlank() } }
    val targetWords = 150
    val keywords = prompts[promptIdx].second
    val matchedKeys = remember(draft, promptIdx) {
        keywords.count { draft.lowercase().contains(it.lowercase()) }
    }
    val rubricScore = remember(words, matchedKeys) {
        val lenScore = (words.coerceAtMost(targetWords) * 50) / targetWords
        val kwScore = (matchedKeys * 50) / keywords.size.coerceAtLeast(1)
        (lenScore + kwScore).coerceIn(0, 100)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Descriptive Evaluator", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("निबंध व संक्षेपण मूल्यांकन • EN + हिंदी", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("desc_eval_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                prompts.forEachIndexed { idx, _ ->
                    FilterChip(selected = promptIdx == idx, onClick = { promptIdx = idx; evaluated = false }, label = { Text("Topic ${idx + 1}") }, modifier = Modifier.defaultMinSize(minHeight = 48.dp))
                }
            }
            Text(prompts[promptIdx].first, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Text("Target: ~$targetWords words • Keywords / मुख्य शब्द: ${keywords.joinToString(", ")}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            OutlinedTextField(
                value = draft,
                onValueChange = { draft = it; evaluated = false },
                placeholder = { Text("Write your essay, précis, or letter in English or हिंदी...") },
                minLines = 6,
                modifier = Modifier.fillMaxWidth().weight(1f)
            )
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Words / शब्द: $words / $targetWords", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                Text("Keywords matched / शब्द मिलान: $matchedKeys/${keywords.size}", style = MaterialTheme.typography.labelMedium)
            }
            Button(
                onClick = { evaluated = true },
                modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 52.dp).testTag("eval_essay_btn")
            ) { Text("Score Draft / उत्तर मूल्यांकन करें") }
            if (evaluated) {
                Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f), border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Estimated Rubric Score / अनुमानित स्कोर: $rubricScore / 100", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(
                            if (words < 80) "Expand body arguments and add a crisp conclusion. / मुख्य बिंदु और निष्कर्ष विस्तार से लिखें।"
                            else "Good length! Verify intro, 2–3 structured points, data, and balanced conclusion. / अच्छा विस्तार! भूमिका, मुख्य बिंदु व संतुलित निष्कर्ष जांचें।",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}
