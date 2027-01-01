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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.core.PrintableSheetExporter
import com.example.core.ScholarFeatureStore
import com.example.core.WrongAnswerRecord
import com.example.core.rememberStudyAudioPlayer
import com.example.data.CapsuleNewsCategory
import com.example.data.CapsuleTable
import com.example.data.MonthlyCapsuleCatalog
import com.example.data.MonthlyCapsuleSection
import com.example.data.NovemberCapsuleCatalog
import com.example.data.SmartRevisionCatalogs
import kotlinx.coroutines.launch

private enum class CapsuleIssue(val label: String) {
    AUGUST_2026("August 2026"),
    NOVEMBER_2026("November 2026")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MonthlyCapsuleReaderScreen(
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit,
    featureStore: ScholarFeatureStore? = null
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val player = rememberStudyAudioPlayer()
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    var selectedIssue by remember { mutableStateOf(CapsuleIssue.AUGUST_2026) }
    var search by remember { mutableStateOf("") }
    var activeSectionFilter by remember { mutableStateOf<String?>(null) }
    var selectedNovCategory by remember { mutableStateOf(CapsuleNewsCategory.ALL) }
    var showCapsuleQuizDialog by remember { mutableStateOf(false) }

    val filteredSections = remember(search, activeSectionFilter) {
        val q = search.trim().lowercase()
        MonthlyCapsuleCatalog.sections.filter { sec ->
            val filterOk = activeSectionFilter == null || sec.id == activeSectionFilter
            val searchOk = q.isEmpty() ||
                sec.titleEn.lowercase().contains(q) ||
                sec.titleHi.lowercase().contains(q) ||
                sec.bullets.any { it.headingEn.lowercase().contains(q) || it.bodyEn.lowercase().contains(q) || it.bodyHi.lowercase().contains(q) } ||
                sec.tables.any { t -> t.rows.any { row -> row.any { it.lowercase().contains(q) } } }
            filterOk && searchOk
        }
    }

    val filteredNovInfographics = remember(search) {
        val q = search.trim().lowercase()
        if (q.isEmpty()) NovemberCapsuleCatalog.infographics
        else NovemberCapsuleCatalog.infographics.filter { card ->
            card.titleEn.lowercase().contains(q) ||
                card.titleHi.lowercase().contains(q) ||
                card.headlineStat.lowercase().contains(q) ||
                card.facts.any { it.first.lowercase().contains(q) || it.second.lowercase().contains(q) } ||
                card.bulletsEn.any { it.lowercase().contains(q) } ||
                card.bulletsHi.any { it.lowercase().contains(q) }
        }
    }

    val filteredNovNews = remember(search, selectedNovCategory) {
        val q = search.trim().lowercase()
        NovemberCapsuleCatalog.newsItems.filter { item ->
            val catOk = selectedNovCategory == CapsuleNewsCategory.ALL || item.category == selectedNovCategory
            val searchOk = q.isEmpty() ||
                item.titleEn.lowercase().contains(q) ||
                item.titleHi.lowercase().contains(q) ||
                item.summaryEn.lowercase().contains(q) ||
                item.summaryHi.lowercase().contains(q) ||
                item.statChip.lowercase().contains(q) ||
                item.category.label.lowercase().contains(q)
            catOk && searchOk
        }
    }

    val filteredNovDays = remember(search) {
        val q = search.trim().lowercase()
        if (q.isEmpty()) NovemberCapsuleCatalog.importantDays
        else NovemberCapsuleCatalog.importantDays.filter { day ->
            day.titleEn.lowercase().contains(q) ||
                day.titleHi.lowercase().contains(q) ||
                day.themeEn.lowercase().contains(q) ||
                day.factEn.lowercase().contains(q) ||
                day.factHi.lowercase().contains(q) ||
                day.dayNum.contains(q)
        }
    }

    fun jumpToSection(sectionId: String) {
        activeSectionFilter = null
        search = ""
        val idx = MonthlyCapsuleCatalog.sections.indexOfFirst { it.id == sectionId }
        if (idx >= 0) {
            scope.launch {
                // 0 = Issue Switcher, 1 = Search bar, 2 = Cover Banner, 3 = Contents Table, 4+ = Sections
                listState.animateScrollToItem(idx + 4)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Monthly Review Capsule", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(
                            if (selectedIssue == CapsuleIssue.AUGUST_2026) {
                                "${MonthlyCapsuleCatalog.ISSUE_MONTH} • 16 Sections • EN + हिंदी"
                            } else {
                                "${NovemberCapsuleCatalog.ISSUE_MONTH} • Infographics & 26 Cards • EN + हिंदी"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("capsule_reader_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = { showCapsuleQuizDialog = true },
                        modifier = Modifier.testTag("capsule_reader_quiz_btn")
                    ) {
                        Icon(Icons.Rounded.Quiz, contentDescription = "Quiz on this issue")
                    }
                    IconButton(
                        onClick = {
                            if (selectedIssue == CapsuleIssue.AUGUST_2026) {
                                val entries = MonthlyCapsuleCatalog.sections.map { sec ->
                                    "${sec.index}. ${sec.titleEn} / ${sec.titleHi}" to buildString {
                                        sec.bullets.forEach { b ->
                                            appendLine("• ${b.headingEn}: ${b.bodyEn}")
                                            appendLine("  ${b.headingHi}: ${b.bodyHi}")
                                        }
                                        sec.tables.forEach { t ->
                                            appendLine("\n[${t.captionEn}]")
                                            appendLine(t.headers.joinToString(" | "))
                                            t.rows.forEach { row -> appendLine(row.joinToString(" | ")) }
                                        }
                                    }
                                }
                                PrintableSheetExporter.exportTwoColumnCheatSheet(
                                    context,
                                    "ScholarDesk_August_2026_Capsule",
                                    "16-Section Bilingual Review • ${MonthlyCapsuleCatalog.ISSUE_MONTH}",
                                    entries
                                ).onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
                            } else {
                                val infoEntries = NovemberCapsuleCatalog.infographics.map { card ->
                                    "${card.badge}: ${card.titleEn} / ${card.titleHi}" to buildString {
                                        appendLine("Stat: ${card.headlineStat}")
                                        card.facts.forEach { (k, v) -> appendLine("• $k: $v") }
                                        card.bulletsEn.forEach { appendLine("• $it") }
                                        card.bulletsHi.forEach { appendLine("  $it") }
                                    }
                                }
                                val newsEntries = NovemberCapsuleCatalog.newsItems.map { item ->
                                    "${item.number.toString().padStart(2, '0')}. ${item.titleEn} [${item.statChip}]" to
                                        "${item.summaryEn}\n${item.titleHi}: ${item.summaryHi}"
                                }
                                val dayEntries = listOf(
                                    "Important Days / महत्वपूर्ण दिवस (Nov 2026)" to NovemberCapsuleCatalog.importantDays.joinToString("\n") { d ->
                                        "${d.dayNum} ${d.monthShort}: ${d.titleEn} (${d.themeEn}) — ${d.factHi}"
                                    }
                                )
                                PrintableSheetExporter.exportTwoColumnCheatSheet(
                                    context,
                                    "ScholarDesk_November_2026_Capsule",
                                    "Visual Review • ${NovemberCapsuleCatalog.ISSUE_MONTH}",
                                    infoEntries + newsEntries + dayEntries
                                ).onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
                            }
                        },
                        modifier = Modifier.testTag("capsule_reader_export_pdf")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Export PDF Capsule")
                    }
                }
            )
        }
    ) { padding ->
        BoxWithConstraints(modifier = Modifier.fillMaxSize().padding(padding)) {
            val isWide = maxWidth >= 600.dp

            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize().testTag("monthly_capsule_list"),
                contentPadding = PaddingValues(14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Issue Switcher: August 2026 | November 2026
                item(key = "issue_switcher") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        IssueSwitchTab(
                            title = "August 2026",
                            subtitle = "16 Sections • Tables",
                            selected = selectedIssue == CapsuleIssue.AUGUST_2026,
                            onClick = {
                                selectedIssue = CapsuleIssue.AUGUST_2026
                                scope.launch { listState.scrollToItem(0) }
                            },
                            modifier = Modifier.weight(1f).testTag("issue_tab_aug")
                        )
                        IssueSwitchTab(
                            title = "November 2026",
                            subtitle = "Infographics • 26 Cards",
                            selected = selectedIssue == CapsuleIssue.NOVEMBER_2026,
                            onClick = {
                                selectedIssue = CapsuleIssue.NOVEMBER_2026
                                scope.launch { listState.scrollToItem(0) }
                            },
                            modifier = Modifier.weight(1f).testTag("issue_tab_nov")
                        )
                    }
                }

                // Search & Section Filter Bar
                item(key = "capsule_search") {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = search,
                            onValueChange = { search = it },
                            placeholder = {
                                Text(
                                    if (selectedIssue == CapsuleIssue.AUGUST_2026)
                                        "Search scheme, award, RBI, sports, date..."
                                    else
                                        "Search CCPI, VISTAR, GST, UPI, ISRO, November day..."
                                )
                            },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                            trailingIcon = {
                                if (search.isNotEmpty()) {
                                    IconButton(onClick = { search = "" }) {
                                        Icon(Icons.Rounded.Close, contentDescription = "Clear search")
                                    }
                                }
                            },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("capsule_reader_search")
                        )
                        if (selectedIssue == CapsuleIssue.AUGUST_2026 && activeSectionFilter != null) {
                            FilterChip(
                                selected = true,
                                onClick = { activeSectionFilter = null },
                                label = { Text("Clear filter • Show all 16 sections") },
                                trailingIcon = { Icon(Icons.Rounded.Close, contentDescription = null, modifier = Modifier.size(16.dp)) },
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                            )
                        }
                    }
                }

