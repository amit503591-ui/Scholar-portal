package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.DocumentExporter
import com.example.core.rememberStudyAudioPlayer
import com.example.data.ExpectedExamSet
import com.example.data.ExpectedQuestionsCatalog
import com.example.data.PastPapersCatalog
import com.example.data.PastQuestionPaper
import com.example.data.model.EvaluatedQuestionItem
import com.example.data.model.PaperOmrEvaluationResult
import com.example.ui.viewmodel.ToolsViewModel
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun PastPapersScreen(
    toolsVm: ToolsViewModel,
    onBack: () -> Unit,
    isOnline: Boolean = true,
    onOpenReadingMode: (Boolean, String?) -> Unit = { _, _ -> }
) {
    val context = LocalContext.current
    val audioPlayer = rememberStudyAudioPlayer()
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val isRefreshing by toolsVm.isRefreshingSources.collectAsStateWithLifecycle()
    val livePapers by toolsVm.livePapers.collectAsStateWithLifecycle()
    val sourceStatuses by toolsVm.sourceStatuses.collectAsStateWithLifecycle()
    val duplicateReport by toolsVm.lastDuplicateReport.collectAsStateWithLifecycle()

    var selectedTab by remember { mutableIntStateOf(0) } // 0 = Old Papers, 1 = Expected Next Paper
    var scopeFilter by remember { mutableStateOf("All") }
    var expectedCategory by remember { mutableStateOf("All") }
    var activePaper by remember { mutableStateOf<PastQuestionPaper?>(null) }
    var activeExpectedSet by remember { mutableStateOf<ExpectedExamSet?>(null) }
    var showSolutions by remember { mutableStateOf(false) }
    val pickedAnswers = remember { mutableStateMapOf<Int, Int>() }

    BackHandler {
        if (activePaper != null) {
            activePaper = null
            activeExpectedSet = null
            pickedAnswers.clear()
            showSolutions = false
        } else onBack()
    }

    val allPapers = remember(livePapers) { livePapers + PastPapersCatalog.papers }
    val filteredPapers = remember(scopeFilter, allPapers) {
        allPapers.filter { scopeFilter == "All" || it.scope == scopeFilter }
    }
    val filteredExpected = remember(expectedCategory) {
        ExpectedQuestionsCatalog.sets.filter { expectedCategory == "All" || it.category == expectedCategory }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        activePaper?.examName ?: "Papers & Expected Questions",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            if (activePaper != null) {
                                activePaper = null
                                activeExpectedSet = null
                                pickedAnswers.clear()
                                showSolutions = false
                            } else onBack()
                        },
                        modifier = Modifier.testTag("pyq_back")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (activePaper == null) {
                        IconButton(
                            onClick = { toolsVm.runDuplicateAudit() },
                            modifier = Modifier.testTag("pyq_check_duplicates")
                        ) {
                            Icon(Icons.Default.Verified, contentDescription = "Check duplicate content")
                        }
                        IconButton(
                            onClick = { toolsVm.refreshFromMultipleSources(isOnline) },
                            modifier = Modifier.testTag("pyq_refresh_sources")
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = "Refresh from multiple sources")
                        }
                    }
                    IconButton(
                        onClick = { onOpenReadingMode(activeExpectedSet != null || selectedTab == 1, activePaper?.id) },
                        modifier = Modifier.testTag("pyq_open_reading_mode")
                    ) {
                        Icon(Icons.Default.MenuBook, contentDescription = "Open in Reading Mode")
                    }
                    activePaper?.let { paper ->
                        IconButton(
                            onClick = {
                                val letters = listOf("A", "B", "C", "D")
                                val speech = buildString {
                                    append("${paper.examName}. ")
                                    paper.questions.forEach { q ->
                                        append("Question ${q.number}: ${q.question}. ")
                                        if (showSolutions) {
                                            append("Answer ${letters.getOrElse(q.correctIndex) { "" }}: ${q.options.getOrNull(q.correctIndex).orEmpty()}. ${q.explanation}. ")
                                        }
                                    }
                                }
                                audioPlayer.toggle(paper.id, speech)
                            },
                            modifier = Modifier.testTag("pyq_voice_toggle")
                        ) {
                            Icon(
                                if (isSpeaking) Icons.Default.Stop else Icons.Default.VolumeUp,
                                contentDescription = if (isSpeaking) "Stop voice reading" else "Read paper aloud"
                            )
                        }
                        IconButton(onClick = { showSolutions = !showSolutions }) {
                            Icon(
                                if (showSolutions) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                contentDescription = "Toggle answer key"
                            )
                        }
                        IconButton(onClick = {
                            val letters = listOf("A", "B", "C", "D")
                            val body = buildString {
                                activeExpectedSet?.let { exp ->
                                    appendLine("Next Paper Focus: ${exp.highYieldTopics.joinToString(", ")}")
                                    appendLine(exp.trendSummary)
                                    appendLine()
                                }
                                paper.questions.forEach { q ->
                                    appendLine("Q${q.number}. ${q.question}")
                                    q.options.forEachIndexed { idx, opt -> appendLine("   ${letters[idx]}) $opt") }
                                    if (showSolutions) {
                                        appendLine("   Answer: ${letters[q.correctIndex]} — ${q.explanation}")
                                    }
                                    appendLine()
                                }
                            }
                            DocumentExporter.exportPdfAndShare(
                                context,
                                "${paper.examName} (${paper.year})",
                                "Marking: +${paper.positiveMarks} / −${paper.negativeMarks}",
                                body
                            )
                        }) {
                            Icon(Icons.Default.PictureAsPdf, contentDescription = "Export paper PDF")
                        }
                    }
                }
            )
        }
    ) { padding ->
        val paper = activePaper
        if (paper == null) {
            Column(modifier = Modifier.fillMaxSize().padding(padding)) {
                PrimaryTabRow(selectedTabIndex = selectedTab) {
                    Tab(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        modifier = Modifier.testTag("tab_old_papers"),
                        text = {
                            Text(
                                "Old Papers (${allPapers.size})",
                                fontWeight = FontWeight.Bold
                            )
                        }
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        modifier = Modifier.testTag("tab_expected_questions"),
                        text = {
                            Text(
                                "Expected Next Paper",
                                fontWeight = FontWeight.Bold
                            )
                        }
                    )
                }

                if (selectedTab == 0) {
                    PullToRefreshBox(
                        isRefreshing = isRefreshing,
                        onRefresh = { toolsVm.refreshFromMultipleSources(isOnline) },
                        modifier = Modifier.fillMaxSize()
                    ) {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            item {
                                Surface(
                                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(16.dp))
                                        .clickable { selectedTab = 1 }
                                        .testTag("banner_open_expected")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Icon(
                                            Icons.Default.TrendingUp,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                "Expected Questions for Next Paper",
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                "Exam-wise sets for RSSB Rajasthan, RPSC, SSC, RRB & IBPS with focus topics.",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }
                            }
                            item {
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        PastPapersCatalog.scopes.forEach { sc ->
                                            FilterChip(
                                                selected = scopeFilter == sc,
                                                onClick = { scopeFilter = sc },
                                                label = { Text(sc) },
                                                modifier = Modifier.minimumInteractiveComponentSize()
                                            )
                                        }
                                    }
                                    Text(
                                        "Pull down to fetch fresh MCQs & notes from multiple sources (auto-deduplicated). Showing ${filteredPapers.size} paper sets.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            if (duplicateReport != null || sourceStatuses.isNotEmpty()) {
                                item {
                                    val report = duplicateReport
                                    Surface(
                                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f),
                                        shape = RoundedCornerShape(14.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                            if (report != null) {
                                                Text(
                                                    "Duplicate Check: ${report.totalTopicsChecked} topics & ${report.totalQuestionsChecked} questions scanned • ${report.duplicateTopicsFound + report.duplicateQuestionsFound} duplicate(s) flagged",
                                                    style = MaterialTheme.typography.labelMedium,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                            if (sourceStatuses.isNotEmpty()) {
                                                Text(
                                                    sourceStatuses.joinToString(" • ") { s ->
                                                        if (s.succeeded) "${s.sourceName}: +${s.addedUnique} (${s.duplicatesSkipped} dup)"
                                                        else "${s.sourceName}: offline"
                                                    },
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                            items(filteredPapers, key = { it.id }) { p ->
                                Card(
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier.fillMaxWidth().clickable {
                                        activeExpectedSet = null
                                        activePaper = p
                                        pickedAnswers.clear()
                                        showSolutions = false
                                    }
                                ) {
                                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text("${p.scope} • ${p.year} • ${p.subject}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                        Text(p.examName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                        Text("${p.questions.size} Questions with Answer Key & Explanations (+${p.positiveMarks}/−${p.negativeMarks})", style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    "Exam-Wise Expected Questions",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "Curated high-probability questions & priority syllabus topics based on recent exam trends.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    ExpectedQuestionsCatalog.categories.forEach { cat ->
                                        FilterChip(
                                            selected = expectedCategory == cat,
                                            onClick = { expectedCategory = cat },
                                            label = { Text(cat) },
                                            modifier = Modifier
                                                .minimumInteractiveComponentSize()
                                                .testTag("expected_cat_${cat.lowercase().replace(" ", "_")}")
                                        )
                                    }
                                }
                            }
                        }
                        items(filteredExpected, key = { it.id }) { exp ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable {
                                        activeExpectedSet = exp
                                        activePaper = exp.toPastQuestionPaper()
                                        pickedAnswers.clear()
                                        showSolutions = false
                                    }
                                    .testTag("expected_card_${exp.id}")
                            ) {
                                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.primaryContainer,
                                            shape = RoundedCornerShape(8.dp)
                                        ) {
                                            Text(
                                                exp.category,
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                            )
                                        }
                                        Text(
                                            exp.targetCycle,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.secondary,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                    Text(
                                        exp.examName,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        exp.trendSummary,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        exp.highYieldTopics.forEach { topic ->
                                            Surface(
                                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                                                shape = RoundedCornerShape(8.dp)
                                            ) {
                                                Text(
                                                    topic,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                                )
                                            }
                                        }
                                    }
                                    Text(
                                        "${exp.questions.size} Expected Questions • +${exp.positiveMarks}/−${exp.negativeMarks} • Tap to practice",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        } else {
            val letters = listOf("A", "B", "C", "D")
            val gradedCorrect = paper.questions.count { pickedAnswers[it.number] == it.correctIndex }
            val gradedWrong = paper.questions.count { pickedAnswers.containsKey(it.number) && pickedAnswers[it.number] != it.correctIndex }
            val netScore = gradedCorrect * paper.positiveMarks - gradedWrong * paper.negativeMarks
            val maxScore = paper.questions.size * paper.positiveMarks

            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                activeExpectedSet?.let { exp ->
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    "Next Paper Trend & Focus Areas",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(exp.trendSummary, style = MaterialTheme.typography.bodySmall)
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    exp.highYieldTopics.forEach { t ->
                                        Surface(
                                            color = MaterialTheme.colorScheme.surface,
                                            shape = RoundedCornerShape(8.dp)
                                        ) {
                                            Text(t, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("${paper.year} • +${paper.positiveMarks} / −${paper.negativeMarks}", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                            if (pickedAnswers.isNotEmpty() || showSolutions) {
                                Text(
                                    "Score so far: ${String.format(Locale.US, "%.2f", netScore)} / ${String.format(Locale.US, "%.2f", maxScore)} (Correct $gradedCorrect • Wrong $gradedWrong)",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(onClick = { showSolutions = !showSolutions }) {
                                    Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text(if (showSolutions) "Hide Answers" else "Show Answer Key")
                                }
                                OutlinedButton(onClick = {
                                    val items = paper.questions.map { q ->
                                        val picked = pickedAnswers[q.number]
                                        val status = when {
                                            picked == null -> "UNATTEMPTED"
                                            picked == q.correctIndex -> "CORRECT"
                                            else -> "WRONG"
                                        }
                                        EvaluatedQuestionItem(
                                            questionNumber = q.number,
                                            questionText = q.question,
                                            markedAnswer = picked?.let { letters[it] } ?: "BLANK",
                                            correctAnswer = letters[q.correctIndex],
                                            status = status,
                                            explanation = q.explanation
                                        )
                                    }
                                    val result = PaperOmrEvaluationResult(
                                        mode = "CHECK_OMR",
                                        examTitle = paper.examName,
                                        summary = paper.year,
                                        positivePerQuestion = paper.positiveMarks,
                                        negativePerQuestion = paper.negativeMarks,
                                        items = items
                                    )
                                    toolsVm.saveOmrReportFromSimulator(result)
                                    toolsVm.saveWrongItemsToMistakes(result, if (activeExpectedSet != null) "EXPECTED" else "PYQ")
                                }) { Text("Save Score & Mistakes") }
                            }
                        }
                    }
                }

                items(paper.questions, key = { it.number }) { q ->
                    val picked = pickedAnswers[q.number]
                    val expMeta = activeExpectedSet?.questions?.firstOrNull { it.number == q.number }
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            expMeta?.let { meta ->
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.tertiaryContainer,
                                        shape = RoundedCornerShape(6.dp)
                                    ) {
                                        Text(
                                            meta.priority,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                        )
                                    }
                                    Text(
                                        meta.topicTag,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                            Text(
                                "Q${q.number}. ${q.question}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            q.options.forEachIndexed { idx, opt ->
                                val isSel = picked == idx
                                val isKey = showSolutions && idx == q.correctIndex
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = when {
                                        isKey -> MaterialTheme.colorScheme.primaryContainer
                                        isSel -> MaterialTheme.colorScheme.secondaryContainer
                                        else -> MaterialTheme.colorScheme.surface
                                    },
                                    border = BorderStroke(1.dp, if (isSel || isKey) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .clickable { pickedAnswers[q.number] = idx }
                                ) {
                                    Row(modifier = Modifier.padding(10.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Text("${letters[idx]})", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                        Text(opt, style = MaterialTheme.typography.bodyMedium)
                                    }
                                }
                            }
                            if (showSolutions || picked != null) {
                                Text(
                                    "Answer: ${letters[q.correctIndex]} — ${q.explanation}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
