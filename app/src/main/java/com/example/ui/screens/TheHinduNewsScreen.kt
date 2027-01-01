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
import com.example.core.HinduSection
import com.example.core.PrintableSheetExporter
import com.example.core.ScholarFeatureStore
import com.example.core.ScholarPlusStore
import com.example.core.StudyCardImageSharer
import com.example.core.StudyHighlight
import com.example.core.TheHinduArticle
import com.example.core.TheHinduFetchResult
import com.example.core.TheHinduLiveFetcher
import com.example.core.TranslatorEngine
import com.example.core.rememberStudyAudioPlayer
import kotlinx.coroutines.launch
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TheHinduNewsScreen(
    featureStore: ScholarFeatureStore,
    plusStore: ScholarPlusStore,
    isOnline: Boolean = true,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val player = rememberStudyAudioPlayer()

    val cached by plusStore.hinduArticles.collectAsStateWithLifecycle()
    val syncLabel by plusStore.hinduSyncLabel.collectAsStateWithLifecycle()
    val savedIds by plusStore.savedNewsIds.collectAsStateWithLifecycle()

    var selectedSection by remember { mutableStateOf(HinduSection.ALL) }
    var showSavedOnly by remember { mutableStateOf(false) }
    var search by remember { mutableStateOf("") }
    var isRefreshing by remember { mutableStateOf(false) }
    var fetchError by remember { mutableStateOf<String?>(null) }
    var summaryArt by remember { mutableStateOf<TheHinduArticle?>(null) }
    var summaryResult by remember { mutableStateOf<ArticleSummaryResult?>(null) }
    var isSummarizing by remember { mutableStateOf(false) }

    val triggerFetch: () -> Unit = {
        if (!isRefreshing) {
            isRefreshing = true
            fetchError = null
            scope.launch {
                when (val res = TheHinduLiveFetcher.fetchSectionOrAll(selectedSection)) {
                    is TheHinduFetchResult.Success -> {
                        val merged = if (selectedSection == HinduSection.ALL) {
                            res.articles
                        } else {
                            (res.articles + cached.filterNot { it.section == selectedSection })
                        }
                        plusStore.saveHinduCache(merged, "Synced ${res.timestampLabel} • ${res.sectionsLoaded} section(s) • ${merged.size} stories")
                        onShowMessage("Fetched ${res.articles.size} stories from The Hindu")
                    }
                    is TheHinduFetchResult.Failed -> {
                        fetchError = res.reason
                        onShowMessage("Offline / feed unreachable — showing cached stories")
                    }
                }
                isRefreshing = false
            }
        }
    }

    val filtered = remember(cached, selectedSection, showSavedOnly, savedIds, search) {
        val q = search.trim().lowercase(Locale.US)
        cached.filter { a ->
            val inSec = selectedSection == HinduSection.ALL || a.section == selectedSection
            val inSaved = !showSavedOnly || a.id in savedIds
            val inSearch = q.isEmpty() || a.title.lowercase(Locale.US).contains(q) || a.summary.lowercase(Locale.US).contains(q)
            inSec && inSaved && inSearch
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("The Hindu • Sections", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("${selectedSection.labelEn} • ${filtered.size} articles", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("hindu_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = triggerFetch, enabled = !isRefreshing, modifier = Modifier.testTag("hindu_refresh_btn")) {
                        if (isRefreshing) CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                        else Icon(Icons.Rounded.Refresh, contentDescription = "Refresh The Hindu")
                    }
                    IconButton(
                        onClick = {
                            val entries = filtered.map { "[${it.section.labelEn}] ${it.title}" to "${it.dateLabel}\n${it.summary}\n${it.url}" }
                            PrintableSheetExporter.exportTwoColumnCheatSheet(
                                context,
                                "ScholarDesk_The_Hindu_${selectedSection.name}",
                                "The Hindu Section Digest • $syncLabel",
                                entries
                            ).onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
                        },
                        modifier = Modifier.testTag("hindu_export_pdf")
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
            modifier = Modifier.fillMaxSize().padding(padding).testTag("hindu_pull_refresh")
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().testTag("hindu_list"),
                contentPadding = PaddingValues(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item(key = "hindu_header") {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.58f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Live Newspaper Feeds (thehindu.com)", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                Text(syncLabel, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f))
                                fetchError?.let {
                                    Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                                }
                            }
                            Spacer(Modifier.width(8.dp))
                            Button(
                                onClick = triggerFetch,
                                enabled = !isRefreshing,
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("hindu_fetch_btn")
                            ) {
                                Text(if (isRefreshing) "Loading" else "Fetch Now")
                            }
                        }
                    }
                }

                item(key = "hindu_sections") {
                    Row(
                        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = showSavedOnly,
                            onClick = { showSavedOnly = !showSavedOnly },
                            label = { Text("Saved (${savedIds.count { id -> cached.any { it.id == id } }})") },
                            leadingIcon = { Icon(Icons.Rounded.Bookmark, contentDescription = null, modifier = Modifier.size(16.dp)) },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("hindu_filter_saved")
                        )
                        HinduSection.entries.forEach { sec ->
                            FilterChip(
                                selected = selectedSection == sec,
                                onClick = { selectedSection = sec },
                                label = { Text(sec.labelEn) },
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("hindu_sec_${sec.name.lowercase(Locale.US)}")
                            )
                        }
                    }
                }

                item(key = "hindu_search") {
                    OutlinedTextField(
                        value = search,
                        onValueChange = { search = it },
                        placeholder = { Text("Search editorial, polity, economy, sport...") },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("hindu_search_box")
                    )
                }

                if (filtered.isEmpty()) {
                    item(key = "hindu_empty") {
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
                                Text(
                                    if (showSavedOnly) "No saved stories yet." else "Tap 'Fetch Now' or pull down to load The Hindu sections.",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Button(onClick = triggerFetch, modifier = Modifier.defaultMinSize(minHeight = 48.dp)) {
                                    Text("Fetch The Hindu Live")
                                }
                            }
                        }
                    }
                } else {
                    items(filtered, key = { it.id }) { art ->
                        val isSaved = art.id in savedIds
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f))
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(8.dp)) {
                                        Text(
                                            "${art.section.labelEn} • ${art.section.labelHi}",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                    Text(art.dateLabel, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                val titleHi = remember(art.id, art.title) { TranslatorEngine.translateOffline(art.title).translatedText }
                                Text(art.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(titleHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.Medium)
                                Text(art.summary, style = MaterialTheme.typography.bodySmall)
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                                    IconButton(onClick = {
                                        summaryArt = art
                                        summaryResult = null
                                        isSummarizing = true
                                        scope.launch {
                                            summaryResult = ArticleSummaryHelper.summarize(art.title, art.summary, "The Hindu • ${art.section.labelEn}", isOnline)
                                            isSummarizing = false
                                        }
                                    }) {
                                        Icon(Icons.Rounded.AutoAwesome, contentDescription = "Summarize EN+HI", modifier = Modifier.size(20.dp))
                                    }
                                    IconButton(onClick = { player.toggle(art.id, "${art.title}. ${art.summary}") }) {
                                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Read aloud", modifier = Modifier.size(20.dp))
                                    }
                                    IconButton(onClick = {
                                        val added = plusStore.toggleSavedNews(art.id)
                                        if (added) {
                                            featureStore.addHighlight(StudyHighlight("hl_${art.id}", "The Hindu • ${art.section.labelEn}", art.title, art.summary, titleHi))
                                        }
                                        onShowMessage(if (added) "Saved to Read Later & Highlights" else "Removed from Read Later")
                                    }) {
                                        Icon(if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder, contentDescription = "Save article", modifier = Modifier.size(20.dp))
                                    }
                                    IconButton(onClick = {
                                        StudyCardImageSharer.shareStudyCard(
                                            context, "The Hindu • ${art.section.labelEn}", art.title, art.section.labelHi, art.summary, titleHi, art.dateLabel
                                        ).onFailure { onShowMessage("Share card failed: ${it.localizedMessage}") }
                                    }) {
                                        Icon(Icons.Rounded.Image, contentDescription = "Share as card", modifier = Modifier.size(20.dp))
                                    }
                                    IconButton(onClick = {
                                        runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(art.url))) }
                                    }) {
                                        Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = "Open article", modifier = Modifier.size(20.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (summaryArt != null) {
        val current = summaryArt!!
        AlertDialog(
            onDismissRequest = { summaryArt = null },
            title = { Text("5-Bullet Summary / संक्षिप्त सारांश") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.heightIn(max = 360.dp)) {
                    Text(current.title, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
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
            confirmButton = { TextButton(onClick = { summaryArt = null }) { Text("Close / बंद करें") } }
        )
    }
}
