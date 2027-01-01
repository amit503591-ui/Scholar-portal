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
import com.example.core.FreeJobAlertFetcher
import com.example.core.JobAlertCategory
import com.example.core.JobAlertFetchResult
import com.example.core.PrintableSheetExporter
import com.example.core.ScholarPlusStore
import com.example.core.WatchlistExamItem
import com.example.data.ai.GeminiStudyService
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FreeJobAlertScreen(
    plusStore: ScholarPlusStore,
    onOpenWatchlist: () -> Unit,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit,
    aiService: GeminiStudyService? = null,
    isOnline: Boolean = true
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val cached by plusStore.jobAlerts.collectAsStateWithLifecycle()
    val syncLabel by plusStore.jobSyncLabel.collectAsStateWithLifecycle()

    var selectedCat by remember { mutableStateOf(JobAlertCategory.ALL) }
    var selectedQualification by remember { mutableStateOf("All") }
    var search by remember { mutableStateOf("") }
    var isRefreshing by remember { mutableStateOf(false) }
    var fetchError by remember { mutableStateOf<String?>(null) }
    var isGoogleSearching by remember { mutableStateOf(false) }
    var googleSearchResult by remember { mutableStateOf<GeminiStudyService.GroundedExamSearchResult?>(null) }
    var googleSearchError by remember { mutableStateOf<String?>(null) }

    val qualificationOptions = remember {
        listOf(
            "All" to "All / सभी",
            "12th" to "12th / इंटरमीडिएट",
            "Graduate" to "Graduate / स्नातक",
            "PGDCA" to "PGDCA / कंप्यूटर",
            "BLIS" to "BLIS / पुस्तकालय"
        )
    }

    val triggerFetch: () -> Unit = {
        if (!isRefreshing) {
            isRefreshing = true
            fetchError = null
            scope.launch {
                when (val res = FreeJobAlertFetcher.fetchNotifications(selectedCat)) {
                    is JobAlertFetchResult.Success -> {
                        val merged = if (selectedCat == JobAlertCategory.ALL) {
                            res.items
                        } else {
                            (res.items + cached.filterNot { it.category == selectedCat }).distinctBy { it.id }
                        }
                        plusStore.saveJobCache(merged, "Synced ${res.timestampLabel} • ${merged.size} alerts")
                        onShowMessage("Fetched ${res.items.size} alerts from FreeJobAlert.com")
                    }
                    is JobAlertFetchResult.Failed -> {
                        fetchError = res.reason
                        onShowMessage("Offline / site blocked — showing cached alerts")
                    }
                }
                isRefreshing = false
            }
        }
    }

    val triggerGoogleSearch: () -> Unit = {
        val svc = aiService
        if (svc == null) {
            onShowMessage("Google Search grounding unavailable in this view")
        } else if (!isOnline) {
            onShowMessage("Connect to internet for Google Search live updates / इंटरनेट चालू करें")
        } else if (!isGoogleSearching) {
            isGoogleSearching = true
            googleSearchError = null
            scope.launch {
                try {
                    googleSearchResult = svc.searchCompetitiveExamAlerts(
                        categoryLabel = "${selectedCat.labelEn} (${selectedCat.labelHi})",
                        customQuery = search
                    )
                    onShowMessage("Google Search live updates ready / गूगल लाइव खोज पूर्ण")
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    googleSearchError = e.localizedMessage ?: "Google Search grounding failed"
                    onShowMessage("Google Search unavailable — try Refresh for RSS feeds")
                } finally {
                    isGoogleSearching = false
                }
            }
        }
    }

    val filtered = remember(cached, selectedCat, selectedQualification, search) {
        val q = search.trim().lowercase(Locale.US)
        cached.filter { j ->
            val inCat = selectedCat == JobAlertCategory.ALL || j.category == selectedCat
            val hay = "${j.title} ${j.qualification} ${j.board}".lowercase(Locale.US)
            val inQual = when (selectedQualification) {
                "12th" -> hay.contains("12th") || hay.contains("10+2") || hay.contains("intermediate") || hay.contains("ldc") || hay.contains("constable") || hay.contains("clerk") || hay.contains("any")
                "Graduate" -> hay.contains("graduat") || hay.contains("degree") || hay.contains("b.a") || hay.contains("b.sc") || hay.contains("b.com") || hay.contains("b.tech") || hay.contains("cgl") || hay.contains("cet") || hay.contains("ntpc") || hay.contains("any")
                "PGDCA" -> hay.contains("pgdca") || hay.contains("computer") || hay.contains("rscit") || hay.contains("rs-cit") || hay.contains("bca") || hay.contains("mca") || hay.contains("it") || hay.contains("programmer") || hay.contains("suchna") || hay.contains("data entry")
                "BLIS" -> hay.contains("blis") || hay.contains("librar") || hay.contains("mlis") || hay.contains("dlis") || hay.contains("pustak")
                else -> true
            }
            val inSearch = q.isEmpty() || j.title.lowercase(Locale.US).contains(q) || j.board.lowercase(Locale.US).contains(q) || j.qualification.lowercase(Locale.US).contains(q)
            inCat && inQual && inSearch
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("FreeJobAlert • Jobs", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("${selectedCat.labelEn} • ${filtered.size} notices", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("fja_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = onOpenWatchlist, modifier = Modifier.testTag("fja_open_watchlist")) {
                        Icon(Icons.Rounded.NotificationsActive, contentDescription = "Open Watchlist")
                    }
                    IconButton(onClick = triggerFetch, enabled = !isRefreshing, modifier = Modifier.testTag("fja_refresh_btn")) {
                        if (isRefreshing) CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                        else Icon(Icons.Rounded.Refresh, contentDescription = "Refresh jobs")
                    }
                    IconButton(
                        onClick = {
                            val entries = filtered.map { "[${it.board}] ${it.title}" to "Last Date: ${it.lastDate}\nQualification: ${it.qualification}\nLink: ${it.url}" }
                            PrintableSheetExporter.exportTwoColumnCheatSheet(
                                context, "ScholarDesk_Job_Notifications", "FreeJobAlert Digest • $syncLabel", entries
                            ).onFailure { onShowMessage("PDF export failed") }
                        },
                        modifier = Modifier.testTag("fja_export_pdf")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Export PDF")
                    }
                }
            )
        }
    ) { padding ->
        PullToRefreshBox(
            isRefreshing = isRefreshing,
            onRefresh = triggerFetch,
            modifier = Modifier.fillMaxSize().padding(padding).testTag("fja_pull_refresh")
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().testTag("fja_list"),
                contentPadding = PaddingValues(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item(key = "fja_header") {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.38f))
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Google Search Live • Jobs, Results & Admit Cards", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                Text(syncLabel, style = MaterialTheme.typography.labelSmall)
                                fetchError?.let { Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error) }
                            }
                            Spacer(Modifier.width(8.dp))
                            Button(
                                onClick = triggerFetch,
                                enabled = !isRefreshing,
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("fja_fetch_btn")
                            ) {
                                Text(if (isRefreshing) "Loading" else "Refresh")
                            }
                        }
                    }
                }

                item(key = "fja_cats") {
                    Row(
                        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        JobAlertCategory.entries.forEach { cat ->
                            FilterChip(
                                selected = selectedCat == cat,
                                onClick = { selectedCat = cat },
                                label = { Text(cat.labelEn) },
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("fja_cat_${cat.name.lowercase(Locale.US)}")
                            )
                        }
                    }
                }

                item(key = "fja_qual_chips") {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            "Eligibility Auto-Match / योग्यता अनुसार फ़िल्टर:",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            qualificationOptions.forEach { (key, label) ->
                                FilterChip(
                                    selected = selectedQualification == key,
                                    onClick = { selectedQualification = key },
                                    label = { Text(label) },
                                    modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("fja_qual_${key.lowercase(Locale.US)}")
                                )
                            }
                        }
                    }
                }

                item(key = "fja_search") {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = search,
                            onValueChange = { search = it },
                            placeholder = { Text("Search RSSB, RPSC, RRB, SSC, Admit Card, Result, Answer Key...") },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("fja_search_box")
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = triggerGoogleSearch,
                                enabled = !isGoogleSearching && aiService != null,
                                modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("fja_google_search_btn")
                            ) {
                                if (isGoogleSearching) {
                                    CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.onPrimary)
                                    Spacer(Modifier.width(6.dp))
                                    Text("Searching Google...")
                                } else {
                                    Icon(Icons.Rounded.TravelExplore, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Google Search Live")
                                }
                            }
                            OutlinedButton(
                                onClick = {
                                    val q = search.trim().ifBlank { "latest Indian govt job notification admit card result answer key ${selectedCat.labelEn}" }
                                    val uri = Uri.parse("https://www.google.com/search?q=${Uri.encode(q)}")
                                    runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, uri)) }
                                },
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("fja_open_google_web")
                            ) {
                                Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = "Open in Google", modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Web")
                            }
                        }
                    }
                }

                googleSearchError?.let { err ->
                    item(key = "fja_gsearch_err") {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.errorContainer,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Google Search error: $err",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }

                googleSearchResult?.let { gRes ->
                    item(key = "fja_gsearch_card") {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                            modifier = Modifier.fillMaxWidth().testTag("fja_gsearch_result_card")
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        "Grounded Google Search Digest / गूगल लाइव सार",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    IconButton(onClick = { googleSearchResult = null }) {
                                        Icon(Icons.Rounded.Close, contentDescription = "Dismiss search result", modifier = Modifier.size(18.dp))
                                    }
                                }
                                Text(gRes.summaryText, style = MaterialTheme.typography.bodySmall)
                                if (gRes.webSearchQueries.isNotEmpty()) {
                                    Text(
                                        "Queries: ${gRes.webSearchQueries.take(3).joinToString(" • ")}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                if (gRes.webSources.isNotEmpty()) {
                                    Text(
                                        "Verified Sources / स्रोत लिंक:",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Row(
                                        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        gRes.webSources.take(8).forEach { src ->
                                            AssistChip(
                                                onClick = {
                                                    runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(src.uri))) }
                                                },
                                                label = { Text(src.title.take(28), maxLines = 1) },
                                                leadingIcon = { Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(14.dp)) },
                                                modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                if (filtered.isEmpty()) {
                    item(key = "fja_empty") {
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
                                Text("Tap Refresh or pull down to fetch live job alerts.", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Button(onClick = triggerFetch, modifier = Modifier.defaultMinSize(minHeight = 48.dp)) {
                                    Text("Fetch FreeJobAlert.com")
                                }
                            }
                        }
                    }
                } else {
                    items(filtered, key = { it.id }) { job ->
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.72f))
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(8.dp)) {
                                        Text(
                                            "${job.board} • ${job.category.labelEn}",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                    Text(job.lastDate, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.error, fontWeight = FontWeight.SemiBold)
                                }
                                Text(job.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text("Qualification: ${job.qualification}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                    TextButton(
                                        onClick = {
                                            val added = plusStore.addToWatchlist(
                                                WatchlistExamItem(
                                                    id = "wl_${job.id}",
                                                    title = job.title,
                                                    board = job.board,
                                                    lastDate = job.lastDate,
                                                    url = job.url
                                                )
                                            )
                                            onShowMessage(if (added) "Added to Exam Watchlist" else "Already in Watchlist")
                                        },
                                        modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                                    ) {
                                        Icon(Icons.Rounded.BookmarkAdd, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text("Watchlist")
                                    }
                                    Row {
                                        IconButton(onClick = {
                                            val intent = Intent(Intent.ACTION_SEND).apply {
                                                type = "text/plain"
                                                putExtra(Intent.EXTRA_TEXT, "${job.title}\nLast Date: ${job.lastDate}\n${job.url}")
                                            }
                                            runCatching { context.startActivity(Intent.createChooser(intent, "Share Job Alert")) }
                                        }) {
                                            Icon(Icons.Rounded.Share, contentDescription = "Share", modifier = Modifier.size(20.dp))
                                        }
                                        IconButton(onClick = {
                                            runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(job.url))) }
                                        }) {
                                            Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = "Open FreeJobAlert", modifier = Modifier.size(20.dp))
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
}
