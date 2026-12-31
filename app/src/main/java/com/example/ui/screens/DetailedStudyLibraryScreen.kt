package com.example.ui.screens

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.DocumentExporter
import com.example.core.PrintableSheetExporter
import com.example.core.rememberStudyAudioPlayer
import com.example.data.DetailedExamStudyCatalog
import com.example.data.DetailedStudyModule
import com.example.data.StudyTrack

private const val STUDY_LIB_PREFS = "scholar_detailed_study_prefs"
private const val KEY_COMPLETED = "completed_module_ids"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailedStudyLibraryScreen(
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val audioPlayer = rememberStudyAudioPlayer()
    val prefs = remember(context) {
        runCatching { context.getSharedPreferences(STUDY_LIB_PREFS, Context.MODE_PRIVATE) }.getOrNull()
    }

    var selectedTrack by remember { mutableStateOf(StudyTrack.ALL) }
    var searchQuery by remember { mutableStateOf("") }
    var langMode by remember { mutableStateOf("BOTH") } // BOTH, EN, HI
    var expandedId by remember { mutableStateOf<String?>(DetailedExamStudyCatalog.modules.firstOrNull()?.id) }
    var completedIds by remember {
        mutableStateOf(
            runCatching { prefs?.getStringSet(KEY_COMPLETED, emptySet())?.toSet() ?: emptySet() }
                .getOrDefault(emptySet())
        )
    }

    val filtered = remember(selectedTrack, searchQuery) {
        val q = searchQuery.trim().lowercase()
        DetailedExamStudyCatalog.modules.filter { m ->
            val trackMatch = selectedTrack == StudyTrack.ALL || m.track == selectedTrack
            val queryMatch = q.isEmpty() ||
                m.titleEn.lowercase().contains(q) ||
                m.titleHi.lowercase().contains(q) ||
                m.subject.lowercase().contains(q) ||
                m.keyPointsEn.any { it.lowercase().contains(q) }
            trackMatch && queryMatch
        }
    }

    fun toggleCompleted(id: String) {
        val next = if (id in completedIds) completedIds - id else completedIds + id
        completedIds = next
        runCatching { prefs?.edit()?.putStringSet(KEY_COMPLETED, next)?.apply() }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Detailed Study Material", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(
                            "${completedIds.size}/${DetailedExamStudyCatalog.modules.size} modules mastered • Offline bilingual",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("detailed_study_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            val entries = filtered.map { m ->
                                "${m.track.badge} • ${m.titleEn}" to buildString {
                                    appendLine(m.overviewEn)
                                    m.keyPointsEn.forEach { appendLine("• $it") }
                                    if (m.formulasOrTables.isNotEmpty()) {
                                        appendLine("Formulas/Tables:")
                                        m.formulasOrTables.forEach { appendLine("  - $it") }
                                    }
                                }
                            }
                            PrintableSheetExporter.exportTwoColumnCheatSheet(
                                context,
                                "ScholarDesk_${selectedTrack.badge}_Notes",
                                "${filtered.size} Detailed Bilingual Modules",
                                entries
                            ).onFailure { onShowMessage("Export failed: ${it.localizedMessage}") }
                        },
                        modifier = Modifier.testTag("detailed_study_export_all")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Export 2-column A4 PDF")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Search + Language Toggle
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search topic, law, formula...") },
                    singleLine = true,
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    modifier = Modifier.weight(1f).testTag("detailed_study_search")
                )
                FilterChip(
                    selected = langMode != "EN",
                    onClick = {
                        langMode = when (langMode) {
                            "BOTH" -> "EN"
                            "EN" -> "HI"
                            else -> "BOTH"
                        }
                    },
                    label = {
                        Text(
                            when (langMode) {
                                "BOTH" -> "EN+हि"
                                "EN" -> "EN"
                                else -> "हिं"
                            }
                        )
                    },
                    modifier = Modifier.testTag("detailed_study_lang_toggle")
                )
            }

            // Track chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StudyTrack.entries.forEach { track ->
                    FilterChip(
                        selected = selectedTrack == track,
                        onClick = { selectedTrack = track },
                        label = { Text(track.label) },
                        modifier = Modifier.testTag("study_track_${track.name.lowercase()}")
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize().testTag("detailed_study_list"),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (filtered.isEmpty()) {
                    item {
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(
                                modifier = Modifier.padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Text("No matching study modules", style = MaterialTheme.typography.titleMedium)
                                Text("Try clearing search or picking All Exams.", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                } else {
                    items(filtered, key = { it.id }) { mod ->
                        DetailedModuleCard(
                            module = mod,
                            langMode = langMode,
                            expanded = expandedId == mod.id,
                            completed = mod.id in completedIds,
                            onToggleExpand = { expandedId = if (expandedId == mod.id) null else mod.id },
                            onToggleCompleted = { toggleCompleted(mod.id) },
                            onSpeak = {
                                val speech = buildString {
                                    if (langMode != "HI") {
                                        append(mod.titleEn).append(". ").append(mod.overviewEn).append(" ")
                                        mod.keyPointsEn.forEach { append(it).append(" ") }
                                    } else {
                                        append(mod.titleHi).append(". ").append(mod.overviewHi).append(" ")
                                        mod.keyPointsHi.forEach { append(it).append(" ") }
                                    }
                                }
                                audioPlayer.toggle(mod.id, speech)
                            },
                            onExportPdf = {
                                val body = buildString {
                                    appendLine(mod.overviewEn)
                                    appendLine(mod.overviewHi)
                                    appendLine("\nKEY NOTES (ENGLISH):")
                                    mod.keyPointsEn.forEach { appendLine("• $it") }
                                    appendLine("\nमुख्य बिंदु (हिंदी):")
                                    mod.keyPointsHi.forEach { appendLine("• $it") }
                                    appendLine("\nFORMULAS & QUICK TABLES:")
                                    mod.formulasOrTables.forEach { appendLine("• $it") }
                                    appendLine("\nCOMMON EXAM TRAPS:")
                                    mod.examTraps.forEach { appendLine("! $it") }
                                    appendLine("\nQUICK RECALL Q&A:")
                                    mod.recallQas.forEach { qa ->
                                        appendLine("Q: ${qa.qEn}\n   ${qa.qHi}")
                                        appendLine("A: ${qa.ansEn} | ${qa.ansHi}\n")
                                    }
                                }
                                DocumentExporter.exportPdfAndShare(
                                    context,
                                    mod.titleEn,
                                    "${mod.track.label} • ${mod.subject} • ${mod.weightage}",
                                    body
                                ).onFailure { onShowMessage("Export failed: ${it.localizedMessage}") }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailedModuleCard(
    module: DetailedStudyModule,
    langMode: String,
    expanded: Boolean,
    completed: Boolean,
    onToggleExpand: () -> Unit,
    onToggleCompleted: () -> Unit,
    onSpeak: () -> Unit,
    onExportPdf: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(
            1.dp,
            if (completed) MaterialTheme.colorScheme.tertiary.copy(alpha = 0.6f)
            else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
        ),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggleExpand() }
            .testTag("study_module_${module.id}")
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AssistChip(
                    onClick = {},
                    label = { Text(module.track.badge, style = MaterialTheme.typography.labelSmall) }
                )
                Text(
                    text = "${module.subject} • ${module.readTimeMin} min • ${module.weightage}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = onToggleCompleted, modifier = Modifier.testTag("complete_${module.id}")) {
                    Icon(
                        if (completed) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                        contentDescription = if (completed) "Completed" else "Mark completed",
                        tint = if (completed) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.outline
                    )
                }
            }

            if (langMode != "HI") {
                Text(module.titleEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
            if (langMode != "EN") {
                Text(
                    module.titleHi,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            if (langMode != "HI") {
                Text(module.overviewEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            if (langMode != "EN") {
                Text(module.overviewHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.padding(top = 4.dp)) {
                    HorizontalDivider()
                    if (langMode != "HI") {
                        Text("Key Exam Notes (English)", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                        module.keyPointsEn.forEach { pt ->
                            Text("• $pt", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                    if (langMode != "EN") {
                        Text("मुख्य नोट्स (हिंदी)", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        module.keyPointsHi.forEach { pt ->
                            Text("• $pt", style = MaterialTheme.typography.bodySmall)
                        }
                    }

                    if (module.formulasOrTables.isNotEmpty()) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Formulas & Quick Tables", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                module.formulasOrTables.forEach { f ->
                                    Text("▸ $f", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }

                    if (module.examTraps.isNotEmpty()) {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Common Exam Traps", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error)
                                module.examTraps.forEach { t ->
                                    Text("⚠ $t", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }

                    if (module.recallQas.isNotEmpty()) {
                        Text("Quick Recall Check", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                        module.recallQas.forEach { qa ->
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    if (langMode != "HI") Text("Q: ${qa.qEn}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                                    if (langMode != "EN") Text("प्र: ${qa.qHi}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                    Text("Ans: ${if (langMode == "HI") qa.ansHi else if (langMode == "EN") qa.ansEn else "${qa.ansEn} | ${qa.ansHi}"}", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(onClick = onSpeak, modifier = Modifier.weight(1f)) {
                            Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Listen")
                        }
                        Button(onClick = onExportPdf, modifier = Modifier.weight(1f)) {
                            Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("PDF Sheet")
                        }
                    }
                }
            }
        }
    }
}
