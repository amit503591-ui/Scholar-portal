package com.example.ui.screens

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.ScholarFeatureStore
import com.example.data.BilingualVocabCatalog

private data class DailySrsCard(val id: String, val tag: String, val frontEn: String, val frontHi: String, val backEn: String, val backHi: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SmartSrsDeckScreen(
    featureStore: ScholarFeatureStore,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("scholardesk_srs_v1", Context.MODE_PRIVATE) }
    val wrongs by featureStore.wrongAnswers.collectAsStateWithLifecycle()
    val highlights by featureStore.highlights.collectAsStateWithLifecycle()

    val deck = remember(wrongs, highlights) {
        buildList {
            wrongs.forEach { w -> add(DailySrsCard("w_${w.id}", "Mistake / गलती", w.questionEn, w.questionHi, w.explanationEn, w.explanationHi)) }
            highlights.forEach { h -> add(DailySrsCard("h_${h.id}", h.sourceTag, h.titleEn, h.titleEn, h.textEn, h.textHi)) }
            BilingualVocabCatalog.cards.take(25).forEach { v -> add(DailySrsCard("v_${v.id}", "Vocab / शब्दावली", v.frontEn, v.frontHi, v.meaningEn, v.meaningHi)) }
        }
    }

    var revisionTick by remember { mutableIntStateOf(0) }
    val now = System.currentTimeMillis()
    val dueCards = remember(deck, revisionTick) {
        deck.filter { card -> prefs.getLong("due_${card.id}", 0L) <= now }
    }
    var showAnswer by remember { mutableStateOf(false) }

    val gradeCard: (DailySrsCard, Int) -> Unit = { card, days ->
        val nextDue = System.currentTimeMillis() + days * 86_400_000L
        prefs.edit().putLong("due_${card.id}", nextDue).apply()
        showAnswer = false
        revisionTick++
        onShowMessage("Scheduled in $days day(s) / $days दिन बाद दोहराव")
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Smart SRS Daily Deck", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("दोहराव कार्ड • Due today / आज देय: ${dueCards.size}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("srs_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            val current = dueCards.firstOrNull()
            if (current == null) {
                Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("All caught up! / आज के सभी कार्ड पूर्ण!", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        OutlinedButton(onClick = { prefs.edit().clear().apply(); revisionTick++ }) {
                            Text("Reset Deck / डेक रीसेट करें")
                        }
                    }
                }
            } else {
                Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), modifier = Modifier.fillMaxWidth().weight(1f)) {
                    Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        AssistChip(onClick = {}, label = { Text(current.tag) })
                        Text(current.frontEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        if (current.frontHi.isNotBlank() && current.frontHi != current.frontEn) {
                            Text(current.frontHi, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        HorizontalDivider()
                        if (showAnswer) {
                            Text("Answer / उत्तर:", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            Text(current.backEn, style = MaterialTheme.typography.bodyMedium)
                            if (current.backHi.isNotBlank()) Text(current.backHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        } else {
                            Text("Tap 'Show Answer' to recall first / पहले याद करें फिर उत्तर देखें।", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
                if (!showAnswer) {
                    Button(onClick = { showAnswer = true }, modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 52.dp)) {
                        Text("Show Answer / उत्तर देखें")
                    }
                } else {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { gradeCard(current, 1) }, modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)) { Text("Hard (1d)\nकठिन") }
                        FilledTonalButton(onClick = { gradeCard(current, 3) }, modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)) { Text("Good (3d)\nठीक") }
                        Button(onClick = { gradeCard(current, 7) }, modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)) { Text("Easy (7d)\nसरल") }
                    }
                }
            }
        }
    }
}
