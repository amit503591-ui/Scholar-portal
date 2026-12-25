package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.DocumentExporter
import com.example.ui.viewmodel.ToolsViewModel
import kotlinx.coroutines.delay
import java.util.Locale

private val TYPING_PASSAGES = listOf(
    "Constitution" to "The Constitution of India came into effect on twenty-sixth January nineteen fifty and established a sovereign socialist secular democratic republic. Citizens enjoy fundamental rights alongside fundamental duties that strengthen civic responsibility, national unity, and administrative integrity across every state and union territory.",
    "Economy" to "Public financial discipline requires balanced fiscal policy, transparent budgeting, and inclusive rural banking infrastructure. Reserve Bank monetary tools regulate liquidity and inflation while digital payment platforms enable rapid, verifiable service delivery for millions of citizens every single day.",
    "Science" to "Modern space exploration demonstrates how sustained investment in scientific research builds indigenous engineering capability. Launch vehicles place earth observation, communication, and meteorological satellites into precise orbits supporting agriculture, disaster management, and nationwide education."
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun TypingTrainerScreen(
    toolsVm: ToolsViewModel,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current

    var selectedTab by remember { mutableIntStateOf(0) }

    // Typing Test State
    var passageIdx by remember { mutableIntStateOf(0) }
    var durationMin by remember { mutableIntStateOf(1) }
    var remainingSec by remember { mutableIntStateOf(60) }
    var running by remember { mutableStateOf(false) }
    var typed by remember { mutableStateOf("") }
    var backspaces by remember { mutableIntStateOf(0) }
    var applyBackspacePenalty by remember { mutableStateOf(true) }

    // Descriptive / Précis State
    var draftTitle by remember { mutableStateOf("Formal Letter / Précis Practice") }
    var draftTarget by remember { mutableIntStateOf(150) }
    var draftText by remember { mutableStateOf("") }

    LaunchedEffect(running, remainingSec) {
        if (running && remainingSec > 0) {
            delay(1000L)
            remainingSec--
            if (remainingSec == 0) running = false
        }
    }

    val passage = TYPING_PASSAGES[passageIdx].second
    val elapsedMin = ((durationMin * 60 - remainingSec).coerceAtLeast(1)) / 60f
    val correctChars = typed.indices.count { i -> i < passage.length && typed[i] == passage[i] }
    val grossWpm = (typed.length / 5f) / elapsedMin
    val errors = (typed.length - correctChars).coerceAtLeast(0)
    val penaltyWords = errors + if (applyBackspacePenalty) backspaces * 0.2f else 0f
    val netWpm = (grossWpm - penaltyWords / elapsedMin).coerceAtLeast(0f)
    val accuracyPct = if (typed.isEmpty()) 100 else (correctChars * 100) / typed.length

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Typing & Descriptive Trainer") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("typing_back")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryTabRow(selectedTabIndex = selectedTab) {
                Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Typing Test (WPM)") })
                Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Précis & Letter") })
            }

            if (selectedTab == 0) {
                Column(
                    modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        TYPING_PASSAGES.forEachIndexed { i, (label, _) ->
                            FilterChip(
                                selected = passageIdx == i,
                                onClick = {
                                    passageIdx = i
                                    typed = ""
                                    backspaces = 0
                                    remainingSec = durationMin * 60
                                    running = false
                                },
                                label = { Text(label) },
                                modifier = Modifier.minimumInteractiveComponentSize()
                            )
                        }
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf(1, 2, 5, 10).forEach { m ->
                            FilterChip(
                                selected = durationMin == m,
                                onClick = {
                                    durationMin = m
                                    remainingSec = m * 60
                                    running = false
                                    typed = ""
                                    backspaces = 0
                                },
                                label = { Text("${m}m") },
                                modifier = Modifier.minimumInteractiveComponentSize()
                            )
                        }
                        FilterChip(
                            selected = applyBackspacePenalty,
                            onClick = { applyBackspacePenalty = !applyBackspacePenalty },
                            label = { Text(if (applyBackspacePenalty) "Backspace Penalty ON" else "Penalty OFF") },
                            modifier = Modifier.minimumInteractiveComponentSize()
                        )
                    }

                    // Live Metrics Card
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(String.format(Locale.US, "%02d:%02d", remainingSec / 60, remainingSec % 60), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                                Text("Time Left", style = MaterialTheme.typography.labelSmall)
                            }
                            Column {
                                Text(String.format(Locale.US, "%.1f", netWpm), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                Text("Net WPM", style = MaterialTheme.typography.labelSmall)
                            }
                            Column {
                                Text("$accuracyPct%", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                                Text("Accuracy", style = MaterialTheme.typography.labelSmall)
                            }
                            Column {
                                Text("$backspaces", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                                Text("Backsp.", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }

                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(passage, modifier = Modifier.padding(14.dp), style = MaterialTheme.typography.bodyMedium)
                    }

                    OutlinedTextField(
                        value = typed,
                        onValueChange = { next ->
                            if (!running && remainingSec > 0 && next.isNotEmpty()) running = true
                            if (next.length < typed.length) backspaces += (typed.length - next.length)
                            if (remainingSec > 0) typed = next
                        },
                        label = { Text("Start typing the passage above (timer auto-starts)…") },
                        minLines = 4,
                        maxLines = 7,
                        modifier = Modifier.fillMaxWidth().testTag("typing_input")
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = {
                                typed = ""
                                backspaces = 0
                                remainingSec = durationMin * 60
                                running = false
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = null)
                            Spacer(Modifier.width(4.dp))
                            Text("Reset")
                        }
                        Button(
                            onClick = { running = false },
                            enabled = running,
                            modifier = Modifier.weight(1f)
                        ) { Text("Finish Test") }
                    }
                    Text(
                        "Benchmark: SSC/Clerk Typing tests typically require 35 WPM (English) or 30 WPM (Hindi) with ≤5% error margin.",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                val words = remember(draftText) { draftText.trim().split(Regex("\\s+")).count { it.isNotBlank() } }
                val sentences = remember(draftText) { draftText.split(Regex("[.!?]+")).count { it.isNotBlank() } }
                val minOk = (draftTarget * 0.9f).toInt()
                val maxOk = (draftTarget * 1.1f).toInt()

                Column(
                    modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = draftTitle,
                        onValueChange = { draftTitle = it },
                        label = { Text("Title (Letter / Précis / Essay)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf(100, 150, 250, 500).forEach { t ->
                            FilterChip(
                                selected = draftTarget == t,
                                onClick = { draftTarget = t },
                                label = { Text("$t words") },
                                modifier = Modifier.minimumInteractiveComponentSize()
                            )
                        }
                    }
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                "Words: $words / $draftTarget  •  Sentences: $sentences",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                when {
                                    words == 0 -> "Safe band: $minOk–$maxOk words (±10%)"
                                    words < minOk -> "Under target by ${minOk - words} words"
                                    words > maxOk -> "Over limit by ${words - maxOk} words (penalty risk!)"
                                    else -> "Ideal Exam Word-Count Band!"
                                },
                                style = MaterialTheme.typography.labelMedium,
                                color = if (words in minOk..maxOk) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                            )
                        }
                    }
                    OutlinedTextField(
                        value = draftText,
                        onValueChange = { draftText = it },
                        label = { Text("Write your précis, formal letter, or essay…") },
                        minLines = 10,
                        modifier = Modifier.fillMaxWidth().testTag("precis_input")
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                toolsVm.saveDescriptiveDraft(draftTitle, draftText, "$words words (target $draftTarget)")
                            },
                            enabled = draftText.isNotBlank(),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Default.Save, contentDescription = null)
                            Spacer(Modifier.width(4.dp))
                            Text("Save Note")
                        }
                        OutlinedButton(
                            onClick = {
                                DocumentExporter.exportPdfAndShare(
                                    context,
                                    draftTitle,
                                    "Descriptive Practice • $words / $draftTarget words",
                                    draftText
                                )
                            },
                            enabled = draftText.isNotBlank(),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Default.PictureAsPdf, contentDescription = null)
                            Spacer(Modifier.width(4.dp))
                            Text("PDF")
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                }
            }
        }
    }
}
