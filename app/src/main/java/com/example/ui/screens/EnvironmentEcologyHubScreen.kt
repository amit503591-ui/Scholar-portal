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
import com.example.data.ScholarPolicyAndEnvCatalog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EnvironmentEcologyHubScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    var tab by remember { mutableIntStateOf(0) }
    val picks = remember { mutableStateMapOf<String, Int>() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Environment & Disaster Hub", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("पर्यावरण, पारिस्थितिकी व आपदा प्रबंधन • Bilingual", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("env_hub_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryTabRow(selectedTabIndex = tab) {
                Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text("Notes / नोट्स (${ScholarPolicyAndEnvCatalog.envTopics.size})") })
                Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text("Quiz / क्विज़ (${ScholarPolicyAndEnvCatalog.envQuizMcqs.size})") })
            }
            if (tab == 0) {
                LazyColumn(contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(ScholarPolicyAndEnvCatalog.envTopics, key = { it.id }) { t ->
                        Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                                AssistChip(onClick = {}, label = { Text("${t.categoryEn} / ${t.categoryHi}") })
                                Text("${t.titleEn} / ${t.titleHi}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(t.bodyEn, style = MaterialTheme.typography.bodySmall)
                                Text(t.bodyHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            } else {
                LazyColumn(contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(ScholarPolicyAndEnvCatalog.envQuizMcqs, key = { it.id }) { q ->
                        val picked = picks[q.id]
                        Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(q.questionEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                                Text(q.questionHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                q.options.forEachIndexed { oIdx, opt ->
                                    val bg = when {
                                        picked != null && oIdx == q.correctIndex -> MaterialTheme.colorScheme.primaryContainer
                                        picked == oIdx && oIdx != q.correctIndex -> MaterialTheme.colorScheme.errorContainer
                                        else -> MaterialTheme.colorScheme.surfaceContainerLow
                                    }
                                    Surface(color = bg, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).clickable(enabled = picked == null) { picks[q.id] = oIdx }) {
                                        Text(opt, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(10.dp))
                                    }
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