                if (selectedIssue == CapsuleIssue.AUGUST_2026) {
                    // Page 1 Style Cover Card with Top 9 Highlights
                    item(key = "aug_cover") {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f)),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Surface(
                                color = MaterialTheme.colorScheme.primary,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    "SCHOLARDESK • ${MonthlyCapsuleCatalog.ISSUE_MONTH.uppercase()}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Text(
                                MonthlyCapsuleCatalog.ISSUE_TITLE_EN,
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                MonthlyCapsuleCatalog.ISSUE_TITLE_HI,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
                            Text(
                                "Top 9 Highlights (Tap any to jump / किसी पर भी टैप कर सीधे पढ़ें):",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold
                            )
                            MonthlyCapsuleCatalog.coverHighlights.forEach { hl ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.85f))
                                        .clickable { jumpToSection(hl.targetSectionId) }
                                        .padding(horizontal = 10.dp, vertical = 7.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .size(26.dp)
                                            .clip(CircleShape)
                                            .background(MaterialTheme.colorScheme.primary)
                                    ) {
                                        Text(
                                            "${hl.number}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onPrimary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(hl.titleEn, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                                        Text(hl.titleHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                }

                // Page 2 Style Table of Contents (with dotted feel + page references)
                item {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                "Contents / विषय-सूची (16 Sections)",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(bottom = 4.dp)
                            )
                            HorizontalDivider()
                            MonthlyCapsuleCatalog.sections.forEach { sec ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { jumpToSection(sec.id) }
                                        .padding(vertical = 6.dp)
                                        .testTag("toc_jump_${sec.id}"),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        "${sec.index}. ${sec.titleEn}  (${sec.titleHi})",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Medium,
                                        modifier = Modifier.weight(1f).padding(end = 8.dp)
                                    )
                                    Text(
                                        "p. ${sec.pageRef}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f))
                            }
                        }
                    }
                }

                // 16 PDF-Style Sections
                items(filteredSections, key = { it.id }) { section ->
                    CapsuleSectionCard(
                        section = section,
                        isWide = isWide,
                        onSpeak = {
                            val text = buildString {
                                append("${section.titleEn}. ${section.titleHi}. ")
                                section.bullets.forEach { append("${it.headingEn}. ${it.bodyEn}. ") }
                                section.tables.forEach { t ->
                                    append("${t.captionEn}. ")
                                    t.rows.take(8).forEach { r -> append(r.joinToString(", ")).append(". ") }
                                }
                            }
                            player.toggle(section.id, text)
                        }
                    )
                }
                } else {
                    // NOVEMBER 2026 VISUAL EDITION
                    item(key = "nov_cover") {
                        NovemberCoverBanner(
                            infographicCount = filteredNovInfographics.size,
                            newsCount = filteredNovNews.size,
                            importantDaysCount = filteredNovDays.size
                        )
                    }

                    if (filteredNovInfographics.isNotEmpty()) {
                        item(key = "nov_info_header") {
                            SectionDividerBanner(
                                titleEn = "Visual Infographics (${filteredNovInfographics.size})",
                                titleHi = "प्रमुख इन्फोग्राफिक्स एवं डेटा चार्ट"
                            )
                        }
                        items(filteredNovInfographics, key = { it.id }) { card ->
                            NovInfographicSectionCard(
                                card = card,
                                isWide = isWide,
                                onSpeak = {
                                    val text = buildString {
                                        append("${card.titleEn}. ${card.headlineStat}. ")
                                        card.bulletsEn.forEach { append("$it ") }
                                    }
                                    player.toggle(card.id, text)
                                }
                            )
                        }
                    }

                    item(key = "nov_news_header") {
                        Column(
                            modifier = Modifier.testTag("nov_cat_filter_bar"),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            SectionDividerBanner(
                                titleEn = "Numbered Current Affairs Cards (${filteredNovNews.size})",
                                titleHi = "क्रमांकित समसामयिकी कार्ड (श्रेणी अनुसार फ़िल्टर करें)"
                            )
                            NovCategoryFilterBar(
                                selected = selectedNovCategory,
                                onSelect = { selectedNovCategory = it }
                            )
                        }
                    }

                    if (isWide && filteredNovNews.size >= 2) {
                        items(
                            filteredNovNews.chunked(2),
                            key = { pair -> "nov_pair_${pair.first().number}" }
                        ) { pair ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                pair.forEach { item ->
                                    Box(modifier = Modifier.weight(1f)) {
                                        NumberedBadgeNewsCard(
                                            item = item,
                                            isWide = false,
                                            onSpeak = {
                                                player.toggle(
                                                    "nov_news_${item.number}",
                                                    "${item.titleEn}. ${item.summaryEn}"
                                                )
                                            }
                                        )
                                    }
                                }
                                if (pair.size == 1) Spacer(Modifier.weight(1f))
                            }
                        }
                    } else {
                        items(filteredNovNews, key = { "nov_news_${it.number}" }) { item ->
                            NumberedBadgeNewsCard(
                                item = item,
                                isWide = isWide,
                                onSpeak = {
                                    player.toggle(
                                        "nov_news_${item.number}",
                                        "${item.titleEn}. ${item.summaryEn}"
                                    )
                                }
                            )
                        }
                    }

                    if (filteredNovDays.isNotEmpty()) {
                        item(key = "nov_days_header") {
                            SectionDividerBanner(
                                titleEn = "Important Days — Calendar (${filteredNovDays.size})",
                                titleHi = "महत्वपूर्ण दिवस — नवंबर 2026"
                            )
                        }
                        if (isWide && filteredNovDays.size >= 2) {
                            items(
                                filteredNovDays.chunked(2),
                                key = { pair -> "nov_day_pair_${pair.first().dayNum}" }
                            ) { pair ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    pair.forEach { day ->
                                        Box(modifier = Modifier.weight(1f)) {
                                            ImportantDayCalendarRow(day = day)
                                        }
                                    }
                                    if (pair.size == 1) Spacer(Modifier.weight(1f))
                                }
                            }
                        } else {
                            items(filteredNovDays, key = { "nov_day_${it.dayNum}" }) { day ->
                                ImportantDayCalendarRow(day = day)
                            }
                        }
                    }
                }
            }
        }
    }

    if (showCapsuleQuizDialog) {
        val quizSet = if (selectedIssue == CapsuleIssue.AUGUST_2026) SmartRevisionCatalogs.aug2026Quiz else SmartRevisionCatalogs.nov2026Quiz
        val picked = remember(selectedIssue) { mutableStateMapOf<String, Int>() }
        var submitted by remember(selectedIssue) { mutableStateOf(false) }

        AlertDialog(
            onDismissRequest = { showCapsuleQuizDialog = false },
            title = {
                Text("${selectedIssue.label} Recall Quiz (${quizSet.size} MCQs)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            },
            text = {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth().heightIn(max = 420.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(quizSet, key = { it.id }) { q ->
                        val sel = picked[q.id]
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(q.questionEn, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                            Text(q.questionHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            q.options.forEachIndexed { oIdx, opt ->
                                val bg = when {
                                    submitted && oIdx == q.correctIndex -> MaterialTheme.colorScheme.primaryContainer
                                    submitted && sel == oIdx && oIdx != q.correctIndex -> MaterialTheme.colorScheme.errorContainer
                                    sel == oIdx -> MaterialTheme.colorScheme.secondaryContainer
                                    else -> MaterialTheme.colorScheme.surfaceContainerLow
                                }
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .defaultMinSize(minHeight = 40.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(bg)
                                        .clickable(enabled = !submitted) { picked[q.id] = oIdx }
                                        .padding(horizontal = 8.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("${listOf("A", "B", "C", "D")[oIdx]}. $opt", style = MaterialTheme.typography.labelSmall)
                                }
                            }
                            if (submitted) {
                                Text("✔ ${q.explanationEn}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            }
                            HorizontalDivider()
                        }
                    }
                }
            },
            confirmButton = {
                if (!submitted) {
                    Button(onClick = {
                        submitted = true
                        var right = 0
                        quizSet.forEach { q ->
                            val p = picked[q.id]
                            if (p == q.correctIndex) right++
                            else if (p != null && featureStore != null) {
                                featureStore.recordWrongAnswer(
                                    WrongAnswerRecord(
                                        id = q.id,
                                        source = selectedIssue.label,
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
                        onShowMessage("Capsule Quiz Score: $right / ${quizSet.size}")
                    }) { Text("Grade Quiz") }
                } else {
                    TextButton(onClick = { showCapsuleQuizDialog = false }) { Text("Done") }
                }
            },
            dismissButton = {
                if (!submitted) {
                    TextButton(onClick = { showCapsuleQuizDialog = false }) { Text("Close") }
                }
            }
        )
    }
}

@Composable
private fun IssueSwitchTab(
    title: String,
    subtitle: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bg = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerLow
    val fg = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
    val subFg = if (selected) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.88f) else MaterialTheme.colorScheme.onSurfaceVariant
    val borderColor = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant

    Surface(
        shape = RoundedCornerShape(14.dp),
        color = bg,
        border = BorderStroke(1.dp, borderColor),
        modifier = modifier
            .defaultMinSize(minHeight = 48.dp)
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = fg
            )
            Text(
                subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = subFg
            )
        }
    }
}

@Composable
private fun CapsuleSectionCard(
    section: MonthlyCapsuleSection,
    isWide: Boolean,
    onSpeak: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        modifier = Modifier.fillMaxWidth().testTag("capsule_section_${section.id}")
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Bold Colored Section Header Bar (mirroring PDF pages 3, 21, 38, 46, 50, etc.)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primary)
                    .padding(horizontal = 12.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        "${section.index}. ${section.titleEn.uppercase()}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Text(
                        section.titleHi,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
                    )
                }
                IconButton(onClick = onSpeak) {
                    Icon(
                        Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = "Listen to section",
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }

            // Optional Warm Highlight Sub-Banner (like yellow banner in PDF)
            if (section.subBannerEn.isNotBlank()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f))
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        section.subBannerEn,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                    if (section.subBannerHi.isNotBlank()) {
                        Text(
                            section.subBannerHi,
                            style = MaterialTheme.typography.labelSmall,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.85f)
                        )
                    }
                }
            }

            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                // Bullets: 2-column magazine layout on tablets/wide screens, 1-column on phones
                if (section.bullets.isNotEmpty()) {
                    if (isWide && section.bullets.size >= 2) {
                        section.bullets.chunked(2).forEach { pair ->
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                                pair.forEach { b ->
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                        Text("• ${b.headingEn}", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                        Text(b.headingHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                        Text(b.bodyEn, style = MaterialTheme.typography.bodySmall)
                                        Text(b.bodyHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                                if (pair.size == 1) Spacer(Modifier.weight(1f))
                            }
                        }
                    } else {
                        section.bullets.forEach { b ->
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text("• ${b.headingEn}", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                Text(b.headingHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                Text(b.bodyEn, style = MaterialTheme.typography.bodySmall)
                                Text(b.bodyHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f))
                        }
                    }
                }

                // Crisp Bordered Data Tables (mirroring PDF tables)
                section.tables.forEach { table ->
                    CapsuleBorderedTable(table = table)
                }
            }
        }
    }
}

@Composable
private fun CapsuleBorderedTable(table: CapsuleTable) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(table.captionEn, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
        Text(table.captionHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(6.dp))
        ) {
            Column {
                // Header row
                Row(
                    modifier = Modifier.background(MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.8f))
                ) {
                    table.headers.forEachIndexed { colIdx, head ->
                        val colWidth = if (colIdx == table.headers.lastIndex && table.headers.size >= 3) 210.dp else 132.dp
                        Text(
                            head,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .width(colWidth)
                                .padding(horizontal = 8.dp, vertical = 7.dp)
                        )
                    }
                }
                // Data rows with zebra striping
                table.rows.forEachIndexed { rowIdx, row ->
                    val bg = if (rowIdx % 2 == 0) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceContainerLow
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
                    Row(modifier = Modifier.background(bg)) {
                        row.forEachIndexed { colIdx, cell ->
                            val colWidth = if (colIdx == table.headers.lastIndex && table.headers.size >= 3) 210.dp else 132.dp
                            Text(
                                cell,
                                style = MaterialTheme.typography.bodySmall,
                                color = if (colIdx == 0) Color.Unspecified else MaterialTheme.colorScheme.onSurface,
                                fontWeight = if (colIdx == 0) FontWeight.SemiBold else FontWeight.Normal,
                                modifier = Modifier
                                    .width(colWidth)
                                    .padding(horizontal = 8.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
