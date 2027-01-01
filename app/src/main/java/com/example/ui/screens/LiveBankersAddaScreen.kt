package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.BankersAddaLiveFetcher
import com.example.core.LiveCaArticle
import com.example.core.LiveCaFetchResult
import com.example.core.PrintableSheetExporter
import com.example.core.ScholarFeatureStore
import com.example.core.StudyHighlight
import com.example.core.rememberStudyAudioPlayer
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LiveBankersAddaScreen(
    featureStore: ScholarFeatureStore,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val player = rememberStudyAudioPlayer()
    val scope = rememberCoroutineScope()

    val cachedArticles by featureStore.cachedLiveCa.collectAsStateWithLifecycle()
    val lastSyncLabel by featureStore.lastCaSyncLabel.collectAsStateWithLifecycle()

    var isRefreshing by remember { mutableStateOf(false) }
    var statusText by remember { mutableStateOf(if (cachedArticles.isNotEmpty()) "Offline cache ready • Tap Refresh for live updates" else "Tap Refresh to fetch latest updates") }
    var search by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }

    fun refreshFeed() {
        if (isRefreshing) return
        scope.launch {
            isRefreshing = true
            statusText = "Fetching live feed from bankersadda.com/current-affairs/..."
            when (val res = BankersAddaLiveFetcher.fetchLatest()) {
                is LiveCaFetchResult.Success -> {
                    featureStore.saveCachedLiveCa(res.articles, res.timestampLabel)
                    statusText = "${res.sourceLabel} • ${res.articles.size} updates"
                    onShowMessage("Refreshed ${res.articles.size} live updates")
                }
                is LiveCaFetchResult.Failed -> {
                    statusText = if (cachedArticles.isNotEmpty()) {
                        "Offline fallback (${cachedArticles.size} cached) • ${res.reason}"
                    } else {
                        "Unable to reach source: ${res.reason}"
                    }
                    onShowMessage("Refresh failed — showing saved cache if available")
                }
            }
            isRefreshing = false
        }
    }

    // Auto-fetch once on open if cache is empty
    LaunchedEffect(Unit) {
        if (cachedArticles.isEmpty()) refreshFeed()
    }

    val categories = remember(cachedArticles) {
        listOf("All") + cachedArticles.map { it.category }.distinct().sorted()
    }

    val displayed = remember(cachedArticles, search, selectedCategory) {
        val q = search.trim().lowercase()
        cachedArticles.filter { a ->
            val catOk = selectedCategory == "All" || a.category == selectedCategory
            val qOk = q.isEmpty() || a.title.lowercase().contains(q) || a.summary.lowercase().contains(q) || a.dateLabel.lowercase().contains(q)
            catOk && qOk
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Live Current Affairs", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(
                            "bankersadda.com/current-affairs/",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("live_ca_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            if (displayed.isEmpty()) {
                                onShowMessage("No articles to export yet")
                            } else {
                                val entries = displayed.map { a ->
                                    "${a.title} (${a.dateLabel})" to "${a.category}\n${a.summary}\nSource: ${a.url}"
                                }
                                PrintableSheetExporter.exportTwoColumnCheatSheet(
                                    context,
                                    "ScholarDesk_Live_Current_Affairs",
                                    "Fetched from bankersadda.com • $lastSyncLabel",
                                    entries
                                ).onFailure { onShowMessage("Export failed: ${it.localizedMessage}") }
                            }
                        },
                        modifier = Modifier.testTag("live_ca_export_pdf")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Export PDF")
                    }
                    IconButton(
                        onClick = { refreshFeed() },
                        enabled = !isRefreshing,
                        modifier = Modifier.testTag("live_ca_refresh_btn")
                    ) {
                        if (isRefreshing) {
                            CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                        } else {
                            Icon(Icons.Rounded.Refresh, contentDescription = "Refresh current affairs")
                        }
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).testTag("live_ca_list"),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Sync Status + Explicit Refresh Button Banner
            item(key = "sync_banner") {
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f))
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(statusText, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                Text(
                                    "Last synced: $lastSyncLabel  |  अंतिम अपडेट",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                                )
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { refreshFeed() },
                                enabled = !isRefreshing,
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("live_ca_banner_refresh_btn")
                            ) {
                                Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (isRefreshing) "Refreshing..." else "Refresh Now")
                            }
                            OutlinedButton(
                                onClick = {
                                    runCatching {
                                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(BankersAddaLiveFetcher.SOURCE_PAGE_URL)))
                                    }.onFailure { onShowMessage("No browser found") }
                                },
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                            ) {
                                Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Open Web")
                            }
                        }
                    }
                }
            }

            // Search + Category Filter Chips
            item(key = "filter_bar") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = search,
                        onValueChange = { search = it },
                        placeholder = { Text("Search live headlines, RBI, quiz, awards...") },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("live_ca_search")
                    )
                    if (categories.size > 1) {
                        Row(
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            categories.forEach { cat ->
                                FilterChip(
                                    selected = selectedCategory == cat,
                                    onClick = { selectedCategory = cat },
                                    label = { Text(cat) },
                                    modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                                )
                            }
                        }
                    }
                }
            }

            if (displayed.isEmpty()) {
                item(key = "empty_state") {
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
                            Icon(Icons.Rounded.CloudOff, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                if (isRefreshing) "Loading live current affairs..." else "No cached articles yet — tap Refresh Now when online.",
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Text(
                                "इंटरनेट चालू होने पर 'Refresh Now' दबाएँ या ऑफ़लाइन मासिक कैप्सूल पढ़ें।",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(displayed, key = { it.id }) { article ->
                    LiveCaArticleCard(
                        article = article,
                        onSpeak = { player.toggle(article.id, "${article.title}. ${article.summary}") },
                        onHighlight = {
                            val ok = featureStore.addHighlight(
                                StudyHighlight(
                                    id = "hl_${article.id}",
                                    sourceTag = "Live CA • ${article.dateLabel}",
                                    titleEn = article.title,
                                    textEn = article.summary,
                                    textHi = ""
                                )
                            )
                            onShowMessage(if (ok) "Saved to My Highlights" else "Already highlighted")
                        },
                        onOpen = {
                            runCatching {
                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(article.url)))
                            }.onFailure { onShowMessage("Unable to open article link") }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun LiveCaArticleCard(
    article: LiveCaArticle,
    onSpeak: () -> Unit,
    onHighlight: () -> Unit,
    onOpen: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        modifier = Modifier.fillMaxWidth().testTag("live_ca_card_${article.id}")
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
                        article.category,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                    )
                }
                Text(
                    article.dateLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(article.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Text(article.summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onSpeak) {
                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Listen article")
                }
                IconButton(onClick = onHighlight) {
                    Icon(Icons.Rounded.BookmarkAdd, contentDescription = "Highlight article")
                }
                TextButton(
                    onClick = onOpen,
                    modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                ) {
                    Text("Open Source")
                    Spacer(Modifier.width(4.dp))
                    Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}
