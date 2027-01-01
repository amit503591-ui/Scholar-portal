package com.example.ui.screens

import android.content.Intent
import android.net.Uri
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
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.ArticleSummaryHelper
import com.example.core.ArticleSummaryResult
import com.example.core.DailyNewsFetchResult
import com.example.core.DailyNewsFetcher
import com.example.core.PrintableSheetExporter
import com.example.core.ScholarFeatureStore
import com.example.core.ScholarPlusStore
import com.example.core.StudyCardImageSharer
import com.example.core.StudyHighlight
import com.example.core.TranslatorEngine
import com.example.core.WrongAnswerRecord
import com.example.core.rememberStudyAudioPlayer
import com.example.data.DailyNewsCatalog
import com.example.data.DailyNewsItem
import com.example.data.NewsCategory
import com.example.data.NewsWindow
import kotlinx.coroutines.launch
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DailyNewsScreen(
    featureStore: ScholarFeatureStore,
    plusStore: ScholarPlusStore? = null,
    isOnline: Boolean = true,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val player = rememberStudyAudioPlayer()

    val cachedLiveNews by featureStore.cachedDailyNews.collectAsStateWithLifecycle()
    val lastSyncLabel by featureStore.lastDailyNewsSyncLabel.collectAsStateWithLifecycle()
    val savedIdsFlow = plusStore?.savedNewsIds
    val savedIds by (savedIdsFlow?.collectAsStateWithLifecycle() ?: remember { mutableStateOf(emptySet()) })
    val baseline = remember { DailyNewsCatalog.baselineItems() }

    var selectedWindow by remember { mutableStateOf(NewsWindow.DAILY) }
    var selectedCategory by remember { mutableStateOf(NewsCategory.ALL) }
    var showSavedOnly by remember { mutableStateOf(false) }
    var showNewsQuiz by remember { mutableStateOf(false) }
    var summaryItem by remember { mutableStateOf<DailyNewsItem?>(null) }
    var summaryResult by remember { mutableStateOf<ArticleSummaryResult?>(null) }
    var isSummarizing by remember { mutableStateOf(false) }
    var search by remember { mutableStateOf("") }
    var isRefreshing by remember { mutableStateOf(false) }
    var statusError by remember { mutableStateOf<String?>(null) }

    val triggerFetch: () -> Unit = {
        if (!isRefreshing) {
            isRefreshing = true
            statusError = null
            scope.launch {
                when (val res = DailyNewsFetcher.fetchLatestNews()) {
                    is DailyNewsFetchResult.Success -> {
                        val label = "Synced ${res.timestampLabel} • ${res.sourcesUsed} (${res.items.size} live)"
                        featureStore.saveCachedDailyNews(res.items, label)
                        onShowMessage("Fetched ${res.items.size} latest updates from ${res.sourcesUsed}")
                    }
                    is DailyNewsFetchResult.Failed -> {
                        statusError = "Live fetch unavailable: ${res.reason}. Showing saved & curated digest."
                        onShowMessage("Offline / feed unreachable — showing saved digest")
                    }
                }
                isRefreshing = false
            }
        }
    }

    // Merge live fetched items first, then curated baseline items, deduplicating by title prefix
    val allItems = remember(cachedLiveNews, baseline) {
        val seen = mutableSetOf<String>()
        (cachedLiveNews + baseline).filter { item ->
            seen.add(item.titleEn.trim().lowercase(Locale.US).take(55))
        }
    }

    val countsByWindow = remember(allItems) {
        NewsWindow.entries.associateWith { w ->
            allItems.count { it.ageDaysHint <= w.maxAgeDays }
        }
    }

    val visibleItems = remember(allItems, selectedWindow, selectedCategory, showSavedOnly, savedIds, search) {
        val q = search.trim().lowercase(Locale.US)
        allItems.filter { item ->
            val inWindow = showSavedOnly || item.ageDaysHint <= selectedWindow.maxAgeDays
            val inCat = selectedCategory == NewsCategory.ALL || item.category == selectedCategory
            val inSaved = !showSavedOnly || item.id in savedIds
            val inQuery = q.isEmpty() ||
                item.titleEn.lowercase(Locale.US).contains(q) ||
                item.titleHi.lowercase(Locale.US).contains(q) ||
                item.summaryEn.lowercase(Locale.US).contains(q) ||
                item.summaryHi.lowercase(Locale.US).contains(q) ||
                item.keyFact.lowercase(Locale.US).contains(q)
            inWindow && inCat && inSaved && inQuery
        }.sortedWith(compareBy<DailyNewsItem> { it.ageDaysHint }.thenByDescending { it.isLiveFetched })
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Daily News & Updates", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(
                            "${selectedWindow.labelEn} • ${visibleItems.size} items • EN + हिंदी",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("daily_news_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = { showNewsQuiz = true },
                        modifier = Modifier.testTag("daily_news_quiz_btn")
                    ) {
                        Icon(Icons.Rounded.Quiz, contentDescription = "Mini-quiz from news")
                    }
                    IconButton(
                        onClick = triggerFetch,
                        enabled = !isRefreshing,
                        modifier = Modifier.testTag("daily_news_topbar_fetch_btn")
                    ) {
                        if (isRefreshing) {
                            CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                        } else {
                            Icon(Icons.Rounded.Refresh, contentDescription = "Fetch new news")
                        }
                    }
                    IconButton(
                        onClick = {
                            val entries = visibleItems.map { item ->
                                "[${item.category.labelEn} • ${item.dateLabel}] ${item.titleEn}" to buildString {
                                    appendLine(item.titleHi)
                                    appendLine(item.summaryEn)
                                    appendLine(item.summaryHi)
                                    if (item.keyFact.isNotBlank()) appendLine("Exam Fact: ${item.keyFact}")
                                    appendLine("Source: ${item.sourceName}")
                                }
                            }
                            PrintableSheetExporter.exportTwoColumnCheatSheet(
                                context,
                                "ScholarDesk_Daily_News_${selectedWindow.labelEn}",
                                "${selectedWindow.labelEn} Digest • $lastSyncLabel",
                                entries
                            ).onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
                        },
                        modifier = Modifier.testTag("daily_news_export_pdf")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Export news PDF")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            // Daily / Weekly / Monthly Window Switcher
            PrimaryTabRow(selectedTabIndex = NewsWindow.entries.indexOf(selectedWindow)) {
                NewsWindow.entries.forEach { window ->
                    val count = countsByWindow[window] ?: 0
                    Tab(
                        selected = selectedWindow == window,
                        onClick = { selectedWindow = window },
                        text = {
                            Text(
                                "${window.labelEn} ($count)",
                                maxLines = 1,
                                fontWeight = if (selectedWindow == window) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        modifier = Modifier.testTag("daily_news_window_${window.name.lowercase(Locale.US)}")
                    )
                }
            }

            // Pull-to-refresh automatically triggers live HTTPS fetch
            PullToRefreshBox(
                isRefreshing = isRefreshing,
                onRefresh = triggerFetch,
                modifier = Modifier.fillMaxSize().testTag("daily_news_pull_refresh")
            ) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().testTag("daily_news_list"),
                    contentPadding = PaddingValues(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Sync status + prominent Fetch New Content button
                    item(key = "dn_sync_banner") {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            "Awards • Postings • Schemes • Sports • Prizes",
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                        Text(
                                            lastSyncLabel,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                                        )
                                    }
                                    Spacer(Modifier.width(8.dp))
                                    Button(
                                        onClick = triggerFetch,
                                        enabled = !isRefreshing,
                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                                        modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("daily_news_fetch_btn")
                                    ) {
                                        if (isRefreshing) {
                                            CircularProgressIndicator(
                                                modifier = Modifier.size(16.dp),
                                                strokeWidth = 2.dp,
                                                color = MaterialTheme.colorScheme.onPrimary
                                            )
                                            Spacer(Modifier.width(6.dp))
                                            Text("Fetching")
                                        } else {
                                            Icon(Icons.Rounded.Sync, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(6.dp))
                                            Text("Fetch New")
                                        }
                                    }
                                }
                                Text(
                                    "Pull down anywhere on the list to auto-fetch latest PIB India & BankersAdda updates.",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.78f)
                                )
                                statusError?.let { err ->
                                    Text(
                                        err,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.error,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }
                    }

                    // Category filter chips + Saved Read-Later pack
                    item(key = "dn_cat_chips") {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilterChip(
                                selected = showSavedOnly,
                                onClick = { showSavedOnly = !showSavedOnly },
                                label = { Text("Saved (${savedIds.count { id -> allItems.any { it.id == id } }})") },
                                leadingIcon = { Icon(Icons.Rounded.Bookmark, contentDescription = null, modifier = Modifier.size(16.dp)) },
                                modifier = Modifier
                                    .defaultMinSize(minHeight = 48.dp)
                                    .testTag("daily_news_cat_saved")
                            )
                            NewsCategory.entries.forEach { cat ->
                                FilterChip(
                                    selected = selectedCategory == cat,
                                    onClick = { selectedCategory = cat },
                                    label = { Text("${cat.labelEn}") },
                                    modifier = Modifier
                                        .defaultMinSize(minHeight = 48.dp)
                                        .testTag("daily_news_cat_${cat.name.lowercase(Locale.US)}")
                                )
                            }
                        }
                    }

                    // Search box
                    item(key = "dn_search_box") {
                        OutlinedTextField(
                            value = search,
                            onValueChange = { search = it },
                            placeholder = { Text("Search awards, appointment, yojana, sports...") },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                            trailingIcon = {
                                if (search.isNotEmpty()) {
                                    IconButton(onClick = { search = "" }) {
                                        Icon(Icons.Rounded.Close, contentDescription = "Clear search")
                                    }
                                }
                            },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("daily_news_search")
                        )
                    }

                    if (visibleItems.isEmpty()) {
                        item(key = "dn_empty") {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(20.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text("No updates in this filter yet.", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(
                                        "Try switching to Weekly/Monthly, clearing search, or tapping Fetch New.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    OutlinedButton(onClick = triggerFetch, modifier = Modifier.defaultMinSize(minHeight = 48.dp)) {
                                        Text("Fetch New Content")
                                    }
                                }
                            }
                        }
                    } else {
                        items(visibleItems, key = { it.id }) { item ->
                            val isSaved = item.id in savedIds
                            DailyNewsCard(
                                item = item,
                                isSaved = isSaved,
                                onSpeak = { player.toggle("dn_${item.id}", "${item.titleEn}. ${item.summaryEn}") },
                                onSummarize = {
                                    summaryItem = item
                                    summaryResult = null
                                    isSummarizing = true
                                    scope.launch {
                                        summaryResult = ArticleSummaryHelper.summarize(
                                            title = item.titleEn,
                                            body = item.summaryEn,
                                            source = item.sourceName,
                                            isOnline = isOnline
                                        )
                                        isSummarizing = false
                                    }
                                },
                                onSaveHighlight = {
                                    val savedLater = plusStore?.toggleSavedNews(item.id) ?: true
                                    val saved = featureStore.addHighlight(
                                        StudyHighlight(
                                            id = "hl_${item.id}",
                                            sourceTag = "Daily News • ${item.category.labelEn}",
                                            titleEn = item.titleEn,
                                            textEn = item.summaryEn,
                                            textHi = item.summaryHi
                                        )
                                    )
                                    onShowMessage(if (savedLater && saved) "Saved to Read Later & Highlights" else if (savedLater) "Saved to Read Later" else "Removed from Read Later")
                                },
                                onShareCard = {
                                    StudyCardImageSharer.shareStudyCard(
                                        context = context,
                                        badge = item.category.labelEn,
                                        titleEn = item.titleEn,
                                        titleHi = item.titleHi,
                                        bodyEn = item.summaryEn,
                                        bodyHi = item.summaryHi,
                                        footerFact = item.keyFact
                                    ).onFailure { onShowMessage("Card share failed: ${it.localizedMessage}") }
                                },
                                onOpenUrl = { url ->
                                    runCatching {
                                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                                    }.onFailure { onShowMessage("Could not open link") }
                                },
                                onShare = {
                                    val shareText = "${item.titleEn}\n${item.titleHi}\n\n${item.summaryEn}\n${if (item.url.isNotBlank()) item.url else ""}"
                                    runCatching {
                                        val intent = Intent(Intent.ACTION_SEND).apply {
                                            type = "text/plain"
                                            putExtra(Intent.EXTRA_TEXT, shareText.trim())
                                        }
                                        context.startActivity(Intent.createChooser(intent, "Share News Update"))
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    if (showNewsQuiz) {
        val quizPool = remember(allItems) { allItems.take(10) }
        val picks = remember { mutableStateMapOf<Int, Int>() }
        var graded by remember { mutableStateOf(false) }
        val allCats = listOf(NewsCategory.AWARDS, NewsCategory.POSTINGS, NewsCategory.SCHEMES, NewsCategory.SPORTS)

        AlertDialog(
            onDismissRequest = { showNewsQuiz = false },
            title = { Text("Daily News Mini-Quiz (${quizPool.size} Qs)") },
            text = {
                LazyColumn(modifier = Modifier.height(340.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    quizPool.forEachIndexed { idx, news ->
                        item(key = "dnq_$idx") {
                            val opts = remember(news.id) {
                                val base = allCats.filter { it != news.category }.take(3) + news.category
                                base.sortedBy { it.ordinal }
                            }
                            val correctIdx = opts.indexOf(news.category).coerceAtLeast(0)
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("${idx + 1}. Which category fits: \"${news.titleEn.take(90)}\"?", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    opts.forEachIndexed { oIdx, cat ->
                                        FilterChip(
                                            selected = picks[idx] == oIdx,
                                            onClick = { if (!graded) picks[idx] = oIdx },
                                            label = { Text(cat.labelEn.substringBefore(" ")) }
                                        )
                                    }
                                }
                                if (graded) {
                                    val ok = picks[idx] == correctIdx
                                    Text(
                                        if (ok) "Correct! (${news.category.labelEn})" else "Ans: ${news.category.labelEn}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (ok) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                if (!graded) {
                    Button(onClick = {
                        graded = true
                        quizPool.forEachIndexed { idx, news ->
                            val opts = (allCats.filter { it != news.category }.take(3) + news.category).sortedBy { it.ordinal }
                            val cIdx = opts.indexOf(news.category).coerceAtLeast(0)
                            if (picks[idx] != cIdx) {
                                featureStore.recordWrongAnswer(
                                    WrongAnswerRecord(
                                        id = "dnq_${news.id}",
                                        source = "Daily News Quiz",
                                        questionEn = "Identify category: ${news.titleEn}",
                                        questionHi = news.titleHi,
                                        options = opts.map { it.labelEn },
                                        correctIndex = cIdx,
                                        explanationEn = news.summaryEn,
                                        explanationHi = news.summaryHi
                                    )
                                )
                            }
                        }
                    }) { Text("Check Score") }
                } else {
                    TextButton(onClick = { showNewsQuiz = false }) { Text("Done") }
                }
            },
            dismissButton = { TextButton(onClick = { showNewsQuiz = false }) { Text("Close") } }
        )
    }
    if (summaryItem != null) {
        val current = summaryItem!!
        AlertDialog(
            onDismissRequest = { summaryItem = null },
            title = { Text("5-Bullet Summary / संक्षिप्त सारांश") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.heightIn(max = 360.dp)) {
                    Text(current.titleEn, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    if (isSummarizing) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                            Text("Summarizing EN + हिंदी...", style = MaterialTheme.typography.bodySmall)
                        }
                    } else {
                        val res = summaryResult
                        if (res != null) {
                            Text("English Summary:", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            res.bulletsEn.forEach { b -> Text("• $b", style = MaterialTheme.typography.bodySmall) }
                            Spacer(Modifier.height(4.dp))
                            Text("हिंदी सारांश:", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            res.bulletsHi.forEach { b -> Text("• $b", style = MaterialTheme.typography.bodySmall) }
                            if (res.likelyMcqEn.isNotBlank()) {
                                Spacer(Modifier.height(4.dp))
                                Text("Likely Exam Q / संभावित प्रश्न:", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.tertiary)
                                Text(res.likelyMcqEn, style = MaterialTheme.typography.bodySmall)
                                if (res.likelyMcqHi.isNotBlank()) Text(res.likelyMcqHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { summaryItem = null }) { Text("Close / बंद करें") } }
        )
    }
}

@Composable
private fun DailyNewsCard(
    item: DailyNewsItem,
    isSaved: Boolean,
    onSpeak: () -> Unit,
    onSummarize: () -> Unit,
    onSaveHighlight: () -> Unit,
    onShareCard: () -> Unit,
    onOpenUrl: (String) -> Unit,
    onShare: () -> Unit
) {
    val badgeColors = when (item.category) {
        NewsCategory.AWARDS -> MaterialTheme.colorScheme.tertiaryContainer to MaterialTheme.colorScheme.onTertiaryContainer
        NewsCategory.POSTINGS -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
        NewsCategory.SCHEMES -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        NewsCategory.SPORTS -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.72f) to MaterialTheme.colorScheme.onErrorContainer
        else -> MaterialTheme.colorScheme.surfaceContainerHighest to MaterialTheme.colorScheme.onSurface
    }

    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.75f))
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(color = badgeColors.first, shape = RoundedCornerShape(8.dp)) {
                        Text(
                            item.category.labelEn,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = badgeColors.second,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    if (item.isLiveFetched) {
                        Surface(color = MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(8.dp)) {
                            Text(
                                "LIVE",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Text(item.dateLabel, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            val titleHiDisplay = remember(item.id, item.titleHi, item.titleEn) {
                item.titleHi.ifBlank { TranslatorEngine.translateOffline(item.titleEn).translatedText }
            }
            val summaryHiDisplay = remember(item.id, item.summaryHi, item.summaryEn) {
                item.summaryHi.ifBlank { TranslatorEngine.translateOffline(item.summaryEn.take(180)).translatedText }
            }

            Text(item.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            if (titleHiDisplay.isNotBlank()) {
                Text(
                    titleHiDisplay,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Medium
                )
            }

            Text(item.summaryEn, style = MaterialTheme.typography.bodySmall)
            if (summaryHiDisplay.isNotBlank()) {
                Text(
                    summaryHiDisplay,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (item.keyFact.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)
                ) {
                    Text(
                        "Exam Key / मुख्य तथ्य: ${item.keyFact}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    item.sourceName,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Row(horizontalArrangement = Arrangement.spacedBy(0.dp), verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onSummarize) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = "Summarize EN+HI", modifier = Modifier.size(19.dp))
                    }
                    IconButton(onClick = onSpeak) {
                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Read aloud", modifier = Modifier.size(19.dp))
                    }
                    IconButton(onClick = onSaveHighlight) {
                        Icon(if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder, contentDescription = "Save to Read Later", modifier = Modifier.size(19.dp))
                    }
                    IconButton(onClick = onShareCard) {
                        Icon(Icons.Rounded.Image, contentDescription = "Share as card image", modifier = Modifier.size(19.dp))
                    }
                    IconButton(onClick = onShare) {
                        Icon(Icons.Rounded.Share, contentDescription = "Share news", modifier = Modifier.size(19.dp))
                    }
                    if (item.url.isNotBlank()) {
                        IconButton(onClick = { onOpenUrl(item.url) }) {
                            Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = "Open source", modifier = Modifier.size(19.dp))
                        }
                    }
                }
            }
        }
    }
}
