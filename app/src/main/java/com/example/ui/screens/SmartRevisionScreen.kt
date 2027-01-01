package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.PrintableSheetExporter
import com.example.core.ScholarFeatureStore
import com.example.core.StudyHighlight
import com.example.core.rememberStudyAudioPlayer
import com.example.data.BilingualVocabCatalog
import com.example.data.SmartRevisionCatalogs
import com.example.data.VocabDeckCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SmartRevisionScreen(
    featureStore: ScholarFeatureStore,
    initialTab: Int = 2, // 0 = Highlights, 1 = Static GK Charts, 2 = Vocab (EN + हिंदी)
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    var activeTab by remember { mutableIntStateOf(initialTab.coerceIn(0, 2)) }
    val highlights by featureStore.highlights.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Revision & Vocab Hub", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Highlights • Static GK Charts • EN+हिंदी Vocab", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("smart_rev_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (activeTab == 0 && highlights.isNotEmpty()) {
                        IconButton(
                            onClick = {
                                val entries = highlights.map { "${it.sourceTag}: ${it.titleEn}" to "${it.textEn}\n${it.textHi}".trim() }
                                PrintableSheetExporter.exportTwoColumnCheatSheet(
                                    context,
                                    "ScholarDesk_My_Highlights_ExamNight",
                                    "Exam-Night Personal Highlights Sheet (${highlights.size})",
                                    entries
                                ).onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
                            },
                            modifier = Modifier.testTag("highlights_export_pdf")
                        ) {
                            Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Export Highlights PDF")
                        }
                    } else if (activeTab == 2) {
                        IconButton(
                            onClick = {
                                val entries = BilingualVocabCatalog.cards.map { v ->
                                    "[${v.category}] ${v.frontEn} / ${v.frontHi}" to "${v.meaningEn}\n${v.meaningHi}\nEx: ${v.example}"
                                }
                                PrintableSheetExporter.exportTwoColumnCheatSheet(
                                    context,
                                    "ScholarDesk_Bilingual_Vocab_Deck",
                                    "English & Hindi Vocab, Idioms, Glossary & मुहावरे",
                                    entries
                                ).onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
                            },
                            modifier = Modifier.testTag("vocab_export_pdf")
                        ) {
                            Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Export Vocab PDF")
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryTabRow(selectedTabIndex = activeTab) {
                Tab(selected = activeTab == 0, onClick = { activeTab = 0 }, text = { Text("Highlights") }, modifier = Modifier.testTag("rev_tab_highlights"))
                Tab(selected = activeTab == 1, onClick = { activeTab = 1 }, text = { Text("Static GK") }, modifier = Modifier.testTag("rev_tab_static"))
                Tab(selected = activeTab == 2, onClick = { activeTab = 2 }, text = { Text("Vocab EN+हिं") }, modifier = Modifier.testTag("rev_tab_vocab"))
            }

            when (activeTab) {
                0 -> HighlightsSheetTab(featureStore, onShowMessage)
                1 -> StaticGkPostersTab(featureStore, onShowMessage)
                2 -> BilingualVocabTab(featureStore, onShowMessage)
            }
        }
    }
}

