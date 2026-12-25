package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.DocumentExporter
import com.example.core.rememberStudyAudioPlayer
import com.example.ui.components.ConnectivityPill
import com.example.ui.viewmodel.ToolStatus
import com.example.ui.viewmodel.ToolsViewModel

@Composable
fun CurrentAffairsScreen(
    viewModel: ToolsViewModel,
    isOnline: Boolean,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val audioPlayer = rememberStudyAudioPlayer()
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val activeAudioKey by audioPlayer.activeKey.collectAsStateWithLifecycle()

    val digests by viewModel.currentAffairs.collectAsStateWithLifecycle()
    val status by viewModel.status.collectAsStateWithLifecycle()

    var focus by remember { mutableStateOf("UPSC / State PSC") }
    val focusOptions = listOf("UPSC / State PSC", "SSC & Railways", "Banking & RBI", "Defence & Global")

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(modifier = Modifier.fillMaxSize().widthIn(max = 760.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { audioPlayer.stop(); onBack() }) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                    Column {
                        Text("Daily Affairs & GK", style = MaterialTheme.typography.titleLarge)
                        Text("Saved offline for commuting", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                ConnectivityPill(isOnline = isOnline, modifier = Modifier.padding(end = 12.dp))
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        shape = RoundedCornerShape(20.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("Generate Today's Exam Briefing", style = MaterialTheme.typography.titleMedium)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                focusOptions.take(2).forEach { opt ->
                                    FilterChip(selected = focus == opt, onClick = { focus = opt }, label = { Text(opt) }, modifier = Modifier.weight(1f))
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                focusOptions.drop(2).forEach { opt ->
                                    FilterChip(selected = focus == opt, onClick = { focus = opt }, label = { Text(opt) }, modifier = Modifier.weight(1f))
                                }
                            }
                            if (status is ToolStatus.Error) {
                                Text(
                                    (status as ToolStatus.Error).message,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                            Button(
                                onClick = { viewModel.generateCurrentAffairs(focus, isOnline) },
                                enabled = status !is ToolStatus.Loading,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth().testTag("generate_affairs_button")
                            ) {
                                if (status is ToolStatus.Loading) {
                                    CircularProgressIndicator(modifier = Modifier.size(18.dp), color = MaterialTheme.colorScheme.onPrimary, strokeWidth = 2.dp)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text((status as ToolStatus.Loading).label)
                                } else {
                                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(if (isOnline) "Create Offline Digest" else "Reconnect for New Digest")
                                }
                            }
                        }
                    }
                }

                if (digests.isEmpty()) {
                    item {
                        Text(
                            "No briefings saved yet. Generate your first Current Affairs & Static GK digest above — it stays readable offline.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 24.dp)
                        )
                    }
                } else {
                    items(digests, key = { it.id }) { entity ->
                        val decoded = remember(entity.itemsJson) { viewModel.decodeCurrentAffairs(entity) }
                        val speakKey = "affair_${entity.id}"
                        val speakingThis = isSpeaking && activeAudioKey == speakKey
                        val plainBody = remember(decoded) {
                            buildString {
                                if (decoded.overview.isNotBlank()) appendLine(decoded.overview).appendLine()
                                decoded.items.forEachIndexed { idx, item ->
                                    appendLine("${idx + 1}. [${item.category}] ${item.headline}")
                                    appendLine(item.keyPoints)
                                    if (item.examTakeaway.isNotBlank()) appendLine("Exam Angle: ${item.examTakeaway}")
                                    appendLine()
                                }
                            }
                        }

                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            shape = RoundedCornerShape(20.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(verticalAlignment = Alignment.Top) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("${entity.dateKey} • ${entity.examFocus}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                        Text(decoded.title, style = MaterialTheme.typography.titleMedium)
                                    }
                                    IconButton(onClick = { audioPlayer.toggle(speakKey, plainBody) }) {
                                        Icon(
                                            if (speakingThis) Icons.Rounded.Stop else Icons.Rounded.VolumeUp,
                                            contentDescription = if (speakingThis) "Stop reading" else "Listen aloud",
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    IconButton(onClick = { viewModel.deleteCurrentAffairs(entity.id) }) {
                                        Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete digest")
                                    }
                                }
                                if (decoded.overview.isNotBlank()) {
                                    Text(decoded.overview, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                decoded.items.forEach { item ->
                                    Surface(
                                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                            Text(item.category, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.SemiBold)
                                            Text(item.headline, style = MaterialTheme.typography.titleSmall)
                                            Text(item.keyPoints, style = MaterialTheme.typography.bodySmall)
                                            if (item.examTakeaway.isNotBlank()) {
                                                Text("Exam angle: ${item.examTakeaway}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.tertiary)
                                            }
                                        }
                                    }
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedButton(onClick = {
                                        DocumentExporter.exportPdfAndShare(context, decoded.title, "${entity.dateKey} • ${entity.examFocus}", plainBody)
                                            .onFailure { onShowMessage("Export failed: ${it.localizedMessage}") }
                                    }) {
                                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(5.dp))
                                        Text("Export PDF")
                                    }
                                    TextButton(onClick = {
                                        DocumentExporter.exportDocxAndShare(context, decoded.title, "${entity.dateKey} • ${entity.examFocus}", plainBody)
                                            .onFailure { onShowMessage("Export failed: ${it.localizedMessage}") }
                                    }) {
                                        Text("DOCX")
                                    }
                                }
                            }
                        }
                    }
                }
                item { Spacer(modifier = Modifier.height(20.dp)) }
            }
        }
    }
}
