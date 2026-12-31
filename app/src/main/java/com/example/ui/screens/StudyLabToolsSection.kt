package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Backup
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.DocumentScanner
import androidx.compose.material.icons.rounded.Newspaper
import androidx.compose.material.icons.rounded.Restore
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.CetOfflineHubStore
import com.example.core.DocumentExporter
import com.example.data.Cet5000QaBankEngine
import com.example.data.CetBankQa
import com.example.data.CetQaCategory
import com.example.data.ExamFactsCatalog
import com.example.data.MultiSourceContentFetcher
import com.example.data.PastPapersCatalog
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StudyLabToolsSection(
    hubStore: CetOfflineHubStore,
    onShowMessage: (String) -> Unit,
    onOpenOmrScanner: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val goals by hubStore.goals.collectAsStateWithLifecycle()
    val heatmap by hubStore.heatmap.collectAsStateWithLifecycle()
    val catStats by hubStore.categoryStats.collectAsStateWithLifecycle()
    val trickyNotes by hubStore.trickyNotes.collectAsStateWithLifecycle()
    val plannerDone by hubStore.plannerDone.collectAsStateWithLifecycle()
    val queue by hubStore.queue.collectAsStateWithLifecycle()

    var section by remember { mutableStateOf("Weak Mock") }
    val sections = listOf("Weak Mock", "Typing Lab", "Planner", "Heatmap & Notes", "News Quiz", "Backup")

    // Zero-sign-in JSON Restore picker
    val restoreLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            runCatching {
                context.contentResolver.openInputStream(uri)?.use { it.bufferedReader(Charsets.UTF_8).readText() }
                    ?: error("Empty backup file")
            }.onSuccess { raw ->
                hubStore.importBackupJson(raw)
                    .onSuccess { onShowMessage(it) }
                    .onFailure { onShowMessage("Invalid backup: ${it.localizedMessage}") }
            }.onFailure { onShowMessage("Read failed: ${it.localizedMessage}") }
        }
    }

    // Weak-Area Auto-Mock state
    var weakMockQs by remember { mutableStateOf<List<CetBankQa>>(emptyList()) }
    var weakIdx by remember { mutableIntStateOf(0) }
    var weakScore by remember { mutableIntStateOf(0) }
    var weakPicked by remember { mutableStateOf<Int?>(null) }

    // LDC Typing Lab state
    val typingSampleEn = "The Rajasthan Staff Selection Board conducts the Common Eligibility Test for graduate and senior secondary posts across state departments."
    var typedInput by remember { mutableStateOf("") }
    var typingRunning by remember { mutableStateOf(false) }
    var typingSecLeft by remember { mutableIntStateOf(60) }
    val wordChecks = remember { mutableStateListOf(false, false, false, false, false) }

    LaunchedEffect(typingRunning) {
        if (typingRunning) {
            while (typingSecLeft > 0 && typingRunning) {
                delay(1000L)
                typingSecLeft--
            }
            if (typingSecLeft <= 0 && typingRunning) {
                typingRunning = false
                val words = typedInput.trim().split(Regex("\\s+")).filter { it.isNotBlank() }.size
                hubStore.recordTypingBest(words)
                onShowMessage("Typing Test Done! Speed: $words WPM")
            }
        }
    }

    // Planner state
    var examNameInput by remember(goals.targetExamName) { mutableStateOf(goals.targetExamName) }
    var daysAwayInput by remember { mutableStateOf("45") }

    // Tricky notes state
    var noteTag by remember { mutableStateOf("RJ GK") }
    var noteText by remember { mutableStateOf("") }

    // News Digest Quiz state
    var newsLoading by remember { mutableStateOf(false) }
    var newsItems by remember { mutableStateOf<List<Pair<String, String>>>(emptyList()) }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().widthIn(max = 780.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    sections.forEach { s ->
                        FilterChip(
                            selected = section == s,
                            onClick = { section = s },
                            label = { Text(s) },
                            modifier = Modifier.testTag("lab_tab_${s.lowercase().replace(" ", "_").replace("&", "and")}")
                        )
                    }
                }
            }

            when (section) {
                "Weak Mock" -> {
                    item {
                        Surface(color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("TOPIC-WISE WEAK-AREA AUTO-MOCK", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                Text("Automatically picks 25 questions weighted toward your lowest-accuracy CET categories.", style = MaterialTheme.typography.bodySmall)
                                val weakest = CetQaCategory.entries.sortedBy { catStats[it.id]?.accuracyPct ?: 50 }.take(3)
                                Text("Current Focus: ${weakest.joinToString(", ") { "${it.label} (${catStats[it.id]?.accuracyPct ?: 0}%)" }}", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                Button(onClick = {
                                    val ranked = CetQaCategory.entries.sortedBy { catStats[it.id]?.accuracyPct ?: 50 }
                                    val generated = buildList {
                                        ranked.take(4).forEachIndexed { rIdx, cat ->
                                            repeat(5) { k -> add(Cet5000QaBankEngine.buildItem(cat, (rIdx * 13 + k * 7 + System.currentTimeMillis().toInt().and(63)) % cat.count)) }
                                        }
                                        ranked.drop(4).take(5).forEachIndexed { rIdx, cat ->
                                            add(Cet5000QaBankEngine.buildItem(cat, (rIdx * 9 + 3) % cat.count))
                                        }
                                    }.take(25)
                                    weakMockQs = generated
                                    weakIdx = 0
                                    weakScore = 0
                                    weakPicked = null
                                }, modifier = Modifier.testTag("weak_mock_generate_btn")) {
                                    Text("Generate 25Q Weak-Area Mock")
                                }
                            }
                        }
                    }
                    if (weakMockQs.isNotEmpty() && weakIdx < weakMockQs.size) {
                        val qa = weakMockQs[weakIdx]
                        val letters = listOf("A", "B", "C", "D")
                        item {
                            Surface(color = MaterialTheme.colorScheme.surfaceContainerLow, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("Q ${weakIdx + 1}/${weakMockQs.size} • ${qa.category.label} • Score: $weakScore", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                    Text(qa.question, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
                                    qa.options.forEachIndexed { oIdx, opt ->
                                        val bg = when {
                                            weakPicked != null && oIdx == qa.correctIndex -> MaterialTheme.colorScheme.primaryContainer
                                            weakPicked != null && oIdx == weakPicked -> MaterialTheme.colorScheme.errorContainer
                                            else -> MaterialTheme.colorScheme.surface
                                        }
                                        Surface(color = bg, shape = RoundedCornerShape(10.dp), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), modifier = Modifier.fillMaxWidth()) {
                                            OutlinedButton(
                                                onClick = {
                                                    if (weakPicked == null) {
                                                        weakPicked = oIdx
                                                        val ok = oIdx == qa.correctIndex
                                                        if (ok) weakScore++
                                                        hubStore.recordQaSolved(1, qa.category.id, ok)
                                                        if (!ok) hubStore.addOrBumpMistake(qa.id, qa.question, qa.hindiHint, "${qa.options[qa.correctIndex]} — ${qa.explanation}", qa.hindiHint, qa.category.label)
                                                    }
                                                },
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Text("${letters[oIdx]}) $opt", modifier = Modifier.weight(1f))
                                            }
                                        }
                                    }
                                    if (weakPicked != null) {
                                        Text(qa.explanation, style = MaterialTheme.typography.bodySmall)
                                        Button(onClick = { weakIdx++; weakPicked = null }) {
                                            Text(if (weakIdx + 1 < weakMockQs.size) "Next Question" else "Finish")
                                        }
                                    }
                                }
                            }
                        }
                    } else if (weakMockQs.isNotEmpty()) {
                        item {
                            Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                                Text("Weak-Area Mock Complete! Score: $weakScore / ${weakMockQs.size}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(16.dp))
                            }
                        }
                    }
                    if (onOpenOmrScanner != null) {
                        item {
                            OutlinedButton(onClick = onOpenOmrScanner, modifier = Modifier.fillMaxWidth().testTag("lab_open_omr_scanner")) {
                                Icon(Icons.Rounded.DocumentScanner, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Open Camera OMR Sheet Grader (A–E)")
                            }
                        }
                    }
                }

                "Typing Lab" -> {
                    item {
                        Surface(color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text("LDC / JR ASST TYPING LAB", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                    Text("Best: ${goals.bestTypingWpm} WPM", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                }
                                Text("Pass target: 25 WPM (Krutidev 010 / Devlys 010 for Hindi • English 25 WPM).", style = MaterialTheme.typography.bodySmall)
                                Surface(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                                    Text(typingSampleEn, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(10.dp))
                                }
                                OutlinedTextField(
                                    value = typedInput,
                                    onValueChange = {
                                        if (!typingRunning && typingSecLeft == 60 && it.isNotEmpty()) typingRunning = true
                                        typedInput = it
                                    },
                                    placeholder = { Text("Start typing the paragraph above…") },
                                    minLines = 3,
                                    modifier = Modifier.fillMaxWidth().testTag("typing_lab_input")
                                )
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                    Text("⏱ ${typingSecLeft}s", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    val wCount = typedInput.trim().split(Regex("\\s+")).filter { it.isNotBlank() }.size
                                    Text("Words: $wCount", style = MaterialTheme.typography.bodySmall)
                                    Button(onClick = { typingRunning = false; typedInput = ""; typingSecLeft = 60 }) {
                                        Icon(Icons.Rounded.Timer, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Reset")
                                    }
                                }
                            }
                        }
                    }
                    item {
                        val effTasks = listOf(
                            "Apply Header/Footer & Page Numbers",
                            "Format Paragraph Justify (Ctrl+J) + 1.5 spacing",
                            "Insert 3×4 Table with Bold Centered Header",
                            "Set Left/Right Margins to 1 inch",
                            "Run Mail Merge with recipient data source"
                        )
                        Surface(color = MaterialTheme.colorScheme.surfaceContainerLow, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("MS WORD PHASE-II EFFICIENCY CHECKLIST", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                effTasks.forEachIndexed { idx, task ->
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Checkbox(checked = wordChecks[idx], onCheckedChange = { wordChecks[idx] = it })
                                        Text(task, style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                        }
                    }
                }

                "Planner" -> {
                    val daysLeft = if (goals.targetExamDateMillis > 0L) {
                        TimeUnit.MILLISECONDS.toDays(goals.targetExamDateMillis - System.currentTimeMillis()).coerceAtLeast(0L)
                    } else 0L
                    item {
                        Surface(color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("SMART EXAM COUNTDOWN (SYNCED TO WIDGET)", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                Text("${goals.targetExamName}: ${if (goals.targetExamDateMillis > 0L) "$daysLeft days left" else "Not set yet"}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                OutlinedTextField(value = examNameInput, onValueChange = { examNameInput = it }, label = { Text("Target Exam (CET / Patwari / PGDCA)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = daysAwayInput, onValueChange = { daysAwayInput = it.filter(Char::isDigit) }, label = { Text("Days from today") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                                Button(onClick = {
                                    val days = daysAwayInput.toLongOrNull() ?: 30L
                                    val targetMs = System.currentTimeMillis() + days * 86_400_000L
                                    hubStore.setTargetExam(examNameInput, targetMs)
                                    onShowMessage("Countdown saved & Android Home Screen Widget updated!")
                                }, modifier = Modifier.testTag("planner_save_countdown_btn")) {
                                    Text("Save Countdown & Update Widget")
                                }
                            }
                        }
                    }
                    item {
                        val dailyPlan = listOf(
                            "p_syl" to "Read 1 bilingual Syllabus Module or Book Chapter",
                            "p_qa" to "Solve ${goals.dailyQaGoal} Q&As in 6,000+ Bank",
                            "p_sm2" to "Clear ${queue.count { it.nextDueMillis <= System.currentTimeMillis() }} due SM-2 revision cards",
                            "p_speed" to "Complete one 60-sec Speed Drill Blitz",
                            "p_pgdca" to "Practice 1 C/SQL/DSA trace or typing round"
                        )
                        Surface(color = MaterialTheme.colorScheme.surfaceContainerLow, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("TODAY'S AUTO CHECKLIST", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                dailyPlan.forEach { (id, lbl) ->
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Checkbox(checked = id in plannerDone, onCheckedChange = { hubStore.togglePlannerTask(id) })
                                        Text(lbl, style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                        }
                    }
                }

                "Heatmap & Notes" -> {
                    item {
                        val primary = MaterialTheme.colorScheme.primary
                        val emptyCol = MaterialTheme.colorScheme.surfaceVariant
                        val sdf = remember { SimpleDateFormat("yyyy-MM-dd", Locale.US) }
                        val days = remember(heatmap) {
                            val cal = Calendar.getInstance()
                            cal.add(Calendar.DAY_OF_YEAR, -83)
                            (0 until 84).map {
                                val k = sdf.format(cal.time)
                                cal.add(Calendar.DAY_OF_YEAR, 1)
                                heatmap[k] ?: 0
                            }
                        }
                        Surface(color = MaterialTheme.colorScheme.surfaceContainerLow, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("12-WEEK STUDY HEATMAP (${days.count { it > 0 }} active days)", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                Canvas(modifier = Modifier.fillMaxWidth().height(92.dp)) {
                                    val cols = 12
                                    val rows = 7
                                    val gap = 6f
                                    val cell = minOf((size.width - gap * cols) / cols, (size.height - gap * rows) / rows)
                                    days.forEachIndexed { idx, count ->
                                        val c = idx / 7
                                        val r = idx % 7
                                        val alpha = when {
                                            count == 0 -> 0f
                                            count < 10 -> 0.3f
                                            count < 30 -> 0.55f
                                            count < 60 -> 0.8f
                                            else -> 1f
                                        }
                                        drawRoundRect(
                                            color = if (count == 0) emptyCol else primary.copy(alpha = alpha),
                                            topLeft = Offset(c * (cell + gap), r * (cell + gap)),
                                            size = Size(cell, cell),
                                            cornerRadius = CornerRadius(4f, 4f)
                                        )
                                    }
                                }
                            }
                        }
                    }
                    item {
                        Surface(color = MaterialTheme.colorScheme.surfaceContainerLow, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("TRICKY ERROR & MNEMONIC NOTEBOOK", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                    OutlinedTextField(value = noteTag, onValueChange = { noteTag = it }, label = { Text("Tag") }, singleLine = true, modifier = Modifier.width(96.dp))
                                    OutlinedTextField(value = noteText, onValueChange = { noteText = it }, label = { Text("Write mnemonic / trick…") }, singleLine = true, modifier = Modifier.weight(1f))
                                    IconButton(onClick = {
                                        if (noteText.isNotBlank()) {
                                            hubStore.addTrickyNote(noteTag, noteText)
                                            noteText = ""
                                            onShowMessage("Saved to Error Notebook")
                                        }
                                    }) { Icon(Icons.Rounded.Add, contentDescription = "Save note") }
                                }
                                trickyNotes.forEach { n ->
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text("[${n.tag}] ${n.text}", style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                                        IconButton(onClick = { hubStore.deleteTrickyNote(n.id) }) {
                                            Icon(Icons.Rounded.Delete, contentDescription = "Delete note", modifier = Modifier.size(16.dp))
                                        }
                                    }
                                }
                                if (trickyNotes.isNotEmpty()) {
                                    OutlinedButton(onClick = {
                                        DocumentExporter.exportPdfAndShare(
                                            context, "ScholarDesk Tricky Notes", "${trickyNotes.size} Personal Mnemonics",
                                            trickyNotes.mapIndexed { i, n -> "${i + 1}. [${n.tag}] ${n.text}" }.joinToString("\n\n")
                                        )
                                    }) { Text("Export Notebook PDF") }
                                }
                            }
                        }
                    }
                }

                "News Quiz" -> {
                    item {
                        Surface(color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Icon(Icons.Rounded.Newspaper, contentDescription = null)
                                    Text("DAILY CURRENT AFFAIRS DIGEST (9 SOURCES)", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                }
                                Text("Pulls fresh deduplicated headlines across English & Hindi news/encyclopedia feeds.", style = MaterialTheme.typography.bodySmall)
                                Button(
                                    onClick = {
                                        newsLoading = true
                                        scope.launch {
                                            val res = MultiSourceContentFetcher.fetchAllSources(ExamFactsCatalog.allTopics, PastPapersCatalog.papers)
                                            hubStore.mergeAndSaveTopics(res.topics, ExamFactsCatalog.allTopics)
                                            newsItems = res.affairsItems.take(10).map { it.headline to it.keyPoints }
                                            newsLoading = false
                                            onShowMessage("Loaded ${newsItems.size} unique headlines (${res.totalDuplicatesRemoved} dup skipped)")
                                        }
                                    },
                                    enabled = !newsLoading
                                ) {
                                    if (newsLoading) CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.onPrimary)
                                    Text(if (newsLoading) "  Fetching…" else "Fetch Today's Digest")
                                }
                                newsItems.forEachIndexed { idx, (title, summary) ->
                                    Surface(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                            Text("${idx + 1}. $title", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                                            Text(summary.take(180), style = MaterialTheme.typography.bodySmall)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                "Backup" -> {
                    item {
                        Surface(color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("OFFLINE BACKUP & RESTORE (NO SIGN-IN REQUIRED)", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                Text("Export your entire study progress (SM-2 queue, 12-week heatmap, weak-area stats, tricky notes, book highlights & exam countdown) as a JSON file — zero Google Sign-In required.", style = MaterialTheme.typography.bodySmall)
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                                    Button(
                                        onClick = {
                                            val json = hubStore.exportBackupJson()
                                            val share = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                                                type = "application/json"
                                                putExtra(android.content.Intent.EXTRA_SUBJECT, "ScholarDesk_Backup.json")
                                                putExtra(android.content.Intent.EXTRA_TEXT, json)
                                            }
                                            context.startActivity(android.content.Intent.createChooser(share, "Save Backup JSON"))
                                        },
                                        modifier = Modifier.weight(1f).testTag("backup_export_btn")
                                    ) {
                                        Icon(Icons.Rounded.Backup, contentDescription = null)
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Export JSON")
                                    }
                                    OutlinedButton(
                                        onClick = { restoreLauncher.launch(arrayOf("application/json", "text/plain", "*/*")) },
                                        modifier = Modifier.weight(1f).testTag("backup_restore_btn")
                                    ) {
                                        Icon(Icons.Rounded.Restore, contentDescription = null)
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Restore JSON")
                                    }
                                }
                            }
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}
