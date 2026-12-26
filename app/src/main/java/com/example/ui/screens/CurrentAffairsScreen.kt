package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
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
import com.example.data.CurrentAffairsOneLiner
import com.example.data.CurrentAffairsOneLinerCatalog
import com.example.data.OneLinerPeriod
import com.example.ui.components.ConnectivityPill
import com.example.ui.viewmodel.ToolStatus
import com.example.ui.viewmodel.ToolsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurrentAffairsScreen(
    viewModel: ToolsViewModel,
    isOnline: Boolean,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit,
    bookmarkedIds: Set<String> = emptySet(),
    onToggleBookmark: (String) -> Unit = {},
    hindiMode: Boolean = false,
    onToggleHindi: () -> Unit = {},
    onOpenReadingMode: () -> Unit = {}
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val audioPlayer = rememberStudyAudioPlayer()
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val activeAudioKey by audioPlayer.activeKey.collectAsStateWithLifecycle()

    val digests by viewModel.currentAffairs.collectAsStateWithLifecycle()
    val status by viewModel.status.collectAsStateWithLifecycle()
    val isRefreshing by viewModel.isRefreshingSources.collectAsStateWithLifecycle()
    val sourceStatuses by viewModel.sourceStatuses.collectAsStateWithLifecycle()

    var activeMainTab by remember { mutableIntStateOf(0) } // 0 = One-Liners, 1 = Briefings
    var selectedPeriod by remember { mutableStateOf(OneLinerPeriod.DAILY) }
    var selectedMonth by remember { mutableStateOf(CurrentAffairsOneLinerCatalog.months.first()) }
    var showAllAnswers by remember { mutableStateOf(true) }
    val revealedMap = remember { mutableStateMapOf<String, Boolean>() }

    var focus by remember { mutableStateOf("UPSC / State PSC") }
    val focusOptions = listOf("UPSC / State PSC", "SSC & Railways", "Banking & RBI", "Defence & Global")

    // Merge saved live digest items into Daily one-liners automatically!
    val liveDailyItems = remember(digests) {
        digests.take(3).flatMap { entity ->
            val decoded = viewModel.decodeCurrentAffairs(entity)
            decoded.items.take(4).mapIndexed { idx, it ->
                CurrentAffairsOneLiner(
                    id = "live_${entity.id}_$idx",
                    period = OneLinerPeriod.DAILY,
                    monthKey = CurrentAffairsOneLinerCatalog.months.first(),
                    dateLabel = entity.dateKey,
                    category = it.category,
                    question = "${it.headline} — Key exam fact?",
                    answer = it.keyPoints.ifBlank { it.examTakeaway },
                    hindiHint = ""
                )
            }
        }
    }

    val displayedOneLiners = remember(selectedPeriod, selectedMonth, liveDailyItems) {
        val base = CurrentAffairsOneLinerCatalog.forPeriod(
            period = selectedPeriod,
            monthFilter = if (selectedPeriod == OneLinerPeriod.MONTHLY) selectedMonth else null
        )
        if (selectedPeriod == OneLinerPeriod.DAILY) liveDailyItems + base else base
    }

    fun exportMonthlyPdf(month: String) {
        val compiled = CurrentAffairsOneLinerCatalog.forPeriod(OneLinerPeriod.MONTHLY, month)
        val body = buildString {
            appendLine("SCHOLARDESK MONTHLY CURRENT AFFAIRS ONE-LINER COMPENDIUM")
            appendLine("Month: $month  |  Total Q&A: ${compiled.size}")
            appendLine()
            compiled.forEachIndexed { idx, item ->
                appendLine("Q${idx + 1}. [${item.category} • ${item.dateLabel}] ${item.question}")
                appendLine("Ans: ${item.answer}")
                if (hindiMode && item.hindiHint.isNotBlank()) {
                    appendLine("हिंदी: ${item.hindiHint}")
                }
                appendLine()
            }
        }
        DocumentExporter.exportPdfAndShare(
            context = context,
            title = "Current Affairs One-Liners — $month",
            subtitle = "Daily, Weekly & Monthly Revision Bank (${compiled.size} Q&As)",
            body = body
        ).onFailure { onShowMessage("Monthly PDF export failed: ${it.localizedMessage}") }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(modifier = Modifier.fillMaxSize().widthIn(max = 760.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    IconButton(onClick = { audioPlayer.stop(); onBack() }) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                    Column {
                        Text("Daily Affairs & One-Liners", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Daily • Weekly • Monthly PDF", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                IconButton(onClick = onOpenReadingMode, modifier = Modifier.testTag("affairs_open_reading_mode")) {
                    Icon(
                        Icons.Rounded.MenuBook,
                        contentDescription = "Open in Reading Mode",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = onToggleHindi, modifier = Modifier.testTag("affairs_toggle_hindi")) {
                    Icon(
                        Icons.Rounded.Translate,
                        contentDescription = "Toggle Hindi hints",
                        tint = if (hindiMode) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                ConnectivityPill(isOnline = isOnline, modifier = Modifier.padding(end = 10.dp))
            }

            PrimaryTabRow(selectedTabIndex = activeMainTab) {
                Tab(
                    selected = activeMainTab == 0,
                    onClick = { activeMainTab = 0 },
                    modifier = Modifier.testTag("affairs_tab_oneliners"),
                    text = { Text("One-Liners Q&A", fontWeight = FontWeight.Bold) }
                )
                Tab(
                    selected = activeMainTab == 1,
                    onClick = { activeMainTab = 1 },
                    modifier = Modifier.testTag("affairs_tab_digests"),
                    text = { Text("Full Digests (${digests.size})", fontWeight = FontWeight.Bold) }
                )
            }

            PullToRefreshBox(
                isRefreshing = isRefreshing,
                onRefresh = { viewModel.refreshFromMultipleSources(isOnline) },
                modifier = Modifier.weight(1f)
            ) {
                if (activeMainTab == 0) {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    OneLinerPeriod.entries.forEach { period ->
                                        FilterChip(
                                            selected = selectedPeriod == period,
                                            onClick = { selectedPeriod = period },
                                            label = { Text(period.label, fontWeight = FontWeight.SemiBold) },
                                            modifier = Modifier.testTag("oneliner_period_${period.name.lowercase()}")
                                        )
                                    }
                                    Spacer(modifier = Modifier.weight(1f))
                                    IconButton(onClick = { showAllAnswers = !showAllAnswers }) {
                                        Icon(
                                            if (showAllAnswers) Icons.Rounded.Visibility else Icons.Rounded.VisibilityOff,
                                            contentDescription = "Toggle all answers"
                                        )
                                    }
                                }

                                if (selectedPeriod == OneLinerPeriod.MONTHLY) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        CurrentAffairsOneLinerCatalog.months.forEach { m ->
                                            FilterChip(
                                                selected = selectedMonth == m,
                                                onClick = { selectedMonth = m },
                                                label = { Text(m) }
                                            )
                                        }
                                    }
                                }

                                // Always-available Monthly PDF Download Card
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                "Monthly Current Affairs PDF",
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                "Download all ${selectedMonth} Q&A one-liners for offline printing & revision.",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Button(
                                            onClick = { exportMonthlyPdf(selectedMonth) },
                                            modifier = Modifier.testTag("download_monthly_pdf_btn")
                                        ) {
                                            Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(5.dp))
                                            Text("PDF")
                                        }
                                    }
                                }
                            }
                        }

                        items(displayedOneLiners, key = { it.id }) { item ->
                            val isSaved = bookmarkedIds.contains(item.id)
                            val showAns = showAllAnswers || (revealedMap[item.id] == true)
                            val speakKey = "ol_${item.id}"
                            val speaking = isSpeaking && activeAudioKey == speakKey

                            Surface(
                                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable { revealedMap[item.id] = !showAns }
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                                            shape = RoundedCornerShape(6.dp)
                                        ) {
                                            Text(
                                                "${item.category} • ${item.dateLabel}",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                            )
                                        }
                                        Spacer(modifier = Modifier.weight(1f))
                                        IconButton(onClick = {
                                            audioPlayer.toggle(speakKey, "${item.question}. Answer: ${item.answer}")
                                        }) {
                                            Icon(
                                                if (speaking) Icons.Rounded.Stop else Icons.Rounded.VolumeUp,
                                                contentDescription = "Listen",
                                                modifier = Modifier.size(18.dp),
                                                tint = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                        IconButton(onClick = { onToggleBookmark(item.id) }) {
                                            Icon(
                                                if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                                contentDescription = if (isSaved) "Remove bookmark" else "Bookmark one-liner",
                                                modifier = Modifier.size(18.dp),
                                                tint = if (isSaved) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                    Text(
                                        item.question,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                    if (showAns) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                                            shape = RoundedCornerShape(10.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                                Text(
                                                    "Ans: ${item.answer}",
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                if (hindiMode && item.hindiHint.isNotBlank()) {
                                                    Text(
                                                        "हिंदी: ${item.hindiHint}",
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = MaterialTheme.colorScheme.primary
                                                    )
                                                }
                                            }
                                        }
                                    } else {
                                        Text(
                                            "Tap card to reveal answer",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                        item { Spacer(modifier = Modifier.height(20.dp)) }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        item {
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                                shape = RoundedCornerShape(20.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Text("Generate Today's Exam Briefing", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        focusOptions.take(2).forEach { opt ->
                                            FilterChip(selected = focus == opt, onClick = { focus = opt }, label = { Text(opt) }, modifier = Modifier.weight(1f))
                                        }
                                    }
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        focusOptions.drop(2).forEach { opt ->
                                            FilterChip(selected = focus == opt, onClick = { focus = opt }, label = { Text(opt) }, modifier = Modifier.weight(1f))
                                        }
                                    }
                                    if (status is ToolStatus.Error) {
                                        Text(
                                            (status as ToolStatus.Error).message,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.error
                                        )
                                    }
                                    Button(
                                        onClick = { viewModel.generateCurrentAffairs(focus, isOnline) },
                                        enabled = status !is ToolStatus.Loading,
                                        shape = RoundedCornerShape(14.dp),
                                        modifier = Modifier.fillMaxWidth().testTag("generate_affairs_button")
                                    ) {
                                        if (status is ToolStatus.Loading) {
                                            CircularProgressIndicator(modifier = Modifier.size(18.dp), color = MaterialTheme.colorScheme.onPrimary, strokeWidth = 2.dp)
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text((status as ToolStatus.Loading).label)
                                        } else {
                                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(if (isOnline) "Create Offline Digest" else "Reconnect for New Digest")
                                        }
                                    }
                                    OutlinedButton(
                                        onClick = { viewModel.refreshFromMultipleSources(isOnline) },
                                        enabled = !isRefreshing,
                                        shape = RoundedCornerShape(14.dp),
                                        modifier = Modifier.fillMaxWidth().testTag("fetch_multi_source_button")
                                    ) {
                                        Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text("Fetch Live Multi-Source Feeds (No API Key)")
                                    }
                                    if (sourceStatuses.isNotEmpty()) {
                                        Text(
                                            sourceStatuses.joinToString(" • ") { s ->
                                                if (s.succeeded) "${s.sourceName}: +${s.addedUnique} (${s.duplicatesSkipped} dup skipped)"
                                                else "${s.sourceName}: offline"
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }

                        if (digests.isEmpty()) {
                            item {
                                Text(
                                    "No briefings saved yet. Pull down or tap 'Fetch Live Multi-Source Feeds' above.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(vertical = 24.dp)
                                )
                            }
                        } else {
                            items(digests, key = { it.id }) { entity ->
                                val decoded = remember(entity.itemsJson) { viewModel.decodeCurrentAffairs(entity) }
                                val speakKey = "affair_${entity.id}"
                                val speakingThis = isSpeaking && activeAudioKey == speakKey
                                val plainBody = remember(decoded) {
                                    buildString {
                                        if (decoded.overview.isNotBlank()) appendLine(decoded.overview).appendLine()
                                        decoded.items.forEachIndexed { idx, item ->
                                            appendLine("${idx + 1}. [${item.category}] ${item.headline}")
                                            appendLine(item.keyPoints)
                                            if (item.examTakeaway.isNotBlank()) appendLine("Exam Angle: ${item.examTakeaway}")
                                            appendLine()
                                        }
                                    }
                                }

                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                                    shape = RoundedCornerShape(20.dp),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                        Row(verticalAlignment = Alignment.Top) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text("${entity.dateKey} • ${entity.examFocus}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                                Text(decoded.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                            }
                                            IconButton(onClick = { audioPlayer.toggle(speakKey, plainBody) }) {
                                                Icon(
                                                    if (speakingThis) Icons.Rounded.Stop else Icons.Rounded.VolumeUp,
                                                    contentDescription = if (speakingThis) "Stop reading" else "Listen aloud",
                                                    tint = MaterialTheme.colorScheme.primary
                                                )
                                            }
                                            IconButton(onClick = { viewModel.deleteCurrentAffairs(entity.id) }) {
                                                Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete digest")
                                            }
                                        }
                                        if (decoded.overview.isNotBlank()) {
                                            Text(decoded.overview, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                        decoded.items.forEach { item ->
                                            Surface(
                                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                                shape = RoundedCornerShape(12.dp),
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                                    Text(item.category, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.SemiBold)
                                                    Text(item.headline, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                                    Text(item.keyPoints, style = MaterialTheme.typography.bodySmall)
                                                    if (item.examTakeaway.isNotBlank()) {
                                                        Text("Exam angle: ${item.examTakeaway}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.tertiary)
                                                    }
                                                }
                                            }
                                        }
                                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            OutlinedButton(onClick = {
                                                DocumentExporter.exportPdfAndShare(context, decoded.title, "${entity.dateKey} • ${entity.examFocus}", plainBody)
                                                    .onFailure { onShowMessage("Export failed: ${it.localizedMessage}") }
                                            }) {
                                                Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                                                Spacer(modifier = Modifier.width(5.dp))
                                                Text("Export PDF")
                                            }
                                            TextButton(onClick = {
                                                DocumentExporter.exportDocxAndShare(context, decoded.title, "${entity.dateKey} • ${entity.examFocus}", plainBody)
                                                    .onFailure { onShowMessage("Export failed: ${it.localizedMessage}") }
                                            }) {
                                                Text("DOCX")
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        item { Spacer(modifier = Modifier.height(20.dp)) }
                    }
                }
            }
        }
    }
}
