package com.example.ui.screens

import android.content.Context
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.DocumentExporter
import com.example.core.PrintableSheetExporter
import com.example.core.StudyAudioPlayer
import com.example.data.ContentLanguage
import com.example.data.MasteryCapsule
import com.example.data.StudentSuperContentCatalog
import com.example.data.SuperContentCategory
import com.example.data.ThousandCapsuleMasteryEngine

private const val PREF_MASTERY_SRS = "scholar_mastery_srs_prefs"
private const val KEY_SAVED_IDS = "saved_capsule_ids"

private fun loadSavedIds(context: Context): Set<String> =
    context.getSharedPreferences(PREF_MASTERY_SRS, Context.MODE_PRIVATE)
        .getStringSet(KEY_SAVED_IDS, emptySet())
        ?.toSet()
        ?: emptySet()

private fun saveSavedIds(context: Context, ids: Set<String>) {
    context.getSharedPreferences(PREF_MASTERY_SRS, Context.MODE_PRIVATE)
        .edit()
        .putStringSet(KEY_SAVED_IDS, ids)
        .apply()
}

@Composable
fun ThousandMasterySection(
    contentLang: ContentLanguage,
    audioPlayer: StudyAudioPlayer,
    isSpeaking: Boolean,
    activeAudioKey: String?,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val isPureHindi = contentLang == ContentLanguage.HINDI

    var subMode by rememberSaveable { mutableIntStateOf(0) } // 0=1000 Pack, 1=Super Content, 2=SRS Queue, 3=15-Min Plan
    var domainFilter by rememberSaveable { mutableStateOf("ALL") }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var superCatName by rememberSaveable { mutableStateOf("ALL") }
    var planTopic by rememberSaveable { mutableStateOf("Indian Polity / भारतीय राजव्यवस्था") }
    var savedIds by remember { mutableStateOf(loadSavedIds(context)) }
    val checkedSteps = remember { mutableStateOf(emptySet<Int>()) }

    val allCapsules = remember { ThousandCapsuleMasteryEngine.allCapsules }
    val domains = remember { ThousandCapsuleMasteryEngine.domains }

    val filteredCapsules = remember(allCapsules, domainFilter, searchQuery) {
        val q = searchQuery.trim().lowercase()
        allCapsules.filter { c ->
            val dOk = domainFilter == "ALL" || c.domain == domainFilter
            val qOk = q.isEmpty() ||
                c.titleEn.lowercase().contains(q) ||
                c.titleHi.lowercase().contains(q) ||
                c.bodyEn.lowercase().contains(q) ||
                c.bodyHi.lowercase().contains(q) ||
                c.badge.lowercase().contains(q) ||
                c.number.toString() == q
            dOk && qOk
        }
    }

    val toggleSave: (String) -> Unit = { id ->
        val next = savedIds.toMutableSet().apply { if (!add(id)) remove(id) }
        savedIds = next
        saveSavedIds(context, next)
        onShowMessage(
            if (id in next) {
                if (isPureHindi) "1-3-7 दिन पुनरावृत्ति सूची में सहेजा गया" else "Added to 1–3–7 day SRS Queue & Binder"
            } else {
                if (isPureHindi) "पुनरावृत्ति सूची से हटाया गया" else "Removed from SRS Queue"
            }
        )
    }

    val exportBinderPdf: (List<MasteryCapsule>, String) -> Unit = { list, title ->
        if (list.isEmpty()) {
            onShowMessage(if (isPureHindi) "कोई सहेजा गया कैप्सूल नहीं है" else "No capsules saved yet — tap Bookmark first")
        } else {
            val pairs = list.take(120).map { c ->
                val t = when (contentLang) {
                    ContentLanguage.HINDI -> "M${c.number} • ${c.titleHi}"
                    ContentLanguage.ENGLISH -> "M${c.number} • ${c.titleEn}"
                    ContentLanguage.BOTH -> "M${c.number} • ${c.titleEn} / ${c.titleHi}"
                }
                val b = when (contentLang) {
                    ContentLanguage.HINDI -> c.bodyHi
                    ContentLanguage.ENGLISH -> c.bodyEn
                    ContentLanguage.BOTH -> "${c.bodyEn}\n${c.bodyHi}"
                }
                t to b
            }
            PrintableSheetExporter.exportTwoColumnCheatSheet(
                context = context,
                title = title,
                subtitle = "${pairs.size} bilingual capsules (${contentLang.label})",
                entries = pairs
            ).onSuccess {
                onShowMessage(if (isPureHindi) "PDF बाइंडर तैयार है" else "Revision Binder PDF ready!")
            }.onFailure {
                onShowMessage("PDF export failed: ${it.localizedMessage}")
            }
        }
    }

    val exportTxt: (List<MasteryCapsule>, String) -> Unit = { list, title ->
        val body = list.take(1000).joinToString("\n\n") { c ->
            buildString {
                appendLine("#${c.number} [${c.domain} • ${c.badge}]")
                if (contentLang != ContentLanguage.HINDI) {
                    appendLine(c.titleEn)
                    appendLine(c.bodyEn)
                }
                if (contentLang != ContentLanguage.ENGLISH) {
                    appendLine(c.titleHi)
                    appendLine(c.bodyHi)
                }
            }
        }
        DocumentExporter.exportTextAndShare(
            context = context,
            title = title,
            subtitle = "${list.size} Mastery Capsules (${contentLang.label})",
            body = body
        ).onFailure { onShowMessage("TXT export failed: ${it.localizedMessage}") }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        // Sub-mode switcher
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val modes = listOf(
                0 to (if (isPureHindi) "1000 कैप्सूल" else "1000 Pack"),
                1 to (if (isPureHindi) "सुपर नोट्स व तालिकाएँ" else "PYQ / Viva / Tables"),
                2 to (if (isPureHindi) "पुनरावृत्ति (${savedIds.size})" else "SRS Queue (${savedIds.size})"),
                3 to (if (isPureHindi) "15-मिनट योजना" else "15-Min Plan")
            )
            items(modes, key = { it.first }) { (idx, label) ->
                FilterChip(
                    selected = subMode == idx,
                    onClick = { subMode = idx },
                    label = { Text(label) },
                    modifier = Modifier
                        .defaultMinSize(minHeight = 48.dp)
                        .testTag("mastery_mode_$idx")
                )
            }
        }

        when (subMode) {
            0 -> {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(if (isPureHindi) "1000 कैप्सूल खोजें (संविधान, CBSE, BLIS, राजस्थान)..." else "Search 1000 capsules (Article, CBSE, SQL, Mewar)...")
                    },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Rounded.Clear, contentDescription = "Clear")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .testTag("mastery_search_input")
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = domainFilter == "ALL",
                            onClick = { domainFilter = "ALL" },
                            label = { Text(if (isPureHindi) "सभी (${allCapsules.size})" else "All (${allCapsules.size})") },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                        )
                    }
                    items(domains, key = { it }) { d ->
                        FilterChip(
                            selected = domainFilter == d,
                            onClick = { domainFilter = d },
                            label = { Text(d) },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                        )
                    }
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { exportTxt(filteredCapsules, "ScholarDesk_1000_Capsules") },
                        modifier = Modifier.weight(1f).testTag("mastery_export_txt")
                    ) {
                        Icon(Icons.Rounded.Description, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("TXT (${filteredCapsules.size})", maxLines = 1)
                    }
                    Button(
                        onClick = { exportBinderPdf(filteredCapsules, "ScholarDesk_1000_Binder") },
                        modifier = Modifier.weight(1f).testTag("mastery_export_pdf")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("PDF", maxLines = 1)
                    }
                }
                LazyColumn(
                    modifier = Modifier.fillMaxSize().testTag("mastery_list"),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filteredCapsules, key = { it.id }) { cap ->
                        val isSaved = cap.id in savedIds
                        val audioKey = "mc_${cap.id}"
                        val isPlaying = isSpeaking && activeAudioKey == audioKey
                        MasteryCapsuleCard(
                            capsule = cap,
                            contentLang = contentLang,
                            isSaved = isSaved,
                            isPlaying = isPlaying,
                            onToggleSave = { toggleSave(cap.id) },
                            onToggleAudio = {
                                val speech = if (contentLang == ContentLanguage.HINDI) "${cap.titleHi}. ${cap.bodyHi}" else "${cap.titleEn}. ${cap.bodyEn}"
                                audioPlayer.toggle(audioKey, speech)
                            },
                            onCopy = {
                                val txt = "${cap.titleEn}\n${cap.titleHi}\n${cap.bodyEn}\n${cap.bodyHi}"
                                clipboard.setText(AnnotatedString(txt))
                                onShowMessage(if (isPureHindi) "क्लिपबोर्ड पर कॉपी हो गया" else "Copied!")
                            }
                        )
                    }
                }
            }

            1 -> {
                // Super Content: CBSE PYQs/Labs, RJ Budget & Schemes, VMOU/VGU Viva, One-Liners & Match Tables
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = superCatName == "ALL",
                            onClick = { superCatName = "ALL" },
                            label = { Text(if (isPureHindi) "सभी" else "All") },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                        )
                    }
                    items(SuperContentCategory.entries, key = { it.name }) { cat ->
                        FilterChip(
                            selected = superCatName == cat.name,
                            onClick = { superCatName = cat.name },
                            label = { Text(if (isPureHindi) cat.labelHi else cat.labelEn) },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                        )
                    }
                }
                val itemsShown = remember(superCatName) {
                    if (superCatName == "ALL") StudentSuperContentCatalog.allItems
                    else StudentSuperContentCatalog.allItems.filter { it.category.name == superCatName }
                }
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(itemsShown, key = { it.id }) { item ->
                        val aKey = "sc_${item.id}"
                        val isPlaying = isSpeaking && activeAudioKey == aKey
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(8.dp)) {
                                        Text(
                                            item.badge,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                    Row {
                                        IconButton(onClick = {
                                            val speech = if (isPureHindi) "${item.titleHi}. ${item.bodyHi}" else "${item.titleEn}. ${item.bodyEn}"
                                            audioPlayer.toggle(aKey, speech)
                                        }) {
                                            Icon(if (isPlaying) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Read aloud")
                                        }
                                        IconButton(onClick = {
                                            clipboard.setText(AnnotatedString("${item.titleEn}\n${item.bodyEn}\n${item.titleHi}\n${item.bodyHi}"))
                                            onShowMessage(if (isPureHindi) "कॉपी हो गया" else "Copied!")
                                        }) {
                                            Icon(Icons.Rounded.ContentCopy, contentDescription = "Copy")
                                        }
                                    }
                                }
                                if (contentLang != ContentLanguage.HINDI) {
                                    Text(item.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(item.bodyEn, style = MaterialTheme.typography.bodySmall)
                                }
                                if (contentLang != ContentLanguage.ENGLISH) {
                                    Text(item.titleHi, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.primary)
                                    Text(item.bodyHi, style = MaterialTheme.typography.bodySmall)
                                }
                                if (item.examTip.isNotBlank()) {
                                    Text("★ ${item.examTip}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.tertiary, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }

                    // Match-the-Following Tables
                    if (superCatName == "ALL" || superCatName == SuperContentCategory.ONE_LINER_TABLES.name) {
                        items(StudentSuperContentCatalog.matchTables, key = { it.id }) { table ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f)),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(
                                        if (isPureHindi) table.tableTitleHi else table.tableTitleEn,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    table.pairs.forEach { (left, right) ->
                                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            Text(left, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, modifier = Modifier.weight(0.38f))
                                            Text(right, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(0.62f))
                                        }
                                    }
                                }
                            }
                        }
                    }
                    item { Spacer(Modifier.height(24.dp)) }
                }
            }

            2 -> {
                // 1–3–7 Day SRS Revision Queue & Unified Revision Binder PDF
                val savedList = remember(allCapsules, savedIds) { allCapsules.filter { it.id in savedIds } }
                Column(modifier = Modifier.fillMaxSize()) {
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Icon(Icons.Rounded.Schedule, contentDescription = null, modifier = Modifier.size(18.dp))
                                Text(
                                    if (isPureHindi) "1-3-7 दिन पुनरावृत्ति एवं PDF बाइंडर (${savedList.size})"
                                    else "1–3–7 Day SRS Queue & Unified PDF Binder (${savedList.size})",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                if (isPureHindi) "किसी भी कैप्सूल पर बुकमार्क दबाकर सहेजें और सभी को एक PDF बाइंडर में निर्यात करें।"
                                else "Bookmark capsules from the 1000 Pack to schedule Day 1 / Day 3 / Day 7 reviews and export them into one merged PDF binder.",
                                style = MaterialTheme.typography.bodySmall
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(
                                    onClick = { exportBinderPdf(savedList, "ScholarDesk_SRS_Revision_Binder") },
                                    modifier = Modifier.weight(1f).testTag("srs_export_binder_pdf")
                                ) {
                                    Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(if (isPureHindi) "PDF बाइंडर" else "Export Binder PDF", maxLines = 1)
                                }
                                OutlinedButton(
                                    onClick = { exportTxt(savedList, "ScholarDesk_SRS_Notes") },
                                    enabled = savedList.isNotEmpty(),
                                    modifier = Modifier.weight(0.75f)
                                ) {
                                    Text("TXT", maxLines = 1)
                                }
                            }
                        }
                    }
                    if (savedList.isEmpty()) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(32.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(Icons.Rounded.BookmarkBorder, contentDescription = null, modifier = Modifier.size(48.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(Modifier.height(8.dp))
                            Text(
                                if (isPureHindi) "अभी कोई कैप्सूल सहेजा नहीं गया है। '1000 कैप्सूल' टैब से बुकमार्क करें।"
                                else "No saved capsules yet. Tap the bookmark icon on any capsule in 1000 Pack.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(savedList, key = { it.id }) { cap ->
                                val audioKey = "srs_${cap.id}"
                                val isPlaying = isSpeaking && activeAudioKey == audioKey
                                MasteryCapsuleCard(
                                    capsule = cap,
                                    contentLang = contentLang,
                                    isSaved = true,
                                    isPlaying = isPlaying,
                                    onToggleSave = { toggleSave(cap.id) },
                                    onToggleAudio = { audioPlayer.toggle(audioKey, "${cap.titleEn}. ${cap.bodyEn}") },
                                    onCopy = {
                                        clipboard.setText(AnnotatedString("${cap.titleEn}\n${cap.bodyEn}\n${cap.titleHi}\n${cap.bodyHi}"))
                                        onShowMessage("Copied!")
                                    }
                                )
                            }
                        }
                    }
                }
            }

            else -> {
                // Daily 15-Minute Weak-Topic Recovery Checklist
                val steps = remember(planTopic) { StudentSuperContentCatalog.buildDailyRecoveryPlan(planTopic) }
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        OutlinedTextField(
                            value = planTopic,
                            onValueChange = { planTopic = it },
                            label = { Text(if (isPureHindi) "कमज़ोर विषय लिखें" else "Enter Weak Topic") },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    items(steps.indices.toList(), key = { it }) { idx ->
                        val step = steps[idx]
                        val done = idx in checkedSteps.value
                        Card(
                            onClick = {
                                checkedSteps.value = checkedSteps.value.toMutableSet().apply {
                                    if (!add(idx)) remove(idx)
                                }
                            },
                            colors = CardDefaults.cardColors(
                                containerColor = if (done) MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f)
                                else MaterialTheme.colorScheme.surfaceContainerLow
                            ),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = if (done) Icons.Rounded.CheckCircle else Icons.Rounded.Schedule,
                                    contentDescription = if (done) "Completed" else "Pending",
                                    tint = if (done) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary
                                )
                                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Text(step.minuteRange, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                    Text(if (isPureHindi) step.titleHi else step.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(if (isPureHindi) step.actionHi else step.actionEn, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MasteryCapsuleCard(
    capsule: MasteryCapsule,
    contentLang: ContentLanguage,
    isSaved: Boolean,
    isPlaying: Boolean,
    onToggleSave: () -> Unit,
    onToggleAudio: () -> Unit,
    onCopy: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(6.dp)) {
                    Text(
                        "M${capsule.number} • ${capsule.badge}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                    )
                }
                Row {
                    IconButton(onClick = onToggleSave) {
                        Icon(
                            imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = if (isSaved) "Remove from SRS Queue" else "Save to SRS Queue",
                            tint = if (isSaved) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = onToggleAudio) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = if (isPlaying) "Stop" else "Listen"
                        )
                    }
                    IconButton(onClick = onCopy) {
                        Icon(Icons.Rounded.ContentCopy, contentDescription = "Copy")
                    }
                }
            }
            if (contentLang != ContentLanguage.HINDI) {
                Text(capsule.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(capsule.bodyEn, style = MaterialTheme.typography.bodySmall)
            }
            if (contentLang != ContentLanguage.ENGLISH) {
                Text(capsule.titleHi, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.primary)
                Text(capsule.bodyHi, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
