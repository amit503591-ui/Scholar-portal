package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.FormatListBulleted
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Repeat
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.TextFields
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.rememberStudyAudioPlayer
import com.example.data.ContentLanguage
import com.example.data.InstantReferenceFactsEngine
import com.example.data.PastQuestionPaper
import com.example.data.ReadingBlock
import com.example.data.ReadingModeRepository
import com.example.data.ReadingSource
import com.example.data.model.ExamFactTopic
import kotlinx.coroutines.launch

private enum class ReaderPalette(
    val label: String,
    val bg: Color,
    val card: Color,
    val ink: Color,
    val mutedInk: Color,
    val accent: Color,
    val accentSoft: Color,
    val border: Color
) {
    PAPER("Paper", Color(0xFFFAF9F6), Color(0xFFFFFFFF), Color(0xFF1A1C19), Color(0xFF5A5D57), Color(0xFF1F4E5F), Color(0xFFE3EFF2), Color(0xFFDCD8CE)),
    SEPIA("Sepia", Color(0xFFF5ECD8), Color(0xFFFCF6E8), Color(0xFF332618), Color(0xFF6B5842), Color(0xFF8C4A1C), Color(0xFFEBD9BE), Color(0xFFD8C6A8)),
    SAGE("Sage", Color(0xFFEDF3EC), Color(0xFFF6FAF5), Color(0xFF1E2B20), Color(0xFF506354), Color(0xFF286043), Color(0xFFD6E8DA), Color(0xFFC2D6C5)),
    NIGHT("Night", Color(0xFF121417), Color(0xFF1B1E23), Color(0xFFE8E6E0), Color(0xFFA0A39D), Color(0xFF7CC0D6), Color(0xFF1E323A), Color(0xFF2D3239))
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReadingModeScreen(
    initialSource: ReadingSource = ReadingSource.ALL_NOTES,
    initialChapterId: String? = null,
    liveTopics: List<ExamFactTopic> = emptyList(),
    livePapers: List<PastQuestionPaper> = emptyList(),
    bookmarkedIds: Set<String> = emptySet(),
    onToggleBookmark: (String) -> Unit = {},
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val audioPlayer = rememberStudyAudioPlayer()
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val speechRate by audioPlayer.speechRate.collectAsStateWithLifecycle()
    val voiceLocale by audioPlayer.voiceLocale.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()

    var source by remember { mutableStateOf(initialSource) }
    var palette by remember { mutableStateOf(ReaderPalette.SEPIA) }
    var fontSizeSp by remember { mutableFloatStateOf(16.5f) }
    var lineMultiplier by remember { mutableFloatStateOf(1.5f) }
    var lang by remember { mutableStateOf(ContentLanguage.BOTH) }
    var showAnswers by remember { mutableStateOf(true) }
    var showSettingsTray by remember { mutableStateOf(false) }
    var showTocSheet by remember { mutableStateOf(false) }
    var tocSearch by remember { mutableStateOf("") }

    // Continuous Voice Reading Mode state
    var isVoiceModeActive by remember { mutableStateOf(false) }
    var autoNextChapter by remember { mutableStateOf(true) }
    var activeBlockIdx by remember { mutableIntStateOf(-1) }
    var refPageIndex by remember { mutableIntStateOf(0) }

    val chapters = remember(source, liveTopics, livePapers, bookmarkedIds) {
        ReadingModeRepository.buildChapters(source, liveTopics, livePapers, bookmarkedIds)
    }

    var chapterIdx by remember(source, initialChapterId) {
        val found = if (initialChapterId != null) {
            chapters.indexOfFirst {
                it.id == initialChapterId ||
                    it.bookmarkId == initialChapterId ||
                    it.id.endsWith("_$initialChapterId")
            }.coerceAtLeast(0)
        } else 0
        mutableIntStateOf(found)
    }

    val safeIdx = if (chapters.isEmpty()) 0 else chapterIdx.coerceIn(0, chapters.lastIndex)
    val current = chapters.getOrNull(safeIdx)
    val refDomain = current?.refDomain
    val refPageSize = 60
    val totalRefPages = if (refDomain != null) ((refDomain.count + refPageSize - 1) / refPageSize) else 1
    val safeRefPage = refPageIndex.coerceIn(0, (totalRefPages - 1).coerceAtLeast(0))

    val activeBlocks = remember(current, refDomain, safeRefPage) {
        if (refDomain != null) InstantReferenceFactsEngine.chapterBlocksForPage(refDomain, safeRefPage, refPageSize)
        else current?.blocks.orEmpty()
    }

    val listState = rememberLazyListState()

    fun speakBlockAt(index: Int) {
        val ch = current ?: return
        if (index !in activeBlocks.indices) return
        val block = activeBlocks[index]
        val text = "${block.label}: ${ReadingModeRepository.buildBlockSpeechText(block, showAnswers, lang)}"
        activeBlockIdx = index
        isVoiceModeActive = true
        audioPlayer.play(key = "${ch.id}_p${safeRefPage}_b$index", text = text)
        scope.launch {
            val scrollOffset = if (ch.trickEn.isNotBlank() || ch.trickHi.isNotBlank()) 2 else 1
            listState.animateScrollToItem((index + scrollOffset).coerceAtLeast(0))
        }
    }

    fun stopVoiceMode() {
        isVoiceModeActive = false
        activeBlockIdx = -1
        audioPlayer.stop()
    }

    val latestOnComplete by rememberUpdatedState<(String?) -> Unit> { completedKey ->
        if (!isVoiceModeActive || completedKey == null || current == null) return@rememberUpdatedState
        val prefix = "${current.id}_p${safeRefPage}_b"
        if (!completedKey.startsWith(prefix)) return@rememberUpdatedState
        val nextIdx = activeBlockIdx + 1
        if (nextIdx in activeBlocks.indices) {
            speakBlockAt(nextIdx)
        } else if (refDomain != null && safeRefPage + 1 < totalRefPages && autoNextChapter) {
            refPageIndex = safeRefPage + 1
            activeBlockIdx = 0
        } else if (autoNextChapter && safeIdx + 1 < chapters.size) {
            chapterIdx = safeIdx + 1
            refPageIndex = 0
            activeBlockIdx = 0
        } else {
            stopVoiceMode()
        }
    }

    DisposableEffect(audioPlayer) {
        audioPlayer.onUtteranceComplete = { key ->
            scope.launch { latestOnComplete(key) }
        }
        onDispose { audioPlayer.onUtteranceComplete = null }
    }

    LaunchedEffect(source, safeIdx, safeRefPage) {
        if (isVoiceModeActive && activeBlocks.isNotEmpty() && activeBlockIdx == 0) {
            speakBlockAt(0)
        } else if (!isVoiceModeActive) {
            activeBlockIdx = -1
            listState.scrollToItem(0)
            audioPlayer.stop()
        }
    }

    val progress = if (chapters.size <= 1) 1f else (safeIdx + 1f) / chapters.size.toFloat()

    Scaffold(
        containerColor = palette.bg,
        topBar = {
            Column(modifier = Modifier.background(palette.bg)) {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = palette.bg,
                        titleContentColor = palette.ink,
                        navigationIconContentColor = palette.ink,
                        actionIconContentColor = palette.ink
                    ),
                    title = {
                        Column {
                            Text(
                                if (isVoiceModeActive) "Voice Reading Mode" else "Reading Mode",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = palette.ink,
                                maxLines = 1
                            )
                            Text(
                                if (chapters.isEmpty()) source.shortLabel
                                else "${source.shortLabel} • ${safeIdx + 1}/${chapters.size}" +
                                    if (refDomain != null) " • p.${safeRefPage + 1}/$totalRefPages" else "",
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.mutedInk,
                                maxLines = 1
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                stopVoiceMode()
                                onBack()
                            },
                            modifier = Modifier.testTag("reader_back")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Exit Reading Mode")
                        }
                    },
                    actions = {
                        if (current != null) {
                            IconButton(
                                onClick = {
                                    if (isVoiceModeActive || isSpeaking) stopVoiceMode()
                                    else if (activeBlocks.isNotEmpty()) speakBlockAt(activeBlockIdx.coerceIn(0, activeBlocks.lastIndex))
                                },
                                modifier = Modifier.testTag("reader_audio_toggle")
                            ) {
                                Icon(
                                    if (isVoiceModeActive || isSpeaking) Icons.Rounded.Stop else Icons.Rounded.GraphicEq,
                                    contentDescription = if (isVoiceModeActive) "Stop voice reading" else "Start continuous voice reading",
                                    tint = if (isVoiceModeActive) palette.accent else palette.ink
                                )
                            }
                            IconButton(
                                onClick = { showAnswers = !showAnswers },
                                modifier = Modifier.testTag("reader_answers_toggle")
                            ) {
                                Icon(
                                    if (showAnswers) Icons.Rounded.Visibility else Icons.Rounded.VisibilityOff,
                                    contentDescription = if (showAnswers) "Hide answers" else "Show answers"
                                )
                            }
                        }
                        IconButton(
                            onClick = { showSettingsTray = !showSettingsTray },
                            modifier = Modifier.testTag("reader_appearance_toggle")
                        ) {
                            Icon(Icons.Rounded.TextFields, contentDescription = "Reading appearance settings")
                        }
                        IconButton(
                            onClick = { showTocSheet = true },
                            modifier = Modifier.testTag("reader_toc_open")
                        ) {
                            Icon(Icons.Rounded.FormatListBulleted, contentDescription = "Table of contents")
                        }
                    }
                )
                LinearProgressIndicator(
                    progress = { progress },
                    color = palette.accent,
                    trackColor = palette.border.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth().height(3.dp)
                )

                // Source Switcher strip
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ReadingSource.entries.forEach { src ->
                        val selected = source == src
                        FilterChip(
                            selected = selected,
                            onClick = {
                                stopVoiceMode()
                                source = src
                                chapterIdx = 0
                                refPageIndex = 0
                            },
                            label = {
                                Text(
                                    src.shortLabel,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (selected) palette.bg else palette.ink
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = palette.accent,
                                containerColor = palette.card
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = selected,
                                borderColor = palette.border
                            ),
                            modifier = Modifier.testTag("reader_src_${src.name.lowercase()}")
                        )
                    }
                }

                // Expandable appearance settings tray
                AnimatedVisibility(visible = showSettingsTray) {
                    Surface(
                        color = palette.card,
                        border = BorderStroke(1.dp, palette.border),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 6.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Theme", style = MaterialTheme.typography.labelLarge, color = palette.mutedInk, fontWeight = FontWeight.Bold)
                                Spacer(modifier = Modifier.weight(1f))
                                ReaderPalette.entries.forEach { p ->
                                    val chosen = palette == p
                                    Surface(
                                        color = p.bg,
                                        shape = RoundedCornerShape(10.dp),
                                        border = BorderStroke(if (chosen) 2.dp else 1.dp, if (chosen) palette.accent else p.border),
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(10.dp))
                                            .clickable { palette = p }
                                    ) {
                                        Text(
                                            p.label,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = p.ink,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                                        )
                                    }
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text("Text", style = MaterialTheme.typography.labelLarge, color = palette.mutedInk, fontWeight = FontWeight.Bold)
                                TextButton(onClick = { fontSizeSp = (fontSizeSp - 1.5f).coerceAtLeast(14f) }) {
                                    Text("A−", fontWeight = FontWeight.Bold, color = palette.accent, fontSize = 16.sp)
                                }
                                Text("${fontSizeSp.toInt()}pt", style = MaterialTheme.typography.labelLarge, color = palette.ink)
                                TextButton(onClick = { fontSizeSp = (fontSizeSp + 1.5f).coerceAtMost(24f) }) {
                                    Text("A+", fontWeight = FontWeight.Bold, color = palette.accent, fontSize = 18.sp)
                                }
                                Spacer(modifier = Modifier.weight(1f))
                                listOf(1.3f to "Tight", 1.5f to "Comfy", 1.8f to "Airy").forEach { (mult, name) ->
                                    val chosen = lineMultiplier == mult
                                    Surface(
                                        color = if (chosen) palette.accent else palette.bg,
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier.clip(RoundedCornerShape(8.dp)).clickable { lineMultiplier = mult }
                                    ) {
                                        Text(
                                            name,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (chosen) palette.bg else palette.ink,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Language", style = MaterialTheme.typography.labelLarge, color = palette.mutedInk, fontWeight = FontWeight.Bold)
                                Spacer(modifier = Modifier.weight(1f))
                                ContentLanguage.entries.forEach { option ->
                                    val chosen = lang == option
                                    Surface(
                                        color = if (chosen) palette.accent else palette.bg,
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier.clip(RoundedCornerShape(8.dp)).clickable { lang = option }
                                    ) {
                                        Text(
                                            option.label,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (chosen) palette.bg else palette.ink,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        },
        bottomBar = {
            if (chapters.isNotEmpty()) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    // Persistent Voice Mode Player Bar
                    Surface(
                        color = if (isVoiceModeActive) palette.accentSoft else palette.card,
                        border = BorderStroke(1.dp, if (isVoiceModeActive) palette.accent else palette.border),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            IconButton(
                                onClick = {
                                    if (activeBlocks.isNotEmpty()) {
                                        speakBlockAt((activeBlockIdx - 1).coerceAtLeast(0))
                                    }
                                },
                                modifier = Modifier.testTag("voice_prev_block")
                            ) {
                                Icon(Icons.Rounded.SkipPrevious, contentDescription = "Previous block", tint = palette.ink)
                            }
                            Surface(
                                color = palette.accent,
                                shape = CircleShape,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .clickable {
                                        if (isVoiceModeActive) stopVoiceMode()
                                        else if (activeBlocks.isNotEmpty()) speakBlockAt(activeBlockIdx.coerceIn(0, activeBlocks.lastIndex))
                                    }
                                    .testTag("voice_play_stop")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        if (isVoiceModeActive) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                                        contentDescription = if (isVoiceModeActive) "Stop Voice Mode" else "Play Voice Mode",
                                        tint = palette.bg,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Text(
                                        if (isVoiceModeActive) "Stop" else "Voice Read",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = palette.bg
                                    )
                                }
                            }
                            IconButton(
                                onClick = {
                                    if (activeBlocks.isNotEmpty()) {
                                        speakBlockAt((activeBlockIdx + 1).coerceAtMost(activeBlocks.lastIndex))
                                    }
                                },
                                modifier = Modifier.testTag("voice_next_block")
                            ) {
                                Icon(Icons.Rounded.SkipNext, contentDescription = "Next block", tint = palette.ink)
                            }
                            TextButton(
                                onClick = { audioPlayer.cycleSpeed() },
                                modifier = Modifier.testTag("voice_speed_btn")
                            ) {
                                Text("${speechRate}×", fontWeight = FontWeight.Bold, color = palette.accent)
                            }
                            TextButton(
                                onClick = { audioPlayer.cycleVoiceLocale() },
                                modifier = Modifier.testTag("voice_locale_btn")
                            ) {
                                Text(
                                    voiceLocale.label.substringBefore(" "),
                                    fontWeight = FontWeight.Bold,
                                    color = palette.ink
                                )
                            }
                            IconButton(
                                onClick = { autoNextChapter = !autoNextChapter },
                                modifier = Modifier.testTag("voice_auto_next")
                            ) {
                                Icon(
                                    Icons.Rounded.Repeat,
                                    contentDescription = if (autoNextChapter) "Auto-next chapter ON" else "Auto-next chapter OFF",
                                    tint = if (autoNextChapter) palette.accent else palette.mutedInk
                                )
                            }
                        }
                    }

                    // Chapter Prev / Next bar
                    Surface(
                        color = palette.card,
                        border = BorderStroke(1.dp, palette.border),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            TextButton(
                                onClick = {
                                    stopVoiceMode()
                                    if (safeIdx > 0) {
                                        chapterIdx = safeIdx - 1
                                        refPageIndex = 0
                                    }
                                },
                                enabled = safeIdx > 0,
                                modifier = Modifier.testTag("reader_prev_chapter")
                            ) {
                                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Prev", fontWeight = FontWeight.Bold)
                            }

                            TextButton(
                                onClick = { showTocSheet = true },
                                modifier = Modifier.testTag("reader_chapter_indicator")
                            ) {
                                Text(
                                    if (refDomain != null) "${safeIdx + 1}/${chapters.size} • Page ${safeRefPage + 1}/$totalRefPages"
                                    else "Chapter ${safeIdx + 1} of ${chapters.size}",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = palette.accent
                                )
                            }

                            TextButton(
                                onClick = {
                                    stopVoiceMode()
                                    if (safeIdx < chapters.lastIndex) {
                                        chapterIdx = safeIdx + 1
                                        refPageIndex = 0
                                    }
                                },
                                enabled = safeIdx < chapters.lastIndex,
                                modifier = Modifier.testTag("reader_next_chapter")
                            ) {
                                Text("Next", fontWeight = FontWeight.Bold)
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            if (current == null) {
                Column(
                    modifier = Modifier.fillMaxSize().padding(32.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Rounded.MenuBook, contentDescription = null, tint = palette.mutedInk, modifier = Modifier.size(56.dp))
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        if (source == ReadingSource.SAVED) "No bookmarked chapters yet" else "Nothing to read here yet",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = palette.ink
                    )
                }
            } else {
                val isBookmarked = current.bookmarkId in bookmarkedIds
                LazyColumn(
                    state = listState,
                    modifier = Modifier.fillMaxSize().widthIn(max = 700.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Surface(color = palette.accentSoft, shape = RoundedCornerShape(8.dp)) {
                                    Text(
                                        current.badge.uppercase(),
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = palette.accent,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                IconButton(
                                    onClick = { onToggleBookmark(current.bookmarkId) },
                                    modifier = Modifier.testTag("reader_bookmark_current")
                                ) {
                                    Icon(
                                        if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                        contentDescription = if (isBookmarked) "Remove bookmark" else "Bookmark chapter",
                                        tint = if (isBookmarked) palette.accent else palette.mutedInk
                                    )
                                }
                            }

                            if (lang != ContentLanguage.HINDI || current.titleHi.isBlank()) {
                                Text(
                                    current.titleEn,
                                    style = MaterialTheme.typography.headlineSmall.copy(
                                        fontSize = (fontSizeSp + 7f).sp,
                                        lineHeight = (fontSizeSp + 14f).sp
                                    ),
                                    fontWeight = FontWeight.Bold,
                                    color = palette.ink
                                )
                            }
                            if (lang != ContentLanguage.ENGLISH && current.titleHi.isNotBlank()) {
                                Text(
                                    current.titleHi,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontSize = (fontSizeSp + 3f).sp,
                                        lineHeight = (fontSizeSp + 10f).sp
                                    ),
                                    fontWeight = FontWeight.Bold,
                                    color = palette.accent
                                )
                            }
                            if (current.subtitle.isNotBlank()) {
                                Text(
                                    current.subtitle,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontSize = (fontSizeSp - 1.5f).sp,
                                        lineHeight = ((fontSizeSp - 1.5f) * lineMultiplier).sp
                                    ),
                                    color = palette.mutedInk
                                )
                            }

                            // 100K+ Fact Bank Pagination Bar
                            if (refDomain != null) {
                                Surface(
                                    color = palette.card,
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(1.dp, palette.border),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth().padding(horizontal = 6.dp, vertical = 2.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        TextButton(
                                            onClick = { refPageIndex = (safeRefPage - 10).coerceAtLeast(0) },
                                            enabled = safeRefPage > 0
                                        ) { Text("−10", fontWeight = FontWeight.Bold, color = palette.accent) }
                                        TextButton(
                                            onClick = { refPageIndex = (safeRefPage - 1).coerceAtLeast(0) },
                                            enabled = safeRefPage > 0
                                        ) { Text("Prev p.", color = palette.ink) }
                                        Text(
                                            "p.${safeRefPage + 1}/$totalRefPages",
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = palette.accent
                                        )
                                        TextButton(
                                            onClick = { refPageIndex = (safeRefPage + 1).coerceAtMost(totalRefPages - 1) },
                                            enabled = safeRefPage + 1 < totalRefPages
                                        ) { Text("Next p.", color = palette.ink) }
                                        TextButton(
                                            onClick = { refPageIndex = (safeRefPage + 10).coerceAtMost(totalRefPages - 1) },
                                            enabled = safeRefPage + 1 < totalRefPages
                                        ) { Text("+10", fontWeight = FontWeight.Bold, color = palette.accent) }
                                    }
                                }
                            }
                            HorizontalDivider(color = palette.border)
                        }
                    }

                    if (current.trickEn.isNotBlank() || current.trickHi.isNotBlank()) {
                        item {
                            Surface(
                                color = palette.accentSoft.copy(alpha = 0.72f),
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, palette.accent.copy(alpha = 0.3f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = palette.accent, modifier = Modifier.size(22.dp))
                                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text(
                                            when (lang) {
                                                ContentLanguage.ENGLISH -> "MASTER SHORT TRICK"
                                                ContentLanguage.HINDI -> "शॉर्ट ट्रिक"
                                                ContentLanguage.BOTH -> "SHORT TRICK / शॉर्ट ट्रिक"
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = palette.accent
                                        )
                                        if (lang != ContentLanguage.HINDI && current.trickEn.isNotBlank()) {
                                            Text(current.trickEn, fontSize = fontSizeSp.sp, lineHeight = (fontSizeSp * lineMultiplier).sp, color = palette.ink)
                                        }
                                        if (lang != ContentLanguage.ENGLISH && current.trickHi.isNotBlank()) {
                                            Text(current.trickHi, fontSize = fontSizeSp.sp, lineHeight = (fontSizeSp * lineMultiplier).sp, color = palette.ink.copy(alpha = 0.92f))
                                        }
                                    }
                                }
                            }
                        }
                    }

                    itemsIndexed(activeBlocks) { idx, block ->
                        val isNowSpeaking = isVoiceModeActive && activeBlockIdx == idx
                        ReaderContentCard(
                            block = block,
                            palette = palette,
                            fontSizeSp = fontSizeSp,
                            lineMultiplier = lineMultiplier,
                            lang = lang,
                            showAnswers = showAnswers,
                            isCurrentlySpeaking = isNowSpeaking,
                            onSpeakBlock = {
                                if (isNowSpeaking) stopVoiceMode()
                                else speakBlockAt(idx)
                            }
                        )
                    }

                    item { Spacer(modifier = Modifier.height(28.dp)) }
                }
            }
        }
    }

    if (showTocSheet) {
        ModalBottomSheet(
            onDismissRequest = { showTocSheet = false },
            containerColor = palette.card
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    "Table of Contents (${chapters.size})",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = palette.ink
                )
                OutlinedTextField(
                    value = tocSearch,
                    onValueChange = { tocSearch = it },
                    placeholder = { Text("Jump to topic…") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                val matches = remember(chapters, tocSearch) {
                    val q = tocSearch.trim()
                    chapters.mapIndexed { idx, ch -> idx to ch }
                        .filter { (_, ch) ->
                            q.isBlank() || ch.titleEn.contains(q, true) || ch.titleHi.contains(q, true) || ch.badge.contains(q, true)
                        }
                }
                LazyColumn(
                    modifier = Modifier.fillMaxWidth().height(360.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    itemsIndexed(matches, key = { _, pair -> pair.second.id }) { _, (origIdx, ch) ->
                        val active = origIdx == safeIdx
                        Surface(
                            color = if (active) palette.accentSoft else palette.bg,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, if (active) palette.accent else palette.border),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable {
                                    stopVoiceMode()
                                    chapterIdx = origIdx
                                    refPageIndex = 0
                                    showTocSheet = false
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Surface(color = if (active) palette.accent else palette.card, shape = CircleShape, modifier = Modifier.size(30.dp)) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text("${origIdx + 1}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = if (active) palette.bg else palette.ink)
                                    }
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(ch.titleEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = palette.ink, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Text(ch.badge, style = MaterialTheme.typography.labelSmall, color = palette.mutedInk, maxLines = 1)
                                }
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
            }
        }
    }
}

@Composable
private fun ReaderContentCard(
    block: ReadingBlock,
    palette: ReaderPalette,
    fontSizeSp: Float,
    lineMultiplier: Float,
    lang: ContentLanguage,
    showAnswers: Boolean,
    isCurrentlySpeaking: Boolean,
    onSpeakBlock: () -> Unit
) {
    var localReveal by remember(block, showAnswers) { mutableStateOf(showAnswers) }
    val hasAnswer = block.answerText.isNotBlank() || block.trickText.isNotBlank()

    Surface(
        color = when {
            isCurrentlySpeaking -> palette.accentSoft
            block.isFormulaOrTrick -> palette.accentSoft.copy(alpha = 0.45f)
            else -> palette.card
        },
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(
            width = if (isCurrentlySpeaking) 2.dp else 1.dp,
            color = if (isCurrentlySpeaking) palette.accent else palette.border.copy(alpha = 0.85f)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (hasAnswer && !localReveal) Modifier.clip(RoundedCornerShape(14.dp)).clickable { localReveal = true }
                else Modifier
            )
    ) {
        Column(modifier = Modifier.padding(start = 16.dp, end = 6.dp, top = 8.dp, bottom = 14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    if (isCurrentlySpeaking) "READING • ${block.label}" else block.label,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = palette.accent,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = onSpeakBlock) {
                    Icon(
                        if (isCurrentlySpeaking) Icons.Rounded.Stop else Icons.Rounded.VolumeUp,
                        contentDescription = if (isCurrentlySpeaking) "Stop reading block" else "Read block aloud",
                        tint = if (isCurrentlySpeaking) palette.accent else palette.mutedInk,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Column(modifier = Modifier.padding(end = 10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                if (lang != ContentLanguage.HINDI || block.textHi.isBlank()) {
                    Text(block.textEn, fontSize = fontSizeSp.sp, lineHeight = (fontSizeSp * lineMultiplier).sp, color = palette.ink)
                }
                if (lang != ContentLanguage.ENGLISH && block.textHi.isNotBlank() && block.textHi != block.textEn) {
                    Text(block.textHi, fontSize = (fontSizeSp - 0.5f).sp, lineHeight = ((fontSizeSp - 0.5f) * lineMultiplier).sp, color = palette.mutedInk)
                }
                if (hasAnswer) {
                    if (localReveal) {
                        HorizontalDivider(color = palette.border.copy(alpha = 0.6f))
                        if (block.answerText.isNotBlank()) {
                            Text(block.answerText, fontSize = fontSizeSp.sp, lineHeight = (fontSizeSp * lineMultiplier).sp, fontWeight = FontWeight.SemiBold, color = palette.accent)
                        }
                        if (block.trickText.isNotBlank()) {
                            Surface(color = palette.accentSoft.copy(alpha = 0.6f), shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                                Text(
                                    "Short Trick: ${block.trickText}",
                                    fontSize = (fontSizeSp - 1.5f).sp,
                                    lineHeight = ((fontSizeSp - 1.5f) * lineMultiplier).sp,
                                    fontWeight = FontWeight.Medium,
                                    color = palette.ink,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    } else {
                        Text("Tap to reveal answer & trick", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = palette.accent)
                    }
                }
            }
        }
    }
}
