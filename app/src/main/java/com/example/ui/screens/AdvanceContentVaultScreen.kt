package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.LastReadTracker
import com.example.core.PrintableSheetExporter
import com.example.core.rememberStudyAudioPlayer
import com.example.data.AdvanceContentHub
import com.example.data.AdvancePackDomain
import com.example.data.AdvanceStudyEntry
import com.example.data.GradedBilingualMcq
import com.example.data.QuestionDifficulty
import com.example.data.model.ActiveToolOverlay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdvanceContentVaultScreen(
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val audioPlayer = rememberStudyAudioPlayer()
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val activeAudioKey by audioPlayer.activeKey.collectAsStateWithLifecycle()

    var selectedTab by rememberSaveable { mutableIntStateOf(0) } // 0 = Study Packs, 1 = Auto Quiz
    var selectedExam by rememberSaveable { mutableStateOf("All") }
    var selectedDomainName by rememberSaveable { mutableStateOf("ALL") }
    var selectedPackId by rememberSaveable { mutableStateOf("ALL") }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedDifficultyName by rememberSaveable { mutableStateOf("ALL") }
    val selectedQuizAnswers = remember { mutableStateMapOf<String, Int>() }

    val selectedDomain = remember(selectedDomainName) {
        if (selectedDomainName == "ALL") null
        else runCatching { AdvancePackDomain.valueOf(selectedDomainName) }.getOrNull()
    }

    val visiblePacks = remember(selectedExam, selectedDomain) {
        AdvanceContentHub.packsForExam(selectedExam)
            .filter { selectedDomain == null || it.domain == selectedDomain }
    }

    val filteredEntries = remember(selectedExam, selectedDomain, selectedPackId, searchQuery) {
        val allowedPackIds = visiblePacks.map { it.id }.toSet()
        val q = searchQuery.trim().lowercase()
        AdvanceContentHub.allEntries.filter { entry ->
            entry.packId in allowedPackIds &&
                (selectedPackId == "ALL" || entry.packId == selectedPackId) &&
                (q.isEmpty() ||
                    entry.titleEn.lowercase().contains(q) ||
                    entry.titleHi.lowercase().contains(q) ||
                    entry.bodyEn.lowercase().contains(q) ||
                    entry.bodyHi.lowercase().contains(q) ||
                    entry.tag.lowercase().contains(q) ||
                    entry.snippetOrFormula.lowercase().contains(q))
        }
    }

    val filteredQuiz = remember(selectedExam, selectedDifficultyName) {
        val diff = if (selectedDifficultyName == "ALL") null
        else runCatching { QuestionDifficulty.valueOf(selectedDifficultyName) }.getOrNull()
        AdvanceContentHub.mcqsForExam(selectedExam)
            .filter { diff == null || it.difficulty == diff }
    }

    val quizCorrect = remember(filteredQuiz, selectedQuizAnswers.toMap()) {
        filteredQuiz.count { selectedQuizAnswers[it.mcq.id] == it.mcq.correctIndex }
    }
    val quizAttempted = remember(filteredQuiz, selectedQuizAnswers.toMap()) {
        filteredQuiz.count { selectedQuizAnswers.containsKey(it.mcq.id) }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Advance Content Vault",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "उन्नत अध्ययन कोष • ${AdvanceContentHub.allPacks.size} पैक • ${AdvanceContentHub.allEntries.size} नोट्स",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            audioPlayer.stop()
                            onBack()
                        },
                        modifier = Modifier.testTag("adv_vault_back")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back / वापस"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            val pairs = filteredEntries.map { e ->
                                "${e.titleEn} (${e.titleHi})" to "${e.bodyEn}\n${e.bodyHi}" +
                                    if (e.snippetOrFormula.isNotBlank()) "\n${e.snippetOrFormula}" else ""
                            }
                            if (pairs.isEmpty()) {
                                onShowMessage("No notes to export / निर्यात हेतु नोट्स नहीं हैं")
                                return@IconButton
                            }
                            val result = PrintableSheetExporter.exportTwoColumnCheatSheet(
                                context = context,
                                title = "ScholarDesk_Advance_${selectedExam}",
                                subtitle = "${pairs.size} bilingual notes • Exam filter: $selectedExam",
                                entries = pairs
                            )
                            result.onSuccess {
                                onShowMessage("PDF ready to print or share / PDF तैयार है")
                            }.onFailure { err ->
                                onShowMessage("PDF export failed: ${err.localizedMessage ?: "error"}")
                            }
                        },
                        modifier = Modifier.testTag("adv_export_pdf_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PictureAsPdf,
                            contentDescription = "Export Cheat Sheet PDF / PDF निर्यात"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            PrimaryTabRow(selectedTabIndex = selectedTab) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = {
                        selectedTab = 0
                        LastReadTracker.record(
                            context,
                            ActiveToolOverlay.ADVANCE_CONTENT_VAULT,
                            detailLabel = "Study Packs / अध्ययन कोष ($selectedExam)",
                            itemIndex = 0
                        )
                    },
                    text = { Text("Study Packs (${AdvanceContentHub.allPacks.size})") },
                    icon = { Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp)) },
                    modifier = Modifier.testTag("adv_tab_packs")
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = {
                        selectedTab = 1
                        LastReadTracker.record(
                            context,
                            ActiveToolOverlay.ADVANCE_CONTENT_VAULT,
                            detailLabel = "Auto Quiz / त्वरित क्विज़ ($selectedExam)",
                            itemIndex = 1
                        )
                    },
                    text = { Text("Auto Quiz (${filteredQuiz.size})") },
                    icon = { Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(18.dp)) },
                    modifier = Modifier.testTag("adv_tab_quiz")
                )
            }

            // Exam Auto-Match Filter Row (shared between Study Packs & Quiz)
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(AdvanceContentHub.examFilters, key = { it }) { exam ->
                    FilterChip(
                        selected = selectedExam == exam,
                        onClick = {
                            selectedExam = exam
                            selectedPackId = "ALL"
                            LastReadTracker.record(
                                context,
                                ActiveToolOverlay.ADVANCE_CONTENT_VAULT,
                                detailLabel = "$exam Packs / पैक",
                                itemIndex = selectedTab
                            )
                        },
                        label = { Text(exam) },
                        modifier = Modifier.testTag("adv_exam_${exam.lowercase()}")
                    )
                }
            }

            if (selectedTab == 0) {
                // Search Box
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search topic, formula, SQL, संधि, मुहावरा...") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Rounded.Clear, contentDescription = "Clear search")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .testTag("adv_search")
                )

                // Domain Filter Row
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item(key = "domain_all") {
                        FilterChip(
                            selected = selectedDomainName == "ALL",
                            onClick = {
                                selectedDomainName = "ALL"
                                selectedPackId = "ALL"
                            },
                            label = { Text("All / सभी (${AdvanceContentHub.packsForExam(selectedExam).size})") },
                            modifier = Modifier.testTag("adv_domain_all")
                        )
                    }
                    items(AdvancePackDomain.entries, key = { it.name }) { domain ->
                        FilterChip(
                            selected = selectedDomainName == domain.name,
                            onClick = {
                                selectedDomainName = domain.name
                                selectedPackId = "ALL"
                            },
                            label = { Text(domain.labelEn) },
                            modifier = Modifier.testTag("adv_domain_${domain.name.lowercase()}")
                        )
                    }
                }

                // Pack Filter Row
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 2.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item(key = "pack_all") {
                        FilterChip(
                            selected = selectedPackId == "ALL",
                            onClick = { selectedPackId = "ALL" },
                            label = { Text("All Notes (${filteredEntries.size})") }
                        )
                    }
                    items(visiblePacks, key = { it.id }) { pack ->
                        FilterChip(
                            selected = selectedPackId == pack.id,
                            onClick = { selectedPackId = pack.id },
                            label = { Text(pack.titleEn, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            modifier = Modifier.testTag("adv_pack_${pack.id}")
                        )
                    }
                }

                Spacer(Modifier.height(6.dp))

                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("adv_list")
                ) {
                    if (filteredEntries.isEmpty()) {
                        item(key = "empty") {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "No matching notes found. Try clearing search or changing exam filter.\nकोई नोट नहीं मिला। खोज साफ करें या अन्य परीक्षा चुनें।",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        }
                    } else {
                        items(filteredEntries, key = { it.id }) { entry ->
                            val packMeta = AdvanceContentHub.packById(entry.packId)
                            val playingThis = isSpeaking && activeAudioKey == entry.id
                            AdvanceEntryCard(
                                entry = entry,
                                packLabelEn = packMeta?.titleEn.orEmpty(),
                                isPlaying = playingThis,
                                onToggleAudio = {
                                    audioPlayer.toggle(
                                        key = entry.id,
                                        text = "${entry.titleEn}. ${entry.bodyEn}. ${entry.titleHi}. ${entry.bodyHi}",
                                        autoDetectLanguage = true
                                    )
                                },
                                onCopy = {
                                    val fullText = buildString {
                                        append(entry.titleEn).append(" / ").append(entry.titleHi).append("\n")
                                        append(entry.bodyEn).append("\n")
                                        append(entry.bodyHi)
                                        if (entry.snippetOrFormula.isNotBlank()) {
                                            append("\n").append(entry.snippetOrFormula)
                                        }
                                    }
                                    clipboard.setText(AnnotatedString(fullText))
                                    onShowMessage("Copied note / नोट कॉपी हुआ")
                                }
                            )
                        }
                    }
                    item(key = "bottom_pad") { Spacer(Modifier.height(24.dp)) }
                }
            } else {
                // Difficulty Filter Row for Auto Quiz
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item(key = "diff_all") {
                        FilterChip(
                            selected = selectedDifficultyName == "ALL",
                            onClick = { selectedDifficultyName = "ALL" },
                            label = { Text("All Levels / सभी स्तर") }
                        )
                    }
                    items(QuestionDifficulty.entries, key = { it.name }) { diff ->
                        FilterChip(
                            selected = selectedDifficultyName == diff.name,
                            onClick = { selectedDifficultyName = diff.name },
                            label = { Text("${diff.labelEn} / ${diff.labelHi}") },
                            modifier = Modifier.testTag("adv_diff_${diff.name.lowercase()}")
                        )
                    }
                }

                // Live Quiz Score Strip
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Score: $quizCorrect / $quizAttempted attempted (${filteredQuiz.size} total)",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        if (quizAttempted > 0) {
                            OutlinedButton(
                                onClick = { selectedQuizAnswers.clear() },
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                            ) {
                                Text("Reset")
                            }
                        }
                    }
                }

                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("adv_quiz_list")
                ) {
                    items(filteredQuiz, key = { it.mcq.id }) { item ->
                        AdvanceQuizCard(
                            graded = item,
                            selectedOption = selectedQuizAnswers[item.mcq.id],
                            onSelectOption = { idx ->
                                if (!selectedQuizAnswers.containsKey(item.mcq.id)) {
                                    selectedQuizAnswers[item.mcq.id] = idx
                                }
                            }
                        )
                    }
                    item(key = "quiz_bottom_pad") { Spacer(Modifier.height(24.dp)) }
                }
            }
        }
    }
}

