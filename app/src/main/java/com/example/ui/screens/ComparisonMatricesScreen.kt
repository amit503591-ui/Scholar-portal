package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ScholarDeepContentCatalog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComparisonMatricesScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    val all = ScholarDeepContentCatalog.comparisonMatrices
    val subjects = remember { listOf("All") + all.map { it.subjectEn }.distinct() }
    var selected by remember { mutableStateOf("All") }
    val filtered = remember(selected) { all.filter { selected == "All" || it.subjectEn == selected } }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Side-by-Side Comparisons", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("तुलनात्मक चार्ट • ${filtered.size} Bilingual Tables", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("comp_matrix_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    subjects.forEach { s ->
                        FilterChip(selected = selected == s, onClick = { selected = s }, label = { Text(s) }, modifier = Modifier.defaultMinSize(minHeight = 48.dp))
                    }
                }
            }
            items(filtered, key = { it.id }) { m ->
                Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("${m.subjectEn} / ${m.subjectHi}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("Basis / आधार", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(0.9f))
                            Text(m.leftHeaderEn, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.weight(1.05f))
                            Text(m.rightHeaderEn, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.tertiary, modifier = Modifier.weight(1.05f))
                        }
                        HorizontalDivider()
                        m.rows.forEach { (aspect, left, right) ->
                            Row(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(aspect, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(0.9f))
                                Text(left, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1.05f))
                                Text(right, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1.05f))
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                        }
                    }
                }
            }
        }
    }
}
