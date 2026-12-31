package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import com.example.core.CetOfflineHubStore
import com.example.core.StudyAudioPlayer
import com.example.data.ContentLanguage
import com.example.data.SubjectBooksLibrary
import com.example.data.VguPgdcaCatalog
import com.example.data.VmouBlisCatalog
import kotlinx.coroutines.delay

private data class CommuteAudioTrack(val id: String, val title: String, val subtitle: String, val speech: String)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CommuteAudioPlayerDialog(
    audioPlayer: StudyAudioPlayer,
    hubStore: CetOfflineHubStore,
    initialMode: String = "Books",
    allowedModes: List<String> = listOf("Books", "PGDCA", "BLIS", "SM-2"),
    onDismiss: () -> Unit
) {
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val speechRate by audioPlayer.speechRate.collectAsStateWithLifecycle()
    val queueItems by hubStore.queue.collectAsStateWithLifecycle()

    var playlistMode by remember(initialMode, allowedModes) {
        mutableStateOf(if (initialMode in allowedModes) initialMode else allowedModes.first())
    }
    var trackIndex by remember { mutableIntStateOf(0) }
    var autoAdvance by remember { mutableStateOf(true) }
    var sleepMinutes by remember { mutableIntStateOf(0) } // 0 = Off
    var sleepRemainingSec by remember { mutableIntStateOf(0) }

    val tracks = remember(playlistMode, queueItems) {
        when (playlistMode) {
            "PGDCA" -> VguPgdcaCatalog.modules.map { m ->
                CommuteAudioTrack(
                    id = "aud_${m.id}",
                    title = m.titleEn,
                    subtitle = m.codeHint,
                    speech = "${m.titleEn}. ${m.summaryEn}. " + m.notes.joinToString(". ") { it.first }
                )
            }
            "BLIS" -> VmouBlisCatalog.papers.map { p ->
                CommuteAudioTrack(
                    id = "aud_${p.id}",
                    title = "${p.code} • ${p.titleEn}",
                    subtitle = p.type,
                    speech = "${p.code}. ${p.titleEn}. ${p.summaryEn}. " + p.notes.joinToString(". ") { it.first }
                )
            }
            "SM-2" -> queueItems.map { q ->
                CommuteAudioTrack(
                    id = "aud_${q.id}",
                    title = q.titleEn.take(55),
                    subtitle = "${q.sourceTag} • ${q.intervalDays}d interval",
                    speech = "Question: ${q.titleEn}. Answer: ${q.answerEn}"
                )
            }.ifEmpty {
                listOf(CommuteAudioTrack("empty", "No SM-2 cards queued yet", "Add mistakes from mocks/quizzes", "Your spaced repetition queue is currently empty."))
            }
            else -> SubjectBooksLibrary.books.filter { it.group != "VGU PGDCA" && it.group != "VMOU BLIS" }.map { b ->
                CommuteAudioTrack(
                    id = "aud_${b.id}",
                    title = b.titleEn,
                    subtitle = "${b.group} • ${b.chapterCount} ch",
                    speech = b.buildFullText(ContentLanguage.ENGLISH).take(3500)
                )
            }
        }
    }

    val safeIndex = trackIndex.coerceIn(0, (tracks.size - 1).coerceAtLeast(0))
    val current = tracks.getOrNull(safeIndex)

    DisposableEffect(tracks, autoAdvance, safeIndex) {
        audioPlayer.onUtteranceComplete = {
            if (autoAdvance && safeIndex + 1 < tracks.size) {
                trackIndex = safeIndex + 1
                val next = tracks[safeIndex + 1]
                audioPlayer.play(next.id, next.speech)
            }
        }
        onDispose { audioPlayer.onUtteranceComplete = null }
    }

    LaunchedEffect(sleepMinutes) {
        sleepRemainingSec = sleepMinutes * 60
        while (sleepRemainingSec > 0) {
            delay(1000L)
            sleepRemainingSec--
        }
        if (sleepMinutes > 0) {
            audioPlayer.stop()
            sleepMinutes = 0
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Rounded.Headphones, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text("Commute Audio Playlist", fontWeight = FontWeight.Bold)
            }
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    allowedModes.forEach { mode ->
                        FilterChip(
                            selected = playlistMode == mode,
                            onClick = {
                                playlistMode = mode
                                trackIndex = 0
                            },
                            label = { Text(mode) },
                            modifier = Modifier.testTag("audio_mode_${mode.lowercase()}")
                        )
                    }
                }

                current?.let { tr ->
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("TRACK ${safeIndex + 1} / ${tracks.size}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            Text(tr.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(tr.subtitle, style = MaterialTheme.typography.bodySmall)
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
                                IconButton(
                                    onClick = {
                                        if (safeIndex > 0) {
                                            trackIndex = safeIndex - 1
                                            val prev = tracks[safeIndex - 1]
                                            audioPlayer.play(prev.id, prev.speech)
                                        }
                                    },
                                    enabled = safeIndex > 0
                                ) { Icon(Icons.Rounded.SkipPrevious, contentDescription = "Previous track") }
                                Button(
                                    onClick = { audioPlayer.toggle(tr.id, tr.speech) },
                                    modifier = Modifier.testTag("audio_play_toggle")
                                ) {
                                    Icon(if (isSpeaking) Icons.Rounded.Stop else Icons.Rounded.PlayArrow, contentDescription = null)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(if (isSpeaking) "Stop" else "Play")
                                }
                                IconButton(
                                    onClick = {
                                        if (safeIndex + 1 < tracks.size) {
                                            trackIndex = safeIndex + 1
                                            val next = tracks[safeIndex + 1]
                                            audioPlayer.play(next.id, next.speech)
                                        }
                                    },
                                    enabled = safeIndex + 1 < tracks.size
                                ) { Icon(Icons.Rounded.SkipNext, contentDescription = "Next track") }
                            }
                        }
                    }
                }

                Text("Speed:", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf(0.8f to "0.8×", 1.0f to "1.0×", 1.25f to "1.25×", 1.5f to "1.5×", 2.0f to "2.0×").forEach { (rate, lbl) ->
                        FilterChip(
                            selected = kotlin.math.abs(speechRate - rate) < 0.08f,
                            onClick = { audioPlayer.setSpeed(rate) },
                            label = { Text(lbl) }
                        )
                    }
                }

                Text("Sleep Timer${if (sleepRemainingSec > 0) " (${sleepRemainingSec / 60}m ${sleepRemainingSec % 60}s left)" else ""}:", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf(0 to "Off", 5 to "5 min", 15 to "15 min", 30 to "30 min").forEach { (mins, lbl) ->
                        FilterChip(
                            selected = sleepMinutes == mins,
                            onClick = { sleepMinutes = mins },
                            label = { Text(lbl) }
                        )
                    }
                }

                FilterChip(
                    selected = autoAdvance,
                    onClick = { autoAdvance = !autoAdvance },
                    label = { Text(if (autoAdvance) "Auto-Advance: ON" else "Auto-Advance: OFF") }
                )

                Text("Queue Preview:", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                tracks.take(6).forEachIndexed { idx, t ->
                    OutlinedButton(
                        onClick = {
                            trackIndex = idx
                            audioPlayer.play(t.id, t.speech)
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("${idx + 1}. ${t.title.take(36)}", maxLines = 1, modifier = Modifier.weight(1f))
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Close") } }
    )
}
