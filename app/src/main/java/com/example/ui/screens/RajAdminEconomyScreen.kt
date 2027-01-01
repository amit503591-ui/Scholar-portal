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
import com.example.data.ScholarPolicyAndEnvCatalog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RajAdminEconomyScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    val all = ScholarPolicyAndEnvCatalog.adminAndEconomyItems
    var scopeFilter by remember { mutableStateOf("All") }
    val filtered = remember(scopeFilter) { all.filter { scopeFilter == "All" || it.scope == scopeFilter } }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Raj Admin, Schemes & Economy", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("राजस्थान प्रशासन, योजनाएँ व अर्थव्यवस्था • Bilingual", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("raj_admin_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("All", "Admin", "Rajasthan", "Union").forEach { s ->
                        FilterChip(selected = scopeFilter == s, onClick = { scopeFilter = s }, label = { Text(s) }, modifier = Modifier.defaultMinSize(minHeight = 48.dp))
                    }
                }
            }
            items(filtered, key = { it.id }) { item ->
                Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        AssistChip(onClick = {}, label = { Text(item.scope) })
                        Text("${item.titleEn} / ${item.titleHi}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Surface(color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f), shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                            Text("${item.highlightEn}\n${item.highlightHi}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(8.dp))
                        }
                        Text(item.detailEn, style = MaterialTheme.typography.bodySmall)
                        Text(item.detailHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}
