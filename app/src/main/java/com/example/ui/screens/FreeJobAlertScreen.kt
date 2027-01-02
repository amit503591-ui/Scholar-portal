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
    var isLiveSearching by remember { mutableStateOf(false) }
    var liveDigestText by remember { mutableStateOf<String?>(null) }
    var liveDigestSources by remember { mutableStateOf<List<Pair<String, String>>>(emptyList()) }
    var liveDigestLabel by remember { mutableStateOf("") }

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
                        plusStore.saveJobCache(merged, "Synced ${res.timestampLabel} • ${res.sourceLabel}")
                        onShowMessage("Fetched ${res.items.size} alerts from ${res.sourceLabel}")
                    }
                    is JobAlertFetchResult.Failed -> {
                        fetchError = res.reason
                        onShowMessage("Live feed unreachable — use official portals below")
                    }
                }
                isRefreshing = false
            }
        }
    }

    // Live Search WITHOUT showing raw Firebase errors: uses Direct Google News + Bing News RSS
    // first (always works, zero Firebase dependency), and never leaks App Check / Firebase issues!
    val triggerLiveSearch: () -> Unit = {
        if (!isOnline) {
            onShowMessage("Connect to internet for live job search / इंटरनेट चालू करें")
        } else if (!isLiveSearching) {
            isLiveSearching = true
            fetchError = null
            scope.launch {
                try {
                    val direct = FreeJobAlertFetcher.fetchLiveSearchDigest(selectedCat, search)
                    if (direct != null) {
                        liveDigestText = direct.summaryText
                        liveDigestLabel = direct.sourceLabel
                        liveDigestSources = direct.items.take(6).map { it.title.take(30) to it.url }
                        val merged = (direct.items + cached).distinctBy { it.id }
                        plusStore.saveJobCache(merged, "Live search • ${direct.sourceLabel}")
                        onShowMessage("Fetched ${direct.items.size} live updates from ${direct.sourceLabel}")
                    } else if (aiService != null) {
                        // Optional secondary attempt via grounded search — silently catch any Firebase error
                        runCatching {
                            aiService.searchCompetitiveExamAlerts(
                                categoryLabel = "${selectedCat.labelEn} (${selectedCat.labelHi})",
                                customQuery = search
                            )
                        }.onSuccess { gRes ->
                            liveDigestText = gRes.summaryText
                            liveDigestLabel = "Live Web Search"
                            liveDigestSources = gRes.webSources.take(8).map { it.title.take(28) to it.uri }
                            onShowMessage("Live search updates ready / लाइव खोज पूर्ण")
                        }.onFailure { err ->
                            if (err is CancellationException) throw err
                            fetchError = "Live feeds are busy right now. Tap 'Web' or open an official portal below."
                            onShowMessage("Use Web button or official portals below")
                        }
                    } else {
                        fetchError = "No matching live updates found right now. Tap 'Web' or open an official portal below."
                        onShowMessage("No live RSS hits — try Official Portals below")
                    }
                } catch (e: CancellationException) {
                    throw e
                } catch (_: Exception) {
                    fetchError = "Could not load live search right now. Use 'Web' or official portals below."
                    onShowMessage("Live search paused — use official portals")
                } finally {
                    isLiveSearching = false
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
                        Text("Live Job Alerts / नौकरी अलर्ट", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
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
                                context, "ScholarDesk_Job_Notifications", "Job Alerts Digest • $syncLabel", entries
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
                                Text("Multi-Source Live Feeds (Google News • Bing • Jagran Josh)", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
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

                // Direct verified official portal links (always work, zero Firebase dependency)
                item(key = "fja_official_portals") {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            "Official Recruitment Portals / आधिकारिक पोर्टल:",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FreeJobAlertFetcher.officialPortals.forEach { portal ->
                                AssistChip(
                                    onClick = {
                                        runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(portal.url))) }
                                    },
                                    label = { Text(portal.name, maxLines = 1) },
                                    leadingIcon = { Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(14.dp)) },
                                    modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("fja_portal_${portal.id}")
                                )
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
                                label = { Text("${cat.labelEn} / ${cat.labelHi}") },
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
                                onClick = triggerLiveSearch,
                                enabled = !isLiveSearching,
                                modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("fja_google_search_btn")
                            ) {
                                if (isLiveSearching) {
                                    CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.onPrimary)
                                    Spacer(Modifier.width(6.dp))
                                    Text("Searching Live...")
                                } else {
                                    Icon(Icons.Rounded.TravelExplore, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Live News Search")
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

                liveDigestText?.let { digest ->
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
                                        "Live Search Results • $liveDigestLabel",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    IconButton(onClick = { liveDigestText = null }) {
                                        Icon(Icons.Rounded.Close, contentDescription = "Dismiss search result", modifier = Modifier.size(18.dp))
                                    }
                                }
                                Text(digest, style = MaterialTheme.typography.bodySmall)
                                if (liveDigestSources.isNotEmpty()) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        liveDigestSources.forEach { (title, uri) ->
                                            AssistChip(
                                                onClick = {
                                                    runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(uri))) }
                                                },
                                                label = { Text(title, maxLines = 1) },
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
                                Text("Tap Refresh or Live News Search to fetch latest job alerts.", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Button(onClick = triggerFetch, modifier = Modifier.defaultMinSize(minHeight = 48.dp)) {
                                    Text("Fetch Live Alerts / अभी लाएँ")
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
                                            Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = "Open Notice", modifier = Modifier.size(20.dp))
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
