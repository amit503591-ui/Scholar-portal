package com.example.ui.screens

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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.CetOfflineHubStore
import com.example.core.DocumentExporter
import com.example.core.StudyAudioPlayer
import com.example.data.Cet5000QaBankEngine
import com.example.data.CetBankQa
import com.example.data.CetQaBilingualHelper
import com.example.data.CetQaCategory
import com.example.data.ContentLanguage

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Cet5000QaBankSection(
    audioPlayer: StudyAudioPlayer,
    bookmarkedIds: Set<String>,
    onToggleBookmark: (String) -> Unit,
    onShowMessage: (String) -> Unit,
    initialCategory: CetQaCategory? = null,
    hubStore: CetOfflineHubStore? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val listState = rememberLazyListState()
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val activeSpeechKey by audioPlayer.activeKey.collectAsStateWithLifecycle()

    var selectedCategory by remember(initialCategory) { mutableStateOf(initialCategory) }
    var pageIndex by remember(initialCategory) { mutableIntStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }
    var contentLang by remember { mutableStateOf(ContentLanguage.BOTH) }
    var showAllAnswers by remember { mutableStateOf(false) }
    var showJumpDialog by remember { mutableStateOf(false) }
    var showPaperBuilder by remember { mutableStateOf(false) }
    var jumpInput by remember { mutableStateOf("") }

    // Track user selected answers in Quiz Mode: qaId -> selectedOptionIndex (0..3, or 4 = E skipped)
    val selectedAnswers = remember { mutableStateMapOf<String, Int>() }
    var correctCount by remember { mutableIntStateOf(0) }
    var attemptedCount by remember { mutableIntStateOf(0) }

    val pageCount = remember(selectedCategory) { Cet5000QaBankEngine.pageCountFor(selectedCategory) }
    val isSearching = searchQuery.isNotBlank()

    val displayedItems = remember(selectedCategory, pageIndex, searchQuery) {
        if (isSearching) {
            Cet5000QaBankEngine.search(selectedCategory, searchQuery, maxResults = 60)
        } else {
            Cet5000QaBankEngine.loadPage(selectedCategory, pageIndex)
        }
    }

    LaunchedEffect(selectedCategory, pageIndex) {
        if (!isSearching) {
            listState.scrollToItem(0)
        }
    }

    fun exportPagePdf() {
        val letters = listOf("A", "B", "C", "D")
        val catName = selectedCategory?.label ?: "All CET Sections"
        val body = buildString {
            appendLine("CATEGORY: $catName  |  ${if (isSearching) "Search: $searchQuery" else "Page ${pageIndex + 1} of $pageCount"}")
            appendLine("RSMSSB 5-OPTION RULE: Darken Option (E) if skipping any question to avoid −1/3 penalty.")
            appendLine()
            displayedItems.forEach { qa ->
                val qHi = CetQaBilingualHelper.toHindiText(qa.question)
                appendLine("Q#${qa.globalNumber} [${qa.category.label} / ${qa.category.hindiLabel} • ${qa.formatTag}]")
                appendLine("EN: ${qa.question}")
                if (qHi != qa.question) appendLine("HI: $qHi")
                qa.options.forEachIndexed { i, opt ->
                    val oHi = CetQaBilingualHelper.optionToHindi(opt)
                    val optLine = if (oHi != opt) "$opt  /  $oHi" else opt
                    appendLine("   ${letters.getOrElse(i) { "?" }}) $optLine")
                }
                appendLine("   Ans (EN): (${letters.getOrElse(qa.correctIndex) { "?" }}) — ${qa.explanation}")
                appendLine("   उत्तर (HI): ${qa.hindiHint.ifBlank { CetQaBilingualHelper.toHindiText(qa.explanation) }}")
                appendLine("   Trick (EN): ${qa.shortTrick}")
                appendLine("   ट्रिक (HI): ${CetQaBilingualHelper.toHindiText(qa.shortTrick)}")
                appendLine()
            }
        }
        DocumentExporter.exportPdfAndShare(
            context = context,
            title = "CET 6,000+ Q&A Bank — $catName",
            subtitle = "${displayedItems.size} Questions & Solutions",
            body = body
        ).onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
    }

    fun readPageAloud() {
        val key = "cet_bank_page_${selectedCategory?.id ?: "all"}_$pageIndex"
        val letters = listOf("A", "B", "C", "D")
        val text = buildString {
            append("CET 6000 plus Question Bank. ${selectedCategory?.label ?: "All sections"}, page ${pageIndex + 1}. ")
            displayedItems.take(15).forEach { qa ->
                val qHi = CetQaBilingualHelper.toHindiText(qa.question)
                if (contentLang != ContentLanguage.HINDI) append("Question ${qa.globalNumber}: ${qa.question}. ")
                if (contentLang != ContentLanguage.ENGLISH) append("प्रश्न ${qa.globalNumber}: ${if (qHi != qa.question) qHi else qa.hindiHint}. ")
                val ansOpt = qa.options.getOrElse(qa.correctIndex) { "" }
                if (contentLang != ContentLanguage.HINDI) {
                    append("Answer: option ${letters.getOrElse(qa.correctIndex) { "" }}, $ansOpt. ${qa.explanation} ")
                }
                if (contentLang != ContentLanguage.ENGLISH) {
                    append("उत्तर: ${qa.hindiHint.ifBlank { CetQaBilingualHelper.toHindiText(qa.explanation) }}. ")
                }
                if (qa.shortTrick.isNotBlank()) append("Trick: ${qa.shortTrick}. ")
            }
        }
        audioPlayer.toggle(key, text)
    }

    val pageVoiceKey = "cet_bank_page_${selectedCategory?.id ?: "all"}_$pageIndex"
    val isReadingPage = isSpeaking && activeSpeechKey == pageVoiceKey

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header Summary Card
            item {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            "CET 10+2 & GRADUATION • COMPLETE PRACTICE BANK",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "${Cet5000QaBankEngine.totalCount} Verified Q&As (6,176+ with PDF Packs)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            "Curated Rajasthan GK, Polity, History, Economy, Science, Computer, Hindi & English Q&As (Direct, Reverse, Statement I & II, Not Matched) + exact Maths & Reasoning drills with Option (E) skip tracking.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.88f)
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        Icons.Rounded.Quiz,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    val acc = if (attemptedCount > 0) (correctCount * 100) / attemptedCount else 0
                                    Text(
                                        "Score: $correctCount/$attemptedCount ($acc%)",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            if (attemptedCount > 0) {
                                TextButton(onClick = {
                                    selectedAnswers.clear()
                                    correctCount = 0
                                    attemptedCount = 0
                                }) {
                                    Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Reset")
                                }
                            }
                        }
                    }
                }
            }

            // Category Filter Chips
            item {
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = selectedCategory == null,
                        onClick = {
                            selectedCategory = null
                            pageIndex = 0
                        },
                        label = { Text("All (${Cet5000QaBankEngine.totalCount})") },
                        modifier = Modifier.testTag("cet_bank_cat_all")
                    )
                    CetQaCategory.entries.forEach { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = {
                                selectedCategory = cat
                                pageIndex = 0
                            },
                            label = { Text("${cat.label} (${cat.count})") },
                            modifier = Modifier.testTag("cet_bank_cat_${cat.id}")
                        )
                    }
                }
            }

            // Controls: Study/Quiz Mode, Language, Voice Read Page, PDF Export
            item {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(
                        selected = showAllAnswers,
                        onClick = { showAllAnswers = !showAllAnswers },
                        leadingIcon = { Icon(Icons.Rounded.Visibility, contentDescription = null, modifier = Modifier.size(16.dp)) },
                        label = { Text(if (showAllAnswers) "Answers Shown" else "Quiz Mode") },
                        modifier = Modifier.testTag("cet_bank_toggle_answers")
                    )
                    ContentLanguage.entries.forEach { lang ->
                        FilterChip(
                            selected = contentLang == lang,
                            onClick = { contentLang = lang },
                            label = { Text(lang.label) }
                        )
                    }
                    OutlinedButton(
                        onClick = { readPageAloud() },
                        modifier = Modifier.testTag("cet_bank_read_page")
                    ) {
                        Icon(if (isReadingPage) Icons.Rounded.Stop else Icons.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (isReadingPage) "Stop Page" else "Voice Page")
                    }
                    OutlinedButton(
                        onClick = { exportPagePdf() },
                        modifier = Modifier.testTag("cet_bank_export_pdf")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("PDF Page")
                    }
                    OutlinedButton(
                        onClick = { showPaperBuilder = true },
                        modifier = Modifier.testTag("cet_bank_paper_omr_btn")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Paper + OMR")
                    }
                }
            }

            // Search Bar
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search all 6,000 Q&As (IGNP, Article 32, Binary, Sandhi…)") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Clear search")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth().testTag("cet_bank_search_input")
                )
            }

            // Pagination Bar (when not searching)
            if (!isSearching) {
                item {
                    PagerBar(
                        pageIndex = pageIndex,
                        pageCount = pageCount,
                        totalItems = Cet5000QaBankEngine.countFor(selectedCategory),
                        onPrev = { if (pageIndex > 0) pageIndex-- },
                        onNext = { if (pageIndex + 1 < pageCount) pageIndex++ },
                        onJumpClick = {
                            jumpInput = "${pageIndex + 1}"
                            showJumpDialog = true
                        }
                    )
                }
            } else {
                item {
                    Text(
                        "Showing ${displayedItems.size} match(es) for \"$searchQuery\" (max 60 shown)",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Q&A Cards
            items(displayedItems, key = { it.id }) { qa ->
                val userChoice = selectedAnswers[qa.id]
                val revealed = showAllAnswers || userChoice != null
                val bookmarked = qa.id in bookmarkedIds
                val isPlaying = isSpeaking && activeSpeechKey == qa.id

                CetBankQaCard(
                    qa = qa,
                    contentLang = contentLang,
                    userChoice = userChoice,
                    revealed = revealed,
                    bookmarked = bookmarked,
                    isPlaying = isPlaying,
                    onSelectOption = { optIdx ->
                        if (userChoice == null) {
                            selectedAnswers[qa.id] = optIdx
                            if (optIdx < 4) {
                                attemptedCount++
                                val isOk = optIdx == qa.correctIndex
                                hubStore?.recordQaSolved(1, qa.category.id, isOk)
                                if (isOk) {
                                    correctCount++
                                } else {
                                    hubStore?.addOrBumpMistake(
                                        id = qa.id,
                                        titleEn = qa.question,
                                        titleHi = qa.hindiHint.ifBlank { CetQaBilingualHelper.toHindiText(qa.question) },
                                        answerEn = "${qa.options.getOrElse(qa.correctIndex) { "" }} — ${qa.explanation}",
                                        answerHi = qa.hindiHint.ifBlank { CetQaBilingualHelper.toHindiText(qa.explanation) },
                                        sourceTag = qa.category.label
                                    )
                                }
                            }
                        }
                    },
                    onToggleBookmark = { onToggleBookmark(qa.id) },
                    onToggleVoice = {
                        val letters = listOf("A", "B", "C", "D")
                        val spoken = buildString {
                            append("Question ${qa.globalNumber}: ${qa.question}. ")
                            if (contentLang != ContentLanguage.ENGLISH && qa.hindiHint.isNotBlank()) {
                                append("${qa.hindiHint}. ")
                            }
                            if (revealed) {
                                append("Answer: ${letters.getOrElse(qa.correctIndex) { "" }}, ${qa.options.getOrElse(qa.correctIndex) { "" }}. ")
                                append("${qa.explanation} Trick: ${qa.shortTrick}")
                            }
                        }
                        audioPlayer.toggle(qa.id, spoken)
                    }
                )
            }

            // Bottom Pagination Bar
            if (!isSearching && displayedItems.isNotEmpty()) {
                item {
                    PagerBar(
                        pageIndex = pageIndex,
                        pageCount = pageCount,
                        totalItems = Cet5000QaBankEngine.countFor(selectedCategory),
                        onPrev = { if (pageIndex > 0) pageIndex-- },
                        onNext = { if (pageIndex + 1 < pageCount) pageIndex++ },
                        onJumpClick = {
                            jumpInput = "${pageIndex + 1}"
                            showJumpDialog = true
                        }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }

    if (showJumpDialog) {
        AlertDialog(
            onDismissRequest = { showJumpDialog = false },
            title = { Text("Jump to Page (1–$pageCount)") },
            text = {
                OutlinedTextField(
                    value = jumpInput,
                    onValueChange = { raw -> jumpInput = raw.filter { it.isDigit() } },
                    label = { Text("Page number") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth().testTag("cet_bank_jump_input")
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val parsed = jumpInput.toIntOrNull()
                        if (parsed != null && parsed in 1..pageCount) {
                            pageIndex = parsed - 1
                        }
                        showJumpDialog = false
                    }
                ) { Text("Go") }
            },
            dismissButton = {
                TextButton(onClick = { showJumpDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showPaperBuilder) {
        CustomPaperBuilderDialog(
            onDismiss = { showPaperBuilder = false },
            onShowMessage = onShowMessage
        )
    }
}

@Composable
private fun PagerBar(
    pageIndex: Int,
    pageCount: Int,
    totalItems: Int,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    onJumpClick: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onPrev, enabled = pageIndex > 0, modifier = Modifier.testTag("cet_bank_prev_page")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Previous page")
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { onJumpClick() }
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text(
                    "Page ${pageIndex + 1} / $pageCount",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "$totalItems Q&As • Tap to jump",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = onNext, enabled = pageIndex + 1 < pageCount, modifier = Modifier.testTag("cet_bank_next_page")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = "Next page")
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CetBankQaCard(
    qa: CetBankQa,
    contentLang: ContentLanguage,
    userChoice: Int?,
    revealed: Boolean,
    bookmarked: Boolean,
    isPlaying: Boolean,
    onSelectOption: (Int) -> Unit,
    onToggleBookmark: () -> Unit,
    onToggleVoice: () -> Unit
) {
    val letters = remember { listOf("A", "B", "C", "D") }
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                FlowRow(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Surface(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f), shape = RoundedCornerShape(6.dp)) {
                        Text(
                            "#${qa.globalNumber}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                        )
                    }
                    Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(6.dp)) {
                        Text(
                            qa.category.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                        )
                    }
                    Surface(color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f), shape = RoundedCornerShape(6.dp)) {
                        Text(
                            qa.formatTag,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                        )
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onToggleVoice) {
                        Icon(
                            if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.VolumeUp,
                            contentDescription = if (isPlaying) "Stop voice" else "Read question aloud",
                            tint = if (isPlaying) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = onToggleBookmark) {
                        Icon(
                            if (bookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = if (bookmarked) "Remove bookmark" else "Bookmark question",
                            tint = if (bookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            val qHi = remember(qa.id) { CetQaBilingualHelper.toHindiText(qa.question) }
            val tagHi = remember(qa.id) { CetQaBilingualHelper.formatTagHi(qa.formatTag) }
            if (contentLang != ContentLanguage.HINDI) {
                Text(qa.question, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
            }
            if (contentLang == ContentLanguage.HINDI) {
                Text(
                    if (qHi != qa.question) qHi else qa.hindiHint.ifBlank { qa.question },
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold
                )
                Text("($tagHi) • ${qa.category.hindiLabel}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
            } else if (contentLang == ContentLanguage.BOTH) {
                val hiLine = if (qHi != qa.question) qHi else qa.hindiHint
                if (hiLine.isNotBlank()) {
                    Text(
                        "हिंदी: $hiLine",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            // Options A-D (+ Option E Skip)
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                qa.options.forEachIndexed { idx, opt ->
                    val optHi = remember(qa.id, idx) { CetQaBilingualHelper.optionToHindi(opt) }
                    val isCorrect = idx == qa.correctIndex
                    val isPicked = idx == userChoice
                    val bg = when {
                        revealed && isCorrect -> MaterialTheme.colorScheme.primaryContainer
                        revealed && isPicked && !isCorrect -> MaterialTheme.colorScheme.errorContainer
                        else -> MaterialTheme.colorScheme.surface
                    }
                    val borderColor = when {
                        revealed && isCorrect -> MaterialTheme.colorScheme.primary
                        revealed && isPicked && !isCorrect -> MaterialTheme.colorScheme.error
                        else -> MaterialTheme.colorScheme.outlineVariant
                    }
                    Surface(
                        color = bg,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(if (revealed && (isCorrect || isPicked)) 1.5.dp else 1.dp, borderColor),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .clickable(enabled = userChoice == null && !revealed) { onSelectOption(idx) }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                "${letters.getOrElse(idx) { "?" }})",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (revealed && isCorrect) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                if (contentLang == ContentLanguage.HINDI) {
                                    Text(optHi, style = MaterialTheme.typography.bodyMedium)
                                } else {
                                    Text(opt, style = MaterialTheme.typography.bodyMedium)
                                    if (contentLang == ContentLanguage.BOTH && optHi != opt) {
                                        Text(optHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }
                            if (revealed && isCorrect) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = "Correct option", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
                if (!revealed && userChoice == null) {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { onSelectOption(4) }
                    ) {
                        Text(
                            when (contentLang) {
                                ContentLanguage.HINDI -> "E) प्रश्न अनुत्तरित (RSMSSB सुरक्षित विकल्प)"
                                ContentLanguage.ENGLISH -> "E) Question Not Attempted (RSMSSB Safe Skip)"
                                ContentLanguage.BOTH -> "E) Question Not Attempted / प्रश्न अनुत्तरित (Safe Skip)"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            AnimatedVisibility(visible = revealed) {
                val expHi = remember(qa.id) { CetQaBilingualHelper.toHindiText(qa.explanation) }
                val trickHi = remember(qa.id) { CetQaBilingualHelper.toHindiText(qa.shortTrick) }
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    HorizontalDivider()
                    if (contentLang != ContentLanguage.HINDI) {
                        Text(
                            "Ans (${letters.getOrElse(qa.correctIndex) { "?" }}): ${qa.explanation}",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    if (contentLang != ContentLanguage.ENGLISH) {
                        Text(
                            "उत्तर (${letters.getOrElse(qa.correctIndex) { "?" }}): ${qa.hindiHint.ifBlank { expHi }}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(16.dp).padding(top = 2.dp))
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                if (contentLang != ContentLanguage.HINDI) {
                                    Text(
                                        "Trick: ${qa.shortTrick}",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer
                                    )
                                }
                                if (contentLang != ContentLanguage.ENGLISH && trickHi != qa.shortTrick) {
                                    Text(
                                        "ट्रिक: $trickHi",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer
                                    )
                                } else if (contentLang == ContentLanguage.HINDI) {
                                    Text(
                                        "ट्रिक: ${qa.shortTrick}",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
