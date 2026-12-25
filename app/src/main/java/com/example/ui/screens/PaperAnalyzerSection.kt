package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.NoteAdd
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.UploadFile
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import com.example.core.DocumentExporter
import com.example.data.local.PaperAnalysisEntity
import com.example.data.model.MostAskedQuestion
import com.example.data.model.MostAskedTopic
import com.example.data.model.PaperComparisonResult
import com.example.data.model.SourceKind
import com.example.data.model.UploadedSource
import com.example.data.model.formatRelativeTime
import com.example.ui.viewmodel.CareerAiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PaperAnalyzerSection(
    sources: List<UploadedSource>,
    isExtracting: Boolean,
    aiState: CareerAiState,
    activeTitle: String,
    activeResult: PaperComparisonResult?,
    savedAnalyses: List<PaperAnalysisEntity>,
    isOnline: Boolean,
    onAddUri: (Uri) -> Unit,
    onAddUrl: (String) -> Unit,
    onAddPastedText: (String, String) -> Unit,
    onRemoveSource: (String) -> Unit,
    onClearSources: () -> Unit,
    onCompare: (String) -> Unit,
    onClearError: () -> Unit,
    onOpenSavedAnalysis: (PaperAnalysisEntity) -> Unit,
    onDeleteSavedAnalysis: (Long) -> Unit,
    onSaveToFlashcards: (PaperComparisonResult, String) -> Unit,
    onAskTutor: (String) -> Unit,
    onGenerateQuiz: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var targetExam by remember { mutableStateOf("") }
    var showUrlDialog by remember { mutableStateOf(false) }
    var showPasteDialog by remember { mutableStateOf(false) }
    var expandedQuestionRank by remember { mutableStateOf<Int?>(null) }

    val documentPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) onAddUri(uri)
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Upload Sources Panel
        item {
            Surface(
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                shape = RoundedCornerShape(22.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text("Compare Papers & Sources", style = MaterialTheme.typography.titleMedium)
                        Text(
                            "Upload PDF, DOCX/DOC, TXT, website links, or pasted notes. AI finds the most asked topics & repeated questions in list format.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                documentPicker.launch(
                                    arrayOf(
                                        "application/pdf",
                                        "text/plain",
                                        "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
                                        "application/msword"
                                    )
                                )
                            },
                            enabled = !isExtracting,
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                            modifier = Modifier
                                .weight(1.2f)
                                .testTag("upload_doc_button")
                        ) {
                            Icon(Icons.Rounded.UploadFile, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(5.dp))
                            Text("File", maxLines = 1)
                        }
                        OutlinedButton(
                            onClick = { showUrlDialog = true },
                            enabled = !isExtracting,
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("add_url_button")
                        ) {
                            Icon(Icons.Rounded.Link, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(5.dp))
                            Text("Link", maxLines = 1)
                        }
                        OutlinedButton(
                            onClick = { showPasteDialog = true },
                            enabled = !isExtracting,
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("paste_text_button")
                        ) {
                            Icon(Icons.Rounded.NoteAdd, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(5.dp))
                            Text("Paste", maxLines = 1)
                        }
                    }

                    if (isExtracting) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                            Text("Reading source content…", style = MaterialTheme.typography.bodySmall)
                        }
                    }

                    if (sources.isNotEmpty()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Queued Sources (${sources.size})",
                                style = MaterialTheme.typography.labelLarge
                            )
                            TextButton(onClick = onClearSources) { Text("Clear all") }
                        }
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            sources.forEach { src ->
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
                                ) {
                                    Row(
                                        modifier = Modifier.padding(start = 10.dp, end = 2.dp, top = 2.dp, bottom = 2.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = when (src.kind) {
                                                SourceKind.PDF -> Icons.Rounded.PictureAsPdf
                                                SourceKind.URL -> Icons.Rounded.Link
                                                else -> Icons.Rounded.Description
                                            },
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Column {
                                            Text(
                                                text = src.name,
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.SemiBold,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            if (src.infoLabel.isNotBlank()) {
                                                Text(
                                                    text = src.infoLabel,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                        IconButton(onClick = { onRemoveSource(src.id) }) {
                                            Icon(
                                                Icons.Rounded.Close,
                                                contentDescription = "Remove ${src.name}",
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    OutlinedTextField(
                        value = targetExam,
                        onValueChange = { targetExam = it },
                        label = { Text("Target exam / subject (optional)") },
                        placeholder = { Text("e.g. SSC CGL Tier II, Organic Chemistry Final") },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("paper_target_exam_input")
                    )

                    if (aiState is CareerAiState.Error) {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = aiState.message,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onErrorContainer,
                                    modifier = Modifier.weight(1f)
                                )
                                TextButton(onClick = onClearError) { Text("Dismiss") }
                            }
                        }
                    }

                    Button(
                        onClick = { onCompare(targetExam) },
                        enabled = sources.isNotEmpty() && aiState !is CareerAiState.Loading && !isExtracting,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("compare_sources_button")
                    ) {
                        if (aiState is CareerAiState.Loading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                color = MaterialTheme.colorScheme.onPrimary,
                                strokeWidth = 2.dp
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(aiState.label, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        } else {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(if (isOnline) "Compare & Find Most Asked" else "Reconnect to Compare")
                        }
                    }
                }
            }
        }

        // Comparison Report Output (Ranked List Format)
        activeResult?.let { result ->
            item {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = activeTitle.ifBlank { "Paper Comparison Report" },
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = result.overview,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        val exportBody = remember(result) {
                            buildString {
                                appendLine(result.overview)
                                appendLine()
                                appendLine("MOST ASKED TOPICS")
                                result.mostAskedTopics.forEach { t ->
                                    appendLine("#${t.rank} ${t.topic} [${t.priority} | ${t.frequency}]")
                                    if (t.studyTip.isNotBlank()) appendLine("Tip: ${t.studyTip}")
                                }
                                appendLine()
                                appendLine("MOST REPEATED QUESTIONS")
                                result.mostAskedQuestions.forEach { q ->
                                    appendLine("Q${q.rank}. ${q.question} (${q.frequency})")
                                    if (q.keyPointsAnswer.isNotBlank()) appendLine("Answer points: ${q.keyPointsAnswer}")
                                }
                            }
                        }
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            OutlinedButton(
                                onClick = { onSaveToFlashcards(result, activeTitle.ifBlank { "Most Asked Topics" }) },
                                modifier = Modifier.testTag("save_paper_flashcards_button")
                            ) {
                                Icon(Icons.Rounded.Style, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(5.dp))
                                Text("Flashcards")
                            }
                            OutlinedButton(
                                onClick = {
                                    onGenerateQuiz(activeTitle.ifBlank { "High-Yield Exam Topics" })
                                }
                            ) {
                                Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(5.dp))
                                Text("Quiz")
                            }
                            OutlinedButton(
                                onClick = {
                                    DocumentExporter.exportPdfAndShare(
                                        context,
                                        activeTitle.ifBlank { "Paper Comparison Guide" },
                                        "${result.sourcesCompared} source(s) analyzed",
                                        exportBody
                                    )
                                },
                                modifier = Modifier.testTag("export_paper_pdf_button")
                            ) {
                                Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(5.dp))
                                Text("PDF")
                            }
                            OutlinedButton(
                                onClick = {
                                    DocumentExporter.exportDocxAndShare(
                                        context,
                                        activeTitle.ifBlank { "Paper Comparison Guide" },
                                        "${result.sourcesCompared} source(s) analyzed",
                                        exportBody
                                    )
                                },
                                modifier = Modifier.testTag("export_paper_docx_button")
                            ) {
                                Icon(Icons.Rounded.Description, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(5.dp))
                                Text("DOCX")
                            }
                        }
                    }
                }
            }

            if (result.mostAskedTopics.isNotEmpty()) {
                item {
                    Text(
                        text = "Most Asked Topics (${result.mostAskedTopics.size})",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
                items(result.mostAskedTopics, key = { "topic_${it.rank}_${it.topic}" }) { topic ->
                    MostAskedTopicRow(
                        topic = topic,
                        onAskTutor = {
                            onAskTutor("Teach me the high-yield topic '${topic.topic}' for exam prep. Focus tip: ${topic.studyTip}")
                        }
                    )
                }
            }

            if (result.mostAskedQuestions.isNotEmpty()) {
                item {
                    Text(
                        text = "Most Repeated Questions (${result.mostAskedQuestions.size})",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
                items(result.mostAskedQuestions, key = { "q_${it.rank}_${it.question.take(18)}" }) { question ->
                    val expanded = expandedQuestionRank == question.rank
                    MostAskedQuestionRow(
                        question = question,
                        expanded = expanded,
                        onToggle = {
                            expandedQuestionRank = if (expanded) null else question.rank
                        },
                        onAskTutor = {
                            onAskTutor("Explain the complete exam-ready answer for: ${question.question}")
                        }
                    )
                }
            }

            if (result.preparationStrategy.isNotEmpty()) {
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text("Recommended Preparation Strategy", style = MaterialTheme.typography.titleSmall)
                            result.preparationStrategy.forEachIndexed { idx, step ->
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text(
                                        text = "${idx + 1}.",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.tertiary
                                    )
                                    Text(step, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Saved Offline Analyses
        if (savedAnalyses.isNotEmpty()) {
            item {
                Text("Saved Offline Analyses", style = MaterialTheme.typography.titleMedium)
            }
            items(savedAnalyses, key = { "analysis_${it.id}" }) { entity ->
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onOpenSavedAnalysis(entity) }
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(entity.title, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(
                                text = entity.sourceNames,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = formatRelativeTime(entity.createdAt),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        IconButton(onClick = { onDeleteSavedAnalysis(entity.id) }) {
                            Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete analysis")
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }

    if (showUrlDialog) {
        var urlInput by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showUrlDialog = false },
            title = { Text("Add Website Link") },
            text = {
                OutlinedTextField(
                    value = urlInput,
                    onValueChange = { urlInput = it },
                    label = { Text("Page URL") },
                    placeholder = { Text("https://example.com/syllabus") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("url_dialog_input")
                )
            },
            confirmButton = {
                Button(onClick = {
                    if (urlInput.isNotBlank()) {
                        onAddUrl(urlInput)
                        showUrlDialog = false
                    }
                }) {
                    Text("Fetch Link")
                }
            },
            dismissButton = {
                TextButton(onClick = { showUrlDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showPasteDialog) {
        var titleInput by remember { mutableStateOf("") }
        var textInput by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showPasteDialog = false },
            title = { Text("Paste Paper or Notes") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = titleInput,
                        onValueChange = { titleInput = it },
                        label = { Text("Source label") },
                        placeholder = { Text("e.g. 2024 Midterm Paper") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = textInput,
                        onValueChange = { textInput = it },
                        label = { Text("Questions or syllabus text") },
                        minLines = 4,
                        maxLines = 7,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (textInput.isNotBlank()) {
                        onAddPastedText(titleInput, textInput)
                        showPasteDialog = false
                    }
                }) {
                    Text("Add Note")
                }
            },
            dismissButton = {
                TextButton(onClick = { showPasteDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun MostAskedTopicRow(
    topic: MostAskedTopic,
    onAskTutor: () -> Unit
) {
    val priorityBg = when (topic.priority.lowercase()) {
        "high" -> MaterialTheme.colorScheme.secondaryContainer
        "medium" -> MaterialTheme.colorScheme.primaryContainer
        else -> MaterialTheme.colorScheme.surfaceContainerHigh
    }
    val priorityFg = when (topic.priority.lowercase()) {
        "high" -> MaterialTheme.colorScheme.onSecondaryContainer
        "medium" -> MaterialTheme.colorScheme.onPrimaryContainer
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }

    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = CircleShape,
                modifier = Modifier.size(30.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "#${topic.rank}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text(topic.topic, style = MaterialTheme.typography.titleSmall)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(color = priorityBg, shape = RoundedCornerShape(6.dp)) {
                        Text(
                            text = topic.priority.ifBlank { "High" },
                            style = MaterialTheme.typography.labelSmall,
                            color = priorityFg,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                        )
                    }
                    Text(
                        text = listOf(topic.frequency, topic.weightEstimate).filter { it.isNotBlank() }.joinToString(" • "),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (topic.appearsInSources.isNotBlank()) {
                    Text(
                        text = "Sources: ${topic.appearsInSources}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                if (topic.studyTip.isNotBlank()) {
                    Text(
                        text = topic.studyTip,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                TextButton(
                    onClick = onAskTutor,
                    contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Ask Tutor", style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}

@Composable
private fun MostAskedQuestionRow(
    question: MostAskedQuestion,
    expanded: Boolean,
    onToggle: () -> Unit,
    onAskTutor: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onToggle)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = CircleShape,
                    modifier = Modifier.size(28.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "Q${question.rank}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(question.question, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                    Text(
                        text = listOf(question.topicTag, question.questionType, question.frequency)
                            .filter { it.isNotBlank() }
                            .joinToString(" • "),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Hide answer" else "Show key points",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    if (question.keyPointsAnswer.isNotBlank()) {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = question.keyPointsAnswer,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                    TextButton(
                        onClick = onAskTutor,
                        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Deep-dive with AI Tutor", style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
    }
}
