package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.EssayType
import com.example.data.model.countWords
import com.example.data.model.estimateReadingMinutes
import com.example.data.model.formatRelativeTime
import com.example.ui.components.ConnectivityPill
import com.example.ui.components.OfflineNoticeBanner
import com.example.ui.viewmodel.EssayViewModel
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EssaysScreen(
    viewModel: EssayViewModel,
    isOnline: Boolean,
    preferredCitationStyle: com.example.data.model.CitationStyle,
    snackbarHostState: SnackbarHostState,
    modifier: Modifier = Modifier
) {
    val essays by viewModel.essays.collectAsStateWithLifecycle()
    val activeEssay by viewModel.activeEssay.collectAsStateWithLifecycle()
    val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()

    var showNewEssayDialog by remember { mutableStateOf(false) }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.consumeSnackbar()
        }
    }

    activeEssay?.let { essay ->
        EssayEditorScreen(
            essay = essay,
            viewModel = viewModel,
            isOnline = isOnline,
            preferredCitationStyle = preferredCitationStyle,
            onBack = { viewModel.closeEditor() }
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
                    Text("Essay Studio", style = MaterialTheme.typography.headlineLarge)
                    Text(
                        "Draft offline • Outline, grade & polish with AI",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                ConnectivityPill(isOnline = isOnline)
            }

            if (!isOnline) {
                OfflineNoticeBanner(
                    visible = true,
                    message = "Offline drafting enabled. All edits autosave locally; reconnect anytime for AI outlines & rubric reviews."
                )
            }

            if (essays.isEmpty()) {
                val previewPainter = if (LocalInspectionMode.current) {
                    painterResource(R.drawable.img_essay_empty)
                } else null
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    AsyncImage(
                        model = R.drawable.img_essay_empty,
                        contentDescription = "Stacked essay pages with fountain pen",
                        placeholder = previewPainter,
                        error = previewPainter,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth(0.7f)
                            .aspectRatio(4f / 3f)
                            .clip(RoundedCornerShape(22.dp))
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Start your next essay", style = MaterialTheme.typography.headlineMedium)
                    Text(
                        "Draft offline, structure arguments, and review clarity.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(bottom = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(essays, key = { it.id }) { essay ->
                        val words = countWords(essay.content)
                        val readMins = estimateReadingMinutes(words)
                        val progress = (words.toFloat() / essay.targetWords.coerceAtLeast(1)).coerceIn(0f, 1f)
                        val hasSavedFeedback = essay.lastFeedbackJson.isNotBlank()

                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            shape = RoundedCornerShape(20.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(20.dp))
                                .clickable { viewModel.openEssay(essay) }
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
                                        color = MaterialTheme.colorScheme.primaryContainer,
                                        shape = RoundedCornerShape(14.dp),
                                        modifier = Modifier.size(44.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                Icons.Rounded.Description,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.onPrimaryContainer
                                            )
                                        }
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = essay.title,
                                            style = MaterialTheme.typography.titleMedium,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = "${essay.essayType} • ${formatRelativeTime(essay.updatedAt)}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    IconButton(onClick = { viewModel.deleteEssay(essay.id) }) {
                                        Icon(
                                            Icons.Outlined.Delete,
                                            contentDescription = "Delete essay",
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                if (essay.thesis.isNotBlank()) {
                                    Text(
                                        text = essay.thesis,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }

                                LinearProgressIndicator(
                                    progress = { progress },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(5.dp)
                                        .clip(CircleShape),
                                    color = if (progress >= 1f) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary,
                                    trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
                                )

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "$words / ${essay.targetWords} words • ${readMins}m read",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    if (hasSavedFeedback) {
                                        Text(
                                            text = "Rubric saved",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.tertiary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        ExtendedFloatingActionButton(
            onClick = { showNewEssayDialog = true },
            icon = { Icon(Icons.Rounded.Add, contentDescription = null) },
            text = { Text("New Essay") },
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
                .testTag("essays_new_fab")
        )
    }

    if (showNewEssayDialog) {
        var title by remember { mutableStateOf("") }
        var prompt by remember { mutableStateOf("") }
        var targetWordsText by remember { mutableStateOf("600") }
        var selectedType by remember { mutableStateOf(EssayType.ARGUMENTATIVE) }

        AlertDialog(
            onDismissRequest = { showNewEssayDialog = false },
            title = { Text("New Essay Draft") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("Working Title") },
                        placeholder = { Text("e.g. Impact of Urban Green Spaces") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("new_essay_title_input")
                    )
                    OutlinedTextField(
                        value = prompt,
                        onValueChange = { prompt = it },
                        label = { Text("Assignment Prompt (optional)") },
                        maxLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text("Essay Type", style = MaterialTheme.typography.labelLarge)
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        EssayType.entries.forEach { type ->
                            FilterChip(
                                selected = type == selectedType,
                                onClick = { selectedType = type },
                                label = { Text(type.label) }
                            )
                        }
                    }
                    OutlinedTextField(
                        value = targetWordsText,
                        onValueChange = { targetWordsText = it.filter { ch -> ch.isDigit() } },
                        label = { Text("Target Word Count") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.createAndOpenEssay(
                            title = title,
                            type = selectedType,
                            prompt = prompt,
                            targetWords = targetWordsText.toIntOrNull() ?: 600
                        )
                        showNewEssayDialog = false
                    },
                    enabled = title.isNotBlank(),
                    modifier = Modifier.testTag("new_essay_create_button")
                ) {
                    Text("Start Writing")
                }
            },
            dismissButton = {
                TextButton(onClick = { showNewEssayDialog = false }) { Text("Cancel") }
            }
        )
    }
}
