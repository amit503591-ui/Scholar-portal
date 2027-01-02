package com.example.ui.screens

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
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CloudSync
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.CetOfflineHubStore
import com.example.core.DocumentExporter
import com.example.core.StudyAudioPlayer
import com.example.data.CetCompleteSyllabusCatalog
import com.example.data.CetQaCategory
import com.example.data.CetSyllabusModule
import com.example.data.ContentDeduplicator
import com.example.data.ContentLanguage
import com.example.data.DuplicateAuditReport
import com.example.data.ExamFactsCatalog
import com.example.data.MultiSourceContentFetcher
import com.example.data.MultiSourceSyncResult
import com.example.data.PastPapersCatalog
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CetSyllabusStudySection(
    audioPlayer: StudyAudioPlayer,
    bookmarkedIds: Set<String>,
    onToggleBookmark: (String) -> Unit,
    onPracticeCategory: (CetQaCategory?) -> Unit,
    onShowMessage: (String) -> Unit,
    hubStore: CetOfflineHubStore? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val activeSpeechKey by audioPlayer.activeKey.collectAsStateWithLifecycle()
    val savedOfflineTopics = hubStore?.savedTopics?.collectAsStateWithLifecycle()?.value ?: emptyList()

    val modules = remember { CetCompleteSyllabusCatalog.modules }
    val globalStudyLang = com.example.data.LocalStudyLanguage.current
    var contentLang by remember(globalStudyLang) { mutableStateOf(globalStudyLang) }
    var searchQuery by remember { mutableStateOf("") }
    var expandedId by remember { mutableStateOf<String?>(modules.firstOrNull()?.id) }

    // Live duplicate audit computed asynchronously off the main thread
    var audit by remember { mutableStateOf<DuplicateAuditReport?>(null) }
    LaunchedEffect(Unit) {
        audit = withContext(Dispatchers.Default) {
            runCatching {
                ContentDeduplicator.auditCatalogs(
                    topics = ExamFactsCatalog.allTopics,
                    papers = PastPapersCatalog.papers
                )
            }.getOrNull()
        }
    }

    // Live 9-source fetch & cross-deduplication state
    var isSyncing by remember { mutableStateOf(false) }
    var syncResult by remember { mutableStateOf<MultiSourceSyncResult?>(null) }

    val completedCount = remember(bookmarkedIds) {
        modules.count { it.id in bookmarkedIds }
    }

    val filtered = remember(searchQuery, modules) {
        val q = searchQuery.trim()
        if (q.isBlank()) modules
        else modules.filter { m ->
            m.subjectEn.contains(q, true) ||
                m.subjectHi.contains(q, true) ||
                m.trickEn.contains(q, true) ||
                m.trickHi.contains(q, true) ||
                m.points.any {
                    it.subTopicEn.contains(q, true) ||
                        it.subTopicHi.contains(q, true) ||
                        it.notesEn.contains(q, true) ||
                        it.notesHi.contains(q, true)
                }
        }
    }

    fun exportModulePdf(m: CetSyllabusModule) {
        val body = buildString {
            appendLine("SUBJECT #${m.number}: ${m.subjectEn}")
            appendLine("विषय: ${m.subjectHi}")
            appendLine("LEVEL: ${m.levelBadge}  |  WEIGHTAGE: ${m.weightageHint}")
            appendLine()
            appendLine("SHORT TRICK (EN): ${m.trickEn}")
            appendLine("शॉर्ट ट्रिक (HI): ${m.trickHi}")
            appendLine()
            m.points.forEachIndexed { i, p ->
                appendLine("${i + 1}. ${p.subTopicEn}  /  ${p.subTopicHi}")
                appendLine("   EN: ${p.notesEn}")
                appendLine("   हिंदी: ${p.notesHi}")
                appendLine()
            }
        }
        DocumentExporter.exportPdfAndShare(
            context = context,
            title = "CET Complete Syllabus — ${m.subjectEn}",
            subtitle = "Bilingual EN + हिंदी Revision Sheet (${m.points.size} Topics)",
            body = body
        ).onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Syllabus Overview & Completion Tracker
            item {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            "COMPLETE RSMSSB CET SYLLABUS (10+2 & GRADUATION)",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "12 Subjects • ${CetCompleteSyllabusCatalog.totalSubTopics} Complete Modules (EN + हिंदी)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            "Covers every official topic across Indian & Rajasthan History/Art/Geo/Polity/Economy, Science & Tech, Computer IT, Reasoning, Quant, General Hindi & General English — nothing skipped.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.88f)
                        )
                        LinearProgressIndicator(
                            progress = { if (modules.isNotEmpty()) completedCount.toFloat() / modules.size else 0f },
                            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp))
                        )
                        Text(
                            "Saved / Revised: $completedCount of ${modules.size} subjects",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            // Duplicate Content Check & 9-Source Live Fetch Card
            item {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.Verified, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Text(
                                "Duplicate Content Audit & 9-Source Fetcher",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                        val auditReport = audit
                        Text(
                            if (auditReport != null) {
                                "Checked ${auditReport.totalTopicsChecked} study topics (${auditReport.duplicateTopicsFound} near-duplicate titles flagged) and ${auditReport.totalQuestionsChecked} paper Qs (${auditReport.duplicateQuestionsFound} overlap flagged) using SHA-256 + Jaccard similarity."
                            } else {
                                "Running background SHA-256 + Jaccard duplicate check across study topics & past papers…"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        if (auditReport != null && auditReport.duplicateTitles.isNotEmpty()) {
                            Text(
                                "Overlaps: ${auditReport.duplicateTitles.take(3).joinToString(" • ")}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                            )
                        }
                        Button(
                            onClick = {
                                if (!isSyncing) {
                                    isSyncing = true
                                    scope.launch {
                                        val res = MultiSourceContentFetcher.fetchAllSources(
                                            existingTopics = ExamFactsCatalog.allTopics,
                                            existingPapers = PastPapersCatalog.papers
                                        )
                                        syncResult = res
                                        val savedPair = hubStore?.mergeAndSaveTopics(res.topics, ExamFactsCatalog.allTopics)
                                        isSyncing = false
                                        val added = res.topics.size + res.affairsItems.size + (res.triviaPaper?.questions?.size ?: 0)
                                        val offlineMsg = if (savedPair != null) " • ${savedPair.first} saved offline" else ""
                                        onShowMessage("Fetched from 9 sources: $added unique items, ${res.totalDuplicatesRemoved} dup removed$offlineMsg")
                                    }
                                }
                            },
                            enabled = !isSyncing,
                            modifier = Modifier.testTag("cet_fetch_9_sources_btn")
                        ) {
                            if (isSyncing) {
                                CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.onPrimary)
                            } else {
                                Icon(Icons.Rounded.CloudSync, contentDescription = null, modifier = Modifier.size(18.dp))
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (isSyncing) "Fetching & Deduplicating…" else "Fetch 9 Sources & Check Duplicates")
                        }

                        syncResult?.let { res ->
                            HorizontalDivider()
                            res.statuses.forEach { st ->
                                val tag = if (st.succeeded) "✓ +${st.addedUnique} unique (${st.duplicatesSkipped} dup skipped)" else "✕ ${st.detail.ifBlank { "Offline" }}"
                                Text(
                                    "${st.sourceName}: $tag",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (st.succeeded) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                                )
                            }
                            if (res.topics.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text("NEW UNIQUE FETCHED NOTES (${res.topics.size}):", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                res.topics.forEach { t ->
                                    Surface(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                            Text(t.topic, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                                            t.facts.take(2).forEach { f ->
                                                Text("• $f", style = MaterialTheme.typography.bodySmall)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (hubStore != null && savedOfflineTopics.isNotEmpty()) {
                            HorizontalDivider()
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    "Saved Offline Notes: ${savedOfflineTopics.size}",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                OutlinedButton(
                                    onClick = {
                                        val removed = hubStore.cleanSavedDuplicates()
                                        onShowMessage(
                                            if (removed > 0) "Cleaned $removed duplicate saved note(s)"
                                            else "All saved offline notes are unique!"
                                        )
                                    },
                                    modifier = Modifier.testTag("cet_clean_saved_dups_btn")
                                ) { Text("Clean Saved Duplicates") }
                            }
                        }
                    }
                }
            }

            // Language Chips + Search
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ContentLanguage.entries.forEach { lang ->
                            FilterChip(
                                selected = contentLang == lang,
                                onClick = { contentLang = lang },
                                label = { Text(lang.label) },
                                modifier = Modifier.testTag("cet_syl_lang_${lang.name.lowercase()}")
                            )
                        }
                    }
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Search any CET topic (1857, IGNP, Sandhi, Excel, Polity…)") },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth().testTag("cet_syl_search_input")
                    )
                }
            }

            // 12 Complete Bilingual Syllabus Cards
            items(filtered, key = { it.id }) { m ->
                val expanded = expandedId == m.id
                val saved = m.id in bookmarkedIds
                val isPlaying = isSpeaking && activeSpeechKey == m.id

                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(
                        if (expanded) 1.5.dp else 1.dp,
                        if (expanded) MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                        else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable { expandedId = if (expanded) null else m.id },
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Surface(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f), shape = RoundedCornerShape(6.dp)) {
                                        Text("#${m.number} • ${m.levelBadge}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                                    }
                                    Surface(color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.75f), shape = RoundedCornerShape(6.dp)) {
                                        Text(m.weightageHint, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onTertiaryContainer, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                                    }
                                }
                                if (contentLang != ContentLanguage.HINDI) {
                                    Text(m.subjectEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                }
                                if (contentLang != ContentLanguage.ENGLISH) {
                                    Text(
                                        m.subjectHi,
                                        style = if (contentLang == ContentLanguage.HINDI) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (contentLang == ContentLanguage.HINDI) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                            IconButton(onClick = { onToggleBookmark(m.id) }) {
                                Icon(
                                    if (saved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                    contentDescription = if (saved) "Mark incomplete" else "Mark revised & bookmark",
                                    tint = if (saved) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        // Master Short Trick
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(modifier = Modifier.padding(10.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Top) {
                                Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(18.dp))
                                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    if (contentLang != ContentLanguage.HINDI) Text(m.trickEn, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                                    if (contentLang != ContentLanguage.ENGLISH) Text(m.trickHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onTertiaryContainer)
                                }
                            }
                        }

                        // Actions Row
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            OutlinedButton(onClick = { expandedId = if (expanded) null else m.id }) {
                                Icon(if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (expanded) "Hide Notes" else "Study ${m.points.size} Topics")
                            }
                            OutlinedButton(onClick = { onPracticeCategory(m.linkedQaCategory) }) {
                                Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Practice Q&A")
                            }
                            OutlinedButton(
                                onClick = {
                                    val spoken = buildString {
                                        if (contentLang != ContentLanguage.HINDI) append("${m.subjectEn}. ${m.trickEn}. ")
                                        if (contentLang != ContentLanguage.ENGLISH) append("${m.subjectHi}. ${m.trickHi}. ")
                                        m.points.forEach { p ->
                                            if (contentLang != ContentLanguage.HINDI) append("${p.subTopicEn}: ${p.notesEn}. ")
                                            if (contentLang != ContentLanguage.ENGLISH) append("${p.subTopicHi}: ${p.notesHi}. ")
                                        }
                                    }
                                    audioPlayer.toggle(m.id, spoken)
                                }
                            ) {
                                Icon(if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (isPlaying) "Stop" else "Voice")
                            }
                            OutlinedButton(onClick = { exportModulePdf(m) }) {
                                Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("PDF")
                            }
                        }

                        AnimatedVisibility(visible = expanded) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                HorizontalDivider()
                                m.points.forEachIndexed { idx, p ->
                                    Surface(
                                        color = MaterialTheme.colorScheme.surface,
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                                                Column {
                                                    if (contentLang != ContentLanguage.HINDI) {
                                                        Text("${idx + 1}. ${p.subTopicEn}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                                                    }
                                                    if (contentLang != ContentLanguage.ENGLISH) {
                                                        Text(
                                                            "${if (contentLang == ContentLanguage.HINDI) "${idx + 1}. " else ""}${p.subTopicHi}",
                                                            style = MaterialTheme.typography.bodySmall,
                                                            fontWeight = FontWeight.SemiBold,
                                                            color = MaterialTheme.colorScheme.primary
                                                        )
                                                    }
                                                }
                                            }
                                            if (contentLang != ContentLanguage.HINDI) {
                                                Text(p.notesEn, style = MaterialTheme.typography.bodyMedium)
                                            }
                                            if (contentLang != ContentLanguage.ENGLISH) {
                                                Text(p.notesHi, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}
