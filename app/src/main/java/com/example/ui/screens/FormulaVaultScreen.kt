package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.FormulaSheetCatalog
import com.example.data.RegionalGlossaryCatalog
import com.example.data.SubjectPackStore
import com.example.ui.viewmodel.ToolsViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FormulaVaultScreen(
    toolsVm: ToolsViewModel,
    isOnline: Boolean,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    var selectedTab by remember { mutableIntStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }
    var formulaSubject by remember { mutableStateOf("All") }
    var bilingualSubject by remember { mutableStateOf("All") }
    var selectedLangCode by remember { mutableStateOf("mr") }

    val downloadingPackId by toolsVm.downloadingPackId.collectAsStateWithLifecycle()
    val installedPackIds by toolsVm.installedPackIds.collectAsStateWithLifecycle()

    val filteredCategories = remember(formulaSubject, searchQuery) {
        val q = searchQuery.trim().lowercase()
        FormulaSheetCatalog.categories
            .filter { formulaSubject == "All" || it.subject == formulaSubject }
            .mapNotNull { cat ->
                val matching = if (q.isBlank()) cat.items else cat.items.filter {
                    it.name.lowercase().contains(q) ||
                        it.expression.lowercase().contains(q) ||
                        it.shortcut.lowercase().contains(q)
                }
                if (matching.isEmpty()) null else cat.copy(items = matching)
            }
    }

    val filteredTerms = remember(bilingualSubject, searchQuery) {
        val q = searchQuery.trim().lowercase()
        FormulaSheetCatalog.bilingualTerms.filter { t ->
            (bilingualSubject == "All" || t.subject == bilingualSubject) &&
                (q.isBlank() ||
                    t.english.lowercase().contains(q) ||
                    t.hindi.lowercase().contains(q) ||
                    t.quickNote.lowercase().contains(q))
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Formulas, हिंदी & Packs") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("formula_vault_back")) {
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
                Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Formulas") })
                Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("EN–हिंदी") })
                Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }, text = { Text("Regional") })
                Tab(selected = selectedTab == 3, onClick = { selectedTab = 3 }, text = { Text("Packs") })
            }

            if (selectedTab != 3) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    placeholder = {
                        Text(if (selectedTab == 0) "Search formula or shortcut…" else "Search English or हिंदी term…")
                    },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                )
            }

            when (selectedTab) {
                0 -> LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FormulaSheetCatalog.formulaSubjects.forEach { subj ->
                                FilterChip(
                                    selected = formulaSubject == subj,
                                    onClick = { formulaSubject = subj },
                                    label = { Text(subj) },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                )
                            }
                        }
                    }
                    items(filteredCategories, key = { it.id }) { cat ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    "${cat.subject} — ${cat.title}",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                cat.items.forEach { f ->
                                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text(f.name, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                                        Text(f.expression, style = MaterialTheme.typography.bodyMedium)
                                        Text(
                                            "Shortcut: ${f.shortcut}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                1 -> LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FormulaSheetCatalog.bilingualSubjects.forEach { subj ->
                                FilterChip(
                                    selected = bilingualSubject == subj,
                                    onClick = { bilingualSubject = subj },
                                    label = { Text(subj) },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                )
                            }
                        }
                    }
                    items(filteredTerms, key = { "${it.subject}_${it.english}" }) { term ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    term.subject,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(term.english, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(term.hindi, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.secondary)
                                Text(term.quickNote, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }

                2 -> {
                    val activePack = RegionalGlossaryCatalog.packs.firstOrNull { it.code == selectedLangCode }
                        ?: RegionalGlossaryCatalog.packs.first()
                    val q = searchQuery.trim().lowercase()
                    val filteredRegional = activePack.terms.filter {
                        q.isBlank() ||
                            it.english.lowercase().contains(q) ||
                            it.translated.lowercase().contains(q) ||
                            it.subject.lowercase().contains(q)
                    }
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        item {
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                RegionalGlossaryCatalog.packs.forEach { lp ->
                                    FilterChip(
                                        selected = selectedLangCode == lp.code,
                                        onClick = { selectedLangCode = lp.code },
                                        label = { Text("${lp.label} (${lp.nativeName})") },
                                        modifier = Modifier.minimumInteractiveComponentSize()
                                    )
                                }
                            }
                        }
                        item {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        "${activePack.label} State Exam GK Highlights",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                    activePack.stateGkHighlight.forEach { line ->
                                        Text("• $line", style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                        }
                        items(filteredRegional, key = { "${activePack.code}_${it.english}" }) { term ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Text(term.subject, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                    Text(term.english, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(term.translated, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.secondary)
                                    Text(term.hint, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                }

                3 -> LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text(
                                "Download real open-knowledge packs once while online. Articles are saved straight into your offline Study Notes & Flashcard Decks for permanent offline access.",
                                modifier = Modifier.padding(14.dp),
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                    items(SubjectPackStore.catalog, key = { it.id }) { pack ->
                        val isDownloading = downloadingPackId == pack.id
                        val isInstalled = pack.id in installedPackIds
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(pack.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                        Text("${pack.subject} • ${pack.wikiSlugs.size} articles", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                    }
                                    if (isInstalled) {
                                        Icon(Icons.Default.CheckCircle, contentDescription = "Installed", tint = MaterialTheme.colorScheme.primary)
                                    }
                                }
                                Text(pack.description, style = MaterialTheme.typography.bodySmall)
                                Button(
                                    onClick = { toolsVm.downloadSubjectPack(pack, isOnline) },
                                    enabled = !isDownloading && downloadingPackId == null,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    if (isDownloading) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(16.dp),
                                            strokeWidth = 2.dp,
                                            color = MaterialTheme.colorScheme.onPrimary
                                        )
                                        Spacer(Modifier.width(8.dp))
                                        Text("Downloading offline pack…")
                                    } else {
                                        Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text(if (isInstalled) "Re-download Pack" else "Download for Offline")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
