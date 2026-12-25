package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.DocumentExporter
import com.example.data.local.MistakeItemEntity
import com.example.data.local.OmrReportEntity
import com.example.data.model.MISTAKE_ERROR_TAGS
import com.example.ui.viewmodel.ToolsViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun MistakeNotebookScreen(
    toolsVm: ToolsViewModel,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val mistakes by toolsVm.mistakes.collectAsStateWithLifecycle()
    val reports by toolsVm.omrReports.collectAsStateWithLifecycle()

    var selectedTab by remember { mutableIntStateOf(0) }
    var tagFilter by remember { mutableStateOf("All") }
    var showResolved by remember { mutableStateOf(false) }

    val filteredMistakes = remember(mistakes, tagFilter, showResolved) {
        mistakes.filter { m ->
            (showResolved || !m.isResolved) &&
                (tagFilter == "All" || m.errorTag.equals(tagFilter, ignoreCase = true))
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mistakes & OMR History") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("mistakes_back")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            PrimaryTabRow(selectedTabIndex = selectedTab) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("Mistake Notebook (${mistakes.count { !it.isResolved }})") }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("OMR History (${reports.size})") }
                )
            }

            if (selectedTab == 0) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            (listOf("All") + MISTAKE_ERROR_TAGS).forEach { tag ->
                                FilterChip(
                                    selected = tagFilter == tag,
                                    onClick = { tagFilter = tag },
                                    label = { Text(tag) },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                )
                            }
                            FilterChip(
                                selected = showResolved,
                                onClick = { showResolved = !showResolved },
                                label = { Text(if (showResolved) "Showing Resolved" else "Active Only") },
                                modifier = Modifier.minimumInteractiveComponentSize()
                            )
                        }
                    }

                    if (filteredMistakes.isNotEmpty()) {
                        item {
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(onClick = { toolsVm.sendMistakesToFlashcards(filteredMistakes) }) {
                                    Icon(Icons.Default.Style, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("To Flashcards")
                                }
                                OutlinedButton(
                                    onClick = {
                                        val body = buildString {
                                            filteredMistakes.forEachIndexed { i, m ->
                                                appendLine("${i + 1}. [${m.errorTag}] ${m.subject}")
                                                appendLine("   Q: ${m.questionText}")
                                                appendLine("   Marked: ${m.yourAnswer} | Correct: ${m.correctAnswer}")
                                                if (m.explanation.isNotBlank()) appendLine("   Note: ${m.explanation}")
                                                appendLine()
                                            }
                                        }
                                        DocumentExporter.exportPdfAndShare(
                                            context,
                                            "Mistake Revision Notebook",
                                            "${filteredMistakes.size} questions to revise",
                                            body
                                        )
                                    }
                                ) {
                                    Icon(Icons.Default.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("PDF")
                                }
                                OutlinedButton(
                                    onClick = {
                                        val rows = filteredMistakes.map { m ->
                                            listOf(m.subject, m.source, m.errorTag, m.questionText, m.yourAnswer, m.correctAnswer, if (m.isResolved) "Resolved" else "Active")
                                        }
                                        DocumentExporter.exportCsvAndShare(
                                            context,
                                            "ScholarDesk_Mistakes",
                                            listOf("Subject", "Source", "Error Tag", "Question", "Your Answer", "Correct Answer", "Status"),
                                            rows
                                        )
                                    }
                                ) { Text("CSV / Excel") }
                            }
                        }
                    }

                    if (filteredMistakes.isEmpty()) {
                        item {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text(
                                    "No mistakes saved yet. Score an OMR sheet or run the Bubble-Sheet Simulator and tap 'Save Wrong Qs' to build your personal revision notebook.",
                                    modifier = Modifier.padding(16.dp),
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    } else {
                        items(filteredMistakes, key = { it.id }) { item ->
                            MistakeCard(
                                item = item,
                                onToggleResolved = { toolsVm.toggleMistakeResolved(item) },
                                onSelectTag = { toolsVm.updateMistakeTag(item.id, it) },
                                onDelete = { toolsVm.deleteMistake(item.id) }
                            )
                        }
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (reports.isNotEmpty()) {
                        item {
                            ScoreTrendCard(reports = reports)
                        }
                        item {
                            OutlinedButton(
                                onClick = {
                                    val dateFmt = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US)
                                    val rows = reports.map { r ->
                                        listOf(
                                            dateFmt.format(Date(r.createdAt)),
                                            r.examTitle,
                                            r.mode,
                                            r.totalQuestions.toString(),
                                            r.correctCount.toString(),
                                            r.wrongCount.toString(),
                                            r.unattemptedCount.toString(),
                                            String.format(Locale.US, "%.2f", r.totalPositiveMarks),
                                            String.format(Locale.US, "%.2f", r.totalNegativeDeduction),
                                            String.format(Locale.US, "%.2f", r.finalScore),
                                            String.format(Locale.US, "%.2f", r.maxMarks),
                                            "${r.accuracyPct}%"
                                        )
                                    }
                                    DocumentExporter.exportCsvAndShare(
                                        context,
                                        "ScholarDesk_OMR_History",
                                        listOf("Date", "Exam", "Mode", "Total Qs", "Correct", "Wrong", "Blank", "Positive", "Deduction", "Final Score", "Max Marks", "Accuracy"),
                                        rows
                                    )
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Export All OMR History as CSV / Excel")
                            }
                        }
                    }
                    if (reports.isEmpty()) {
                        item {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(Icons.Default.History, contentDescription = null)
                                    Text(
                                        "Evaluated OMR sheets and Bubble-Sheet Simulator runs are saved here automatically.",
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }
                    } else {
                        items(reports, key = { it.id }) { report ->
                            OmrHistoryCard(
                                report = report,
                                onExportPdf = {
                                    DocumentExporter.exportPdfAndShare(
                                        context,
                                        report.examTitle,
                                        "Saved ${report.mode} • ${report.accuracyPct}% accuracy",
                                        report.fullReportText
                                    )
                                },
                                onDelete = { toolsVm.deleteOmrReport(report.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MistakeCard(
    item: MistakeItemEntity,
    onToggleResolved: () -> Unit,
    onSelectTag: (String) -> Unit,
    onDelete: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = if (item.isResolved) MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.6f)
            else MaterialTheme.colorScheme.surfaceContainerLow
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "${item.subject} • ${item.source}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = onToggleResolved) {
                    Icon(
                        Icons.Default.CheckCircle,
                        contentDescription = if (item.isResolved) "Mark unresolved" else "Mark resolved",
                        tint = if (item.isResolved) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                    )
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete mistake")
                }
            }
            Text(item.questionText, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
            Text(
                "You marked: ${item.yourAnswer}   •   Correct: ${item.correctAnswer}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.error
            )
            if (item.explanation.isNotBlank()) {
                Text(item.explanation, style = MaterialTheme.typography.bodySmall)
            }
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                MISTAKE_ERROR_TAGS.forEach { tag ->
                    FilterChip(
                        selected = item.errorTag == tag,
                        onClick = { onSelectTag(tag) },
                        label = { Text(tag, style = MaterialTheme.typography.labelSmall) },
                        modifier = Modifier.minimumInteractiveComponentSize()
                    )
                }
            }
        }
    }
}

@Composable
private fun ScoreTrendCard(reports: List<OmrReportEntity>) {
    val recent = reports.take(8).reversed()
    val avgPct = if (recent.isNotEmpty()) recent.map { it.accuracyPct }.average().toInt() else 0
    val estPercentile = (avgPct * 0.92 + 5).coerceIn(10.0, 99.5)
    val barColor = MaterialTheme.colorScheme.primary
    val trackColor = MaterialTheme.colorScheme.surfaceContainerHighest

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Score Trend (Recent ${recent.size})", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(
                    "Est. ${String.format(Locale.US, "%.1f", estPercentile)} %ile",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(92.dp)
            ) {
                val n = recent.size.coerceAtLeast(1)
                val gap = 10f
                val barW = ((size.width - gap * (n - 1)) / n).coerceAtLeast(12f)
                recent.forEachIndexed { idx, r ->
                    val frac = (r.accuracyPct / 100f).coerceIn(0.05f, 1f)
                    val x = idx * (barW + gap)
                    drawRoundRect(
                        color = trackColor,
                        topLeft = Offset(x, 0f),
                        size = Size(barW, size.height),
                        cornerRadius = CornerRadius(8f, 8f)
                    )
                    val bh = size.height * frac
                    drawRoundRect(
                        color = barColor,
                        topLeft = Offset(x, size.height - bh),
                        size = Size(barW, bh),
                        cornerRadius = CornerRadius(8f, 8f)
                    )
                }
            }
            Text(
                "Average Accuracy: $avgPct%  •  Estimated rank band is calculated locally from mock accuracy.",
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}

@Composable
private fun OmrHistoryCard(
    report: OmrReportEntity,
    onExportPdf: () -> Unit,
    onDelete: () -> Unit
) {
    val dateLabel = remember(report.createdAt) {
        SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.US).format(Date(report.createdAt))
    }
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(report.examTitle, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text("$dateLabel • ${report.mode}", style = MaterialTheme.typography.labelSmall)
                }
                IconButton(onClick = onExportPdf) {
                    Icon(Icons.Default.PictureAsPdf, contentDescription = "Export report PDF")
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete report")
                }
            }
            Text(
                "Score: ${String.format(Locale.US, "%.2f", report.finalScore)} / ${String.format(Locale.US, "%.2f", report.maxMarks)}  (${report.accuracyPct}% acc)",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                "Correct ${report.correctCount} (+${String.format(Locale.US, "%.2f", report.totalPositiveMarks)}) • Wrong ${report.wrongCount} (−${String.format(Locale.US, "%.2f", report.totalNegativeDeduction)}) • Unattempted ${report.unattemptedCount}",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
