package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.PrintableSheetExporter
import com.example.core.rememberStudyAudioPlayer
import com.example.data.ConstitutionEntry
import com.example.data.ConstitutionFullFactsCatalog
import com.example.data.ContentLanguage
import com.example.data.LocalStudyLanguage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConstitutionDigestScreen(
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit = {}
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val audioPlayer = rememberStudyAudioPlayer()
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val activeAudioKey by audioPlayer.activeKey.collectAsStateWithLifecycle()

    val globalLang = LocalStudyLanguage.current
    var contentLang by remember(globalLang) { mutableStateOf(globalLang) }
    var typeFilter by rememberSaveable { mutableStateOf("ALL") }
    var search by rememberSaveable { mutableStateOf("") }

    val all = ConstitutionFullFactsCatalog.allFacts

    val categories = remember {
        listOf(
            Triple("ALL", "All", "सभी"),
            Triple("PREAMBLE", "Preamble & Making", "प्रस्तावना व निर्माण"),
            Triple("SOURCE", "Sources", "संवैधानिक स्रोत"),
            Triple("PART", "Parts (I–XXII)", "सभी 25 भाग"),
            Triple("SCHEDULE", "Schedules (12)", "12 अनुसूचियाँ"),
            Triple("ARTICLE", "Articles (1–395)", "प्रमुख अनुच्छेद"),
            Triple("AMENDMENT", "Amendments", "संशोधन (1–106)"),
            Triple("BODY", "Bodies", "संवैधानिक निकाय"),
            Triple("CASE", "SC Cases", "प्रमुख वाद")
        )
    }

    val filtered = remember(typeFilter, search) {
        val q = search.trim().lowercase()
        all.filter { e ->
            val tOk = typeFilter == "ALL" || e.type == typeFilter
            val qOk = q.isEmpty() || listOf(
                e.type, e.refLabel, e.titleEn, e.titleHi, e.detailEn, e.detailHi
            ).any { it.lowercase().contains(q) }
            tOk && qOk
        }
    }

    val isPureHindi = contentLang == ContentLanguage.HINDI
    val isEnglishOnly = contentLang == ContentLanguage.ENGLISH

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = if (isPureHindi) "भारत का पूर्ण संविधान (तथ्य कोष)" else "Full Constitution Facts",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = if (isPureHindi) {
                                "प्रस्तावना • 25 भाग • 12 अनुसूचियाँ • 1–395 अनु. • 106 संशोधन (${filtered.size})"
                            } else {
                                "25 Parts • 12 Schedules • Art. 1–395 • 106 Amendments • ${filtered.size} Facts"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            audioPlayer.stop()
                            onBack()
                        },
                        modifier = Modifier.testTag("const_digest_back")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = if (isPureHindi) "वापस जाएँ" else "Back"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            if (filtered.isEmpty()) {
                                onShowMessage(
                                    if (isPureHindi) "निर्यात हेतु कोई तथ्य नहीं मिला" else "No constitution facts to export"
                                )
                                return@IconButton
                            }
                            val pairs = filtered.map { e ->
                                val header = when (contentLang) {
                                    ContentLanguage.HINDI -> "${e.refLabel} — ${e.titleHi}"
                                    ContentLanguage.ENGLISH -> "${e.refLabel} — ${e.titleEn}"
                                    ContentLanguage.BOTH -> "${e.refLabel} — ${e.titleEn} (${e.titleHi})"
                                }
                                val body = when (contentLang) {
                                    ContentLanguage.HINDI -> e.detailHi
                                    ContentLanguage.ENGLISH -> e.detailEn
                                    ContentLanguage.BOTH -> "${e.detailEn}\n${e.detailHi}"
                                }
                                header to body
                            }
                            val result = PrintableSheetExporter.exportTwoColumnCheatSheet(
                                context = context,
                                title = "ScholarDesk_Constitution_Facts",
                                subtitle = "${pairs.size} facts (${contentLang.label}) • Filter: $typeFilter",
                                entries = pairs
                            )
                            result.onSuccess {
                                onShowMessage(
                                    if (isPureHindi) "संविधान तथ्य PDF तैयार है" else "Constitution PDF ready to print or share"
                                )
                            }.onFailure { err ->
                                onShowMessage("PDF export failed: ${err.localizedMessage ?: "error"}")
                            }
                        },
                        modifier = Modifier.testTag("const_export_pdf")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PictureAsPdf,
                            contentDescription = if (isPureHindi) "PDF निर्यात करें" else "Export PDF Facts Sheet"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Language selector row (English / शुद्ध हिंदी / Both)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 14.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ContentLanguage.entries.forEach { lang ->
                    FilterChip(
                        selected = contentLang == lang,
                        onClick = { contentLang = lang },
                        label = { Text(lang.label) },
                        modifier = Modifier
                            .defaultMinSize(minHeight = 48.dp)
                            .testTag("const_lang_${lang.name.lowercase()}")
                    )
                }
            }

            // Category Filter Chips
            LazyRow(
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.testTag("const_cats_row")
            ) {
                items(categories, key = { it.first }) { (key, labelEn, labelHi) ->
                    val label = when (contentLang) {
                        ContentLanguage.HINDI -> labelHi
                        ContentLanguage.ENGLISH -> labelEn
                        ContentLanguage.BOTH -> "$labelEn / $labelHi"
                    }
                    FilterChip(
                        selected = typeFilter == key,
                        onClick = { typeFilter = key },
                        label = { Text(label) },
                        modifier = Modifier
                            .defaultMinSize(minHeight = 48.dp)
                            .testTag("const_chip_${key.lowercase()}")
                    )
                }
            }

            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                placeholder = {
                    Text(
                        if (isPureHindi) "खोजें: अनु. 32, भाग IX, 7वीं अनुसूची, 42वाँ, केशवानंद..."
                        else "Search Art 32, 7th Schedule, 42nd, Puttaswamy, निजता..."
                    )
                },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                trailingIcon = {
                    if (search.isNotEmpty()) {
                        IconButton(onClick = { search = "" }) {
                            Icon(Icons.Rounded.Clear, contentDescription = "Clear search")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 6.dp)
                    .testTag("const_search")
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("const_list"),
                contentPadding = PaddingValues(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (typeFilter == "ALL" && search.isBlank()) {
                    item(key = "const_summary_banner") {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AccountBalance,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(28.dp)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (isPureHindi) "मूल (1950) बनाम वर्तमान संरचना" else "Original (1950) vs Present Structure",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                    Text(
                                        text = if (isPureHindi) {
                                            "1 प्रस्तावना • 25 भाग • 12 अनुसूचियाँ • 395 अनुच्छेद (~470 उपखंड) • 106 संशोधन"
                                        } else {
                                            "1 Preamble • 25 Parts • 12 Schedules • 395 Articles (~470 sub) • 106 Amendments"
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                }
                            }
                        }
                    }
                }

                if (filtered.isEmpty()) {
                    item(key = "empty_const") {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = if (isPureHindi) "कोई संवैधानिक तथ्य नहीं मिला। खोज साफ करें या अन्य श्रेणी चुनें।"
                                else "No matching constitution facts found. Clear search or switch category.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                } else {
                    items(filtered, key = { it.id }) { e ->
                        val playingThis = isSpeaking && activeAudioKey == e.id
                        ConstitutionFactCard(
                            entry = e,
                            contentLang = contentLang,
                            isPlaying = playingThis,
                            onToggleAudio = {
                                val speechText = when (contentLang) {
                                    ContentLanguage.HINDI -> "${e.titleHi}। ${e.detailHi}"
                                    ContentLanguage.ENGLISH -> "${e.refLabel}. ${e.titleEn}. ${e.detailEn}"
                                    ContentLanguage.BOTH -> "${e.titleEn}. ${e.detailEn}. ${e.titleHi}. ${e.detailHi}"
                                }
                                audioPlayer.toggle(
                                    key = e.id,
                                    text = speechText,
                                    autoDetectLanguage = true
                                )
                            },
                            onCopy = {
                                val text = when (contentLang) {
                                    ContentLanguage.HINDI -> "${e.titleHi} (${e.refLabel})\n${e.detailHi}"
                                    ContentLanguage.ENGLISH -> "${e.titleEn} (${e.refLabel})\n${e.detailEn}"
                                    ContentLanguage.BOTH -> "${e.titleEn} / ${e.titleHi} (${e.refLabel})\n${e.detailEn}\n${e.detailHi}"
                                }
                                clipboard.setText(AnnotatedString(text))
                                onShowMessage(if (isPureHindi) "तथ्य कॉपी किया गया" else "Copied fact / तथ्य कॉपी हुआ")
                            }
                        )
                    }
                }
                item(key = "const_bottom_pad") { Spacer(Modifier.height(20.dp)) }
            }
        }
    }
}

