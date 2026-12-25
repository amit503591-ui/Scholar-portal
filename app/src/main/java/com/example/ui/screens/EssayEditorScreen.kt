package com.example.ui.screens

import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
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
import androidx.compose.material.icons.outlined.CheckBox
import androidx.compose.material.icons.outlined.CheckBoxOutlineBlank
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.FormatQuote
import androidx.compose.material.icons.rounded.Grading
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.Subject
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import com.example.core.DocumentExporter
import com.example.core.rememberStudyAudioPlayer
import com.example.data.local.EssayEntity
import com.example.data.model.CitationStyle
import com.example.data.model.EssayFeedback
import com.example.data.model.PolishTone
import com.example.data.model.countWords
import com.example.data.model.estimateReadingMinutes
import com.example.ui.components.ConnectivityPill
import com.example.ui.components.FormattedStudyText
import com.example.ui.theme.NewsreaderFontFamily
import com.example.ui.viewmodel.EssayAiState
import com.example.ui.viewmodel.EssayViewModel
import com.example.ui.viewmodel.OutputKind

private enum class StudioTool(val label: String) {
    OUTLINE("Outline"),
    REVIEW("Rubric"),
    POLISH("Polish"),
    CITATION("Cite")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EssayEditorScreen(
    essay: EssayEntity,
    viewModel: EssayViewModel,
    isOnline: Boolean,
    preferredCitationStyle: CitationStyle,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val aiState by viewModel.aiState.collectAsStateWithLifecycle()
    val audioPlayer = rememberStudyAudioPlayer()
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()

    var title by remember(essay.id) { mutableStateOf(essay.title) }
    var thesis by remember(essay.id) { mutableStateOf(essay.thesis) }
    var content by remember(essay.id) { mutableStateOf(essay.content) }
    var outline by remember(essay.id) { mutableStateOf(essay.outline) }

    var showOutlinePanel by remember { mutableStateOf(false) }
    var showChecklist by remember { mutableStateOf(false) }
    var showExportDialog by remember { mutableStateOf(false) }
    var showAiStudioSheet by remember { mutableStateOf(false) }
    var activeTool by remember { mutableStateOf(StudioTool.OUTLINE) }

    val savedFeedback = remember(essay.lastFeedbackJson) { viewModel.loadSavedFeedback(essay) }
    val wordCount = remember(content) { countWords(content) }
    val readMins = estimateReadingMinutes(wordCount)
    val progress = (wordCount.toFloat() / essay.targetWords.coerceAtLeast(1)).coerceIn(0f, 1f)

    val checklistItems = remember {
        mutableStateListOf(
            "Hook opens the intro with relevance" to false,
            "Thesis makes a clear, debatable claim" to false,
            "Each body paragraph starts with a topic sentence" to false,
            "Evidence is analyzed, not just summarized" to false,
            "Counterargument addressed fairly" to false,
            "Conclusion synthesizes broader significance" to false
        )
    }

    fun currentSnapshot(): EssayEntity = essay.copy(
        title = title.trim().ifBlank { "Untitled Essay" },
        thesis = thesis,
        content = content,
        outline = outline
    )

    BackHandler {
        viewModel.saveEssay(currentSnapshot())
        onBack()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp)
        ) {
            // Top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = {
                            viewModel.saveEssay(currentSnapshot())
                            onBack()
                        },
                        modifier = Modifier.testTag("editor_back_button")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back to essays")
                    }
                    ConnectivityPill(isOnline = isOnline)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = {
                        val speakBody = buildString {
                            append(title)
                            if (thesis.isNotBlank()) append(". Thesis: ").append(thesis)
                            if (content.isNotBlank()) append(". ").append(content)
                        }
                        audioPlayer.toggle("essay_${essay.id}", speakBody)
                    }) {
                        Icon(
                            if (isSpeaking) Icons.Rounded.Stop else Icons.Rounded.VolumeUp,
                            contentDescription = if (isSpeaking) "Stop reading" else "Read essay aloud"
                        )
                    }
                    IconButton(onClick = { showChecklist = !showChecklist }) {
                        Icon(Icons.Rounded.Checklist, contentDescription = "Offline essay checklist")
                    }
                    IconButton(
                        onClick = { showExportDialog = true },
                        modifier = Modifier.testTag("editor_export_button")
                    ) {
                        Icon(Icons.Outlined.Share, contentDescription = "Export PDF, DOCX, or text")
                    }
                    IconButton(
                        onClick = { viewModel.saveEssay(currentSnapshot(), showFeedback = true) },
                        modifier = Modifier.testTag("editor_save_button")
                    ) {
                        Icon(Icons.Rounded.Save, contentDescription = "Save essay offline")
                    }
                }
            }

            // Word count & target bar
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${essay.essayType} • $wordCount / ${essay.targetWords} words • ${readMins}m read",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "${(progress * 100).toInt()}% of goal",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (progress >= 1f) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary
                    )
                }
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .clip(CircleShape),
                    color = if (progress >= 1f) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
                )
            }

            // Scrollable editorial writing canvas
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Offline self-review checklist drawer
                AnimatedVisibility(visible = showChecklist) {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                "Offline Self-Review Checklist",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            checklistItems.forEachIndexed { idx, (label, checked) ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Checkbox(
                                        checked = checked,
                                        onCheckedChange = { checklistItems[idx] = label to it }
                                    )
                                    Text(label, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                }

                // Outline toggle chip row
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.horizontalScroll(rememberScrollState())
                ) {
                    FilterChip(
                        selected = showOutlinePanel,
                        onClick = { showOutlinePanel = !showOutlinePanel },
                        label = { Text(if (outline.isBlank()) "Add Outline" else "Saved Outline") },
                        leadingIcon = {
                            Icon(Icons.Rounded.Subject, contentDescription = null, modifier = Modifier.size(16.dp))
                        }
                    )
                    if (savedFeedback != null) {
                        FilterChip(
                            selected = false,
                            onClick = {
                                activeTool = StudioTool.REVIEW
                                showAiStudioSheet = true
                            },
                            label = { Text("Last Rubric: ${savedFeedback.overallScore}/100") },
                            leadingIcon = {
                                Icon(Icons.Rounded.Grading, contentDescription = null, modifier = Modifier.size(16.dp))
                            }
                        )
                    }
                }

                AnimatedVisibility(visible = showOutlinePanel) {
                    OutlinedTextField(
                        value = outline,
                        onValueChange = { outline = it },
                        label = { Text("Essay Outline (saved offline)") },
                        minLines = 5,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    placeholder = { Text("Essay title") },
                    textStyle = TextStyle(
                        fontFamily = NewsreaderFontFamily,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onBackground
                    ),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.25f)
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("editor_title_input")
                )

                OutlinedTextField(
                    value = thesis,
                    onValueChange = { thesis = it },
                    label = { Text("Thesis Statement") },
                    placeholder = { Text("State your central claim + key reasons…") },
                    maxLines = 4,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = content,
                    onValueChange = { content = it },
                    label = { Text("Essay Draft") },
                    placeholder = { Text("Begin writing your essay here… works 100% offline.") },
                    textStyle = TextStyle(
                        fontFamily = NewsreaderFontFamily,
                        fontSize = 17.sp,
                        lineHeight = 27.sp,
                        color = MaterialTheme.colorScheme.onBackground
                    ),
                    minLines = 12,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("editor_body_input")
                )

                Spacer(modifier = Modifier.height(88.dp))
            }
        }

        ExtendedFloatingActionButton(
            onClick = {
                viewModel.saveEssay(currentSnapshot())
                showAiStudioSheet = true
            },
            icon = { Icon(Icons.Rounded.AutoAwesome, contentDescription = null) },
            text = { Text("AI Studio") },
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
                .testTag("editor_ai_studio_fab")
        )
    }

    if (showAiStudioSheet) {
        var polishInput by remember { mutableStateOf("") }
        var polishTone by remember { mutableStateOf(PolishTone.ACADEMIC) }
        var sourceInput by remember { mutableStateOf("") }
        var citationStyle by remember { mutableStateOf(preferredCitationStyle) }

        ModalBottomSheet(
            onDismissRequest = { showAiStudioSheet = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text("AI Writing Studio", style = MaterialTheme.typography.headlineSmall)

                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StudioTool.entries.forEach { tool ->
                        FilterChip(
                            selected = tool == activeTool,
                            onClick = {
                                activeTool = tool
                                viewModel.clearAiState()
                            },
                            label = { Text(tool.label) }
                        )
                    }
                }

                when (activeTool) {
                    StudioTool.OUTLINE -> {
                        Text(
                            "Generate a structured outline based on your essay title, prompt, thesis, and target length.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Button(
                            onClick = { viewModel.generateOutline(currentSnapshot(), isOnline) },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Generate Outline")
                        }
                    }

                    StudioTool.REVIEW -> {
                        Text(
                            "Grade your draft across Thesis, Structure, Evidence, and Clarity with actionable revision notes.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Button(
                            onClick = { viewModel.reviewEssay(currentSnapshot(), isOnline) },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Rounded.Grading, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Review Current Draft")
                        }
                        if (savedFeedback != null && aiState is EssayAiState.Idle) {
                            FeedbackReportCard(feedback = savedFeedback)
                        }
                    }

                    StudioTool.POLISH -> {
                        OutlinedTextField(
                            value = polishInput,
                            onValueChange = { polishInput = it },
                            label = { Text("Paragraph to polish") },
                            placeholder = { Text("Paste a paragraph, or tap 'Use Draft' below") },
                            minLines = 3,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        )
                        TextButton(onClick = {
                            polishInput = content.split("\n\n").lastOrNull { it.isNotBlank() } ?: content
                        }) {
                            Text("Use last paragraph from draft")
                        }
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            PolishTone.entries.forEach { tone ->
                                FilterChip(
                                    selected = tone == polishTone,
                                    onClick = { polishTone = tone },
                                    label = { Text(tone.label) }
                                )
                            }
                        }
                        Button(
                            onClick = { viewModel.polishText(polishInput, polishTone, isOnline) },
                            enabled = polishInput.isNotBlank(),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Polish Paragraph")
                        }
                    }

                    StudioTool.CITATION -> {
                        OutlinedTextField(
                            value = sourceInput,
                            onValueChange = { sourceInput = it },
                            label = { Text("Source details (author, title, year, URL/publisher)") },
                            minLines = 3,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            CitationStyle.entries.forEach { style ->
                                FilterChip(
                                    selected = style == citationStyle,
                                    onClick = { citationStyle = style },
                                    label = { Text(style.label) }
                                )
                            }
                        }
                        Button(
                            onClick = { viewModel.formatCitation(sourceInput, citationStyle, isOnline) },
                            enabled = sourceInput.isNotBlank(),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Rounded.FormatQuote, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Format ${citationStyle.label} Citation")
                        }
                    }
                }

                // AI Output Area
                when (val state = aiState) {
                    is EssayAiState.Working -> Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.padding(vertical = 8.dp)
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                        Text(state.label, style = MaterialTheme.typography.bodyMedium)
                    }

                    is EssayAiState.Error -> Surface(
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
                                tint = MaterialTheme.colorScheme.onErrorContainer
                            )
                            Text(
                                state.message,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(onClick = { viewModel.clearAiState() }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Dismiss")
                            }
                        }
                    }

                    is EssayAiState.StreamOutput -> Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(state.title, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                            FormattedStudyText(text = state.text)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                if (state.kind == OutputKind.OUTLINE) {
                                    Button(onClick = {
                                        outline = state.text
                                        showOutlinePanel = true
                                        viewModel.saveEssay(currentSnapshot().copy(outline = state.text), showFeedback = true)
                                        showAiStudioSheet = false
                                    }) {
                                        Text("Insert as Outline")
                                    }
                                } else {
                                    Button(onClick = {
                                        val appended = if (content.isBlank()) state.text else "$content\n\n${state.text}"
                                        content = appended
                                        viewModel.saveEssay(currentSnapshot().copy(content = appended), showFeedback = true)
                                        showAiStudioSheet = false
                                    }) {
                                        Text("Append to Draft")
                                    }
                                }
                            }
                        }
                    }

                    is EssayAiState.FeedbackReady -> FeedbackReportCard(feedback = state.feedback)
                    EssayAiState.Idle -> Unit
                }
            }
        }
    }

    if (showExportDialog) {
        val fullBody = buildString {
            if (thesis.isNotBlank()) {
                appendLine("Thesis: $thesis")
                appendLine()
            }
            append(content)
        }
        AlertDialog(
            onDismissRequest = { showExportDialog = false },
            title = { Text("Export Essay") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = {
                            DocumentExporter.exportPdfAndShare(
                                context,
                                title.ifBlank { "ScholarDesk Essay" },
                                "${essay.essayType} • $wordCount words",
                                fullBody
                            )
                            showExportDialog = false
                        },
                        modifier = Modifier.fillMaxWidth().testTag("export_essay_pdf_button")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Export as PDF")
                    }
                    OutlinedButton(
                        onClick = {
                            DocumentExporter.exportDocxAndShare(
                                context,
                                title.ifBlank { "ScholarDesk Essay" },
                                "${essay.essayType} • $wordCount words",
                                fullBody
                            )
                            showExportDialog = false
                        },
                        modifier = Modifier.fillMaxWidth().testTag("export_essay_docx_button")
                    ) {
                        Icon(Icons.Rounded.Description, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Export as Word (.docx)")
                    }
                    OutlinedButton(
                        onClick = {
                            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_SUBJECT, title)
                                putExtra(Intent.EXTRA_TEXT, "$title\n\n$fullBody")
                            }
                            context.startActivity(Intent.createChooser(shareIntent, "Share Text"))
                            showExportDialog = false
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Outlined.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Share Plain Text")
                    }
                }
            },
            confirmButton = {},
            dismissButton = { TextButton(onClick = { showExportDialog = false }) { Text("Close") } }
        )
    }
}

