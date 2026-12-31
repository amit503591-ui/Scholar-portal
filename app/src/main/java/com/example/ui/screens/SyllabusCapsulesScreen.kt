package com.example.ui.screens

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Sync
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.example.core.StudyAudioPlayer
import com.example.core.rememberStudyAudioPlayer
import com.example.data.CapsuleKind
import com.example.data.CapsuleTrack
import com.example.data.SyllabusCapsule
import com.example.data.SyllabusCapsulesCatalog
import org.json.JSONArray
import org.json.JSONObject

private enum class RegionalExamLang(
    val shortLabel: String,
    val pointersHeading: String,
    val trapHeading: String,
    val mnemonicHeading: String,
    val recallHeading: String
) {
    BOTH("EN + हिंदी", "KEY REVISION POINTERS / मुख्य बिंदु", "EXAM TRAP / सावधानी", "MNEMONIC / ट्रिक", "QUICK RECALL / त्वरित प्रश्न"),
    EN("English", "KEY REVISION POINTERS", "EXAM TRAP", "MEMORY MNEMONIC", "QUICK RECALL CHECK"),
    HI("हिंदी", "मुख्य पुनरावृत्ति बिंदु", "परीक्षा सावधानी", "याद रखने की ट्रिक", "त्वरित अभ्यास प्रश्न"),
    MR("मराठी", "मुख्य उजळणी मुद्दे (EN+MR)", "परीक्षा टीप", "स्मरण युक्ती", "जलद सराव"),
    BN("বাংলা", "মূল পুনরাবৃত্তি পয়েন্ট (EN+BN)", "পরীক্ষার সতর্কতা", "মনে রাখার কৌশল", "দ্রুত প্রশ্ন"),
    GU("ગુજરાતી", "મુખ્ય પુનરાવર્તન મુદ્દા (EN+GU)", "પરીક્ષા સાવચેતી", "યાદ રાખવાની રીત", "ઝડપી પ્રશ્ન"),
    TA("தமிழ்", "முக்கிய திருப்புதல் குறிப்புகள் (EN+TA)", "தேர்வு எச்சரிக்கை", "நினைவு குறிப்பு", "விரைவு வினா"),
    TE("తెలుగు", "ప్రధాన పునశ్చరణ అంశాలు (EN+TE)", "పరీక్ష సూచన", "గుర్తుంచుకునే ఉపాయం", "త్వరిత ప్రశ్న")
}

private const val PREF_CAPSULES = "scholar_capsules_prefs"
private const val KEY_REVISED_IDS = "revised_capsule_ids"
private const val KEY_DOWNLOADED_IDS = "downloaded_capsule_ids"

private fun loadStringSet(context: Context, key: String): Set<String> = runCatching {
    context.getSharedPreferences(PREF_CAPSULES, Context.MODE_PRIVATE)
        .getStringSet(key, emptySet())
        ?.toSet()
        ?: emptySet()
}.getOrDefault(emptySet())

