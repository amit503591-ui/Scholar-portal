package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.ScholarFeatureStore
import com.example.core.WrongAnswerRecord
import com.example.data.ScholarAdvancedCatalogs

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OfficialLetterLabScreen(
    featureStore: ScholarFeatureStore,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    var tab by remember { mutableIntStateOf(0) }
    val picks = remember { mutableStateMapOf<String, Int>() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Official Letter Lab", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("शासकीय पत्र लेखन प्रारूप व प्रश्न • Bilingual", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("letter_lab_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryTabRow(selectedTabIndex = tab) {
                Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text("Templates / प्रारूप (7)") })
                Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text("Practice / अभ्यास (${ScholarAdvancedCatalogs.officialLetterMcqs.size})") })
            }
            if (tab == 0) {
                LazyColumn(contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(ScholarAdvancedCatalogs.officialLetterTemplates, key = { it.id }) { t ->
                        Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("${t.typeEn} • ${t.typeHi}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                Text("Rule: ${t.keyRuleEn}\nनियम: ${t.keyRuleHi}", style = MaterialTheme.typography.bodySmall)
                                Surface(color = MaterialTheme.colorScheme.surfaceContainerLow, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                                    Text(t.formatEn, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(8.dp))
                                }
                                Surface(color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f), shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                                    Text(t.formatHi, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(8.dp))
                                }
                            }
                        }
                    }
                }
            } else {
                LazyColumn(contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(ScholarAdvancedCatalogs.officialLetterMcqs, key = { it.id }) { q ->
                        val picked = picks[q.id]
                        Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(q.questionEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                                Text(q.questionHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                q.options.forEachIndexed { oIdx, opt ->
                                    val bg = when {
                                        picked != null && oIdx == q.correctIndex -> MaterialTheme.colorScheme.primaryContainer
                                        picked == oIdx && oIdx != q.correctIndex -> MaterialTheme.colorScheme.errorContainer
                                        else -> MaterialTheme.colorScheme.surfaceContainerLow
                                    }
                                    Surface(color = bg, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).clickable(enabled = picked == null) {
                                        picks[q.id] = oIdx
                                        if (oIdx != q.correctIndex) {
                                            featureStore.recordWrongAnswer(WrongAnswerRecord(q.id, q.subject, q.questionEn, q.questionHi, q.options, q.correctIndex, q.explanationEn, q.explanationHi))
                                            onShowMessage("Added to Mistakes / गलत उत्तर सहेजा गया")
                                        }
                                    }) { Text(opt, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(12.dp)) }
                                }
                                if (picked != null) {
                                    Text("✓ ${q.explanationEn}\n• ${q.explanationHi}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
