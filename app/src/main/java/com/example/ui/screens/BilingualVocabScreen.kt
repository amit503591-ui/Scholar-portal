package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.PrintableSheetExporter
import com.example.core.ScholarFeatureStore
import com.example.core.StudyHighlight
import com.example.core.WrongAnswerRecord
import com.example.core.rememberStudyAudioPlayer
import com.example.data.BilingualVocabCatalog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BilingualVocabScreen(
    featureStore: ScholarFeatureStore,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val player = rememberStudyAudioPlayer()

    var activeTab by remember { mutableIntStateOf(0) } // 0 = 56 Vocab Cards, 1 = 10-Q Bilingual Quiz
    var selectedCat by remember { mutableStateOf("All") }
    var search by remember { mutableStateOf("") }
    var flipMode by remember { mutableStateOf(false) }
    val revealedIds = remember { mutableStateMapOf<String, Boolean>() }

    val pickedQuiz = remember { mutableStateMapOf<String, Int>() }
    var quizGraded by remember { mutableStateOf(false) }

    val allCards = BilingualVocabCatalog.cards
    val categories = remember { listOf("All") + allCards.map { it.category }.distinct() }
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

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Vocab (English + हिंदी)", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("${allCards.size} Words • Idioms • Glossary • मुहावरे • Quiz", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("vocab_hub_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            val entries = allCards.map { v ->
                                "[${v.category}] ${v.frontEn} / ${v.frontHi}" to "${v.meaningEn}\n${v.meaningHi}\nEx: ${v.example}"
                            }
                            PrintableSheetExporter.exportTwoColumnCheatSheet(
                                context,
                                "ScholarDesk_English_Hindi_Vocab_56",
                                "Complete Bilingual Vocabulary, Glossary & मुहावरे Sheet",
                                entries
                            ).onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
                        },
                        modifier = Modifier.testTag("vocab_hub_export_pdf")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Export Vocab PDF")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryTabRow(selectedTabIndex = activeTab) {
                Tab(selected = activeTab == 0, onClick = { activeTab = 0 }, text = { Text("Vocab Deck (${allCards.size})") }, modifier = Modifier.testTag("vocab_tab_deck"))
                Tab(selected = activeTab == 1, onClick = { activeTab = 1 }, text = { Text("Vocab Quiz (10)") }, modifier = Modifier.testTag("vocab_tab_quiz"))
            }

            if (activeTab == 0) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().testTag("vocab_hub_list"),
                    contentPadding = PaddingValues(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item(key = "vocab_hub_controls") {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Showing ${filtered.size} bilingual items", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                FilterChip(
                                    selected = flipMode,
                                    onClick = { flipMode = !flipMode; revealedIds.clear() },
                                    label = { Text(if (flipMode) "Flip Mode ON" else "Show All") },
                                    modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("vocab_hub_flip_toggle")
                                )
                            }
                            OutlinedTextField(
                                value = search,
                                onValueChange = { search = it },
                                placeholder = { Text("Search word, अर्थ, मुहावरा, विलोम, glossary...") },
                                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                                trailingIcon = {
                                    if (search.isNotEmpty()) {
                                        IconButton(onClick = { search = "" }) { Icon(Icons.Rounded.Close, contentDescription = "Clear") }
                                    }
                                },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth().testTag("vocab_hub_search")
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
                                        modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("vh_cat_${cat.lowercase().replace("/", "_").replace(" ", "_")}")
                                    )
                                }
                            }
                        }
                    }

                    items(filtered, key = { it.id }) { card ->
                        val showMeaning = !flipMode || revealedIds[card.id] == true
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { revealedIds[card.id] = !(revealedIds[card.id] ?: false) }
                                .testTag("vh_card_${card.id}")
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(6.dp)) {
                                        Text(
                                            card.category,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                        )
                                    }
                                    Row {
                                        IconButton(onClick = { player.toggle(card.id, "${card.frontEn}. ${card.meaningEn}. ${card.example}") }) {
                                            Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Listen pronunciation")
                                        }
                                        IconButton(onClick = {
                                            val ok = featureStore.addHighlight(
                                                StudyHighlight(
                                                    id = "hl_${card.id}",
                                                    sourceTag = "Vocab • ${card.category}",
                                                    titleEn = "${card.frontEn} / ${card.frontHi}",
                                                    textEn = "${card.meaningEn}\nEx: ${card.example}",
                                                    textHi = card.meaningHi
                                                )
                                            )
                                            onShowMessage(if (ok) "Saved to My Highlights" else "Already saved")
                                        }) {
                                            Icon(Icons.Rounded.BookmarkAdd, contentDescription = "Highlight vocab")
                                        }
                                    }
                                }
                                Text(card.frontEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Text(card.frontHi, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                                if (showMeaning) {
                                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                                    Text(card.meaningEn, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                                    Text(card.meaningHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Surface(color = MaterialTheme.colorScheme.surfaceContainerLow, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                                        Text("Ex: ${card.example}", style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(8.dp))
                                    }
                                } else {
                                    Text("Tap to reveal EN + हिंदी meaning", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().testTag("vocab_hub_quiz_list"),
                    contentPadding = PaddingValues(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(BilingualVocabCatalog.quizMcqs, key = { it.id }) { q ->
                        val sel = pickedQuiz[q.id]
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(q.subject, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                Text(q.questionEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                                Text(q.questionHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                q.options.forEachIndexed { idx, opt ->
                                    val bg = when {
                                        quizGraded && idx == q.correctIndex -> MaterialTheme.colorScheme.primaryContainer
                                        quizGraded && sel == idx && idx != q.correctIndex -> MaterialTheme.colorScheme.errorContainer
                                        sel == idx -> MaterialTheme.colorScheme.secondaryContainer
                                        else -> MaterialTheme.colorScheme.surfaceContainerLow
                                    }
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .defaultMinSize(minHeight = 48.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(bg)
                                            .clickable(enabled = !quizGraded) { pickedQuiz[q.id] = idx }
                                            .padding(horizontal = 10.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text("${listOf("A", "B", "C", "D")[idx]}. $opt", style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                                if (quizGraded) {
                                    Text("✔ ${q.explanationEn}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                    Text("   ${q.explanationHi}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }

                    item(key = "vq_submit") {
                        if (!quizGraded) {
                            Button(
                                onClick = {
                                    quizGraded = true
                                    BilingualVocabCatalog.quizMcqs.forEach { q ->
                                        val p = pickedQuiz[q.id]
                                        if (p != null && p != q.correctIndex) {
                                            featureStore.recordWrongAnswer(
                                                WrongAnswerRecord(
                                                    id = q.id,
                                                    source = "Vocab Quiz",
                                                    questionEn = q.questionEn,
                                                    questionHi = q.questionHi,
                                                    options = q.options,
                                                    correctIndex = q.correctIndex,
                                                    explanationEn = q.explanationEn,
                                                    explanationHi = q.explanationHi
                                                )
                                            )
                                        }
                                    }
                                    onShowMessage("Vocab quiz checked! Missed words sent to Re-Test.")
                                },
                                modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).testTag("vocab_quiz_submit_btn")
                            ) {
                                Text("Check Vocab Quiz Score")
                            }
                        } else {
                            val score = BilingualVocabCatalog.quizMcqs.count { pickedQuiz[it.id] == it.correctIndex }
                            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text("Vocab Score: $score / ${BilingualVocabCatalog.quizMcqs.size}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    TextButton(onClick = { pickedQuiz.clear(); quizGraded = false }) { Text("Retake Quiz") }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
