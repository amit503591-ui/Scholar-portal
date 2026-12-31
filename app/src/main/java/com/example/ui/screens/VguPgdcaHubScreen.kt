package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.CetOfflineHubStore
import com.example.core.rememberStudyAudioPlayer
import com.example.data.CapsuleTrack
import com.example.data.MegaSubject
import com.example.data.OldPaperTrack

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VguPgdcaHubScreen(
    bookmarkedIds: Set<String> = emptySet(),
    onToggleBookmark: (String) -> Unit = {},
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit = {}
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val audioPlayer = rememberStudyAudioPlayer()
    val hubStore = remember(context) { CetOfflineHubStore(context.applicationContext) }

    var selectedTab by remember { mutableIntStateOf(0) }
    var showCommuteAudio by remember { mutableStateOf(false) }
    var showAiHelper by remember { mutableStateOf(false) }

    val tabs = listOf(
        "Modules (10)" to "pgdca_tab_modules",
        "Old Papers (10)" to "pgdca_tab_old_papers",
        "Capsules (3)" to "pgdca_tab_capsules",
        "SQLite Lab" to "pgdca_tab_sqlite",
        "Books PDF" to "pgdca_tab_books",
        "CS Bank (800K)" to "pgdca_tab_bank",
        "Doc Reader" to "pgdca_tab_reader",
        "Memory & AI" to "pgdca_tab_memory"
    )

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Text(
                            when (selectedTab) {
                                0 -> "VGU Online PGDCA"
                                1 -> "PGDCA Old Papers"
                                2 -> "PGDCA Revision Capsules"
                                3 -> "PGDCA SQLite Lab"
                                4 -> "PGDCA Books (PDF)"
                                5 -> "CS & PGDCA Bank"
                                6 -> "PGDCA Doc Reader"
                                else -> "PGDCA Memory & AI"
                            },
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("pgdca_hub_back")) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                        }
                    },
                    actions = {
                        IconButton(
                            onClick = { showCommuteAudio = true },
                            modifier = Modifier.testTag("pgdca_topbar_audio")
                        ) {
                            Icon(Icons.Rounded.Headphones, contentDescription = "Open PGDCA Audio Playlist")
                        }
                    }
                )
                PrimaryScrollableTabRow(selectedTabIndex = selectedTab, edgePadding = 12.dp) {
                    tabs.forEachIndexed { idx, (label, tag) ->
                        Tab(
                            selected = selectedTab == idx,
                            onClick = { selectedTab = idx },
                            text = { Text(label, fontWeight = FontWeight.SemiBold, maxLines = 1) },
                            modifier = Modifier.testTag(tag)
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        when (selectedTab) {
            0 -> VguPgdcaStudySection(
                audioPlayer = audioPlayer,
                hubStore = hubStore,
                bookmarkedIds = bookmarkedIds,
                onToggleBookmark = onToggleBookmark,
                onShowMessage = onShowMessage,
                modifier = Modifier.padding(innerPadding)
            )
            1 -> OldPapersWithSolutionsSection(
                track = OldPaperTrack.PGDCA,
                audioPlayer = audioPlayer,
                bookmarkedIds = bookmarkedIds,
                onToggleBookmark = onToggleBookmark,
                onShowMessage = onShowMessage,
                modifier = Modifier.padding(innerPadding)
            )
            2 -> SyllabusCapsulesSection(
                allowedTracks = listOf(CapsuleTrack.PGDCA),
                audioPlayer = audioPlayer,
                bookmarkedIds = bookmarkedIds,
                onToggleBookmark = onToggleBookmark,
                onShowMessage = onShowMessage,
                modifier = Modifier.padding(innerPadding)
            )
            3 -> Box(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.TopCenter
            ) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().widthIn(max = 780.dp),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item { SqliteSandboxCard(onShowMessage = onShowMessage) }
                    item { Spacer(modifier = Modifier.height(24.dp)) }
                }
            }
            4 -> SubjectBooksSection(
                audioPlayer = audioPlayer,
                onShowMessage = onShowMessage,
                hubStore = hubStore,
                onOpenCommuteAudio = { showCommuteAudio = true },
                allowedGroups = listOf("VGU PGDCA"),
                modifier = Modifier.padding(innerPadding)
            )
            5 -> Mega500kOfflineSection(
                audioPlayer = audioPlayer,
                bookmarkedIds = bookmarkedIds,
                onToggleBookmark = onToggleBookmark,
                onShowMessage = onShowMessage,
                allowedSubjects = listOf(MegaSubject.COMP_PGDCA),
                initialSubject = MegaSubject.COMP_PGDCA,
                sectionTitle = "VGU PGDCA & COMPUTER SCIENCE BANK",
                modifier = Modifier.padding(innerPadding)
            )
            6 -> DocumentReaderSection(
                audioPlayer = audioPlayer,
                onShowMessage = onShowMessage,
                hubStore = hubStore,
                modifier = Modifier.padding(innerPadding)
            )
            else -> AdvancedMemoryFocusSection(
                hubStore = hubStore,
                audioPlayer = audioPlayer,
                onOpenAiHelper = { showAiHelper = true },
                onShowMessage = onShowMessage,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }

    if (showCommuteAudio) {
        CommuteAudioPlayerDialog(
            audioPlayer = audioPlayer,
            hubStore = hubStore,
            initialMode = "PGDCA",
            allowedModes = listOf("PGDCA", "SM-2"),
            onDismiss = { showCommuteAudio = false }
        )
    }
    if (showAiHelper) {
        AdvancedAiHelperDialog { showAiHelper = false }
    }
}
