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
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ScholarDeepContentCatalog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfusableHindiEngScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    val all = ScholarDeepContentCatalog.confusablePairs
    val groups = remember { listOf("All") + all.map { it.groupEn }.distinct() }
    var selected by remember { mutableStateOf("All") }
    var search by remember { mutableStateOf("") }

    val filtered = remember(selected, search) {
        val q = search.trim().lowercase()
        all.filter { p ->
            val gOk = selected == "All" || p.groupEn == selected
            val qOk = q.isEmpty() || listOf(p.termA, p.termB, p.meaningAEn, p.meaningBEn, p.meaningAHi, p.meaningBHi).any { it.lowercase().contains(q) }
            gOk && qOk
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Confusable Pairs Bank", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("शब्द-युग्म, तत्सम-तद्भव व Confusables • ${filtered.size}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("confusable_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    groups.forEach { g ->
                        FilterChip(selected = selected == g, onClick = { selected = g }, label = { Text(g) }, modifier = Modifier.defaultMinSize(minHeight = 48.dp))
                    }
                }
            }
            item {
                OutlinedTextField(value = search, onValueChange = { search = it }, placeholder = { Text("Search अनल, affect, principal, दुग्ध...") }, leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) }, singleLine = true, modifier = Modifier.fillMaxWidth())
            }
            items(filtered, key = { it.id }) { p ->
                Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("${p.groupEn} / ${p.groupHi}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Surface(color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f), shape = RoundedCornerShape(8.dp), modifier = Modifier.weight(1f)) {
                                Column(modifier = Modifier.padding(8.dp)) {
                                    Text(p.termA, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(p.meaningAEn, style = MaterialTheme.typography.bodySmall)
                                    Text(p.meaningAHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            Surface(color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f), shape = RoundedCornerShape(8.dp), modifier = Modifier.weight(1f)) {
                                Column(modifier = Modifier.padding(8.dp)) {
                                    Text(p.termB, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(p.meaningBEn, style = MaterialTheme.typography.bodySmall)
                                    Text(p.meaningBHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
