package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.DocumentExporter
import com.example.core.rememberStudyAudioPlayer
import com.example.data.ContentLanguage
import com.example.data.NtpcGradPdfCatalog
import com.example.data.NtpcPdfTopicPack

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun NtpcGradHubScreen(
    bookmarkedIds: Set<String> = emptySet(),
    onToggleBookmark: (String) -> Unit = {},
    onOpenReadingMode: (String?) -> Unit = {},
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit = {}
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val audioPlayer = rememberStudyAudioPlayer()
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val activeSpeechKey by audioPlayer.activeKey.collectAsStateWithLifecycle()

    val allPacks = remember { NtpcGradPdfCatalog.allPacks }
    val sections = remember { listOf("All (27)", "Reasoning (9)", "Maths (9)", "GA (9)") }
    var selectedSectionIdx by remember { mutableIntStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }
    var contentLang by remember { mutableStateOf(ContentLanguage.BOTH) }
    var cheatExpanded by remember { mutableStateOf(true) }
    var expandedPackId by remember { mutableStateOf<String?>(allPacks.firstOrNull()?.id) }

    val filteredPacks = remember(selectedSectionIdx, searchQuery, allPacks) {
        val sectionFilter = when (selectedSectionIdx) {
            1 -> "Reasoning"
            2 -> "Mathematics"
            3 -> "General Awareness"
            else -> null
        }
        val q = searchQuery.trim()
        allPacks.filter { pack ->
            val secOk = sectionFilter == null || pack.section == sectionFilter
            val queryOk = q.isBlank() ||
                pack.title.contains(q, true) ||
                pack.hindiTitle.contains(q, true) ||
                pack.patternSummary.contains(q, true) ||
                pack.masterTrickEn.contains(q, true) ||
                pack.keyFacts.any { it.contains(q, true) } ||
                pack.examples.any { it.question.contains(q, true) || it.solution.contains(q, true) }
            secOk && queryOk
        }
    }

    val totalExamples = remember(allPacks) { allPacks.sumOf { it.examples.size } }

    fun exportPackPdf(pack: NtpcPdfTopicPack) {
        val body = buildString {
            appendLine("SECTION: ${pack.section}  |  FREQUENCY: ${pack.frequency}")
            appendLine("HINDI: ${pack.hindiTitle}")
            appendLine()
            appendLine("PATTERN SUMMARY:")
            appendLine(pack.patternSummary)
            appendLine()
            appendLine("MASTER SHORT TRICK (EN): ${pack.masterTrickEn}")
            appendLine("शॉर्ट ट्रिक (HI): ${pack.masterTrickHi}")
            appendLine()
            appendLine("KEY FACTS:")
            pack.keyFacts.forEachIndexed { idx, fact -> appendLine("${idx + 1}. $fact") }
            appendLine()
            appendLine("SOLVED EXAMPLES (${pack.examples.size}):")
            pack.examples.forEach { ex ->
                appendLine("Ex ${ex.num}: ${ex.question}")
                appendLine("  Solution: ${ex.solution}")
                appendLine("  Short Trick: ${ex.shortTrick}")
                appendLine()
            }
        }
        DocumentExporter.exportPdfAndShare(
            context = context,
            title = "RRB NTPC Grad — ${pack.title}",
            subtitle = "CEN 05/2024 & 06/2025 Blueprint • ${pack.examples.size} Solved Examples",
            body = body
        ).onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "RRB NTPC Grad Blueprint",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("ntpc_hub_back")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = { onOpenReadingMode(expandedPackId ?: allPacks.firstOrNull()?.id) },
                        modifier = Modifier.testTag("ntpc_hub_open_reading_mode")
                    ) {
                        Icon(Icons.Rounded.MenuBook, contentDescription = "Open in Reading Mode")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 780.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Blueprint banner
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                "CEN 05/2024 (47 shifts) & CEN 06/2025 (24 shifts)",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "100 Qs in 90 min • +1 / −1/3 • Mixed Order",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                "GA (40) • Maths (30) • Reasoning (30) • ${allPacks.size} High-Yield Topics • $totalExamples Solved Examples with Short Tricks",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.88f)
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            OutlinedButton(
                                onClick = { onOpenReadingMode(null) },
                                modifier = Modifier.testTag("ntpc_banner_read_all")
                            ) {
                                Icon(Icons.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Read All in Reading Mode")
                            }
                        }
                    }
                }

                // Quick Revision Cheat-Sheet (Page 6)
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { cheatExpanded = !cheatExpanded }
                            .testTag("ntpc_cheat_sheet_toggle")
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(
                                        Icons.Rounded.Bolt,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.secondary
                                    )
                                    Text(
                                        "Quick Revision Cheat-Sheet (5 Must-Know Formulas)",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                                Icon(
                                    if (cheatExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                    contentDescription = if (cheatExpanded) "Collapse" else "Expand",
                                    tint = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                            AnimatedVisibility(visible = cheatExpanded) {
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    NtpcGradPdfCatalog.cheatSheetFacts.forEachIndexed { idx, formula ->
                                        Surface(
                                            color = MaterialTheme.colorScheme.surface,
                                            shape = RoundedCornerShape(10.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                verticalAlignment = Alignment.Top
                                            ) {
                                                Text(
                                                    "${idx + 1}.",
                                                    style = MaterialTheme.typography.labelLarge,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MaterialTheme.colorScheme.secondary
                                                )
                                                Text(
                                                    formula,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Language chips + Search
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            ContentLanguage.entries.forEach { lang ->
                                FilterChip(
                                    selected = contentLang == lang,
                                    onClick = { contentLang = lang },
                                    label = { Text(lang.label) },
                                    modifier = Modifier.testTag("ntpc_lang_${lang.name.lowercase()}")
                                )
                            }
                        }
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("Search any topic, formula, revolt, shortcut, or example…") },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("ntpc_search_input")
                        )
                    }
                }

                // Section tabs
                item {
                    PrimaryScrollableTabRow(
                        selectedTabIndex = selectedSectionIdx,
                        edgePadding = 0.dp
                    ) {
                        sections.forEachIndexed { idx, label ->
                            Tab(
                                selected = selectedSectionIdx == idx,
                                onClick = { selectedSectionIdx = idx },
                                text = {
                                    Text(
                                        label,
                                        fontWeight = if (selectedSectionIdx == idx) FontWeight.Bold else FontWeight.Medium
                                    )
                                },
                                modifier = Modifier.testTag("ntpc_section_tab_$idx")
                            )
                        }
                    }
                }

                // Topic Cards
                items(filteredPacks, key = { it.id }) { pack ->
                    val isExpanded = expandedPackId == pack.id
                    val isBookmarked = pack.id in bookmarkedIds
                    val isPlayingPack = isSpeaking && activeSpeechKey == pack.id
                    NtpcTopicPackCard(
                        pack = pack,
                        contentLang = contentLang,
                        expanded = isExpanded,
                        bookmarked = isBookmarked,
                        isPlaying = isPlayingPack,
                        onToggleExpand = { expandedPackId = if (isExpanded) null else pack.id },
                        onToggleBookmark = { onToggleBookmark(pack.id) },
                        onExportPdf = { exportPackPdf(pack) },
                        onRead = { onOpenReadingMode(pack.id) },
                        onToggleVoice = {
                            val spoken = buildString {
                                append(if (contentLang == ContentLanguage.HINDI) pack.hindiTitle else pack.title)
                                append(". ")
                                append(if (contentLang == ContentLanguage.HINDI) pack.masterTrickHi else pack.masterTrickEn)
                                append(". ")
                                pack.keyFacts.forEach { append("$it. ") }
                                pack.examples.take(10).forEach { ex ->
                                    append("Example ${ex.num}: ${ex.question}. Solution: ${ex.solution}. Trick: ${ex.shortTrick}. ")
                                }
                            }
                            audioPlayer.toggle(pack.id, spoken)
                        }
                    )
                }

                item { Spacer(modifier = Modifier.height(24.dp)) }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun NtpcTopicPackCard(
    pack: NtpcPdfTopicPack,
    contentLang: ContentLanguage,
    expanded: Boolean,
    bookmarked: Boolean,
    isPlaying: Boolean,
    onToggleExpand: () -> Unit,
    onToggleBookmark: () -> Unit,
    onExportPdf: () -> Unit,
    onRead: () -> Unit,
    onToggleVoice: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(
            width = if (expanded) 1.5.dp else 1.dp,
            color = if (expanded) MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
            else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { onToggleExpand() }
                    .padding(vertical = 2.dp),
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                pack.section.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.75f),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                pack.frequency,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                "${pack.examples.size} Solved Ex",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }

                    if (contentLang != ContentLanguage.HINDI) {
                        Text(
                            pack.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    if (contentLang != ContentLanguage.ENGLISH) {
                        Text(
                            pack.hindiTitle,
                            style = if (contentLang == ContentLanguage.HINDI) MaterialTheme.typography.titleMedium
                            else MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (contentLang == ContentLanguage.HINDI) MaterialTheme.colorScheme.onSurface
                            else MaterialTheme.colorScheme.primary
                        )
                    }
                    Text(
                        pack.patternSummary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier.testTag("ntpc_bookmark_${pack.id}")
                ) {
                    Icon(
                        if (bookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = if (bookmarked) "Remove bookmark" else "Bookmark topic",
                        tint = if (bookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Master Short Trick Box
            Surface(
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        Icons.Rounded.Lightbulb,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(20.dp)
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            when (contentLang) {
                                ContentLanguage.ENGLISH -> "MASTER SHORT TRICK"
                                ContentLanguage.HINDI -> "शॉर्ट ट्रिक (Master Trick)"
                                ContentLanguage.BOTH -> "MASTER SHORT TRICK / शॉर्ट ट्रिक"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                        if (contentLang != ContentLanguage.HINDI) {
                            Text(pack.masterTrickEn, style = MaterialTheme.typography.bodyMedium)
                        }
                        if (contentLang != ContentLanguage.ENGLISH) {
                            Text(
                                pack.masterTrickHi,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f)
                            )
                        }
                    }
                }
            }

            // Action row
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                OutlinedButton(
                    onClick = onToggleExpand,
                    modifier = Modifier.testTag("ntpc_expand_${pack.id}")
                ) {
                    Icon(
                        if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(if (expanded) "Hide Examples" else "View ${pack.examples.size} Solved Examples")
                }
                OutlinedButton(
                    onClick = onRead,
                    modifier = Modifier.testTag("ntpc_read_${pack.id}")
                ) {
                    Icon(Icons.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Read")
                }
                OutlinedButton(
                    onClick = onToggleVoice,
                    modifier = Modifier.testTag("ntpc_voice_${pack.id}")
                ) {
                    Icon(
                        if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(if (isPlaying) "Stop" else "Voice")
                }
                OutlinedButton(
                    onClick = onExportPdf,
                    modifier = Modifier.testTag("ntpc_pdf_${pack.id}")
                ) {
                    Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("PDF")
                }
            }

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    HorizontalDivider()
                    Text(
                        "KEY EXAM FACTS",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    pack.keyFacts.forEachIndexed { idx, fact ->
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    shape = RoundedCornerShape(4.dp)
                                ) {
                                    Text(
                                        "FACT ${idx + 1}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                Text(fact, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "${pack.examples.size} SOLVED EXAMPLES WITH SHORT TRICKS",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    pack.examples.forEach { ex ->
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Text(
                                    "Ex ${ex.num}. ${ex.question}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(16.dp).padding(top = 2.dp)
                                    )
                                    Text(
                                        "Sol: ${ex.solution}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.92f)
                                    )
                                }
                                Surface(
                                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        "Trick: ${ex.shortTrick}",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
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