private fun saveStringSet(context: Context, key: String, values: Set<String>) {
    runCatching {
        context.getSharedPreferences(PREF_CAPSULES, Context.MODE_PRIVATE)
            .edit()
            .putStringSet(key, values)
            .apply()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SyllabusCapsulesScreen(
    bookmarkedIds: Set<String> = emptySet(),
    onToggleBookmark: (String) -> Unit = {},
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit = {}
) {
    BackHandler { onBack() }
    val audioPlayer = rememberStudyAudioPlayer()
    var focusMode by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (focusMode) "Focus Reading Mode" else "Notes, Capsules & Digests",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("capsules_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = { focusMode = !focusMode },
                        modifier = Modifier.testTag("capsules_focus_toggle")
                    ) {
                        Icon(
                            if (focusMode) Icons.Rounded.Visibility else Icons.Rounded.MenuBook,
                            contentDescription = if (focusMode) "Exit low-distraction mode" else "Low-distraction mode"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        SyllabusCapsulesSection(
            allowedTracks = null,
            audioPlayer = audioPlayer,
            bookmarkedIds = bookmarkedIds,
            onToggleBookmark = onToggleBookmark,
            onShowMessage = onShowMessage,
            lowDistraction = focusMode,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SyllabusCapsulesSection(
    allowedTracks: List<CapsuleTrack>? = null,
    audioPlayer: StudyAudioPlayer,
    bookmarkedIds: Set<String> = emptySet(),
    onToggleBookmark: (String) -> Unit = {},
    onShowMessage: (String) -> Unit = {},
    lowDistraction: Boolean = false,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val activeSpeechKey by audioPlayer.activeKey.collectAsStateWithLifecycle()

    val pool = remember(allowedTracks) { SyllabusCapsulesCatalog.capsulesFor(allowedTracks) }
    val trackChoices = remember(pool) { pool.map { it.track }.distinct() }

    var selectedTrack by remember(trackChoices) {
        mutableStateOf<CapsuleTrack?>(trackChoices.singleOrNull())
    }
    var selectedKind by remember { mutableStateOf<CapsuleKind?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var lang by remember { mutableStateOf(RegionalExamLang.BOTH) }
    var quietUi by remember(lowDistraction) { mutableStateOf(lowDistraction) }
    var expandedId by remember(pool) { mutableStateOf<String?>(pool.firstOrNull()?.id) }
    var revisedIds by remember { mutableStateOf(loadStringSet(context, KEY_REVISED_IDS)) }
    var downloadedIds by remember { mutableStateOf(loadStringSet(context, KEY_DOWNLOADED_IDS)) }

    // Cross-device portable sync (JSON bundle via SAF — works across phone, tablet, desktop with ZERO sign-in)
    val syncExportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            runCatching {
                val payload = JSONObject().apply {
                    put("app", "ScholarDesk")
                    put("type", "capsules_sync_bundle")
                    put("updatedAt", System.currentTimeMillis())
                    put("revisedIds", JSONArray(revisedIds.toList()))
                    put("downloadedIds", JSONArray(downloadedIds.toList()))
                }
                context.contentResolver.openOutputStream(uri)?.use { out ->
                    out.write(payload.toString(2).toByteArray(Charsets.UTF_8))
                }
            }.onSuccess {
                onShowMessage("Sync bundle exported! Share to tablet or desktop to restore.")
            }.onFailure {
                onShowMessage("Export failed: ${it.localizedMessage}")
            }
        }
    }
    val syncImportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            runCatching {
                val text = context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() }
                    ?: error("Could not read file")
                val json = JSONObject(text)
                val revArr = json.optJSONArray("revisedIds") ?: JSONArray()
                val dlArr = json.optJSONArray("downloadedIds") ?: JSONArray()
                val mergedRev = revisedIds + (0 until revArr.length()).map { revArr.getString(it) }
                val mergedDl = downloadedIds + (0 until dlArr.length()).map { dlArr.getString(it) }
                revisedIds = mergedRev
                downloadedIds = mergedDl
                saveStringSet(context, KEY_REVISED_IDS, mergedRev)
                saveStringSet(context, KEY_DOWNLOADED_IDS, mergedDl)
            }.onSuccess {
                onShowMessage("Cross-device progress synced cleanly!")
            }.onFailure {
                onShowMessage("Invalid sync bundle: ${it.localizedMessage}")
            }
        }
    }

    val filtered = remember(pool, selectedTrack, selectedKind, searchQuery) {
        val q = searchQuery.trim()
        pool.filter { c ->
            val trackOk = selectedTrack == null || c.track == selectedTrack
            val kindOk = selectedKind == null || c.kind == selectedKind
            val qOk = q.isBlank() ||
                c.titleEn.contains(q, true) ||
                c.titleHi.contains(q, true) ||
                c.syllabusRef.contains(q, true) ||
                c.summaryEn.contains(q, true) ||
                c.keyPointersEn.any { it.contains(q, true) } ||
                c.keyPointersHi.any { it.contains(q, true) }
            trackOk && kindOk && qOk
        }
    }

    val revisedInPool = pool.count { it.id in revisedIds }
    val progress = if (pool.isNotEmpty()) revisedInPool.toFloat() / pool.size else 0f

    fun exportCapsulePdf(cap: SyllabusCapsule) {
        val body = buildString {
            appendLine("SYLLABUS: ${cap.syllabusRef}  |  ${cap.kind.label}  |  ${cap.dateLabel}")
            appendLine()
            appendLine(cap.summaryEn)
            appendLine(cap.summaryHi)
            appendLine()
            appendLine("KEY POINTERS (EN):")
            cap.keyPointersEn.forEachIndexed { i, p -> appendLine("${i + 1}. $p") }
            appendLine()
            appendLine("मुख्य बिंदु (HI):")
            cap.keyPointersHi.forEachIndexed { i, p -> appendLine("${i + 1}. $p") }
            appendLine()
            appendLine("EXAM TRAP: ${cap.examTrapsEn}")
            appendLine("सावधानी: ${cap.examTrapsHi}")
            appendLine("MNEMONIC: ${cap.mnemonicEn}")
            appendLine("ट्रिक: ${cap.mnemonicHi}")
            appendLine()
            appendLine("QUICK RECALL Q&A:")
            cap.recallQas.forEachIndexed { i, qa ->
                appendLine("Q${i + 1}. ${qa.qEn} / ${qa.qHi}")
                appendLine("   Ans: ${qa.ansEn} / ${qa.ansHi}")
            }
        }
        DocumentExporter.exportPdfAndShare(
            context = context,
            title = cap.titleEn,
            subtitle = "${cap.track.label} • ${cap.kind.label} • Offline PDF Sheet",
            body = body
        ).onSuccess {
            val next = downloadedIds + cap.id
            downloadedIds = next
            saveStringSet(context, KEY_DOWNLOADED_IDS, next)
        }.onFailure {
            onShowMessage("PDF export failed: ${it.localizedMessage}")
        }
    }

    fun exportCombinedDigestPdf(list: List<SyllabusCapsule>) {
        if (list.isEmpty()) return
        val body = list.joinToString("\n\n====================================\n\n") { cap ->
            buildString {
                appendLine("${cap.titleEn}")
                appendLine("${cap.titleHi}")
                appendLine("[${cap.track.label} • ${cap.kind.label} • ${cap.syllabusRef}]")
                appendLine()
                cap.keyPointersEn.forEach { appendLine("• $it") }
                appendLine("TRAP: ${cap.examTrapsEn}")
                appendLine("TRICK: ${cap.mnemonicEn}")
            }
        }
        DocumentExporter.exportPdfAndShare(
            context = context,
            title = "ScholarDesk Revision Digest Booklet (${list.size} Capsules)",
            subtitle = "Offline Printable Subject & Current Affairs Pack",
            body = body
        ).onSuccess {
            val next = downloadedIds + list.map { it.id }
            downloadedIds = next
            saveStringSet(context, KEY_DOWNLOADED_IDS, next)
        }.onFailure {
            onShowMessage("Digest PDF export failed: ${it.localizedMessage}")
        }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().widthIn(max = 780.dp).testTag("capsules_list"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (!quietUi) {
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                "SYLLABUS-MAPPED NOTES, CAPSULES & DIGESTS",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                "${pool.size} Concise Revision Sheets & Current Affairs Digests",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "100% offline during commutes • Downloadable PDFs • Portable sync across phone, tablet & desktop (no sign-in needed).",
                                style = MaterialTheme.typography.bodySmall
                            )
                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier.fillMaxWidth().height(6.dp)
                            )
                            Text(
                                "$revisedInPool/${pool.size} revised • ${pool.count { it.id in downloadedIds }} saved offline as PDF",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                            )
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Button(
                                    onClick = { exportCombinedDigestPdf(filtered) },
                                    modifier = Modifier.testTag("capsules_export_combined_pdf")
                                ) {
                                    Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Download Digest PDF")
                                }
                                OutlinedButton(
                                    onClick = { syncExportLauncher.launch("ScholarDesk_Capsules_Sync.json") },
                                    modifier = Modifier.testTag("capsules_sync_export")
                                ) {
                                    Icon(Icons.Rounded.Sync, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Export Sync")
                                }
                                OutlinedButton(
                                    onClick = { syncImportLauncher.launch(arrayOf("application/json", "text/plain")) },
                                    modifier = Modifier.testTag("capsules_sync_import")
                                ) {
                                    Text("Import Sync")
                                }
                                OutlinedButton(
                                    onClick = { quietUi = true },
                                    modifier = Modifier.testTag("capsules_quiet_mode")
                                ) {
                                    Text("Focus Mode")
                                }
                            }
                        }
                    }
                }
            } else {
                item {
                    OutlinedButton(
                        onClick = { quietUi = false },
                        modifier = Modifier.fillMaxWidth().testTag("capsules_exit_quiet_mode")
                    ) {
                        Text("Exit Low-Distraction Focus Mode")
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (!quietUi && trackChoices.size > 1) {
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilterChip(
                                selected = selectedTrack == null,
                                onClick = { selectedTrack = null },
                                label = { Text("All (${pool.size})") },
                                modifier = Modifier.testTag("capsules_track_all")
                            )
                            trackChoices.forEach { t ->
                                FilterChip(
                                    selected = selectedTrack == t,
                                    onClick = { selectedTrack = t },
                                    label = { Text(t.label) },
                                    modifier = Modifier.testTag("capsules_track_${t.name.lowercase()}")
                                )
                            }
                        }
                    }
                    if (!quietUi) {
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilterChip(
                                selected = selectedKind == null,
                                onClick = { selectedKind = null },
                                label = { Text("All Types") }
                            )
                            CapsuleKind.entries.forEach { k ->
                                FilterChip(
                                    selected = selectedKind == k,
                                    onClick = { selectedKind = k },
                                    label = { Text(k.label) }
                                )
                            }
                        }
                    }
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        RegionalExamLang.entries.forEach { rl ->
                            FilterChip(
                                selected = lang == rl,
                                onClick = { lang = rl },
                                label = { Text(rl.shortLabel) },
                                modifier = Modifier.testTag("capsules_lang_${rl.name.lowercase()}")
                            )
                        }
                    }
                    if (!quietUi) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("Search capsules, Articles, schemes, ISRO, PMEST, SQL…") },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth().testTag("capsules_search")
                        )
                    }
                }
            }

            items(filtered, key = { it.id }) { cap ->
                val expanded = expandedId == cap.id
                val revised = cap.id in revisedIds
                val savedPdf = cap.id in downloadedIds
                val bookmarked = cap.id in bookmarkedIds
                val isPlaying = isSpeaking && activeSpeechKey == cap.id

                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(
                        if (expanded) 1.5.dp else 1.dp,
                        if (expanded) MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                        else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)
                    ),
                    modifier = Modifier.fillMaxWidth().testTag("capsule_card_${cap.id}")
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable {
                                expandedId = if (expanded) null else cap.id
                            },
                            verticalAlignment = Alignment.Top
                        ) {
                            IconButton(
                                onClick = {
                                    val next = if (revised) revisedIds - cap.id else revisedIds + cap.id
                                    revisedIds = next
                                    saveStringSet(context, KEY_REVISED_IDS, next)
                                }
                            ) {
                                Icon(
                                    if (revised) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                    contentDescription = if (revised) "Mark unrevised" else "Mark revised",
                                    tint = if (revised) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                if (!quietUi) {
                                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(6.dp)) {
                                            Text(cap.kind.label, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp))
                                        }
                                        Surface(color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.8f), shape = RoundedCornerShape(6.dp)) {
                                            Text(cap.syllabusRef, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp))
                                        }
                                        if (savedPdf) {
                                            Icon(Icons.Rounded.CloudDone, contentDescription = "Saved offline", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                                        }
                                    }
                                }
                                if (lang != RegionalExamLang.HI) {
                                    Text(cap.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                }
                                if (lang == RegionalExamLang.HI || lang == RegionalExamLang.BOTH) {
                                    Text(
                                        cap.titleHi,
                                        style = if (lang == RegionalExamLang.HI) MaterialTheme.typography.titleSmall else MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (lang == RegionalExamLang.HI) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.primary
                                    )
                                }
                                if (lang != RegionalExamLang.HI) {
                                    Text(cap.summaryEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                } else {
                                    Text(cap.summaryHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            if (!quietUi) {
                                IconButton(onClick = { onToggleBookmark(cap.id) }) {
                                    Icon(
                                        if (bookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                        contentDescription = "Bookmark capsule"
                                    )
                                }
                            }
                        }

                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            OutlinedButton(onClick = { expandedId = if (expanded) null else cap.id }) {
                                Icon(if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (expanded) "Hide Sheet" else "Open Sheet")
                            }
                            OutlinedButton(onClick = {
                                val speech = buildString {
                                    append("${cap.titleEn}. ${cap.summaryEn}. ")
                                    cap.keyPointersEn.forEach { append("$it. ") }
                                    append("Mnemonic: ${cap.mnemonicEn}.")
                                }
                                audioPlayer.toggle(cap.id, speech)
                            }) {
                                Icon(if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (isPlaying) "Stop" else "Listen")
                            }
                            OutlinedButton(onClick = { exportCapsulePdf(cap) }) {
                                Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("PDF")
                            }
                        }

                        AnimatedVisibility(visible = expanded) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                HorizontalDivider()
                                Text(lang.pointersHeading, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                if (lang != RegionalExamLang.HI) {
                                    cap.keyPointersEn.forEach { pt ->
                                        Text("• $pt", style = MaterialTheme.typography.bodyMedium)
                                    }
                                }
                                if (lang == RegionalExamLang.HI || lang == RegionalExamLang.BOTH) {
                                    cap.keyPointersHi.forEach { pt ->
                                        Text("• $pt", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                    }
                                }
                                Surface(
                                    color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(modifier = Modifier.padding(10.dp), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.Top) {
                                        Icon(Icons.Rounded.WarningAmber, contentDescription = null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(16.dp).padding(top = 2.dp))
                                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                            Text(lang.trapHeading, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error)
                                            if (lang != RegionalExamLang.HI) Text(cap.examTrapsEn, style = MaterialTheme.typography.bodySmall)
                                            if (lang == RegionalExamLang.HI || lang == RegionalExamLang.BOTH) Text(cap.examTrapsHi, style = MaterialTheme.typography.bodySmall)
                                        }
                                    }
                                }
                                Surface(
                                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(modifier = Modifier.padding(10.dp), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.Top) {
                                        Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(16.dp).padding(top = 2.dp))
                                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                            Text(lang.mnemonicHeading, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.tertiary)
                                            if (lang != RegionalExamLang.HI) Text(cap.mnemonicEn, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                                            if (lang == RegionalExamLang.HI || lang == RegionalExamLang.BOTH) Text(cap.mnemonicHi, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                                        }
                                    }
                                }
                                if (cap.recallQas.isNotEmpty()) {
                                    Text(lang.recallHeading, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                                    cap.recallQas.forEach { qa ->
                                        Surface(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                                if (lang != RegionalExamLang.HI) Text("Q: ${qa.qEn}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                                                if (lang == RegionalExamLang.HI || lang == RegionalExamLang.BOTH) Text("प्र.: ${qa.qHi}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.primary)
                                                if (lang != RegionalExamLang.HI) Text("Ans: ${qa.ansEn}", style = MaterialTheme.typography.bodySmall)
                                                if (lang == RegionalExamLang.HI || lang == RegionalExamLang.BOTH) Text("उत्तर: ${qa.ansHi}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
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
