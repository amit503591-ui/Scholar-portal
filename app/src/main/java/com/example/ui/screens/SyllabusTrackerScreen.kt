package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.UploadFile
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.ConnectivityPill
import com.example.ui.viewmodel.ToolStatus
import com.example.ui.viewmodel.ToolsViewModel

@Composable
fun SyllabusTrackerScreen(
    viewModel: ToolsViewModel,
    isOnline: Boolean,
    onBack: () -> Unit,
    onAskTutor: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val allItems by viewModel.syllabusItems.collectAsStateWithLifecycle()
    val status by viewModel.status.collectAsStateWithLifecycle()

    var filterMode by remember { mutableStateOf("All") } // All, Pending, Done
    var examTitleInput by remember { mutableStateOf("") }
    var showAddDialog by remember { mutableStateOf(false) }

    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        if (uri != null) {
            viewModel.importSyllabusFromUri(context, uri, examTitleInput, isOnline)
        }
    }

    val doneCount = allItems.count { it.isCompleted }
    val progress = if (allItems.isNotEmpty()) doneCount.toFloat() / allItems.size else 0f
    val filtered = remember(allItems, filterMode) {
        when (filterMode) {
            "Pending" -> allItems.filter { !it.isCompleted }
            "Done" -> allItems.filter { it.isCompleted }
            else -> allItems
        }
    }
    val grouped = remember(filtered) { filtered.groupBy { "${it.examTitle} — ${it.moduleName}" } }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(modifier = Modifier.fillMaxSize().widthIn(max = 760.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                    Column {
                        Text("Syllabus Tracker", style = MaterialTheme.typography.titleLarge)
                        Text("$doneCount / ${allItems.size} topics completed", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                ConnectivityPill(isOnline = isOnline, modifier = Modifier.padding(end = 12.dp))
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        shape = RoundedCornerShape(20.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Overall Coverage", style = MaterialTheme.typography.titleSmall)
                                Text("${(progress * 100).toInt()}%", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.tertiary)
                            }
                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape),
                                color = MaterialTheme.colorScheme.tertiary,
                                trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
                            )
                            OutlinedTextField(
                                value = examTitleInput,
                                onValueChange = { examTitleInput = it },
                                label = { Text("Exam / Course label (optional)") },
                                placeholder = { Text("e.g. SSC CGL 2027, B.Tech Sem 5") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            if (status is ToolStatus.Loading) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                                    Text((status as ToolStatus.Loading).label, style = MaterialTheme.typography.bodySmall)
                                }
                            } else if (status is ToolStatus.Error) {
                                Text((status as ToolStatus.Error).message, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(
                                    onClick = {
                                        picker.launch(
                                            arrayOf(
                                                "application/pdf",
                                                "text/plain",
                                                "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
                                            )
                                        )
                                    },
                                    modifier = Modifier.weight(1.2f).testTag("import_syllabus_pdf_button")
                                ) {
                                    Icon(Icons.Rounded.UploadFile, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Upload Syllabus")
                                }
                                OutlinedButton(
                                    onClick = { showAddDialog = true },
                                    modifier = Modifier.weight(0.9f)
                                ) {
                                    Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Add Topic")
                                }
                            }
                        }
                    }
                }

                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("All", "Pending", "Done").forEach { mode ->
                            FilterChip(selected = filterMode == mode, onClick = { filterMode = mode }, label = { Text(mode) })
                        }
                    }
                }

                if (grouped.isEmpty()) {
                    item {
                        Text(
                            "Upload an official syllabus PDF/DOCX/TXT for automatic checklist extraction, or add topics manually offline.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 24.dp)
                        )
                    }
                } else {
                    grouped.forEach { (header, items) ->
                        item(key = "hdr_$header") {
                            val modDone = items.count { it.isCompleted }
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(header, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary, modifier = Modifier.weight(1f))
                                Text("$modDone/${items.size}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        items(items, key = { it.id }) { topic ->
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Checkbox(
                                        checked = topic.isCompleted,
                                        onCheckedChange = { viewModel.toggleSyllabusTopic(topic) }
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(topic.topicName, style = MaterialTheme.typography.bodyMedium)
                                        Text(topic.priority, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                    }
                                    IconButton(onClick = {
                                        onAskTutor("Teach me '${topic.topicName}' from ${topic.moduleName} (${topic.examTitle}) with exam tips.")
                                    }) {
                                        Icon(Icons.Rounded.AutoAwesome, contentDescription = "Study with AI Tutor", tint = MaterialTheme.colorScheme.primary)
                                    }
                                    IconButton(onClick = { viewModel.deleteSyllabusTopic(topic.id) }) {
                                        Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete topic")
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

    if (showAddDialog) {
        var mod by remember { mutableStateOf("") }
        var topic by remember { mutableStateOf("") }
        var priority by remember { mutableStateOf("Core") }
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("Add Syllabus Topic") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(value = mod, onValueChange = { mod = it }, label = { Text("Module / Subject") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = topic, onValueChange = { topic = it }, label = { Text("Topic Name") }, modifier = Modifier.fillMaxWidth())
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf("High", "Core", "Review").forEach { p ->
                            FilterChip(selected = priority == p, onClick = { priority = p }, label = { Text(p) })
                        }
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    viewModel.addManualSyllabusTopic(examTitleInput, mod, topic, priority)
                    showAddDialog = false
                }, enabled = topic.isNotBlank()) { Text("Add") }
            },
            dismissButton = { TextButton(onClick = { showAddDialog = false }) { Text("Cancel") } }
        )
    }
}
