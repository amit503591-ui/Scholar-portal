package com.example.ui.screens

import android.content.Intent
import android.net.Uri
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
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.OpenInNew
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.DocumentExporter
import com.example.core.StudyAudioPlayer
import com.example.data.ContentLanguage
import com.example.data.OldPaperTrack
import com.example.data.OldPapersWithSolutionsCatalog
import com.example.data.SolvedOldPaper
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OldPapersWithSolutionsSection(
    track: OldPaperTrack,
    audioPlayer: StudyAudioPlayer,
    bookmarkedIds: Set<String> = emptySet(),
    onToggleBookmark: (String) -> Unit = {},
    onShowMessage: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val activeSpeechKey by audioPlayer.activeKey.collectAsStateWithLifecycle()

    val papers = remember(track) { OldPapersWithSolutionsCatalog.papersFor(track) }
    val groups = remember(papers) { listOf("All") + papers.map { it.examGroup }.distinct() }

    var selectedGroup by remember(track) { mutableStateOf("All") }
    var searchQuery by remember { mutableStateOf("") }
    val globalStudyLang = com.example.data.LocalStudyLanguage.current
    var contentLang by remember(globalStudyLang) { mutableStateOf(globalStudyLang) }
    var activePaper by remember(track) { mutableStateOf<SolvedOldPaper?>(null) }
    var showSolutions by remember { mutableStateOf(true) }
    var quizMode by remember { mutableStateOf(false) }
    val pickedOptions = remember { mutableStateMapOf<Int, Int>() }

    BackHandler(enabled = activePaper != null) {
        activePaper = null
        pickedOptions.clear()
        quizMode = false
    }

    val filtered = remember(papers, selectedGroup, searchQuery) {
        val q = searchQuery.trim()
        papers.filter { p ->
            val groupOk = selectedGroup == "All" || p.examGroup == selectedGroup
            val queryOk = q.isBlank() ||
                p.titleEn.contains(q, true) ||
                p.titleHi.contains(q, true) ||
                p.yearAndShift.contains(q, true) ||
                p.examGroup.contains(q, true) ||
                p.questions.any {
                    it.questionEn.contains(q, true) ||
                        it.questionHi.contains(q, true) ||
                        it.solutionEn.contains(q, true)
                }
            groupOk && queryOk
        }
    }

    fun exportPaperPdf(paper: SolvedOldPaper) {
        val letters = listOf("A", "B", "C", "D")
        val body = buildString {
            appendLine("${paper.yearAndShift}  |  ${paper.durationAndMarks}")
            appendLine("Marking: ${paper.negativeMarking}")
            appendLine(paper.noteEn)
            appendLine()
            paper.questions.forEach { q ->
                appendLine("Q${q.num}. [${q.sectionTag}] ${q.questionEn}")
                if (q.questionHi.isNotBlank() && q.questionHi != q.questionEn) {
                    appendLine("प्र.${q.num}. ${q.questionHi}")
                }
                if (q.isMcq) {
                    q.optionsEn.forEachIndexed { i, opt ->
                        appendLine("   ${letters.getOrElse(i) { "?" }}) $opt")
                    }
                    appendLine("   Answer: (${letters.getOrElse(q.correctIndex) { "?" }}) ${q.optionsEn.getOrElse(q.correctIndex) { "" }}")
                }
                appendLine("   Solution (EN): ${q.solutionEn}")
                appendLine("   हल (HI): ${q.solutionHi}")
                if (q.codeSnippet.isNotBlank()) {
                    appendLine("   --- Code / Format ---")
                    appendLine(q.codeSnippet)
                }
                if (q.shortTrickEn.isNotBlank()) {
                    appendLine("   Trick: ${q.shortTrickEn}")
                }
                appendLine()
            }
        }
        DocumentExporter.exportPdfAndShare(
            context = context,
            title = paper.titleEn,
            subtitle = "${track.label} • Solved Old Paper (${paper.yearAndShift})",
            body = body
        ).onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
    }

    val opened = activePaper
    if (opened != null) {
        val letters = remember { listOf("A", "B", "C", "D") }
        val mcqQuestions = remember(opened) { opened.questions.filter { it.isMcq } }
        val correctCount = mcqQuestions.count { pickedOptions[it.num] == it.correctIndex }
        val wrongCount = mcqQuestions.count { q -> pickedOptions[q.num]?.let { it != q.correctIndex } == true }
        val score = (correctCount * opened.positiveMarks) - (wrongCount * opened.negativeMarksFloat)
        val isPlaying = isSpeaking && activeSpeechKey == opened.id

        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().widthIn(max = 780.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                OutlinedButton(
                                    onClick = {
                                        activePaper = null
                                        pickedOptions.clear()
                                        quizMode = false
                                    },
                                    modifier = Modifier.testTag("old_paper_back_to_list")
                                ) {
                                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("All Papers")
                                }
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    IconButton(onClick = {
                                        val speech = buildString {
                                            append("${opened.titleEn}. ${opened.yearAndShift}. ")
                                            opened.questions.forEach { q ->
                                                append("Question ${q.num}: ${q.questionEn}. ")
                                                if (showSolutions || quizMode) {
                                                    if (q.isMcq) {
                                                        append("Answer ${letters.getOrElse(q.correctIndex) { "" }}: ${q.optionsEn.getOrElse(q.correctIndex) { "" }}. ")
                                                    }
                                                    append("${q.solutionEn}. ")
                                                }
                                            }
                                        }
                                        audioPlayer.toggle(opened.id, speech)
                                    }) {
                                        Icon(
                                            if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.VolumeUp,
                                            contentDescription = if (isPlaying) "Stop reading" else "Read paper aloud"
                                        )
                                    }
                                    IconButton(onClick = { exportPaperPdf(opened) }) {
                                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Export solved paper PDF")
                                    }
                                    IconButton(onClick = { onToggleBookmark(opened.id) }) {
                                        Icon(
                                            if (opened.id in bookmarkedIds) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                            contentDescription = "Bookmark paper"
                                        )
                                    }
                                }
                            }
                            if (contentLang != ContentLanguage.HINDI) {
                                Text(opened.titleEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            }
                            if (contentLang != ContentLanguage.ENGLISH) {
                                Text(opened.titleHi, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.primary)
                            }
                            Text(
                                "${opened.yearAndShift} • ${opened.durationAndMarks} • ${opened.negativeMarking}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                            )
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                FilterChip(
                                    selected = !quizMode,
                                    onClick = { quizMode = false; showSolutions = true },
                                    label = { Text("Solved Paper") },
                                    modifier = Modifier.testTag("old_paper_mode_solved")
                                )
                                if (mcqQuestions.isNotEmpty()) {
                                    FilterChip(
                                        selected = quizMode,
                                        onClick = { quizMode = true; showSolutions = false; pickedOptions.clear() },
                                        label = { Text("Practice Quiz") },
                                        modifier = Modifier.testTag("old_paper_mode_quiz")
                                    )
                                }
                                FilterChip(
                                    selected = showSolutions,
                                    onClick = { showSolutions = !showSolutions },
                                    leadingIcon = {
                                        Icon(
                                            if (showSolutions) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    },
                                    label = { Text(if (showSolutions) "Hide Solutions" else "Show Solutions") },
                                    modifier = Modifier.testTag("old_paper_toggle_solutions")
                                )
                            }
                            Row(
                                modifier = Modifier.horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                ContentLanguage.entries.forEach { lang ->
                                    FilterChip(
                                        selected = contentLang == lang,
                                        onClick = { contentLang = lang },
                                        label = { Text(lang.label) }
                                    )
                                }
                            }
                            if (quizMode && mcqQuestions.isNotEmpty()) {
                                Surface(
                                    color = MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        "Attempted: ${pickedOptions.size}/${mcqQuestions.size}  •  Correct: $correctCount  •  Wrong: $wrongCount  •  Score: ${String.format(Locale.US, "%.2f", score)}",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                items(opened.questions, key = { "${opened.id}_q_${it.num}" }) { q ->
                    val picked = pickedOptions[q.num]
                    val revealAnswer = showSolutions || (quizMode && picked != null)
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Surface(
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    "Q${q.num} • ${q.sectionTag}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                            if (contentLang != ContentLanguage.HINDI) {
                                Text(q.questionEn, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                            }
                            if (contentLang != ContentLanguage.ENGLISH && q.questionHi.isNotBlank() && q.questionHi != q.questionEn) {
                                Text(
                                    q.questionHi,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = if (contentLang == ContentLanguage.HINDI) FontWeight.Bold else FontWeight.Medium,
                                    color = if (contentLang == ContentLanguage.HINDI) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.primary
                                )
                            }

                            if (q.isMcq) {
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    q.optionsEn.forEachIndexed { idx, optEn ->
                                        val optHi = q.optionsHi.getOrElse(idx) { optEn }
                                        val displayOpt = when (contentLang) {
                                            ContentLanguage.ENGLISH -> optEn
                                            ContentLanguage.HINDI -> optHi
                                            ContentLanguage.BOTH -> if (optHi != optEn) "$optEn  /  $optHi" else optEn
                                        }
                                        val isCorrect = idx == q.correctIndex
                                        val isSelected = picked == idx
                                        val bg = when {
                                            revealAnswer && isCorrect -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.85f)
                                            quizMode && isSelected && !isCorrect -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.75f)
                                            isSelected -> MaterialTheme.colorScheme.secondaryContainer
                                            else -> MaterialTheme.colorScheme.surface
                                        }
                                        val borderColor = when {
                                            revealAnswer && isCorrect -> MaterialTheme.colorScheme.primary
                                            quizMode && isSelected && !isCorrect -> MaterialTheme.colorScheme.error
                                            else -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
                                        }
                                        Surface(
                                            color = bg,
                                            shape = RoundedCornerShape(10.dp),
                                            border = BorderStroke(if (revealAnswer && isCorrect) 1.5.dp else 1.dp, borderColor),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clip(RoundedCornerShape(10.dp))
                                                .clickable(enabled = quizMode) { pickedOptions[q.num] = idx }
                                        ) {
                                            Text(
                                                "${letters.getOrElse(idx) { "?" }}) $displayOpt",
                                                style = MaterialTheme.typography.bodyMedium,
                                                fontWeight = if (revealAnswer && isCorrect) FontWeight.Bold else FontWeight.Normal,
                                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                                            )
                                        }
                                    }
                                }
                            }

                            AnimatedVisibility(visible = revealAnswer) {
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    HorizontalDivider()
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalAlignment = Alignment.Top
                                    ) {
                                        Icon(
                                            Icons.Rounded.CheckCircle,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(18.dp).padding(top = 2.dp)
                                        )
                                        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                            Text(
                                                if (q.isMcq) "SOLUTION • ANS (${letters.getOrElse(q.correctIndex) { "?" }})"
                                                else "MODEL ANSWER / आदर्श उत्तर",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            if (contentLang != ContentLanguage.HINDI) {
                                                Text(q.solutionEn, style = MaterialTheme.typography.bodyMedium)
                                            }
                                            if (contentLang != ContentLanguage.ENGLISH && q.solutionHi.isNotBlank()) {
                                                Text(
                                                    q.solutionHi,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = if (contentLang == ContentLanguage.HINDI) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.primary
                                                )
                                            }
                                        }
                                    }
                                    if (q.codeSnippet.isNotBlank()) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.surfaceContainerHighest,
                                            shape = RoundedCornerShape(10.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text(
                                                q.codeSnippet,
                                                fontFamily = FontFamily.Monospace,
                                                style = MaterialTheme.typography.bodySmall,
                                                modifier = Modifier.padding(10.dp)
                                            )
                                        }
                                    }
                                    if (q.shortTrickEn.isNotBlank() || q.shortTrickHi.isNotBlank()) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f),
                                            shape = RoundedCornerShape(10.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(10.dp),
                                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                                verticalAlignment = Alignment.Top
                                            ) {
                                                Icon(
                                                    Icons.Rounded.Lightbulb,
                                                    contentDescription = null,
                                                    tint = MaterialTheme.colorScheme.tertiary,
                                                    modifier = Modifier.size(16.dp).padding(top = 2.dp)
                                                )
                                                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                                    if (contentLang != ContentLanguage.HINDI && q.shortTrickEn.isNotBlank()) {
                                                        Text("Trick: ${q.shortTrickEn}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                                                    }
                                                    if (contentLang != ContentLanguage.ENGLISH && q.shortTrickHi.isNotBlank()) {
                                                        Text("ट्रिक: ${q.shortTrickHi}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                                                    }
                                                }
                                            }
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
        return
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().widthIn(max = 780.dp).testTag("old_papers_list"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            "${track.label.uppercase()} • SOLVED OLD PAPERS",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            "${papers.size} Previous Year Papers With Complete Solutions",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Every paper includes bilingual (English + हिंदी) answers, step-by-step solutions, practice quiz mode, read-aloud audio & PDF export.",
                            style = MaterialTheme.typography.bodySmall
                        )
                        val portals = when (track) {
                            OldPaperTrack.PGDCA -> com.example.data.VmouVguExtendedOldPapersCatalog.pgdcaPortals
                            OldPaperTrack.BLIS -> com.example.data.VmouVguExtendedOldPapersCatalog.blisPortals
                            OldPaperTrack.CET -> emptyList()
                        }
                        if (portals.isNotEmpty()) {
                            Row(
                                modifier = Modifier.horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                portals.forEach { portal ->
                                    AssistChip(
                                        onClick = {
                                            runCatching {
                                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(portal.url)))
                                            }.onFailure { onShowMessage("Unable to open ${portal.label}") }
                                        },
                                        label = { Text(portal.label, style = MaterialTheme.typography.labelSmall) },
                                        leadingIcon = { Icon(Icons.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp)) },
                                        modifier = Modifier.testTag("old_paper_portal_${portal.label.lowercase().replace(Regex("[^a-z0-9]+"), "_")}")
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (groups.size > 2) {
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            groups.forEach { g ->
                                FilterChip(
                                    selected = selectedGroup == g,
                                    onClick = { selectedGroup = g },
                                    label = { Text(if (g == "All") "All (${papers.size})" else g) },
                                    modifier = Modifier.testTag("old_papers_group_${g.lowercase().replace(" ", "_")}")
                                )
                            }
                        }
                    }
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ContentLanguage.entries.forEach { lang ->
                            FilterChip(
                                selected = contentLang == lang,
                                onClick = { contentLang = lang },
                                label = { Text(lang.label) }
                            )
                        }
                    }
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Search old papers, year, subject, or topic…") },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth().testTag("old_papers_search_input")
                    )
                }
            }

            items(filtered, key = { it.id }) { paper ->
                val saved = paper.id in bookmarkedIds
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable {
                            activePaper = paper
                            pickedOptions.clear()
                            quizMode = false
                            showSolutions = true
                        }
                        .testTag("open_old_paper_${paper.id}")
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.size(44.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(Icons.Rounded.Description, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                }
                            }
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(6.dp)) {
                                        Text(
                                            paper.examGroup,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                        )
                                    }
                                    Surface(color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.8f), shape = RoundedCornerShape(6.dp)) {
                                        Text(
                                            paper.yearAndShift,
                                            style = MaterialTheme.typography.labelSmall,
                                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                                if (contentLang != ContentLanguage.HINDI) {
                                    Text(paper.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                }
                                if (contentLang != ContentLanguage.ENGLISH) {
                                    Text(paper.titleHi, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.primary)
                                }
                                Text(
                                    "${paper.durationAndMarks} • ${paper.questions.size} Solved Qs",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            IconButton(onClick = { onToggleBookmark(paper.id) }) {
                                Icon(
                                    if (saved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                    contentDescription = if (saved) "Remove bookmark" else "Bookmark paper"
                                )
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                            Button(
                                onClick = {
                                    activePaper = paper
                                    pickedOptions.clear()
                                    quizMode = false
                                    showSolutions = true
                                },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Open Solutions")
                            }
                            OutlinedButton(
                                onClick = { exportPaperPdf(paper) },
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Export PDF")
                            }
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}