@Composable
private fun HighlightsSheetTab(
    featureStore: ScholarFeatureStore,
    onShowMessage: (String) -> Unit
) {
    val highlights by featureStore.highlights.collectAsStateWithLifecycle()
    var title by remember { mutableStateOf("") }
    var noteEn by remember { mutableStateOf("") }
    var noteHi by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier.fillMaxSize().testTag("highlights_list"),
        contentPadding = PaddingValues(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "add_highlight_box") {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f))
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Exam-Night Highlights Sheet (${highlights.size})", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    OutlinedTextField(value = title, onValueChange = { title = it }, placeholder = { Text("Title / शीर्षक") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = noteEn, onValueChange = { noteEn = it }, placeholder = { Text("Key fact (English)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = noteHi, onValueChange = { noteHi = it }, placeholder = { Text("मुख्य तथ्य (हिंदी - optional)") }, modifier = Modifier.fillMaxWidth())
                    Button(
                        onClick = {
                            if (title.isBlank() || noteEn.isBlank()) {
                                onShowMessage("Enter title and English key fact")
                            } else {
                                featureStore.addHighlight(
                                    StudyHighlight(
                                        id = "custom_${System.currentTimeMillis()}",
                                        sourceTag = "Custom Note",
                                        titleEn = title.trim(),
                                        textEn = noteEn.trim(),
                                        textHi = noteHi.trim()
                                    )
                                )
                                title = ""; noteEn = ""; noteHi = ""
                                onShowMessage("Highlight added to Exam-Night Sheet")
                            }
                        },
                        modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("add_highlight_btn")
                    ) {
                        Icon(Icons.Rounded.BookmarkAdd, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Save Highlight")
                    }
                }
            }
        }

        if (highlights.isEmpty()) {
            item(key = "empty_hl") {
                Text(
                    "No highlights saved yet. Tap the bookmark icon on any CET Grad 2026 topic, Static GK chart, Live CA update, or Vocab card to collect them here!",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            items(highlights, key = { it.id }) { h ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text(h.sourceTag, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            IconButton(onClick = { featureStore.removeHighlight(h.id) }) {
                                Icon(Icons.Rounded.DeleteOutline, contentDescription = "Remove highlight")
                            }
                        }
                        Text(h.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(h.textEn, style = MaterialTheme.typography.bodySmall)
                        if (h.textHi.isNotBlank()) {
                            Text(h.textHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StaticGkPostersTab(
    featureStore: ScholarFeatureStore,
    onShowMessage: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().testTag("static_gk_posters_list"),
        contentPadding = PaddingValues(14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        items(SmartRevisionCatalogs.staticGkCharts, key = { it.id }) { poster ->
            Surface(
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                color = MaterialTheme.colorScheme.surfaceContainerLowest
            ) {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.primary)
                            .padding(horizontal = 12.dp, vertical = 9.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(poster.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimary)
                            Text(poster.titleHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f))
                        }
                        IconButton(onClick = {
                            val ok = featureStore.addHighlight(
                                StudyHighlight(
                                    id = "hl_${poster.id}",
                                    sourceTag = "Static GK Chart",
                                    titleEn = poster.titleEn,
                                    textEn = poster.rows.take(5).joinToString(" | ") { it.joinToString(": ") },
                                    textHi = poster.titleHi
                                )
                            )
                            onShowMessage(if (ok) "Chart pinned to My Highlights" else "Already highlighted")
                        }) {
                            Icon(Icons.Rounded.BookmarkAdd, contentDescription = "Pin chart", tint = MaterialTheme.colorScheme.onPrimary)
                        }
                    }

                    Box(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(10.dp)) {
                        Column(modifier = Modifier.border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(6.dp))) {
                            Row(modifier = Modifier.background(MaterialTheme.colorScheme.secondaryContainer)) {
                                poster.headers.forEachIndexed { idx, h ->
                                    Text(
                                        h,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.width(if (idx == 0) 118.dp else 160.dp).padding(8.dp)
                                    )
                                }
                            }
                            poster.rows.forEachIndexed { rIdx, row ->
                                val bg = if (rIdx % 2 == 0) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceContainerLow
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
                                Row(modifier = Modifier.background(bg)) {
                                    row.forEachIndexed { cIdx, cell ->
                                        Text(
                                            cell,
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = if (cIdx == 0) FontWeight.SemiBold else FontWeight.Normal,
                                            modifier = Modifier.width(if (cIdx == 0) 118.dp else 160.dp).padding(horizontal = 8.dp, vertical = 6.dp)
                                        )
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

@Composable
private fun BilingualVocabTab(
    featureStore: ScholarFeatureStore,
    onShowMessage: (String) -> Unit
) {
    val player = rememberStudyAudioPlayer()
    val allCards = BilingualVocabCatalog.cards
    val categories = remember { listOf("All") + allCards.map { it.category }.distinct() }

    var selectedCat by remember { mutableStateOf("All") }
    var search by remember { mutableStateOf("") }
    var quizMode by remember { mutableStateOf(false) }
    val revealedIds = remember { mutableStateMapOf<String, Boolean>() }

    val filtered = remember(selectedCat, search) {
        val q = search.trim().lowercase()
        allCards.filter { c ->
            val catOk = selectedCat == "All" || c.category == selectedCat
            val qOk = q.isEmpty() ||
                c.frontEn.lowercase().contains(q) ||
                c.frontHi.lowercase().contains(q) ||
                c.meaningEn.lowercase().contains(q) ||
                c.meaningHi.lowercase().contains(q)
            catOk && qOk
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().testTag("vocab_bilingual_list"),
        contentPadding = PaddingValues(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "vocab_header") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f))
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("English ↔ हिंदी Vocab Deck (${allCards.size})", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text("Synonyms • Idioms • One-Word • Glossary • मुहावरे • विलोम", style = MaterialTheme.typography.labelSmall)
                        }
                        FilterChip(
                            selected = quizMode,
                            onClick = { quizMode = !quizMode; revealedIds.clear() },
                            label = { Text(if (quizMode) "Card Mode" else "Flip Quiz") },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("vocab_flip_mode_toggle")
                        )
                    }
                }
                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    placeholder = { Text("Search word, meaning, मुहावरा, विलोम, glossary...") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("vocab_search_input")
                )
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categories.forEach { cat ->
                        FilterChip(
                            selected = selectedCat == cat,
                            onClick = { selectedCat = cat },
                            label = { Text(cat) },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("vocab_cat_${cat.lowercase().replace("/", "_").replace(" ", "_")}")
                        )
                    }
                }
            }
        }

        items(filtered, key = { it.id }) { card ->
            val showMeaning = !quizMode || revealedIds[card.id] == true
            VocabBilingualCard(
                card = card,
                showMeaning = showMeaning,
                onFlip = { revealedIds[card.id] = !(revealedIds[card.id] ?: false) },
                onSpeak = { player.toggle(card.id, "${card.frontEn}. ${card.meaningEn}. ${card.example}") },
                onHighlight = {
                    val ok = featureStore.addHighlight(
                        StudyHighlight(
                            id = "hl_${card.id}",
                            sourceTag = "Vocab • ${card.category}",
                            titleEn = "${card.frontEn} / ${card.frontHi}",
                            textEn = "${card.meaningEn} • Ex: ${card.example}",
                            textHi = card.meaningHi
                        )
                    )
                    onShowMessage(if (ok) "Word saved to My Highlights" else "Already highlighted")
                }
            )
        }
    }
}

@Composable
private fun VocabBilingualCard(
    card: VocabDeckCard,
    showMeaning: Boolean,
    onFlip: () -> Unit,
    onSpeak: () -> Unit,
    onHighlight: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onFlip)
            .testTag("vocab_card_${card.id}")
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        card.category,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                    )
                }
                Row {
                    IconButton(onClick = onSpeak) {
                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Pronounce word")
                    }
                    IconButton(onClick = onHighlight) {
                        Icon(Icons.Rounded.BookmarkAdd, contentDescription = "Save word")
                    }
                }
            }
            Text(card.frontEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(card.frontHi, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)

            if (showMeaning) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                Text(card.meaningEn, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                Text(card.meaningHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        "Ex: ${card.example}",
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            } else {
                Text("Tap card to reveal EN + हिंदी meaning", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}
