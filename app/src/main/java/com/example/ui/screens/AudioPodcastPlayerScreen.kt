package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.rememberStudyAudioPlayer
import com.example.data.ScholarDeepContentCatalog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AudioPodcastPlayerScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    val player = rememberStudyAudioPlayer()
    val episodes = ScholarDeepContentCatalog.podcastEpisodes
    var activeIdx by remember { mutableIntStateOf(0) }
    var speedLabel by remember { mutableStateOf("1.0×") }
    var bilingualMode by remember { mutableStateOf(true) }
    var sleepMins by remember { mutableIntStateOf(15) }
    val current = episodes[activeIdx]

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Audio Revision Podcast", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("ऑडियो पॉडकास्ट मोड • EN → हिंदी", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { player.stop(); onBack() }, modifier = Modifier.testTag("podcast_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        AssistChip(onClick = {}, label = { Text("${current.categoryEn} / ${current.categoryHi}") })
                        Text(current.titleEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(current.titleHi, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(current.scriptEn, style = MaterialTheme.typography.bodySmall)
                        if (bilingualMode) {
                            Text(current.scriptHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            Button(
                                onClick = {
                                    val spoken = if (bilingualMode) "${current.titleEn}. ${current.scriptEn}. ${current.scriptHi}" else "${current.titleEn}. ${current.scriptEn}"
                                    player.toggle(current.id, spoken)
                                },
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("podcast_play_btn")
                            ) {
                                Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null)
                                Spacer(Modifier.width(6.dp))
                                Text("Play / सुनें")
                            }
                            OutlinedButton(onClick = { player.stop() }, modifier = Modifier.defaultMinSize(minHeight = 48.dp)) {
                                Icon(Icons.Rounded.Stop, contentDescription = null)
                                Spacer(Modifier.width(4.dp))
                                Text("Stop")
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf("0.75×", "1.0×", "1.25×", "1.5×").forEach { sp ->
                                FilterChip(selected = speedLabel == sp, onClick = { speedLabel = sp }, label = { Text(sp) }, modifier = Modifier.defaultMinSize(minHeight = 48.dp))
                            }
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("EN + हिंदी sequential reading", style = MaterialTheme.typography.labelMedium)
                            Switch(checked = bilingualMode, onCheckedChange = { bilingualMode = it })
                        }
                        Text("Sleep timer / स्लीप टाइमर: ${sleepMins}m", style = MaterialTheme.typography.labelSmall)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf(10, 15, 30, 45).forEach { m ->
                                FilterChip(selected = sleepMins == m, onClick = { sleepMins = m }, label = { Text("${m}m") }, modifier = Modifier.defaultMinSize(minHeight = 48.dp))
                            }
                        }
                    }
                }
            }
            item { Text("Playlist / प्लेलिस्ट (${episodes.size})", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold) }
            itemsIndexed(episodes, key = { _, e -> e.id }) { idx, ep ->
                val selected = idx == activeIdx
                Surface(shape = RoundedCornerShape(12.dp), color = if (selected) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("${idx + 1}. ${ep.titleEn}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                            Text(ep.titleHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        IconButton(onClick = { activeIdx = idx; player.toggle(ep.id, "${ep.titleEn}. ${ep.scriptEn}") }) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = "Select episode")
                        }
                    }
                }
            }
        }
    }
}
