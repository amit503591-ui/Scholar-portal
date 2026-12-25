package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.ExamCutoffCatalog
import com.example.ui.viewmodel.ToolsViewModel
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CutoffEstimatorScreen(
    toolsVm: ToolsViewModel,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val omrReports by toolsVm.omrReports.collectAsStateWithLifecycle()
    val quizAttempts by toolsVm.quizAttempts.collectAsStateWithLifecycle()
    var selectedCategory by remember { mutableStateOf("General") }
    var scopeFilter by remember { mutableStateOf("All") }

    val myAvgPct = remember(omrReports, quizAttempts) {
        val scores = omrReports.map { it.accuracyPct } + quizAttempts.map { it.accuracyPct }
        if (scores.isNotEmpty()) scores.average().toInt() else null
    }

    val filtered = remember(scopeFilter) {
        ExamCutoffCatalog.entries.filter { scopeFilter == "All" || it.scope == scopeFilter }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cutoff & Safe-Score Bands") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("cutoff_back")) {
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
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            myAvgPct?.let { "Your Recent Mock Average: $it%" } ?: "Take a Mock or OMR Check to Compare Your Score",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Category-wise historical target bands (reference estimates only; official cutoffs vary each cycle).",
                            style = MaterialTheme.typography.bodySmall
                        )
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            ExamCutoffCatalog.categories.forEach { cat ->
                                FilterChip(
                                    selected = selectedCategory == cat,
                                    onClick = { selectedCategory = cat },
                                    label = { Text(cat) },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                )
                            }
                        }
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf("All", "National", "State").forEach { sc ->
                                FilterChip(
                                    selected = scopeFilter == sc,
                                    onClick = { scopeFilter = sc },
                                    label = { Text(sc) },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                )
                            }
                        }
                    }
                }
            }

            items(filtered, key = { it.id }) { exam ->
                val band = exam.cutoffsPct[selectedCategory] ?: (50 to 60)
                val minMarks = (exam.maxMarks * band.first) / 100f
                val safeMarks = (exam.maxMarks * band.second) / 100f
                val statusText = myAvgPct?.let { avg ->
                    when {
                        avg >= band.second -> "Safe Zone (+${avg - band.second}% above safe)"
                        avg >= band.first -> "Borderline (+${avg - band.first}% above min)"
                        else -> "Need +${band.first - avg}% to reach min band"
                    }
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text(exam.examName, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                            Text("${exam.scope} • ${exam.stage}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        }
                        Text(
                            "$selectedCategory Band: ${band.first}%–${band.second}%  (${String.format(Locale.US, "%.0f", minMarks)}–${String.format(Locale.US, "%.0f", safeMarks)} / ${exam.maxMarks})",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium
                        )
                        LinearProgressIndicator(
                            progress = { ((myAvgPct ?: band.first) / 100f).coerceIn(0.05f, 1f) },
                            modifier = Modifier.fillMaxWidth().height(8.dp)
                        )
                        statusText?.let { st ->
                            Text(
                                st,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (st.startsWith("Safe")) MaterialTheme.colorScheme.primary
                                else if (st.startsWith("Borderline")) MaterialTheme.colorScheme.tertiary
                                else MaterialTheme.colorScheme.error
                            )
                        }
                        Text(exam.note, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}