@Composable
private fun ConstitutionFactCard(
    entry: ConstitutionEntry,
    contentLang: ContentLanguage,
    isPlaying: Boolean,
    onToggleAudio: () -> Unit,
    onCopy: () -> Unit
) {
    val typeLabelHi = when (entry.type) {
        "PREAMBLE" -> "प्रस्तावना"
        "SOURCE" -> "स्रोत"
        "PART" -> "भाग"
        "SCHEDULE" -> "अनुसूची"
        "ARTICLE" -> "अनुच्छेद"
        "AMENDMENT" -> "संशोधन"
        "BODY" -> "निकाय"
        "CASE" -> "प्रमुख वाद"
        else -> entry.type
    }
    val chipLabel = if (contentLang == ContentLanguage.HINDI) "$typeLabelHi • ${entry.refLabel}" else "${entry.type} • ${entry.refLabel}"

    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                AssistChip(
                    onClick = {},
                    label = { Text(chipLabel, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                    modifier = Modifier.weight(1f, fill = false)
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onToggleAudio) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = if (isPlaying) "Stop" else "Listen / सुनें",
                            tint = if (isPlaying) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(onClick = onCopy) {
                        Icon(
                            imageVector = Icons.Rounded.ContentCopy,
                            contentDescription = "Copy / कॉपी",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            when (contentLang) {
                ContentLanguage.HINDI -> {
                    Text(
                        text = entry.titleHi,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = entry.detailHi,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                ContentLanguage.ENGLISH -> {
                    Text(
                        text = entry.titleEn,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = entry.detailEn,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                ContentLanguage.BOTH -> {
                    Text(
                        text = entry.titleEn,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = entry.titleHi,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = entry.detailEn,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                    Text(
                        text = entry.detailHi,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