@Composable
private fun FeedbackReportCard(feedback: EssayFeedback) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Academic Rubric Review", style = MaterialTheme.typography.titleMedium)
                Surface(
                    color = MaterialTheme.colorScheme.tertiaryContainer,
                    shape = CircleShape
                ) {
                    Text(
                        "${feedback.overallScore}/100",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
            }

            if (feedback.summary.isNotBlank()) {
                Text(feedback.summary, style = MaterialTheme.typography.bodySmall)
            }

            RubricBar("Thesis", feedback.thesisScore)
            RubricBar("Structure", feedback.structureScore)
            RubricBar("Evidence", feedback.evidenceScore)
            RubricBar("Clarity & Grammar", feedback.clarityScore)

            if (feedback.strengths.isNotEmpty()) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Text("Strengths", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.tertiary)
                feedback.strengths.forEach { Text("• $it", style = MaterialTheme.typography.bodySmall) }
            }
            if (feedback.improvements.isNotEmpty()) {
                Text("Next Revisions", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.secondary)
                feedback.improvements.forEach { Text("• $it", style = MaterialTheme.typography.bodySmall) }
            }
            if (feedback.grammarTips.isNotEmpty()) {
                Text("Style & Grammar", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                feedback.grammarTips.forEach { Text("• $it", style = MaterialTheme.typography.bodySmall) }
            }
        }
    }
}

@Composable
private fun RubricBar(label: String, score: Int) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label, style = MaterialTheme.typography.labelMedium)
            Text("$score%", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        LinearProgressIndicator(
            progress = { (score / 100f).coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(CircleShape),
            color = when {
                score >= 85 -> MaterialTheme.colorScheme.tertiary
                score >= 70 -> MaterialTheme.colorScheme.primary
                else -> MaterialTheme.colorScheme.secondary
            },
            trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
        )
    }
}