@Composable
private fun AdvanceEntryCard(
    entry: AdvanceStudyEntry,
    packLabelEn: String,
    isPlaying: Boolean,
    onToggleAudio: () -> Unit,
    onCopy: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Text(
                            text = entry.tag,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    if (packLabelEn.isNotBlank()) {
                        Text(
                            text = packLabelEn,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onToggleAudio) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = if (isPlaying) "Stop audio" else "Listen note / ऑडियो सुनें",
                            tint = if (isPlaying) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(onClick = onCopy) {
                        Icon(
                            imageVector = Icons.Rounded.ContentCopy,
                            contentDescription = "Copy note / कॉपी करें",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Text(
                text = entry.titleEn,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = entry.titleHi,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = entry.bodyEn,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
            Text(
                text = entry.bodyHi,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (entry.snippetOrFormula.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHighest,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = entry.snippetOrFormula,
                        style = MaterialTheme.typography.bodySmall,
                        fontFamily = FontFamily.Monospace,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun AdvanceQuizCard(
    graded: GradedBilingualMcq,
    selectedOption: Int?,
    onSelectOption: (Int) -> Unit
) {
    val q = graded.mcq
    val answered = selectedOption != null
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = when (graded.difficulty) {
                        QuestionDifficulty.EASY -> MaterialTheme.colorScheme.secondaryContainer
                        QuestionDifficulty.MEDIUM -> MaterialTheme.colorScheme.tertiaryContainer
                        QuestionDifficulty.HARD -> MaterialTheme.colorScheme.errorContainer
                    }
                ) {
                    Text(
                        text = "${graded.difficulty.labelEn} / ${graded.difficulty.labelHi}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Text(
                    text = q.subject,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(q.questionEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Text(q.questionHi, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)

            q.options.forEachIndexed { idx, opt ->
                val isSelected = selectedOption == idx
                val isCorrect = idx == q.correctIndex
                val bg = when {
                    !answered -> MaterialTheme.colorScheme.surface
                    isCorrect -> MaterialTheme.colorScheme.secondaryContainer
                    isSelected -> MaterialTheme.colorScheme.errorContainer
                    else -> MaterialTheme.colorScheme.surface
                }
                Surface(
                    onClick = { onSelectOption(idx) },
                    shape = RoundedCornerShape(12.dp),
                    color = bg,
                    tonalElevation = 1.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${('A' + idx)}. $opt",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.weight(1f)
                        )
                        if (answered && isCorrect) {
                            Spacer(Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "Correct",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                        } else if (answered && isSelected) {
                            Spacer(Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.Rounded.ErrorOutline,
                                contentDescription = "Incorrect",
                                tint = MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            if (answered) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHighest,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(q.explanationEn, style = MaterialTheme.typography.bodySmall)
                        Text(
                            q.explanationHi,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
