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
import com.example.data.ScholarPolicyAndEnvCatalog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConstitutionDigestScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    val all = ScholarPolicyAndEnvCatalog.constitutionEntries
    var typeFilter by remember { mutableStateOf("ALL") }
    var search by remember { mutableStateOf("") }

    val filtered = remember(typeFilter, search) {
        val q = search.trim().lowercase()
        all.filter { e ->
            val tOk = typeFilter == "ALL" || e.type == typeFilter
            val qOk = q.isEmpty() || listOf(e.refLabel, e.titleEn, e.titleHi, e.detailEn, e.detailHi).any { it.lowercase().contains(q) }
            tOk && qOk
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Constitution Digest", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("अनुच्छेद, संशोधन व प्रमुख वाद • ${filtered.size} Bilingual", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("const_digest_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("ALL" to "All / सभी", "ARTICLE" to "Articles / अनुच्छेद", "AMENDMENT" to "Amendments / संशोधन", "CASE" to "SC Cases / वाद").forEach { (k, lbl) ->
                        FilterChip(selected = typeFilter == k, onClick = { typeFilter = k }, label = { Text(lbl) }, modifier = Modifier.defaultMinSize(minHeight = 48.dp))
                    }
                }
            }
            item {
                OutlinedTextField(value = search, onValueChange = { search = it }, placeholder = { Text("Search Art 32, 42nd, Puttaswamy, निजता...") }, leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) }, singleLine = true, modifier = Modifier.fillMaxWidth())
            }
            items(filtered, key = { it.id }) { e ->
                Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        AssistChip(onClick = {}, label = { Text("${e.type} • ${e.refLabel}") })
                        Text("${e.titleEn} / ${e.titleHi}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(e.detailEn, style = MaterialTheme.typography.bodySmall)
                        Text(e.detailHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}
