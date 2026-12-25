package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateSetOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.rememberStudyAudioPlayer
import com.example.data.local.FlashcardDeckEntity
import com.example.data.local.FlashcardEntity
import com.example.data.local.QuizEntity
import com.example.data.local.QuizQuestionEntity
import com.example.data.model.MarkingPreset
import com.example.data.model.MockQuizResult
import com.example.data.model.formatIntervalPreview
import kotlinx.coroutines.delay

@Composable
fun FlashcardStudyPlayer(
    deck: FlashcardDeckEntity,
    cards: List<FlashcardEntity>,
    onBack: () -> Unit,
    onSetMastered: (FlashcardEntity, Boolean) -> Unit,
    onReviewSm2: (FlashcardEntity, Int) -> Unit = { c, q -> onSetMastered(c, q >= 4) },
    onResetDeck: () -> Unit,
    onAddCard: (front: String, back: String, hint: String) -> Unit
) {
    BackHandler { onBack() }

    val audioPlayer = rememberStudyAudioPlayer()
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val speed by audioPlayer.speechRate.collectAsStateWithLifecycle()

    var currentIndex by remember(deck.id) { mutableIntStateOf(0) }
    var isFlipped by remember(currentIndex, deck.id) { mutableStateOf(false) }
    var showHint by remember(currentIndex, deck.id) { mutableStateOf(false) }
    var showAddCardDialog by remember { mutableStateOf(false) }

    val now = System.currentTimeMillis()
    val dueCount = cards.count { it.dueAtMillis <= now }
    val safeIndex = if (cards.isEmpty()) 0 else currentIndex.coerceIn(0, cards.lastIndex)
    val currentCard = cards.getOrNull(safeIndex)
    val masteredCount = cards.count { it.isMastered }
    val progress = if (cards.isNotEmpty()) masteredCount.toFloat() / cards.size else 0f

    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "card_flip"
    )

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    IconButton(onClick = {
                        audioPlayer.stop()
                        onBack()
                    }, modifier = Modifier.testTag("flashcard_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back to decks")
                    }
                    Column {
                        Text(deck.title, style = MaterialTheme.typography.titleMedium)
                        Text(
                            "${deck.subject} • $masteredCount/${cards.size} mastered • $dueCount due",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (currentCard != null) {
                        IconButton(onClick = {
                            val speakText = if (rotation <= 90f) "Question: ${currentCard.front}"
                            else "Answer: ${currentCard.back}"
                            audioPlayer.toggle("card_${currentCard.id}", speakText)
                        }) {
                            Icon(
                                if (isSpeaking) Icons.Rounded.Stop else Icons.Rounded.VolumeUp,
                                contentDescription = if (isSpeaking) "Stop audio" else "Read card aloud",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    IconButton(onClick = onResetDeck) {
                        Icon(Icons.Rounded.Refresh, contentDescription = "Reset SM-2 schedule")
                    }
                    IconButton(onClick = { showAddCardDialog = true }) {
                        Icon(Icons.Rounded.Add, contentDescription = "Add card")
                    }
                }
            }

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape),
                color = MaterialTheme.colorScheme.tertiary,
                trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
            )

            if (currentCard == null) {
                Box(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "No cards in this deck yet. Tap + to add one.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Card ${safeIndex + 1} of ${cards.size}" +
                            if (currentCard.dueAtMillis <= now) " • Due Now" else " • Scheduled",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (currentCard.dueAtMillis <= now) MaterialTheme.colorScheme.secondary
                        else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    TextButton(onClick = { audioPlayer.cycleSpeed() }) {
                        Text("${"%.2g".format(speed)}× audio", style = MaterialTheme.typography.labelSmall)
                    }
                }

                // Flippable Study Card
                Surface(
                    shape = RoundedCornerShape(28.dp),
                    color = if (rotation <= 90f) {
                        MaterialTheme.colorScheme.surfaceContainerLowest
                    } else {
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                    },
                    border = BorderStroke(
                        1.5.dp,
                        if (currentCard.isMastered) MaterialTheme.colorScheme.tertiary.copy(alpha = 0.6f)
                        else MaterialTheme.colorScheme.outlineVariant
                    ),
                    shadowElevation = 2.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .graphicsLayer {
                            rotationY = rotation
                            cameraDistance = 12f * density
                        }
                        .clip(RoundedCornerShape(28.dp))
                        .clickable { isFlipped = !isFlipped }
                        .testTag("flashcard_flip_surface")
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(28.dp)
                            .graphicsLayer {
                                if (rotation > 90f) rotationY = 180f
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Surface(
                                color = if (rotation <= 90f) MaterialTheme.colorScheme.secondaryContainer
                                else MaterialTheme.colorScheme.tertiaryContainer,
                                shape = CircleShape
                            ) {
                                Text(
                                    text = if (rotation <= 90f) "QUESTION" else "ANSWER",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (rotation <= 90f) MaterialTheme.colorScheme.onSecondaryContainer
                                    else MaterialTheme.colorScheme.onTertiaryContainer,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                )
                            }

                            Text(
                                text = if (rotation <= 90f) currentCard.front else currentCard.back,
                                style = if (rotation <= 90f) MaterialTheme.typography.headlineMedium
                                else MaterialTheme.typography.titleLarge,
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            if (rotation <= 90f && currentCard.hint.isNotBlank()) {
                                if (showHint) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.surfaceContainer,
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Text(
                                            text = "Hint: ${currentCard.hint}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            textAlign = TextAlign.Center,
                                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                                        )
                                    }
                                } else {
                                    TextButton(onClick = { showHint = true }) {
                                        Icon(Icons.Outlined.Lightbulb, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Show Hint")
                                    }
                                }
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    Icons.Rounded.TouchApp,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = if (rotation <= 90f) "Tap card to reveal & rate SM-2" else "Rate recall below",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                // SM-2 Spaced Repetition Rating Row
                val hardDays = if (currentCard.repetitions == 0) 1 else (currentCard.intervalDays * 1.2f).toInt().coerceAtLeast(currentCard.intervalDays + 1)
                val goodDays = when (currentCard.repetitions) {
                    0 -> 1
                    1 -> 4
                    else -> (currentCard.intervalDays * currentCard.easeFactor).toInt().coerceAtLeast(currentCard.intervalDays + 1)
                }
                val easyDays = when (currentCard.repetitions) {
                    0 -> 3
                    1 -> 7
                    else -> (currentCard.intervalDays * currentCard.easeFactor * 1.3f).toInt().coerceAtLeast(currentCard.intervalDays + 2)
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Sm2Button("Again", "10m", MaterialTheme.colorScheme.errorContainer, MaterialTheme.colorScheme.onErrorContainer, Modifier.weight(1f)) {
                        onReviewSm2(currentCard, 1)
                        currentIndex = if (safeIndex < cards.lastIndex) safeIndex + 1 else 0
                    }
                    Sm2Button("Hard", formatIntervalPreview(hardDays), MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer, Modifier.weight(1f)) {
                        onReviewSm2(currentCard, 3)
                        currentIndex = if (safeIndex < cards.lastIndex) safeIndex + 1 else 0
                    }
                    Sm2Button("Good", formatIntervalPreview(goodDays), MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer, Modifier.weight(1f)) {
                        onReviewSm2(currentCard, 4)
                        currentIndex = if (safeIndex < cards.lastIndex) safeIndex + 1 else 0
                    }
                    Sm2Button("Easy", formatIntervalPreview(easyDays), MaterialTheme.colorScheme.tertiaryContainer, MaterialTheme.colorScheme.onTertiaryContainer, Modifier.weight(1f)) {
                        onReviewSm2(currentCard, 5)
                        currentIndex = if (safeIndex < cards.lastIndex) safeIndex + 1 else 0
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(
                        onClick = { currentIndex = (safeIndex - 1).coerceAtLeast(0) },
                        enabled = safeIndex > 0
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Previous")
                    }
                    TextButton(
                        onClick = { currentIndex = (safeIndex + 1).coerceAtMost(cards.lastIndex) },
                        enabled = safeIndex < cards.lastIndex
                    ) {
                        Text("Next")
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }

    if (showAddCardDialog) {
        var front by remember { mutableStateOf("") }
        var back by remember { mutableStateOf("") }
        var hint by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showAddCardDialog = false },
            title = { Text("Add Flashcard Offline") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(value = front, onValueChange = { front = it }, label = { Text("Question / Front") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = back, onValueChange = { back = it }, label = { Text("Answer / Back") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = hint, onValueChange = { hint = it }, label = { Text("Hint (optional)") }, modifier = Modifier.fillMaxWidth())
                }
            },
            confirmButton = {
                Button(onClick = { onAddCard(front, back, hint); showAddCardDialog = false }, enabled = front.isNotBlank() && back.isNotBlank()) {
                    Text("Save Card")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddCardDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun Sm2Button(
    label: String,
    intervalText: String,
    bgColor: androidx.compose.ui.graphics.Color,
    fgColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        color = bgColor,
        shape = RoundedCornerShape(14.dp),
        modifier = modifier
            .height(54.dp)
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(label, style = MaterialTheme.typography.labelLarge, color = fgColor, fontWeight = FontWeight.SemiBold)
            Text(intervalText, style = MaterialTheme.typography.labelSmall, color = fgColor.copy(alpha = 0.8f))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun QuizRunnerView(
    quiz: QuizEntity,
    questions: List<QuizQuestionEntity>,
    onBack: () -> Unit,
    onQuizCompleted: (score: Int) -> Unit,
    onMockAttemptCompleted: (MockQuizResult) -> Unit = {}
) {
    BackHandler { onBack() }

    var started by remember(quiz.id) { mutableStateOf(false) }
    var isTimedMock by remember(quiz.id) { mutableStateOf(true) }
    var selectedPreset by remember(quiz.id) { mutableStateOf(MarkingPreset.UPSC_RRB) }

    var index by remember(quiz.id) { mutableIntStateOf(0) }
    val answers = remember(quiz.id) { mutableStateMapOf<Int, Int>() }
    val flagged = remember(quiz.id) { mutableStateSetOf<Int>() }
    var finished by remember(quiz.id) { mutableStateOf(false) }
    var showPaletteSheet by remember { mutableStateOf(false) }

    val totalSeconds = remember(questions.size) { (questions.size * 60).coerceAtLeast(120) }
    var secondsLeft by remember(quiz.id, started) { mutableIntStateOf(totalSeconds) }

    fun submitExam(): MockQuizResult {
        var correct = 0
        var wrong = 0
        var skipped = 0
        questions.forEachIndexed { idx, q ->
            val picked = answers[idx]
            when {
                picked == null -> skipped++
                picked == q.correctIndex -> correct++
                else -> wrong++
            }
        }
        val pos = correct * selectedPreset.positiveMarks
        val neg = if (isTimedMock) wrong * selectedPreset.negativeMarks else 0f
        val net = pos - neg
        val max = questions.size * selectedPreset.positiveMarks
        val attempted = correct + wrong
        val acc = if (attempted > 0) (correct * 100) / attempted else 0
        val res = MockQuizResult(
            correct = correct,
            wrong = wrong,
            skipped = skipped,
            total = questions.size,
            positiveTotal = pos,
            negativePenalty = neg,
            netScore = net,
            maxScore = max,
            accuracyPct = acc,
            timeUsedSeconds = (totalSeconds - secondsLeft).coerceAtLeast(0)
        )
        onQuizCompleted(correct)
        onMockAttemptCompleted(res)
        finished = true
        return res
    }

    LaunchedEffect(started, isTimedMock, finished) {
        if (started && isTimedMock && !finished && questions.isNotEmpty()) {
            while (secondsLeft > 0 && !finished) {
                delay(1000L)
                secondsLeft--
            }
            if (!finished && secondsLeft == 0) {
                submitExam()
            }
        }
    }

    val current = questions.getOrNull(index)
    val options = current?.let { listOf(it.optionA, it.optionB, it.optionC, it.optionD) }.orEmpty()
    val timerText = "${secondsLeft / 60}:${(secondsLeft % 60).toString().padStart(2, '0')}"

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("quiz_back_button")) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back to quizzes")
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(quiz.title, style = MaterialTheme.typography.titleMedium)
                    Text(
                        "${quiz.subject} • ${questions.size} Qs • ${selectedPreset.detail}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (started && !finished && isTimedMock) {
                    Surface(
                        color = if (secondsLeft <= 30) MaterialTheme.colorScheme.errorContainer
                        else MaterialTheme.colorScheme.secondaryContainer,
                        shape = CircleShape
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Rounded.Timer, contentDescription = null, modifier = Modifier.size(14.dp))
                            Text(timerText, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                if (started && !finished) {
                    IconButton(onClick = { showPaletteSheet = true }) {
                        Icon(Icons.Rounded.GridView, contentDescription = "OMR question navigator")
                    }
                }
            }

            if (!started) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    shape = RoundedCornerShape(22.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text("Configure Exam Mode", style = MaterialTheme.typography.headlineSmall)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Timed Mock Test Mode", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    "Countdown timer (${totalSeconds / 60} min), OMR palette, negative marking & end-only review.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Switch(checked = isTimedMock, onCheckedChange = { isTimedMock = it })
                        }
                        if (isTimedMock) {
                            Text("Marking Scheme Preset", style = MaterialTheme.typography.labelLarge)
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                MarkingPreset.entries.forEach { preset ->
                                    FilterChip(
                                        selected = preset == selectedPreset,
                                        onClick = { selectedPreset = preset },
                                        label = { Text("${preset.label} (${preset.detail})") }
                                    )
                                }
                            }
                        }
                        Button(
                            onClick = { started = true },
                            enabled = questions.isNotEmpty(),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth().height(50.dp).testTag("quiz_start_button")
                        ) {
                            Text(if (isTimedMock) "Start Timed Mock Test" else "Start Practice Quiz")
                        }
                    }
                }
            } else if (finished && questions.isNotEmpty()) {
                val correct = questions.indices.count { answers[it] == questions[it].correctIndex }
                val wrong = questions.indices.count { answers[it] != null && answers[it] != questions[it].correctIndex }
                val skipped = questions.size - correct - wrong
                val pos = correct * selectedPreset.positiveMarks
                val neg = if (isTimedMock) wrong * selectedPreset.negativeMarks else 0f
                val net = pos - neg
                val max = questions.size * selectedPreset.positiveMarks
                val attempted = correct + wrong
                val accuracy = if (attempted > 0) (correct * 100) / attempted else 0

                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(44.dp))
                        Text(if (isTimedMock) "Mock Test Result" else "Quiz Complete", style = MaterialTheme.typography.headlineMedium)
                        Text(
                            text = "Net Score: ${"%.2f".format(net)} / ${"%.0f".format(max)}",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            ScoreStat("Correct", "$correct", MaterialTheme.colorScheme.tertiary)
                            ScoreStat("Wrong", "$wrong", MaterialTheme.colorScheme.error)
                            ScoreStat("Skipped", "$skipped", MaterialTheme.colorScheme.onSurfaceVariant)
                            ScoreStat("Accuracy", "$accuracy%", MaterialTheme.colorScheme.primary)
                        }
                        if (isTimedMock && neg > 0f) {
                            Text(
                                text = "Negative penalty applied: −${"%.2f".format(neg)} (${selectedPreset.label})",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.padding(top = 4.dp)) {
                            OutlinedButton(onClick = onBack) { Text("Back") }
                            Button(onClick = {
                                answers.clear()
                                flagged.clear()
                                index = 0
                                secondsLeft = totalSeconds
                                finished = false
                            }) {
                                Icon(Icons.Rounded.Replay, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Retake")
                            }
                        }
                    }
                }

                // Detailed Answer Review List
                Text("Answer Key & Explanations", style = MaterialTheme.typography.titleMedium)
                questions.forEachIndexed { idx, q ->
                    val picked = answers[idx]
                    val ok = picked == q.correctIndex
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                "Q${idx + 1}. ${q.question}",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "Correct: ${('A' + q.correctIndex)} • Your pick: ${picked?.let { ('A' + it).toString() } ?: "Skipped"}",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (ok) MaterialTheme.colorScheme.tertiary else if (picked == null) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.error
                            )
                            Text(q.explanation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            } else if (current != null) {
                LinearProgressIndicator(
                    progress = { (index + 1).toFloat() / questions.size },
                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(CircleShape),
                    color = MaterialTheme.colorScheme.secondary,
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Question ${index + 1} of ${questions.size} • ${answers.size} answered",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    FilterChip(
                        selected = index in flagged,
                        onClick = { if (!flagged.add(index)) flagged.remove(index) },
                        label = { Text(if (index in flagged) "Marked" else "Review") },
                        leadingIcon = { Icon(Icons.Rounded.Flag, contentDescription = null, modifier = Modifier.size(14.dp)) }
                    )
                }

                Text(text = current.question, style = MaterialTheme.typography.headlineSmall)

                val pickedOpt = answers[index] ?: -1
                val showInstantFeedback = !isTimedMock && pickedOpt != -1

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    options.forEachIndexed { optIdx, label ->
                        val isCorrect = optIdx == current.correctIndex
                        val isPicked = optIdx == pickedOpt
                        val bgColor = when {
                            showInstantFeedback && isCorrect -> MaterialTheme.colorScheme.tertiaryContainer
                            showInstantFeedback && isPicked -> MaterialTheme.colorScheme.errorContainer
                            isPicked -> MaterialTheme.colorScheme.primaryContainer
                            else -> MaterialTheme.colorScheme.surfaceContainerLowest
                        }
                        val borderColor = when {
                            showInstantFeedback && isCorrect -> MaterialTheme.colorScheme.tertiary
                            showInstantFeedback && isPicked -> MaterialTheme.colorScheme.error
                            isPicked -> MaterialTheme.colorScheme.primary
                            else -> MaterialTheme.colorScheme.outlineVariant
                        }
                        Surface(
                            color = bgColor,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.2.dp, borderColor),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .clickable(enabled = !showInstantFeedback) {
                                    answers[index] = optIdx
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                                    shape = CircleShape,
                                    modifier = Modifier.size(30.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(('A' + optIdx).toString(), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                    }
                                }
                                Text(label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                                if (showInstantFeedback && isCorrect) {
                                    Icon(Icons.Rounded.CheckCircle, contentDescription = "Correct", tint = MaterialTheme.colorScheme.tertiary)
                                } else if (showInstantFeedback && isPicked) {
                                    Icon(Icons.Rounded.Cancel, contentDescription = "Incorrect", tint = MaterialTheme.colorScheme.error)
                                }
                            }
                        }
                    }
                }

                if (showInstantFeedback) {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(if (pickedOpt == current.correctIndex) "Correct!" else "Explanation", style = MaterialTheme.typography.titleSmall)
                            Text(current.explanation, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (isTimedMock && pickedOpt != -1) {
                        OutlinedButton(onClick = { answers.remove(index) }) { Text("Clear") }
                    }
                    if (index > 0) {
                        OutlinedButton(onClick = { index-- }) { Text("Prev") }
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    if (index < questions.lastIndex) {
                        Button(onClick = { index++ }, modifier = Modifier.testTag("quiz_next_button")) {
                            Text("Next")
                        }
                    } else {
                        Button(onClick = { submitExam() }, modifier = Modifier.testTag("quiz_submit_button")) {
                            Text("Submit Test")
                        }
                    }
                }
            }
        }
    }

    if (showPaletteSheet) {
        ModalBottomSheet(
            onDismissRequest = { showPaletteSheet = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text("OMR Question Navigator", style = MaterialTheme.typography.headlineSmall)
                Text(
                    "Teal = Answered • Terracotta = Marked for Review • Gray = Unvisited",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    questions.indices.forEach { qIdx ->
                        val bg = when {
                            qIdx in flagged -> MaterialTheme.colorScheme.secondaryContainer
                            answers.containsKey(qIdx) -> MaterialTheme.colorScheme.primaryContainer
                            else -> MaterialTheme.colorScheme.surfaceContainerHigh
                        }
                        Surface(
                            color = bg,
                            shape = CircleShape,
                            border = if (qIdx == index) BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null,
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .clickable {
                                    index = qIdx
                                    showPaletteSheet = false
                                }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text("${qIdx + 1}", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
                Button(
                    onClick = {
                        showPaletteSheet = false
                        submitExam()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Submit Exam (${answers.size}/${questions.size} answered)")
                }
            }
        }
    }
}

@Composable
private fun ScoreStat(label: String, value: String, color: androidx.compose.ui.graphics.Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleMedium, color = color, fontWeight = FontWeight.Bold)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
