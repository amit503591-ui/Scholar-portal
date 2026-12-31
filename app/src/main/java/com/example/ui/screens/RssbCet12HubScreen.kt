package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.TableChart
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.core.CetOfflineHubStore
import com.example.core.DocumentExporter
import com.example.core.rememberStudyAudioPlayer
import com.example.data.Cet12ClusterPack
import com.example.data.CetQaBilingualHelper
import com.example.data.CetQaCategory
import com.example.data.ContentLanguage
import com.example.data.RssbCet12PdfCatalog
import com.example.data.RssbCetGradPdfCatalog

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun RssbCet12HubScreen(
    bookmarkedIds: Set<String> = emptySet(),
    onToggleBookmark: (String) -> Unit = {},
    onOpenReadingMode: (Boolean, String?) -> Unit = { _, _ -> },
    onOpenOmrScanner: (() -> Unit)? = null,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit = {}
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val audioPlayer = rememberStudyAudioPlayer()
    val hubStore = remember(context) { CetOfflineHubStore(context.applicationContext) }
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val activeSpeechKey by audioPlayer.activeKey.collectAsStateWithLifecycle()

    // 0=Syllabus, 1=RSSB Exams(13), 2=10+2(96), 3=Grad(80), 4=6000+Q&A, 5=150Q Mock, 6=Maps, 7=Speed&Queue, 8=VGU PGDCA
    var selectedLevelTab by remember { mutableIntStateOf(0) }
    var bankJumpCategory by remember { mutableStateOf<CetQaCategory?>(null) }
    var showPaperBuilder by remember { mutableStateOf(false) }
    var showCommuteAudio by remember { mutableStateOf(false) }
    var showAiHelper by remember { mutableStateOf(false) }
    val isGrad = selectedLevelTab == 3
    val allClusters = remember(isGrad) {
        if (isGrad) RssbCetGradPdfCatalog.clusters else RssbCet12PdfCatalog.clusters
    }
    val activeWeightage = remember(isGrad) {
        if (isGrad) RssbCetGradPdfCatalog.weightageRows else RssbCet12PdfCatalog.weightageRows
    }
    var searchQuery by remember { mutableStateOf("") }
    var contentLang by remember { mutableStateOf(ContentLanguage.BOTH) }
    var showWeightage by remember { mutableStateOf(true) }
    var expandedId by remember(isGrad) { mutableStateOf<String?>(allClusters.firstOrNull()?.id) }

    val filtered = remember(searchQuery, allClusters) {
        val q = searchQuery.trim()
        allClusters.filter { c ->
            q.isBlank() ||
                c.title.contains(q, true) ||
                c.hindiTitle.contains(q, true) ||
                c.subjectArea.contains(q, true) ||
                c.recurringPattern.contains(q, true) ||
                c.keyFacts.any { it.contains(q, true) } ||
                c.questions.any { it.question.contains(q, true) || it.solution.contains(q, true) }
        }
    }

    val totalQuestions = remember(allClusters) { allClusters.sumOf { it.questions.size } }

    fun exportClusterPdf(pack: Cet12ClusterPack) {
        val letters = listOf("A", "B", "C", "D")
        val body = buildString {
            appendLine("SUBJECT AREA: ${pack.subjectArea}  |  BOOKLETS: ${pack.booklets}")
            appendLine("HINDI: ${pack.hindiTitle}")
            appendLine()
            appendLine("RECURRING PATTERN: ${pack.recurringPattern}")
            appendLine("SHORT TRICK (EN): ${pack.masterTrickEn}")
            appendLine("शॉर्ट ट्रिक (HI): ${pack.masterTrickHi}")
            appendLine()
            appendLine("KEY FACTS:")
            pack.keyFacts.forEachIndexed { idx, f -> appendLine("${idx + 1}. $f") }
            appendLine()
            appendLine("SOLVED REPRESENTATIVE & EXPECTED Q&As (${pack.questions.size}):")
            pack.questions.forEach { qa ->
                appendLine("Q${qa.num}. [${qa.formatTag}] ${qa.question}")
                qa.options.forEachIndexed { i, opt -> appendLine("   ${letters.getOrElse(i) { "?" }}) $opt") }
                appendLine("   Ans: (${letters.getOrElse(qa.correctIndex) { "?" }}) — ${qa.solution}")
                appendLine("   Trick: ${qa.shortTrick}")
                appendLine()
            }
        }
        val levelLabel = if (isGrad) "Graduation Level" else "10+2"
        val subtitleLabel = if (isGrad) {
            "Graduation PDF Blueprint • ${pack.questions.size} Solved Q&As"
        } else {
            "8-Booklet PDF Blueprint • ${pack.questions.size} Solved Q&As"
        }
        DocumentExporter.exportPdfAndShare(
            context = context,
            title = "RSMSSB CET $levelLabel — ${pack.title}",
            subtitle = subtitleLabel,
            body = body
        ).onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
    }

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Text(
                            when (selectedLevelTab) {
                                0 -> "CET Complete Syllabus"
                                1 -> "13 RSSB CET Exams"
                                2 -> "RSSB CET 10+2 Blueprint"
                                3 -> "RSSB CET Grad Blueprint"
                                4 -> "CET 6,000+ Q&A Bank"
                                5 -> "CET 150Q Timed Mock"
                                6 -> "RJ & India Map Drills"
                                7 -> "Speed & SM-2 Queue"
                                8 -> "VGU Jaipur Online PGDCA"
                                9 -> "Subject Books (PDF)"
                                10 -> "Study Lab & Backup"
                                11 -> "PDF, DOC & Text Reader"
                                12 -> "9.05M Offline Bank"
                                13 -> "VMOU Kota BLIS (01–08)"
                                14 -> "Pro Labs: SQL / BLIS / Typing"
                                else -> "Memory, Voice, Focus & AI"
                            },
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("cet12_back")) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                        }
                    },
                    actions = {
                        IconButton(
                            onClick = { showCommuteAudio = true },
                            modifier = Modifier.testTag("cet_topbar_commute_audio")
                        ) {
                            Icon(Icons.Rounded.Headphones, contentDescription = "Open Commute Audio Playlist")
                        }
                        IconButton(
                            onClick = { showPaperBuilder = true },
                            modifier = Modifier.testTag("cet_topbar_paper_omr")
                        ) {
                            Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Build printable PDF paper and OMR sheet")
                        }
                        if (selectedLevelTab == 2 || selectedLevelTab == 3) {
                            IconButton(
                                onClick = { onOpenReadingMode(isGrad, expandedId ?: allClusters.firstOrNull()?.id) },
                                modifier = Modifier.testTag("cet12_open_reading_mode")
                            ) {
                                Icon(Icons.Rounded.MenuBook, contentDescription = "Open in Reading Mode")
                            }
                        }
                    }
                )
                PrimaryScrollableTabRow(selectedTabIndex = selectedLevelTab, edgePadding = 12.dp) {
                    val tabItems = listOf(
                        "Syllabus (12)" to "cet_tab_syllabus",
                        "RSSB Exams (13)" to "cet_tab_rssb_sub",
                        "10+2 (96)" to "cet_tab_10_plus_2",
                        "Grad (80)" to "cet_tab_graduation",
                        "6,000+ Q&A" to "cet_tab_6000_bank",
                        "150Q Mock" to "cet_tab_150_mock",
                        "Maps" to "cet_tab_maps",
                        "Speed & Queue" to "cet_tab_speed_queue",
                        "VGU PGDCA (10)" to "cet_tab_vgu_pgdca",
                        "Books PDF (16)" to "cet_tab_books_pdf",
                        "Study Lab" to "cet_tab_study_lab",
                        "Doc Reader" to "cet_tab_doc_reader",
                        "9.05M Bank" to "cet_tab_9m_bank",
                        "VMOU BLIS (8)" to "cet_tab_vmou_blis",
                        "Pro Labs" to "cet_tab_pro_labs",
                        "Memory & AI" to "cet_tab_memory_ai"
                    )
                    tabItems.forEachIndexed { idx, (label, tag) ->
                        Tab(
                            selected = selectedLevelTab == idx,
                            onClick = {
                                if (idx == 4) bankJumpCategory = null
                                selectedLevelTab = idx
                                searchQuery = ""
                            },
                            text = { Text(label, fontWeight = FontWeight.SemiBold, maxLines = 1) },
                            modifier = Modifier.testTag(tag)
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        when (selectedLevelTab) {
            0 -> {
                CetSyllabusStudySection(
                    audioPlayer = audioPlayer,
                    bookmarkedIds = bookmarkedIds,
                    onToggleBookmark = onToggleBookmark,
                    onPracticeCategory = { cat ->
                        bankJumpCategory = cat
                        selectedLevelTab = 4
                    },
                    onShowMessage = onShowMessage,
                    hubStore = hubStore,
                    modifier = Modifier.padding(innerPadding)
                )
                if (showPaperBuilder) CustomPaperBuilderDialog({ showPaperBuilder = false }, onShowMessage)
                return@Scaffold
            }
            1 -> {
                RssbSubExamsSection(
                    audioPlayer = audioPlayer,
                    hubStore = hubStore,
                    bookmarkedIds = bookmarkedIds,
                    onToggleBookmark = onToggleBookmark,
                    onShowMessage = onShowMessage,
                    modifier = Modifier.padding(innerPadding)
                )
                if (showPaperBuilder) CustomPaperBuilderDialog({ showPaperBuilder = false }, onShowMessage)
                return@Scaffold
            }
            4 -> {
                Cet5000QaBankSection(
                    audioPlayer = audioPlayer,
                    bookmarkedIds = bookmarkedIds,
                    onToggleBookmark = onToggleBookmark,
                    onShowMessage = onShowMessage,
                    initialCategory = bankJumpCategory,
                    hubStore = hubStore,
                    modifier = Modifier.padding(innerPadding)
                )
                if (showPaperBuilder) CustomPaperBuilderDialog({ showPaperBuilder = false }, onShowMessage)
                return@Scaffold
            }
            5 -> {
                Cet150MockSection(
                    hubStore = hubStore,
                    onShowMessage = onShowMessage,
                    modifier = Modifier.padding(innerPadding)
                )
                if (showPaperBuilder) CustomPaperBuilderDialog({ showPaperBuilder = false }, onShowMessage)
                return@Scaffold
            }
            6 -> {
                InteractiveMapDrillSection(modifier = Modifier.padding(innerPadding))
                if (showPaperBuilder) CustomPaperBuilderDialog({ showPaperBuilder = false }, onShowMessage)
                return@Scaffold
            }
            7 -> {
                CetSpeedAndQueueSection(
                    hubStore = hubStore,
                    bookmarkedIds = bookmarkedIds,
                    onShowMessage = onShowMessage,
                    modifier = Modifier.padding(innerPadding)
                )
                if (showPaperBuilder) CustomPaperBuilderDialog({ showPaperBuilder = false }, onShowMessage)
                return@Scaffold
            }
            8 -> {
                VguPgdcaStudySection(
                    audioPlayer = audioPlayer,
                    hubStore = hubStore,
                    bookmarkedIds = bookmarkedIds,
                    onToggleBookmark = onToggleBookmark,
                    onShowMessage = onShowMessage,
                    modifier = Modifier.padding(innerPadding)
                )
                if (showPaperBuilder) CustomPaperBuilderDialog({ showPaperBuilder = false }, onShowMessage)
                return@Scaffold
            }
            9 -> {
                SubjectBooksSection(
                    audioPlayer = audioPlayer,
                    onShowMessage = onShowMessage,
                    hubStore = hubStore,
                    onOpenCommuteAudio = { showCommuteAudio = true },
                    modifier = Modifier.padding(innerPadding)
                )
                if (showPaperBuilder) CustomPaperBuilderDialog({ showPaperBuilder = false }, onShowMessage)
                if (showCommuteAudio) CommuteAudioPlayerDialog(audioPlayer, hubStore) { showCommuteAudio = false }
                return@Scaffold
            }
            10 -> {
                StudyLabToolsSection(
                    hubStore = hubStore,
                    onShowMessage = onShowMessage,
                    onOpenOmrScanner = onOpenOmrScanner,
                    modifier = Modifier.padding(innerPadding)
                )
                if (showPaperBuilder) CustomPaperBuilderDialog({ showPaperBuilder = false }, onShowMessage)
                if (showCommuteAudio) CommuteAudioPlayerDialog(audioPlayer, hubStore) { showCommuteAudio = false }
                return@Scaffold
            }
            11 -> {
                DocumentReaderSection(
                    audioPlayer = audioPlayer,
                    onShowMessage = onShowMessage,
                    hubStore = hubStore,
                    modifier = Modifier.padding(innerPadding)
                )
                if (showPaperBuilder) CustomPaperBuilderDialog({ showPaperBuilder = false }, onShowMessage)
                if (showCommuteAudio) CommuteAudioPlayerDialog(audioPlayer, hubStore) { showCommuteAudio = false }
                return@Scaffold
            }
            12 -> {
                Mega500kOfflineSection(
                    audioPlayer = audioPlayer,
                    bookmarkedIds = bookmarkedIds,
                    onToggleBookmark = onToggleBookmark,
                    onShowMessage = onShowMessage,
                    modifier = Modifier.padding(innerPadding)
                )
                if (showPaperBuilder) CustomPaperBuilderDialog({ showPaperBuilder = false }, onShowMessage)
                if (showCommuteAudio) CommuteAudioPlayerDialog(audioPlayer, hubStore) { showCommuteAudio = false }
                return@Scaffold
            }
            13 -> {
                VmouBlisStudySection(
                    audioPlayer = audioPlayer,
                    hubStore = hubStore,
                    bookmarkedIds = bookmarkedIds,
                    onToggleBookmark = onToggleBookmark,
                    onShowMessage = onShowMessage,
                    modifier = Modifier.padding(innerPadding)
                )
                if (showPaperBuilder) CustomPaperBuilderDialog({ showPaperBuilder = false }, onShowMessage)
                if (showCommuteAudio) CommuteAudioPlayerDialog(audioPlayer, hubStore) { showCommuteAudio = false }
                return@Scaffold
            }
            14 -> {
                AdvancedPracticalLabsSection(
                    hubStore = hubStore,
                    onShowMessage = onShowMessage,
                    modifier = Modifier.padding(innerPadding)
                )
                if (showPaperBuilder) CustomPaperBuilderDialog({ showPaperBuilder = false }, onShowMessage)
                if (showCommuteAudio) CommuteAudioPlayerDialog(audioPlayer, hubStore) { showCommuteAudio = false }
                return@Scaffold
            }
            15 -> {
                AdvancedMemoryFocusSection(
                    hubStore = hubStore,
                    audioPlayer = audioPlayer,
                    onOpenAiHelper = { showAiHelper = true },
                    onShowMessage = onShowMessage,
                    modifier = Modifier.padding(innerPadding)
                )
                if (showPaperBuilder) CustomPaperBuilderDialog({ showPaperBuilder = false }, onShowMessage)
                if (showCommuteAudio) CommuteAudioPlayerDialog(audioPlayer, hubStore) { showCommuteAudio = false }
                if (showAiHelper) AdvancedAiHelperDialog { showAiHelper = false }
                return@Scaffold
            }
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 780.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Header Blueprint Card
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                if (isGrad) "RSMSSB CET Graduation Level • 9-Section Blueprint"
                                else "RSMSSB CET Senior Secondary (10+2) • 8 Booklets",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "150 Qs • 300 Marks • 3 Hours • 5th Option (E) Rule",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            if (isGrad) {
                                Text(
                                    "Depth expansion across Rajasthan Dynasties & 1857, Census 2011, Minerals, Economic Review, National Movement, State Polity, Tech & Paribhashik Shabdavali.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.88f)
                                )
                                Text(
                                    "Includes Match List-I with List-II, Statement I & II, and 'Not Correctly Matched' formats with bilingual short tricks.",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            } else {
                                Text(
                                    RssbCet12PdfCatalog.olderSeriesSummary,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.88f)
                                )
                                Text(
                                    RssbCet12PdfCatalog.newerSeriesSummary,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            OutlinedButton(
                                onClick = { onOpenReadingMode(isGrad, null) },
                                modifier = Modifier.testTag("cet12_banner_read_all")
                            ) {
                                Icon(Icons.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Read All ($totalQuestions Q&As) in Voice Reading Mode")
                            }
                        }
                    }
                }

                // 2 Key Takeaways Warning Strip (5th Option E + Statement/Match formats)
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Rounded.WarningAmber, contentDescription = null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(20.dp))
                                Text(
                                    "CRITICAL EXAM RULES (PDF PAGE 5)",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                            RssbCet12PdfCatalog.keyTakeaways.forEach { line ->
                                Text("• $line", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onErrorContainer)
                            }
                        }
                    }
                }

                // Collapsible Weightage Table (7 Sections = 150 Qs)
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { showWeightage = !showWeightage }
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Icon(Icons.Rounded.TableChart, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                                    Text(
                                        "Exam Pattern & Weightage (150 Qs / 300 Marks)",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                                Icon(
                                    if (showWeightage) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                    contentDescription = if (showWeightage) "Collapse" else "Expand",
                                    tint = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                            AnimatedVisibility(visible = showWeightage) {
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    activeWeightage.forEach { row ->
                                        Surface(
                                            color = MaterialTheme.colorScheme.surface,
                                            shape = RoundedCornerShape(10.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                                Row(
                                                    modifier = Modifier.fillMaxWidth(),
                                                    horizontalArrangement = Arrangement.SpaceBetween
                                                ) {
                                                    Text(row.section, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                                                    Text("${row.approxQuestions} Qs (${row.weightage})", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                                }
                                                Text(row.coreFormats, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                            }
                                        }
                                    }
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
                            ContentLanguage.entries.forEach { l ->
                                FilterChip(
                                    selected = contentLang == l,
                                    onClick = { contentLang = l },
                                    label = { Text(l.label) },
                                    modifier = Modifier.testTag("cet12_lang_${l.name.lowercase()}")
                                )
                            }
                        }
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = {
                                Text(
                                    if (isGrad) "Search 1857, Census 2011, Zawar, RIICO, ISRO, RPSC…"
                                    else "Search IGNP, Bijolia, SHRC, GSTIN, POP, Endorsement…"
                                )
                            },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth().testTag("cet12_search_input")
                        )
                    }
                }

                // 8 High-Frequency Cluster Cards
                items(filtered, key = { it.id }) { pack ->
                    val expanded = expandedId == pack.id
                    val bookmarked = pack.id in bookmarkedIds
                    val isPlaying = isSpeaking && activeSpeechKey == pack.id
                    Cet12ClusterCard(
                        pack = pack,
                        contentLang = contentLang,
                        expanded = expanded,
                        bookmarked = bookmarked,
                        isPlaying = isPlaying,
                        onToggleExpand = { expandedId = if (expanded) null else pack.id },
                        onToggleBookmark = { onToggleBookmark(pack.id) },
                        onExportPdf = { exportClusterPdf(pack) },
                        onRead = { onOpenReadingMode(isGrad, pack.id) },
                        onToggleVoice = {
                            val spoken = buildString {
                                append(if (contentLang == ContentLanguage.HINDI) pack.hindiTitle else pack.title)
                                append(". ")
                                append(if (contentLang == ContentLanguage.HINDI) pack.masterTrickHi else pack.masterTrickEn)
                                append(". ")
                                pack.keyFacts.forEach { append("$it. ") }
                                pack.questions.take(10).forEach { qa ->
                                    append("Question ${qa.num}: ${qa.question}. Answer: ${qa.options.getOrElse(qa.correctIndex) { "" }}. ${qa.solution}. ")
                                }
                            }
                            audioPlayer.toggle(pack.id, spoken)
                        }
                    )
                }

                item { Spacer(modifier = Modifier.height(24.dp)) }
            }
        }
        if (showPaperBuilder) {
            CustomPaperBuilderDialog(
                onDismiss = { showPaperBuilder = false },
                onShowMessage = onShowMessage
            )
        }
        if (showCommuteAudio) {
            CommuteAudioPlayerDialog(
                audioPlayer = audioPlayer,
                hubStore = hubStore,
                onDismiss = { showCommuteAudio = false }
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Cet12ClusterCard(
    pack: Cet12ClusterPack,
    contentLang: ContentLanguage,
    expanded: Boolean,
    bookmarked: Boolean,
    isPlaying: Boolean,
    onToggleExpand: () -> Unit,
    onToggleBookmark: () -> Unit,
    onExportPdf: () -> Unit,
    onRead: () -> Unit,
    onToggleVoice: () -> Unit
) {
    val letters = remember { listOf("A", "B", "C", "D") }
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(
            width = if (expanded) 1.5.dp else 1.dp,
            color = if (expanded) MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
            else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable { onToggleExpand() },
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Surface(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f), shape = RoundedCornerShape(6.dp)) {
                            Text(pack.subjectArea.uppercase(), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                        }
                        Surface(color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.75f), shape = RoundedCornerShape(6.dp)) {
                            Text("Booklets: ${pack.booklets}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onTertiaryContainer, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                        }
                        Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(6.dp)) {
                            Text("${pack.questions.size} Q&As", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSecondaryContainer, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                        }
                    }
                    if (contentLang != ContentLanguage.HINDI) {
                        Text(pack.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                    if (contentLang != ContentLanguage.ENGLISH) {
                        Text(
                            pack.hindiTitle,
                            style = if (contentLang == ContentLanguage.HINDI) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (contentLang == ContentLanguage.HINDI) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.primary
                        )
                    }
                    Text(pack.recurringPattern, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                IconButton(onClick = onToggleBookmark) {
                    Icon(
                        if (bookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = if (bookmarked) "Remove bookmark" else "Bookmark cluster",
                        tint = if (bookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Expected highlights
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                pack.expectedHighlights.forEach { tag ->
                    Surface(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(8.dp), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
                        Text("★ $tag", style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                    }
                }
            }

            // Master Short Trick
            Surface(
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Top) {
                    Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(20.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("SHORT TRICK / शॉर्ट ट्रिक", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.tertiary)
                        if (contentLang != ContentLanguage.HINDI) Text(pack.masterTrickEn, style = MaterialTheme.typography.bodyMedium)
                        if (contentLang != ContentLanguage.ENGLISH) Text(pack.masterTrickHi, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }

            // Actions Row
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                OutlinedButton(onClick = onToggleExpand) {
                    Icon(if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(if (expanded) "Hide Q&As" else "View ${pack.questions.size} Q&As")
                }
                OutlinedButton(onClick = onRead) {
                    Icon(Icons.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Read")
                }
                OutlinedButton(onClick = onToggleVoice) {
                    Icon(if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(if (isPlaying) "Stop" else "Voice")
                }
                OutlinedButton(onClick = onExportPdf) {
                    Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("PDF")
                }
            }

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    HorizontalDivider()
                    Text("KEY REVISION FACTS", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    pack.keyFacts.forEachIndexed { i, fact ->
                        Surface(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                            Text("FACT ${i + 1}: $fact", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(10.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("${pack.questions.size} SOLVED REPRESENTATIVE & EXPECTED QUESTIONS", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                    pack.questions.forEach { qa ->
                        val qHi = remember(pack.id, qa.num) { CetQaBilingualHelper.curatedQaHindiPrompt(qa) }
                        val solHi = remember(pack.id, qa.num) { CetQaBilingualHelper.curatedQaHindiSolution(qa) }
                        val trickHi = remember(pack.id, qa.num) { CetQaBilingualHelper.curatedQaHindiTrick(qa) }
                        val tagHi = remember(pack.id, qa.num) { CetQaBilingualHelper.formatTagHi(qa.formatTag) }
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                                if (contentLang != ContentLanguage.HINDI) {
                                    Text("Q${qa.num}. [${qa.formatTag}] ${qa.question}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                                }
                                if (contentLang != ContentLanguage.ENGLISH) {
                                    Text(
                                        "प्र.${qa.num}. [$tagHi] $qHi",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = if (contentLang == ContentLanguage.HINDI) FontWeight.Bold else FontWeight.Medium,
                                        color = if (contentLang == ContentLanguage.HINDI) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.primary
                                    )
                                }
                                qa.options.forEachIndexed { i, opt ->
                                    val optHi = CetQaBilingualHelper.optionToHindi(opt)
                                    val isAns = i == qa.correctIndex
                                    val displayOpt = when (contentLang) {
                                        ContentLanguage.ENGLISH -> opt
                                        ContentLanguage.HINDI -> optHi
                                        ContentLanguage.BOTH -> if (optHi != opt) "$opt  /  $optHi" else opt
                                    }
                                    Text(
                                        "${letters.getOrElse(i) { "?" }}) $displayOpt",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = if (isAns) FontWeight.Bold else FontWeight.Normal,
                                        color = if (isAns) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.Top) {
                                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp).padding(top = 2.dp))
                                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        if (contentLang != ContentLanguage.HINDI) {
                                            Text("Ans: (${letters.getOrElse(qa.correctIndex) { "?" }}) ${qa.solution}", style = MaterialTheme.typography.bodyMedium)
                                        }
                                        if (contentLang != ContentLanguage.ENGLISH && (contentLang == ContentLanguage.HINDI || solHi != qa.solution)) {
                                            Text(
                                                "उत्तर: (${letters.getOrElse(qa.correctIndex) { "?" }}) $solHi",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                    }
                                }
                                Surface(color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f), shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                                    Column(modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        if (contentLang != ContentLanguage.HINDI) {
                                            Text("Trick: ${qa.shortTrick}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSecondaryContainer)
                                        }
                                        if (contentLang != ContentLanguage.ENGLISH && (contentLang == ContentLanguage.HINDI || trickHi != qa.shortTrick)) {
                                            Text("ट्रिक: $trickHi", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSecondaryContainer)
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
