package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.DailyNewsCatalog
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TypingStenoScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    val sampleNews = remember { DailyNewsCatalog.baselineItems().take(3) }
    val engPassage = remember(sampleNews) {
        sampleNews.joinToString(" ") { "${it.titleEn}. ${it.summaryEn}" }
    }
    val hindiPassage = remember(sampleNews) {
        sampleNews.joinToString(" ") { "${it.titleHi}। ${it.summaryHi}" }
    }

    var isHindi by remember { mutableStateOf(false) }
    var durationMin by remember { mutableIntStateOf(5) }
    var running by remember { mutableStateOf(false) }
    var secondsLeft by remember { mutableIntStateOf(durationMin * 60) }
    var typedText by remember { mutableStateOf("") }
    var backspaceCount by remember { mutableIntStateOf(0) }
    var prevLength by remember { mutableIntStateOf(0) }

    val targetPassage = if (isHindi) hindiPassage else engPassage

    LaunchedEffect(running) {
        while (running && secondsLeft > 0) {
            delay(1000L)
            secondsLeft--
        }
        if (secondsLeft == 0) running = false
    }

    val elapsedMin = ((durationMin * 60 - secondsLeft).coerceAtLeast(1)) / 60f
    val typedWords = typedText.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
    val targetWords = targetPassage.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
    val matchedWords = typedWords.indices.count { i -> i < targetWords.size && typedWords[i] == targetWords[i] }
    val wpm = (typedWords.size / elapsedMin).toInt()
    val accuracy = if (typedWords.isNotEmpty()) (matchedWords * 100) / typedWords.size else 100
    val cutoffWpm = if (isHindi) 25 else 35
    val qualified = wpm >= cutoffWpm && accuracy >= 85

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Typing & Steno Speed Test", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("English (35 WPM) • Hindi Mangal (25 WPM)", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("typing_steno_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = !isHindi,
                        onClick = { isHindi = false; typedText = ""; prevLength = 0; backspaceCount = 0 },
                        label = { Text("English") },
                        modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("typing_lang_en")
                    )
                    FilterChip(
                        selected = isHindi,
                        onClick = { isHindi = true; typedText = ""; prevLength = 0; backspaceCount = 0 },
                        label = { Text("हिंदी Mangal") },
                        modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("typing_lang_hi")
                    )
                    listOf(1, 5, 10).forEach { m ->
                        FilterChip(
                            selected = durationMin == m,
                            onClick = {
                                durationMin = m; secondsLeft = m * 60; running = false
                            },
                            label = { Text("${m}m") },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                        )
                    }
                }
            }
            item {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                ) {
                    Row(modifier = Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("WPM: $wpm", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text("Target: $cutoffWpm+", style = MaterialTheme.typography.labelSmall)
                        }
                        Column {
                            Text("Acc: $accuracy%", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text("Backspaces: $backspaceCount", style = MaterialTheme.typography.labelSmall)
                        }
                        Column {
                            Text("${secondsLeft / 60}:${(secondsLeft % 60).toString().padStart(2, '0')}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(if (qualified) "PASS" else "PRACTICE", style = MaterialTheme.typography.labelSmall, color = if (qualified) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
            item {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Text(targetPassage, modifier = Modifier.padding(12.dp), style = MaterialTheme.typography.bodyMedium)
                }
            }
            item {
                OutlinedTextField(
                    value = typedText,
                    onValueChange = {
                        if (!running && secondsLeft > 0) running = true
                        if (it.length < prevLength) backspaceCount += (prevLength - it.length)
                        prevLength = it.length
                        typedText = it
                    },
                    placeholder = { Text(if (isHindi) "यहाँ हिंदी में टाइप करना शुरू करें..." else "Start typing the passage above...") },
                    minLines = 5,
                    modifier = Modifier.fillMaxWidth().testTag("typing_input")
                )
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { running = !running },
                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                    ) { Text(if (running) "Pause" else "Start Timer") }
                    OutlinedButton(
                        onClick = { running = false; secondsLeft = durationMin * 60; typedText = ""; prevLength = 0; backspaceCount = 0 },
                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                    ) { Text("Reset") }
                }
            }
        }
    }
}
