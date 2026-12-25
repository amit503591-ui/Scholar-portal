package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.rememberStudyAudioPlayer
import com.example.data.ExamFactsCatalog
import com.example.ui.viewmodel.ToolsViewModel
import kotlinx.coroutines.delay

private data class AudioTrack(
    val id: String,
    val source: String,
    val title: String,
    val speechText: String
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AudioRevisionScreen(
    toolsVm: ToolsViewModel,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val notes by toolsVm.studyNotes.collectAsStateWithLifecycle()
    val mistakes by toolsVm.mistakes.collectAsStateWithLifecycle()
    val affairs by toolsVm.currentAffairs.collectAsStateWithLifecycle()
    val player = rememberStudyAudioPlayer()
    val isSpeaking by player.isSpeaking.collectAsStateWithLifecycle()
    val speechRate by player.speechRate.collectAsStateWithLifecycle()

    var sourceFilter by remember { mutableStateOf("All") }
    var currentTrackIdx by remember { mutableIntStateOf(0) }
    var autoAdvance by remember { mutableStateOf(true) }
    var sleepMinutes by remember { mutableIntStateOf(0) }
    var sleepRemainingSec by remember { mutableIntStateOf(0) }

    val playlist = remember(notes, mistakes, affairs, sourceFilter) {
        val list = mutableListOf<AudioTrack>()
        if (sourceFilter == "All" || sourceFilter == "Notes") {
            notes.take(12).forEach { n ->
                list.add(AudioTrack("note_${n.id}", "Notes", n.title, "${n.title}. ${n.content}"))
            }
        }
        if (sourceFilter == "All" || sourceFilter == "Mistakes") {
            mistakes.filter { !it.isResolved }.take(15).forEach { m ->
                list.add(
                    AudioTrack(
                        "mist_${m.id}",
                        "Mistakes",
                        "${m.subject}: Correct ${m.correctAnswer}",
                        "Question: ${m.questionText}. Correct answer is ${m.correctAnswer}. ${m.explanation}"
                    )
                )
            }
        }
        if (sourceFilter == "All" || sourceFilter == "Daily GK") {
            affairs.take(6).forEach { a ->
                val decoded = toolsVm.decodeCurrentAffairs(a)
                val body = decoded.items.joinToString(". ") { "${it.headline}. ${it.examTakeaway}" }
                list.add(AudioTrack("gk_${a.id}", "Daily GK", a.title, "${a.title}. $body"))
            }
        }
        if (sourceFilter == "All" || sourceFilter == "Exam Facts") {
            ExamFactsCatalog.allTopics.take(12).forEach { t ->
                list.add(AudioTrack("fact_${t.id}", "Exam Facts", "${t.subject}: ${t.topic}", "${t.subject}, ${t.topic}. ${t.facts.joinToString(". ")}"))
            }
        }
        list
    }

    LaunchedEffect(sleepRemainingSec, isSpeaking) {
        if (sleepRemainingSec > 0 && isSpeaking) {
            delay(1000L)
            sleepRemainingSec--
            if (sleepRemainingSec == 0) {
                autoAdvance = false
                player.stop()
            }
        }
    }

    DisposableEffect(player, playlist, autoAdvance, currentTrackIdx) {
        player.onUtteranceComplete = {
            if (autoAdvance && currentTrackIdx + 1 < playlist.size) {
                val nextIdx = currentTrackIdx + 1
                currentTrackIdx = nextIdx
                val next = playlist[nextIdx]
                player.play(next.id, next.speechText)
            }
        }
        onDispose { player.onUtteranceComplete = null }
    }

    val activeTrack = playlist.getOrNull(currentTrackIdx)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Audio Revision Playlist") },
                navigationIcon = {
                    IconButton(onClick = { player.stop(); onBack() }, modifier = Modifier.testTag("audio_rev_back")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Player Deck
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            activeTrack?.source ?: "Empty Playlist",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            activeTrack?.title ?: "Save notes, mistakes, or GK briefings to listen hands-free.",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(onClick = {
                                if (currentTrackIdx > 0) {
                                    currentTrackIdx--
                                    playlist.getOrNull(currentTrackIdx)?.let { player.play(it.id, it.speechText) }
                                }
                            }) { Icon(Icons.Default.SkipPrevious, contentDescription = "Previous track") }

                            Button(
                                onClick = {
                                    val t = activeTrack ?: return@Button
                                    player.toggle(t.id, t.speechText)
                                },
                                modifier = Modifier.testTag("audio_play_pause")
                            ) {
                                Icon(if (isSpeaking) Icons.Default.Pause else Icons.Default.PlayArrow, contentDescription = null)
                                Spacer(Modifier.width(6.dp))
                                Text(if (isSpeaking) "Pause" else "Play All")
                            }

                            IconButton(onClick = { player.stop() }) {
                                Icon(Icons.Default.Stop, contentDescription = "Stop")
                            }

                            IconButton(onClick = {
                                if (currentTrackIdx + 1 < playlist.size) {
                                    currentTrackIdx++
                                    playlist.getOrNull(currentTrackIdx)?.let { player.play(it.id, it.speechText) }
                                }
                            }) { Icon(Icons.Default.SkipNext, contentDescription = "Next track") }
                        }

                        Text("Playback Speed", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf(0.75f, 1.0f, 1.25f, 1.5f, 2.0f).forEach { spd ->
                                FilterChip(
                                    selected = kotlin.math.abs(speechRate - spd) < 0.05f,
                                    onClick = { player.setSpeed(spd) },
                                    label = { Text("${spd}×") },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                )
                            }
                        }

                        Text(
                            if (sleepRemainingSec > 0) "Sleep Timer: ${sleepRemainingSec / 60}m ${sleepRemainingSec % 60}s left"
                            else "Sleep Timer",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf(0, 5, 15, 30, 60).forEach { min ->
                                FilterChip(
                                    selected = sleepMinutes == min,
                                    onClick = {
                                        sleepMinutes = min
                                        sleepRemainingSec = min * 60
                                    },
                                    label = { Text(if (min == 0) "Off" else "${min}m") },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                )
                            }
                        }
                    }
                }
            }

            item {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("All", "Notes", "Mistakes", "Daily GK", "Exam Facts").forEach { src ->
                        FilterChip(
                            selected = sourceFilter == src,
                            onClick = {
                                sourceFilter = src
                                currentTrackIdx = 0
                            },
                            label = { Text(src) },
                            modifier = Modifier.minimumInteractiveComponentSize()
                        )
                    }
                }
            }

            itemsIndexed(playlist, key = { _, t -> t.id }) { idx, track ->
                val isCurrent = idx == currentTrackIdx
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = if (isCurrent) MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)
                        else MaterialTheme.colorScheme.surfaceContainerLow
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(track.title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                            Text(track.source, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        }
                        OutlinedButton(onClick = {
                            currentTrackIdx = idx
                            player.play(track.id, track.speechText)
                        }) {
                            Text(if (isCurrent && isSpeaking) "Playing" else "Listen")
                        }
                    }
                }
            }
        }
    }
}
