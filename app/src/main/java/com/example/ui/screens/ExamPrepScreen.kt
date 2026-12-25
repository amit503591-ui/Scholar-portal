package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.PushPin
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.NoteAlt
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.local.StudyNoteEntity
import com.example.data.model.DIFFICULTY_LEVELS
import com.example.data.model.PrepSubTab
import com.example.data.model.formatRelativeTime
import com.example.ui.components.ConnectivityPill
import com.example.ui.components.FormattedStudyText
import com.example.ui.components.OfflineNoticeBanner
import com.example.ui.components.SubjectChipRow
import androidx.compose.foundation.horizontalScroll
import androidx.compose.material.icons.rounded.Analytics
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.DocumentScanner
import androidx.compose.material.icons.rounded.FactCheck
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.ui.platform.LocalContext
import com.example.core.DocumentExporter
import com.example.core.rememberStudyAudioPlayer
import com.example.ui.viewmodel.ExamPrepViewModel
import com.example.ui.viewmodel.PrepAiStatus
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExamPrepScreen(
    viewModel: ExamPrepViewModel,
    selectedSubTab: PrepSubTab,
    onSelectSubTab: (PrepSubTab) -> Unit,
    isOnline: Boolean,
    snackbarHostState: SnackbarHostState,
    onOpenAnalytics: () -> Unit = {},
    onOpenHandwritingScan: () -> Unit = {},
    onOpenStudyGroups: () -> Unit = {},
    onOpenOmrEvaluator: () -> Unit = {},
    onOpenSubjectFacts: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val decks by viewModel.decks.collectAsStateWithLifecycle()
    val allCards by viewModel.allCards.collectAsStateWithLifecycle()
    val quizzes by viewModel.quizzes.collectAsStateWithLifecycle()
    val notes by viewModel.notes.collectAsStateWithLifecycle()
    val activeDeck by viewModel.activeDeck.collectAsStateWithLifecycle()
    val activeDeckCards by viewModel.activeDeckCards.collectAsStateWithLifecycle()
    val activeQuiz by viewModel.activeQuiz.collectAsStateWithLifecycle()
    val activeQuizQuestions by viewModel.activeQuizQuestions.collectAsStateWithLifecycle()
    val aiStatus by viewModel.aiStatus.collectAsStateWithLifecycle()
    val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()
    val noteSummaryStreaming by viewModel.noteSummaryStreaming.collectAsStateWithLifecycle()

    var editingNote by remember { mutableStateOf<StudyNoteEntity?>(null) }
    var showAiGenSheet by remember { mutableStateOf(false) }
    var showManualDeckDialog by remember { mutableStateOf(false) }
    var searchNoteQuery by remember { mutableStateOf("") }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.consumeSnackbar()
        }
    }

    // Active sub-screen players
    activeDeck?.let { deck ->
        FlashcardStudyPlayer(
            deck = deck,
            cards = activeDeckCards,
            onBack = { viewModel.closeDeck() },
            onSetMastered = { card, mastered -> viewModel.setCardMastered(card, mastered) },
            onReviewSm2 = { card, quality -> viewModel.reviewCardSm2(card, quality) },
            onResetDeck = { viewModel.resetDeck(deck.id) },
            onAddCard = { f, b, h -> viewModel.addManualCard(deck.id, f, b, h) }
        )
        return
    }

    activeQuiz?.let { quiz ->
        QuizRunnerView(
            quiz = quiz,
            questions = activeQuizQuestions,
            onBack = { viewModel.closeQuiz() },
            onQuizCompleted = { score -> viewModel.recordQuizScore(quiz.id, score) },
            onMockAttemptCompleted = { result -> viewModel.recordMockQuizAttempt(quiz, result) }
        )
        return
    }

    editingNote?.let { note ->
        NoteEditorSubScreen(
            initialNote = note,
            isOnline = isOnline,
            aiStatus = aiStatus,
            streamingSummary = noteSummaryStreaming,
            onBack = {
                editingNote = null
                viewModel.clearAiStatus()
            },
            onSave = { updated ->
                viewModel.saveNote(updated)
                editingNote = updated
            },
            onSummarize = { current -> viewModel.summarizeNote(current, isOnline) },
            onDelete = {
                if (note.id != 0L) viewModel.deleteNote(note.id)
                editingNote = null
            }
        )
        return
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("Exam Prep", style = MaterialTheme.typography.headlineLarge)
                    Text(
                        "Saved locally for offline review",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                ConnectivityPill(isOnline = isOnline)
            }

            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                PrepSubTab.entries.forEachIndexed { idx, tab ->
                    SegmentedButton(
                        selected = tab == selectedSubTab,
                        onClick = { onSelectSubTab(tab) },
                        shape = SegmentedButtonDefaults.itemShape(idx, PrepSubTab.entries.size),
                        modifier = Modifier.testTag("prep_tab_${tab.name.lowercase()}")
                    ) {
                        Text(tab.label, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = false,
                    onClick = onOpenOmrEvaluator,
                    label = { Text("OMR Check", style = MaterialTheme.typography.labelSmall) },
                    leadingIcon = { Icon(Icons.Rounded.FactCheck, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    modifier = Modifier.testTag("prep_open_omr_chip")
                )
                FilterChip(
                    selected = false,
                    onClick = onOpenSubjectFacts,
                    label = { Text("Exam Facts", style = MaterialTheme.typography.labelSmall) },
                    leadingIcon = { Icon(Icons.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    modifier = Modifier.testTag("prep_open_facts_chip")
                )
                FilterChip(
                    selected = false,
                    onClick = onOpenAnalytics,
                    label = { Text("Streak & Heatmap", style = MaterialTheme.typography.labelSmall) },
                    leadingIcon = { Icon(Icons.Rounded.Analytics, contentDescription = null, modifier = Modifier.size(16.dp)) }
                )
                FilterChip(
                    selected = false,
                    onClick = onOpenHandwritingScan,
                    label = { Text("Scan Notes", style = MaterialTheme.typography.labelSmall) },
                    leadingIcon = { Icon(Icons.Rounded.DocumentScanner, contentDescription = null, modifier = Modifier.size(16.dp)) }
                )
                FilterChip(
                    selected = false,
                    onClick = onOpenStudyGroups,
                    label = { Text("Study Groups", style = MaterialTheme.typography.labelSmall) },
                    leadingIcon = { Icon(Icons.Rounded.Groups, contentDescription = null, modifier = Modifier.size(16.dp)) }
                )
            }

            if (!isOnline) {
                OfflineNoticeBanner(
                    visible = true,
                    message = "Offline: study saved decks, take quizzes, and edit notes without internet."
                )
            }

            // AI status feedback banner
            when (val status = aiStatus) {
                is PrepAiStatus.Generating -> Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                        Text(status.label, style = MaterialTheme.typography.bodyMedium)
                    }
                }
                is PrepAiStatus.Error -> Surface(
                    color = MaterialTheme.colorScheme.errorContainer,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            Icons.Rounded.ErrorOutline,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            status.message,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(onClick = { viewModel.clearAiStatus() }) {
                            Icon(Icons.Rounded.Close, contentDescription = "Dismiss")
                        }
                    }
                }
                PrepAiStatus.Idle -> Unit
            }

            when (selectedSubTab) {
                PrepSubTab.FLASHCARDS -> {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showManualDeckDialog = true },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.testTag("manual_deck_button")
                        ) {
                            Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Manual Deck")
                        }
                    }
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(bottom = 96.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if (decks.isEmpty()) {
                            item {
                                Text(
                                    "No flashcard decks yet. Generate one with AI or build a deck manually offline.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(vertical = 32.dp)
                                )
                            }
                        } else {
                            items(decks, key = { it.id }) { deck ->
                                val deckCards = allCards.filter { it.deckId == deck.id }
                                val mastered = deckCards.count { it.isMastered }
                                val dueNow = deckCards.count { it.dueAtMillis <= System.currentTimeMillis() }
                                val ratio = if (deckCards.isNotEmpty()) mastered.toFloat() / deckCards.size else 0f
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                                    shape = RoundedCornerShape(20.dp),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(20.dp))
                                        .clickable { viewModel.openDeck(deck) }
                                ) {
                                    Column(
                                        modifier = Modifier.padding(16.dp),
                                        verticalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                                        ) {
                                            Surface(
                                                color = MaterialTheme.colorScheme.tertiaryContainer,
                                                shape = RoundedCornerShape(14.dp),
                                                modifier = Modifier.size(44.dp)
                                            ) {
                                                Box(contentAlignment = Alignment.Center) {
                                                    Icon(
                                                        Icons.Rounded.Style,
                                                        contentDescription = null,
                                                        tint = MaterialTheme.colorScheme.onTertiaryContainer
                                                    )
                                                }
                                            }
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    deck.title,
                                                    style = MaterialTheme.typography.titleMedium,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                                Text(
                                                    "${deck.subject} • ${deck.difficulty} • ${deckCards.size} cards",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                            IconButton(onClick = { viewModel.deleteDeck(deck.id) }) {
                                                Icon(
                                                    Icons.Outlined.Delete,
                                                    contentDescription = "Delete deck",
                                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                        LinearProgressIndicator(
                                            progress = { ratio },
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(5.dp)
                                                .clip(CircleShape),
                                            color = MaterialTheme.colorScheme.tertiary,
                                            trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
                                        )
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Text(
                                                "$mastered of ${deckCards.size} mastered",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                            if (dueNow > 0) {
                                                Text(
                                                    "$dueNow due (SM-2)",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.secondary,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                PrepSubTab.QUIZZES -> {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(bottom = 96.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if (quizzes.isEmpty()) {
                            item {
                                Text(
                                    "Generate a practice quiz with AI and it will be saved here for offline exam practice.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(vertical = 32.dp)
                                )
                            }
                        } else {
                            items(quizzes, key = { it.id }) { quiz ->
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                                    shape = RoundedCornerShape(20.dp),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(20.dp))
                                        .clickable { viewModel.openQuiz(quiz) }
                                ) {
                                    Row(
                                        modifier = Modifier.padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.secondaryContainer,
                                            shape = RoundedCornerShape(14.dp),
                                            modifier = Modifier.size(44.dp)
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    Icons.Rounded.Quiz,
                                                    contentDescription = null,
                                                    tint = MaterialTheme.colorScheme.onSecondaryContainer
                                                )
                                            }
                                        }
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                quiz.title,
                                                style = MaterialTheme.typography.titleMedium,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                "${quiz.subject} • ${quiz.totalQuestions} questions • ${quiz.difficulty}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                            if (quiz.bestScore >= 0) {
                                                Text(
                                                    "Best: ${quiz.bestScore}/${quiz.totalQuestions} (${quiz.attempts} attempts)",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.tertiary
                                                )
                                            }
                                        }
                                        IconButton(onClick = { viewModel.deleteQuiz(quiz.id) }) {
                                            Icon(
                                                Icons.Outlined.Delete,
                                                contentDescription = "Delete quiz",
                                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                PrepSubTab.NOTES -> {
                    OutlinedTextField(
                        value = searchNoteQuery,
                        onValueChange = { searchNoteQuery = it },
                        placeholder = { Text("Search offline study notes…") },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    val filtered = remember(notes, searchNoteQuery) {
                        if (searchNoteQuery.isBlank()) notes
                        else notes.filter {
                            it.title.contains(searchNoteQuery, true) ||
                                it.subject.contains(searchNoteQuery, true) ||
                                it.content.contains(searchNoteQuery, true)
                        }
                    }
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(bottom = 96.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if (filtered.isEmpty()) {
                            item {
                                Text(
                                    "No study notes match yet. Tap New Note to write offline notes anytime.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(vertical = 32.dp)
                                )
                            }
                        } else {
                            items(filtered, key = { it.id }) { note ->
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                                    shape = RoundedCornerShape(20.dp),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(20.dp))
                                        .clickable { editingNote = note }
                                ) {
                                    Column(
                                        modifier = Modifier.padding(16.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Rounded.NoteAlt,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.primary,
                                                modifier = Modifier.size(18.dp)
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                note.title,
                                                style = MaterialTheme.typography.titleMedium,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                modifier = Modifier.weight(1f)
                                            )
                                            IconButton(onClick = { viewModel.togglePinNote(note) }) {
                                                Icon(
                                                    imageVector = if (note.isPinned) Icons.Rounded.PushPin else Icons.Outlined.PushPin,
                                                    contentDescription = "Pin note",
                                                    tint = if (note.isPinned) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            }
                                        }
                                        Text(
                                            text = note.content,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Text(
                                                text = note.subject + if (note.summary.isNotBlank()) " • AI Summarized" else "",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            Text(
                                                text = formatRelativeTime(note.updatedAt),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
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

        ExtendedFloatingActionButton(
            onClick = {
                if (selectedSubTab == PrepSubTab.NOTES) {
                    editingNote = StudyNoteEntity(title = "", subject = "General", content = "")
                } else {
                    showAiGenSheet = true
                }
            },
            icon = {
                Icon(
                    imageVector = if (selectedSubTab == PrepSubTab.NOTES) Icons.Rounded.Add else Icons.Rounded.AutoAwesome,
                    contentDescription = null
                )
            },
            text = {
                Text(
                    when (selectedSubTab) {
                        PrepSubTab.FLASHCARDS -> "AI Deck"
                        PrepSubTab.QUIZZES -> "AI Quiz"
                        PrepSubTab.NOTES -> "New Note"
                    }
                )
            },
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
                .testTag("prep_primary_fab")
        )
    }

    // AI Generator Modal Sheet (Decks / Quizzes)
    if (showAiGenSheet) {
        val isQuiz = selectedSubTab == PrepSubTab.QUIZZES
        var topic by remember { mutableStateOf("") }
        var subject by remember { mutableStateOf("Biology") }
        var difficulty by remember { mutableStateOf("Standard") }
        var countFloat by remember { mutableFloatStateOf(if (isQuiz) 5f else 6f) }

        ModalBottomSheet(
            onDismissRequest = { showAiGenSheet = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = if (isQuiz) "Generate AI Practice Quiz" else "Generate AI Flashcard Deck",
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = "Generated items are automatically saved to your device so you can study offline later.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                OutlinedTextField(
                    value = topic,
                    onValueChange = { topic = it },
                    label = { Text("Topic or exam chapter") },
                    placeholder = { Text("e.g. Newton's Laws of Motion") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("ai_gen_topic_input")
                )
                Text("Subject", style = MaterialTheme.typography.titleSmall)
                SubjectChipRow(selectedSubject = subject, onSelect = { subject = it })

                Text("Difficulty", style = MaterialTheme.typography.titleSmall)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    DIFFICULTY_LEVELS.forEach { level ->
                        FilterChip(
                            selected = level == difficulty,
                            onClick = { difficulty = level },
                            label = { Text(level) }
                        )
                    }
                }

                Column {
                    Text(
                        text = if (isQuiz) "Questions: ${countFloat.roundToInt()}" else "Flashcards: ${countFloat.roundToInt()}",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Slider(
                        value = countFloat,
                        onValueChange = { countFloat = it },
                        valueRange = if (isQuiz) 3f..10f else 4f..12f,
                        steps = if (isQuiz) 6 else 7
                    )
                }

                Button(
                    onClick = {
                        val qty = countFloat.roundToInt()
                        showAiGenSheet = false
                        if (isQuiz) {
                            viewModel.generateAiQuiz(topic, subject, difficulty, qty, isOnline)
                        } else {
                            viewModel.generateAiDeck(topic, subject, difficulty, qty, isOnline)
                        }
                    },
                    enabled = topic.isNotBlank(),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("ai_gen_submit_button")
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (isQuiz) "Generate & Save Quiz" else "Generate & Save Deck")
                }
            }
        }
    }

    // Manual Deck Creation Dialog
    if (showManualDeckDialog) {
        var title by remember { mutableStateOf("") }
        var subject by remember { mutableStateOf("General") }
        var firstFront by remember { mutableStateOf("") }
        var firstBack by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showManualDeckDialog = false },
            title = { Text("Create Offline Deck") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("Deck Title") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = subject,
                        onValueChange = { subject = it },
                        label = { Text("Subject") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = firstFront,
                        onValueChange = { firstFront = it },
                        label = { Text("First Question (optional)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = firstBack,
                        onValueChange = { firstBack = it },
                        label = { Text("First Answer (optional)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.createManualDeck(title, subject.ifBlank { "General" }, "Standard", firstFront, firstBack)
                        showManualDeckDialog = false
                    },
                    enabled = title.isNotBlank()
                ) { Text("Create") }
            },
            dismissButton = {
                TextButton(onClick = { showManualDeckDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun NoteEditorSubScreen(
    initialNote: StudyNoteEntity,
    isOnline: Boolean,
    aiStatus: PrepAiStatus,
    streamingSummary: String,
    onBack: () -> Unit,
    onSave: (StudyNoteEntity) -> Unit,
    onSummarize: (StudyNoteEntity) -> Unit,
    onDelete: () -> Unit
) {
    BackHandler {
        onSave(initialNote)
        onBack()
    }

    val context = LocalContext.current
    val audioPlayer = rememberStudyAudioPlayer()
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()

    var title by remember(initialNote.id) { mutableStateOf(initialNote.title) }
    var subject by remember(initialNote.id) { mutableStateOf(initialNote.subject) }
    var content by remember(initialNote.id) { mutableStateOf(initialNote.content) }
    val summaryText = if (aiStatus is PrepAiStatus.Generating && streamingSummary.isNotBlank()) {
        streamingSummary
    } else {
        initialNote.summary
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = {
                        onSave(initialNote.copy(title = title, subject = subject, content = content))
                        onBack()
                    }) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back to notes")
                    }
                    Text("Study Note", style = MaterialTheme.typography.titleLarge)
                }
                Row {
                    if (initialNote.id != 0L) {
                        IconButton(onClick = onDelete) {
                            Icon(Icons.Outlined.Delete, contentDescription = "Delete note")
                        }
                    }
                    Button(onClick = {
                        onSave(initialNote.copy(title = title, subject = subject, content = content))
                    }) {
                        Text("Save")
                    }
                }
            }

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Note Title") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )
            SubjectChipRow(selectedSubject = subject, onSelect = { subject = it })

            OutlinedTextField(
                value = content,
                onValueChange = { content = it },
                label = { Text("Lecture notes, formulas, or reading takeaways") },
                minLines = 7,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedButton(
                onClick = {
                    val draft = initialNote.copy(title = title, subject = subject, content = content)
                    onSave(draft)
                    onSummarize(draft)
                },
                enabled = content.isNotBlank() && aiStatus !is PrepAiStatus.Generating,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(if (isOnline) "AI Summarize for Exam Review" else "AI Summary (requires internet)")
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(
                    onClick = {
                        val spoken = buildString {
                            append(title)
                            if (content.isNotBlank()) append(". ").append(content)
                            if (summaryText.isNotBlank()) append(". Summary: ").append(summaryText)
                        }
                        audioPlayer.toggle("note_${initialNote.id}", spoken)
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(if (isSpeaking) Icons.Rounded.Stop else Icons.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(if (isSpeaking) "Stop" else "Listen", maxLines = 1)
                }
                OutlinedButton(
                    onClick = {
                        val body = if (summaryText.isNotBlank()) "$content\n\n--- Exam Summary ---\n$summaryText" else content
                        DocumentExporter.exportPdfAndShare(context, title.ifBlank { "Study Note" }, subject, body)
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("PDF", maxLines = 1)
                }
                OutlinedButton(
                    onClick = {
                        val body = if (summaryText.isNotBlank()) "$content\n\n--- Exam Summary ---\n$summaryText" else content
                        DocumentExporter.exportDocxAndShare(context, title.ifBlank { "Study Note" }, subject, body)
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Rounded.Description, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("DOCX", maxLines = 1)
                }
            }

            if (summaryText.isNotBlank()) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Exam Revision Summary",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                        FormattedStudyText(text = summaryText)
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
