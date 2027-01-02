package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.DocumentExporter
import com.example.core.rememberStudyAudioPlayer
import com.example.data.BilingualTricksCatalog
import com.example.data.ContentLanguage
import com.example.data.ExamFactsCatalog
import com.example.data.FACT_LEVELS
import com.example.data.FACT_SUBJECTS
import com.example.data.OFFLINE_DRILL_TOPICS
import com.example.data.model.AiFactCardResult
import com.example.data.model.ExamFactTopic
import com.example.ui.components.OfflineNoticeBanner
import com.example.ui.viewmodel.ToolStatus
import com.example.ui.viewmodel.ToolsViewModel

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun SubjectFactsScreen(
    toolsViewModel: ToolsViewModel,
    isOnline: Boolean,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit,
    bookmarkedIds: Set<String> = emptySet(),
    onToggleBookmark: (String) -> Unit = {},
    onOpenReadingMode: (String?) -> Unit = {}
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    val audioPlayer = rememberStudyAudioPlayer()
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val activeSpeechId by audioPlayer.activeKey.collectAsStateWithLifecycle()
    val status by toolsViewModel.status.collectAsStateWithLifecycle()
    val aiFactCard by toolsViewModel.aiFactCard.collectAsStateWithLifecycle()
    val isRefreshing by toolsViewModel.isRefreshingSources.collectAsStateWithLifecycle()
    val liveTopics by toolsViewModel.liveTopics.collectAsStateWithLifecycle()
    val duplicateReport by toolsViewModel.lastDuplicateReport.collectAsStateWithLifecycle()

    var searchQuery by remember { mutableStateOf("") }
    var selectedLevel by remember { mutableStateOf("All") }
    var selectedSubject by remember { mutableStateOf("All") }
    var selectedExamTag by remember { mutableStateOf("All") }
    val globalStudyLang = com.example.data.LocalStudyLanguage.current
    var contentLang by remember(globalStudyLang) { mutableStateOf(globalStudyLang) }
    var expandedTopicId by remember { mutableStateOf<String?>(ExamFactsCatalog.allTopics.firstOrNull()?.id) }
    var quickQuizTopic by remember { mutableStateOf<ExamFactTopic?>(null) }

    val quickExamFilters = remember {
        listOf("All", "RSSB", "CET", "BCI", "RPSC", "SSC", "UPSC", "RRB", "NTPC", "IBPS", "REET", "CTET")
    }

    var showAiGenerator by remember { mutableStateOf(false) }
    var aiTopicInput by remember { mutableStateOf("") }
    var aiExamScopeInput by remember { mutableStateOf("National & State PSC") }

    val allCombinedTopics = remember(liveTopics) { liveTopics + ExamFactsCatalog.allTopics }
    val filteredTopics = remember(searchQuery, selectedLevel, selectedSubject, selectedExamTag, allCombinedTopics) {
        allCombinedTopics.filter { item ->
            val levelMatch = selectedLevel == "All" ||
                item.level.equals("Both", ignoreCase = true) ||
                item.level.equals(selectedLevel, ignoreCase = true)
            val subjectMatch = selectedSubject == "All" ||
                item.subject.equals(selectedSubject, ignoreCase = true)
            val examTagMatch = selectedExamTag == "All" ||
                item.topic.contains(selectedExamTag, true) ||
                item.examTags.any { it.contains(selectedExamTag, true) }
            val q = searchQuery.trim()
            val queryMatch = q.isBlank() ||
                item.topic.contains(q, true) ||
                item.subject.contains(q, true) ||
                item.examTags.any { it.contains(q, true) } ||
                item.facts.any { it.contains(q, true) }
            levelMatch && subjectMatch && examTagMatch && queryMatch
        }
    }

    val isLoading = status is ToolStatus.Loading

    PullToRefreshBox(
        isRefreshing = isRefreshing,
        onRefresh = { toolsViewModel.refreshFromMultipleSources(isOnline) },
        modifier = Modifier.fillMaxSize()
    ) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                val report = duplicateReport
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${allCombinedTopics.size} topics • Pull down to fetch & deduplicate",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    androidx.compose.material3.TextButton(
                        onClick = { toolsViewModel.runDuplicateAudit() },
                        modifier = Modifier.testTag("facts_check_duplicates_button")
                    ) {
                        Text(
                            if (report == null) "Check Duplicates"
                            else "${report.duplicateTopicsFound + report.duplicateQuestionsFound} dup(s)"
                        )
                    }
                }
            }
            // Language Mode Switcher (English / हिंदी / Both)
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Rounded.Translate,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    ContentLanguage.entries.forEach { lang ->
                        FilterChip(
                            selected = contentLang == lang,
                            onClick = { contentLang = lang },
                            label = { Text(lang.label, fontWeight = FontWeight.SemiBold) },
                            modifier = Modifier.testTag("facts_lang_${lang.name.lowercase()}")
                        )
                    }
                }
            }
            // Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("facts_back_button")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Important Exam Facts", style = MaterialTheme.typography.headlineSmall)
                        Text(
                            text = "Subject-wise high-yield notes for National & State exams",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(
                        onClick = { onOpenReadingMode(expandedTopicId) },
                        modifier = Modifier.testTag("facts_open_reading_mode")
                    ) {
                        Icon(
                            Icons.Rounded.MenuBook,
                            contentDescription = "Open in Reading Mode",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    FilterChip(
                        selected = showAiGenerator,
                        onClick = { showAiGenerator = !showAiGenerator },
                        label = { Text("AI Facts", style = MaterialTheme.typography.labelSmall) },
                        leadingIcon = {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                        },
                        modifier = Modifier.testTag("facts_toggle_ai_chip")
                    )
                }
            }

            if (!isOnline) {
                item {
                    OfflineNoticeBanner(
                        visible = true,
                        message = "Offline Vault ready: ${ExamFactsCatalog.allTopics.sumOf { it.facts.size }}+ curated facts plus unlimited Quant, Reasoning & GK drills work anytime without internet."
                    )
                }
            }

            // Unlimited Offline Practice Drill Generator
            item {
                var drillTopic by remember { mutableStateOf(OFFLINE_DRILL_TOPICS.first()) }
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Unlimited Offline Practice Generator",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Generate fresh shuffled Quant, Reasoning, Polity, History, Geography, Science, Computer & State PSC packs offline directly into Exam Prep.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            OFFLINE_DRILL_TOPICS.forEach { t ->
                                FilterChip(
                                    selected = drillTopic == t,
                                    onClick = { drillTopic = t },
                                    label = { Text(t, style = MaterialTheme.typography.labelSmall) }
                                )
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { toolsViewModel.generateOfflineDrillPack(drillTopic, count = 12, asQuiz = true) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("facts_generate_offline_quiz_button")
                            ) {
                                Text("Build 12-Q Quiz", maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = { toolsViewModel.generateOfflineDrillPack(drillTopic, count = 16, asQuiz = false) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("facts_generate_offline_deck_button")
                            ) {
                                Text("Build 16 Cards", maxLines = 1)
                            }
                        }
                    }
                }
            }

            // AI Fact Generator Panel
            if (showAiGenerator) {
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(20.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "Generate Custom Topic Facts (AI)",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "Need facts on a specific state, amendment, treaty, or formula chapter? Generate & save offline as Notes or Flashcards.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            OutlinedTextField(
                                value = aiTopicInput,
                                onValueChange = { aiTopicInput = it },
                                label = { Text("Topic (e.g., Bihar Rivers, Ramsar Sites, Trigonometry)") },
                                singleLine = true,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("facts_ai_topic_input")
                            )
                            OutlinedTextField(
                                value = aiExamScopeInput,
                                onValueChange = { aiExamScopeInput = it },
                                label = { Text("Target Exam (National / State)") },
                                placeholder = { Text("e.g., BPSC, UPPSC, UPSC CSE, SSC CGL") },
                                singleLine = true,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            )
                            Button(
                                onClick = {
                                    toolsViewModel.generateAiSubjectFacts(
                                        subject = selectedSubject,
                                        topic = aiTopicInput,
                                        examScope = aiExamScopeInput,
                                        isOnline = isOnline
                                    )
                                },
                                enabled = !isLoading && aiTopicInput.isNotBlank(),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("facts_ai_generate_button")
                            ) {
                                if (isLoading) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(18.dp),
                                        strokeWidth = 2.dp,
                                        color = MaterialTheme.colorScheme.onPrimary
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text((status as? ToolStatus.Loading)?.label ?: "Generating…")
                                } else {
                                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Generate 12 High-Yield Facts")
                                }
                            }
                        }
                    }
                }
            }

            if (status is ToolStatus.Error) {
                item {
                    val err = (status as ToolStatus.Error).message
                    Surface(
                        color = MaterialTheme.colorScheme.errorContainer,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.ErrorOutline, contentDescription = null, tint = MaterialTheme.colorScheme.onErrorContainer)
                            Text(err, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onErrorContainer, modifier = Modifier.weight(1f))
                            IconButton(onClick = { toolsViewModel.clearError() }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Dismiss")
                            }
                        }
                    }
                }
            }

            // Generated AI Fact Card
            aiFactCard?.let { generated ->
                item {
                    AiGeneratedFactCard(
                        card = generated,
                        isPlaying = isSpeaking && activeSpeechId == "ai_facts_${generated.title}",
                        onToggleAudio = {
                            val spoken = buildString {
                                append(generated.title).append(". ")
                                generated.facts.forEach { append(it).append(" ") }
                                if (generated.quickMnemonic.isNotBlank()) {
                                    append("Memory hook: ").append(generated.quickMnemonic)
                                }
                            }
                            audioPlayer.toggle("ai_facts_${generated.title}", spoken)
                        },
                        onSaveNotes = {
                            toolsViewModel.saveFactsToNotes(generated.title, generated.subject, generated.facts, generated.quickMnemonic)
                        },
                        onSaveDeck = {
                            toolsViewModel.saveFactsToFlashcards(generated.title, generated.subject, generated.facts)
                        },
                        onExportPdf = {
                            val body = generated.facts.mapIndexed { i, f -> "${i + 1}. $f" }.joinToString("\n") +
                                if (generated.quickMnemonic.isNotBlank()) "\n\nMemory Hook: ${generated.quickMnemonic}" else ""
                            DocumentExporter.exportPdfAndShare(context, generated.title, "${generated.subject} • ${generated.targetExams}", body)
                                .onFailure { onShowMessage("Could not export PDF.") }
                        },
                        onExportDocx = {
                            val body = generated.facts.mapIndexed { i, f -> "${i + 1}. $f" }.joinToString("\n") +
                                if (generated.quickMnemonic.isNotBlank()) "\n\nMemory Hook: ${generated.quickMnemonic}" else ""
                            DocumentExporter.exportDocxAndShare(context, generated.title, "${generated.subject} • ${generated.targetExams}", body)
                                .onFailure { onShowMessage("Could not export DOCX.") }
                        }
                    )
                }
            }

            // Search bar
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search articles, rivers, vitamins, UPPSC, BPSC, SSC…") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Clear search")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("facts_search_input")
                )
            }

            // National / State Filter Chips
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FACT_LEVELS.forEach { lvl ->
                        FilterChip(
                            selected = selectedLevel == lvl,
                            onClick = { selectedLevel = lvl },
                            label = { Text(if (lvl == "All") "All Exams" else "$lvl Exams") }
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = "${filteredTopics.size} topics",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Exam-Wise Quick Filter Chips
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Exam:",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    quickExamFilters.forEach { tag ->
                        FilterChip(
                            selected = selectedExamTag == tag,
                            onClick = { selectedExamTag = tag },
                            label = { Text(if (tag == "All") "All" else tag) },
                            modifier = Modifier.testTag("facts_exam_chip_${tag.lowercase()}")
                        )
                    }
                }
            }

            // Subject Filter Chips
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FACT_SUBJECTS.forEach { subj ->
                        FilterChip(
                            selected = selectedSubject == subj,
                            onClick = { selectedSubject = subj },
                            label = { Text(subj, style = MaterialTheme.typography.labelMedium) }
                        )
                    }
                }
            }

            if (filteredTopics.isEmpty()) {
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(36.dp))
                            Text("No offline topics matched", style = MaterialTheme.typography.titleMedium)
                            Text(
                                "Try AI Facts above to generate custom revision notes for any subject or state exam.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(filteredTopics, key = { it.id }) { topic ->
                    val speechKey = "fact_${topic.id}"
                    val bMeta = remember(topic.id) { BilingualTricksCatalog.metaFor(topic) }
                    ExamFactTopicCard(
                        topic = topic,
                        contentLang = contentLang,
                        expanded = expandedTopicId == topic.id,
                        isPlaying = isSpeaking && activeSpeechId == speechKey,
                        isBookmarked = bookmarkedIds.contains(topic.id),
                        onToggleBookmark = { onToggleBookmark(topic.id) },
                        onQuickQuiz = { quickQuizTopic = topic },
                        onToggleExpand = {
                            expandedTopicId = if (expandedTopicId == topic.id) null else topic.id
                        },
                        onToggleAudio = {
                            val spoken = "${topic.topic}. Short trick: ${bMeta.trickEn}. ${topic.facts.joinToString(" ")}"
                            audioPlayer.toggle(speechKey, spoken)
                        },
                        onSaveNotes = {
                            toolsViewModel.saveFactsToNotes(topic.topic, topic.subject, listOf("Short Trick: ${bMeta.trickEn} | ट्रिक: ${bMeta.trickHi}") + topic.facts)
                        },
                        onSaveDeck = {
                            toolsViewModel.saveFactsToFlashcards(topic.topic, topic.subject, topic.facts)
                        },
                        onExportPdf = {
                            val body = buildString {
                                appendLine("SHORT TRICK: ${bMeta.trickEn}")
                                appendLine("शॉर्ट ट्रिक: ${bMeta.trickHi}")
                                appendLine()
                                topic.facts.forEachIndexed { idx, f ->
                                    appendLine("FACT ${idx + 1}: $f")
                                    if (contentLang != ContentLanguage.ENGLISH) {
                                        appendLine("हिंदी: ${BilingualTricksCatalog.factToHindiLine(topic, idx, f)}")
                                    }
                                    appendLine()
                                }
                            }
                            DocumentExporter.exportPdfAndShare(
                                context,
                                topic.topic,
                                "${topic.subject} • ${topic.examTags.joinToString(", ")}",
                                body
                            ).onFailure { onShowMessage("Could not export PDF.") }
                        },
                        onExportDocx = {
                            val body = "SHORT TRICK: ${bMeta.trickEn}\nशॉर्ट ट्रिक: ${bMeta.trickHi}\n\n" +
                                topic.facts.mapIndexed { idx, f -> "FACT ${idx + 1}: $f" }.joinToString("\n")
                            DocumentExporter.exportDocxAndShare(
                                context,
                                topic.topic,
                                "${topic.subject} • ${topic.examTags.joinToString(", ")}",
                                body
                            ).onFailure { onShowMessage("Could not export DOCX.") }
                        }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
    }

    quickQuizTopic?.let { qTopic ->
        var idx by remember(qTopic.id) { mutableStateOf(0) }
        var revealed by remember(qTopic.id) { mutableStateOf(false) }
        val factList = qTopic.facts.take(5)
        val currentFact = factList.getOrNull(idx).orEmpty()
        val parts = currentFact.split(":", limit = 2)
        val prompt = if (parts.size == 2) "Recall key facts about: ${parts[0].trim()}?" else "Recall point #${idx + 1} from ${qTopic.topic}:"
        val answer = if (parts.size == 2) parts[1].trim() else currentFact

        AlertDialog(
            onDismissRequest = { quickQuizTopic = null },
            title = { Text("Quick Recall (${idx + 1}/${factList.size})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(qTopic.topic, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                    Text(prompt, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    if (revealed) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(answer, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(10.dp))
                        }
                    } else {
                        OutlinedButton(onClick = { revealed = true }, modifier = Modifier.fillMaxWidth()) {
                            Text("Reveal Answer")
                        }
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (idx + 1 < factList.size) {
                        idx++
                        revealed = false
                    } else {
                        quickQuizTopic = null
                    }
                }) {
                    Text(if (idx + 1 < factList.size) "Next" else "Done")
                }
            },
            dismissButton = {
                OutlinedButton(onClick = { quickQuizTopic = null }) { Text("Close") }
            }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ExamFactTopicCard(
    topic: ExamFactTopic,
    contentLang: ContentLanguage = ContentLanguage.BOTH,
    expanded: Boolean,
    isPlaying: Boolean,
    isBookmarked: Boolean = false,
    onToggleBookmark: () -> Unit = {},
    onQuickQuiz: () -> Unit = {},
    onToggleExpand: () -> Unit,
    onToggleAudio: () -> Unit,
    onSaveNotes: () -> Unit,
    onSaveDeck: () -> Unit,
    onExportPdf: () -> Unit,
    onExportDocx: () -> Unit
) {
    val meta = remember(topic.id) { BilingualTricksCatalog.metaFor(topic) }
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggleExpand),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = topic.subject,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = if (topic.level == "Both") "National & State" else "${topic.level} Exams",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Text(
                        text = if (contentLang == ContentLanguage.HINDI) meta.hindiTitle else topic.topic,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    if (contentLang == ContentLanguage.BOTH) {
                        Text(
                            text = meta.hindiTitle,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Text(
                        text = "${topic.facts.size} facts + Short Trick • ${topic.examTags.joinToString(", ")}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onToggleExpand) {
                    Icon(
                        imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = if (expanded) "Collapse topic" else "Expand topic"
                    )
                }
            }

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))

                    // Highlighted Short Trick / शॉर्ट ट्रिक Banner
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    Icons.Rounded.Lightbulb,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = if (contentLang == ContentLanguage.HINDI) "शॉर्ट ट्रिक (याद रखने का तरीका)" else "Short Trick / शॉर्ट ट्रिक",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                            }
                            if (contentLang != ContentLanguage.HINDI) {
                                Text(
                                    text = meta.trickEn,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                            }
                            if (contentLang != ContentLanguage.ENGLISH) {
                                Text(
                                    text = meta.trickHi,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                            }
                        }
                    }

                    // Individual Scannable Fact Cards
                    topic.facts.forEachIndexed { idx, fact ->
                        val parts = fact.split(":", limit = 2)
                        val hasLead = parts.size == 2 && parts[0].length <= 42
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = if (contentLang == ContentLanguage.HINDI) "तथ्य ${idx + 1}" else "FACT ${idx + 1}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                    )
                                }
                                if (contentLang != ContentLanguage.HINDI) {
                                    if (hasLead) {
                                        Text(
                                            text = parts[0].trim(),
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = parts[1].trim(),
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    } else {
                                        Text(
                                            text = fact,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                                if (contentLang != ContentLanguage.ENGLISH) {
                                    val hiLine = remember(topic.id, idx, fact) {
                                        BilingualTricksCatalog.factToHindiLine(topic, idx, fact)
                                    }
                                    Text(
                                        text = if (contentLang == ContentLanguage.BOTH) "हिंदी: $hiLine" else hiLine,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = if (contentLang == ContentLanguage.BOTH) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        OutlinedButton(onClick = onQuickQuiz) {
                            Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Quick Quiz")
                        }
                        OutlinedButton(onClick = onToggleBookmark) {
                            Icon(if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (isBookmarked) "Saved" else "Bookmark")
                        }
                        OutlinedButton(onClick = onToggleAudio) {
                            Icon(if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (isPlaying) "Stop" else "Listen")
                        }
                        OutlinedButton(onClick = onSaveNotes) {
                            Icon(Icons.Rounded.BookmarkAdd, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Save Note")
                        }
                        OutlinedButton(onClick = onSaveDeck) {
                            Icon(Icons.Rounded.Style, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Flashcards")
                        }
                        OutlinedButton(onClick = onExportPdf) {
                            Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("PDF")
                        }
                        OutlinedButton(onClick = onExportDocx) {
                            Icon(Icons.Rounded.Description, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("DOCX")
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AiGeneratedFactCard(
    card: AiFactCardResult,
    isPlaying: Boolean,
    onToggleAudio: () -> Unit,
    onSaveNotes: () -> Unit,
    onSaveDeck: () -> Unit,
    onExportPdf: () -> Unit,
    onExportDocx: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("facts_ai_result_card")
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                Column(modifier = Modifier.weight(1f)) {
                    Text(card.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(
                        "${card.subject} • ${card.targetExams}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            card.facts.forEachIndexed { idx, fact ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Top) {
                    Text("${idx + 1}.", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.tertiary)
                    Text(fact, style = MaterialTheme.typography.bodyMedium)
                }
            }
            if (card.quickMnemonic.isNotBlank()) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Memory Hook: ${card.quickMnemonic}",
                        style = MaterialTheme.typography.bodySmall,
                        fontStyle = FontStyle.Italic,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                OutlinedButton(onClick = onToggleAudio) {
                    Icon(if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (isPlaying) "Stop" else "Listen")
                }
                OutlinedButton(onClick = onSaveNotes) {
                    Icon(Icons.Rounded.BookmarkAdd, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Save Note")
                }
                OutlinedButton(onClick = onSaveDeck) {
                    Icon(Icons.Rounded.Style, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Flashcards")
                }
                OutlinedButton(onClick = onExportPdf) {
                    Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("PDF")
                }
                OutlinedButton(onClick = onExportDocx) {
                    Icon(Icons.Rounded.Description, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("DOCX")
                }
            }
        }
    }
}
