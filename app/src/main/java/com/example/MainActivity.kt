package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.view.WindowCompat
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.core.NetworkMonitor
import com.example.core.PreferencesStore
import com.example.core.configureAppCheck
import com.example.core.safeFirebaseAuth
import com.example.data.ai.GeminiStudyService
import com.example.data.cloud.CloudSyncRepository
import com.example.data.local.ScholarDatabase
import com.example.data.local.ScholarRepository
import com.example.data.model.ActiveToolOverlay
import com.example.data.model.CareerSubTab
import com.example.data.model.CitationStyle
import com.example.data.model.HomeStats
import com.example.data.model.MainTab
import com.example.data.model.PrepSubTab
import com.example.data.model.computeStreakDays
import com.example.ui.components.AppUpdateDialog
import com.example.ui.components.FloatingTranslatorPill
import com.example.ui.components.GlobalTranslatorBottomSheet
import com.example.ui.components.PinchToZoomContainer
import com.example.ui.components.CONTENT_ZOOM_DEFAULT
import com.example.ui.components.SettingsBottomSheet
import com.example.ui.screens.AnalyticsScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.CareerHubScreen
import com.example.ui.screens.CurrentAffairsScreen
import com.example.ui.screens.EssaysScreen
import com.example.ui.screens.ExamCalendarScreen
import com.example.ui.screens.ExamPrepScreen
import com.example.ui.screens.AudioRevisionScreen
import com.example.ui.screens.CbtMockExamScreen
import com.example.ui.screens.CutoffEstimatorScreen
import com.example.ui.screens.FocusTimerScreen
import com.example.ui.screens.FormulaVaultScreen
import com.example.ui.screens.HandwritingScannerScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MistakeNotebookScreen
import com.example.ui.screens.OmrEvaluatorScreen
import com.example.ui.screens.OmrSimulatorScreen
import com.example.ui.screens.PastPapersScreen
import com.example.ui.screens.PowerHubScreen
import com.example.ui.screens.RevisionPlannerScreen
import com.example.ui.screens.StudyGroupsScreen
import com.example.core.ScholarFeatureStore
import com.example.core.ScholarPlusStore
import com.example.ui.screens.AudioChallengeScreen
import com.example.ui.screens.BilingualVocabScreen
import com.example.ui.screens.DailyNewsScreen
import com.example.ui.screens.DetailedStudyLibraryScreen
import com.example.ui.screens.ExamWatchlistScreen
import com.example.ui.screens.FreeJobAlertScreen
import com.example.ui.screens.FullCetMockScreen
import com.example.ui.screens.GeneralComputerScreen
import com.example.ui.screens.GeneralScienceScreen
import com.example.ui.screens.GlobalSearchScreen
import com.example.ui.screens.GrammarMasterScreen
import com.example.ui.screens.IndiaStaticGkScreen
import com.example.ui.screens.LiveBankersAddaScreen
import com.example.ui.screens.MonthlyCapsuleReaderScreen
import com.example.ui.screens.NewsTimelineCompareScreen
import com.example.ui.screens.PracticeArcadeScreen
import com.example.ui.screens.RajasthanDistrictExplorerScreen
import com.example.ui.screens.RajasthanGkMasterScreen
import com.example.ui.screens.RevisionRemindersScreen
import com.example.ui.screens.RssbCetGrad2026Screen
import com.example.ui.screens.SmartRevisionScreen
import com.example.ui.screens.StudentToolkitScreen
import com.example.ui.screens.StudyMasteryScreen
import com.example.ui.screens.SubjectEbooksScreen
import com.example.ui.screens.SubjectFactsScreen
import com.example.ui.screens.SubjectTestSeriesScreen
import com.example.ui.screens.SyllabusCapsulesScreen
import com.example.ui.screens.TheHinduNewsScreen
import com.example.ui.screens.TypingStenoScreen
import com.example.core.LastReadTracker
import com.example.ui.screens.CustomMockBuilderScreen
import com.example.ui.screens.MathFormulaSolverScreen
import com.example.ui.screens.MnemonicVaultScreen
import com.example.ui.screens.OfficialLetterLabScreen
import com.example.ui.screens.OfflineBackupHubScreen
import com.example.ui.screens.RapidFireCardsScreen
import com.example.ui.screens.SmartSrsDeckScreen
import com.example.ui.screens.StatementDrillScreen
import com.example.ui.screens.StudyCountdownPlannerScreen
import com.example.ui.screens.TrendAnalyzerScreen
import com.example.ui.screens.VoiceNotesCaptureScreen
import com.example.ui.screens.AdaptiveMockEngineScreen
import com.example.ui.screens.AdvanceContentVaultScreen
import com.example.ui.screens.AudioPodcastPlayerScreen
import com.example.ui.screens.ComparisonMatricesScreen
import com.example.ui.screens.ConfusableHindiEngScreen
import com.example.ui.screens.ConstitutionDigestScreen
import com.example.ui.screens.DescriptiveEvaluatorScreen
import com.example.ui.screens.EliminationCoachScreen
import com.example.ui.screens.EnvironmentEcologyHubScreen
import com.example.ui.screens.MapQuizAtlasScreen
import com.example.ui.screens.RajAdminEconomyScreen
import com.example.ui.screens.ReasoningDiLabScreen
import com.example.ui.screens.ScienceDiagramsLabScreen
import com.example.ui.screens.ImagePdfConverterScreen
import com.example.ui.screens.MobilePrintScreen
import com.example.ui.screens.PhotoResizerScreen
import com.example.ui.screens.ResumeMakerScreen
import com.example.ui.screens.WeakTopicRadarScreen
import com.example.ui.screens.SyllabusTrackerScreen
import com.example.ui.screens.TrackerAndDoubtsScreen
import com.example.ui.screens.TutorScreen
import com.example.ui.screens.TypingTrainerScreen
import com.example.data.ReadingSource
import com.example.ui.screens.NtpcGradHubScreen
import com.example.ui.screens.ReadingModeScreen
import com.example.ui.screens.RssbCet12HubScreen
import com.example.ui.screens.VguPgdcaHubScreen
import com.example.ui.screens.VmouBlisHubScreen
import com.example.ui.screens.VoiceCoachScreen
import com.example.ui.screens.signOutScholar
import com.example.ui.theme.ScholarDeskTheme
import com.example.ui.viewmodel.CareerViewModel
import com.example.ui.viewmodel.EssayViewModel
import com.example.ui.viewmodel.ExamPrepViewModel
import com.example.ui.viewmodel.ToolsViewModel
import com.example.ui.viewmodel.TutorViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private lateinit var networkMonitor: NetworkMonitor

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure Firebase App Check with launch intent BEFORE UI or ViewModels.
        configureAppCheck(this, intent)

        enableEdgeToEdge()

        val db = ScholarDatabase.getInstance(applicationContext)
        val repository = ScholarRepository(db.scholarDao())
        val cloudRepo = CloudSyncRepository(applicationContext)
        val aiService = GeminiStudyService()
        val prefsStore = PreferencesStore(applicationContext)
        networkMonitor = NetworkMonitor(applicationContext)

        setContent {
            val darkModeOverride by prefsStore.darkModeFlow.collectAsStateWithLifecycle(initialValue = false)
            val useDark = darkModeOverride ?: androidx.compose.foundation.isSystemInDarkTheme()
            val view = LocalView.current

            SideEffect {
                val controller = WindowCompat.getInsetsController(window, view)
                controller.isAppearanceLightStatusBars = !useDark
                controller.isAppearanceLightNavigationBars = !useDark
            }

            val firebaseAuth = remember { safeFirebaseAuth() }
            var currentUser by remember(firebaseAuth) { mutableStateOf<FirebaseUser?>(firebaseAuth?.currentUser) }
            DisposableEffect(firebaseAuth) {
                val auth = firebaseAuth ?: return@DisposableEffect onDispose {}
                val listener = FirebaseAuth.AuthStateListener { updatedAuth ->
                    currentUser = updatedAuth.currentUser
                }
                auth.addAuthStateListener(listener)
                onDispose {
                    auth.removeAuthStateListener(listener)
                }
            }

            val contentLanguage by prefsStore.contentLanguageFlow.collectAsStateWithLifecycle(
                initialValue = com.example.data.ContentLanguage.BOTH
            )
            LaunchedEffect(contentLanguage) {
                aiService.defaultContentLanguage = contentLanguage
            }
            androidx.compose.runtime.CompositionLocalProvider(
                com.example.data.LocalStudyLanguage provides contentLanguage
            ) {
                ScholarDeskTheme(darkTheme = useDark) {
                    var showSignInOverlay by remember { mutableStateOf(false) }
                    if (showSignInOverlay && currentUser == null) {
                        AuthScreen(
                            onAuthSuccess = {
                                currentUser = firebaseAuth?.currentUser
                                showSignInOverlay = false
                            },
                            onContinueAsGuest = {
                                showSignInOverlay = false
                            }
                        )
                    } else {
                        val userKey = currentUser?.uid ?: "guest"
                        key(userKey) {
                            ScholarDeskApp(
                                user = currentUser,
                                userKey = userKey,
                                repository = repository,
                                cloudRepo = cloudRepo,
                                aiService = aiService,
                                prefsStore = prefsStore,
                                networkMonitor = networkMonitor,
                                darkModeOverride = darkModeOverride,
                                onRequestSignIn = { showSignInOverlay = true }
                            )
                        }
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (::networkMonitor.isInitialized) {
            networkMonitor.unregister()
        }
    }
}

private class ScholarViewModelFactory(
    private val repository: ScholarRepository,
    private val cloudRepo: CloudSyncRepository,
    private val aiService: GeminiStudyService
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = when {
        modelClass.isAssignableFrom(TutorViewModel::class.java) -> TutorViewModel(repository, aiService) as T
        modelClass.isAssignableFrom(ExamPrepViewModel::class.java) -> ExamPrepViewModel(repository, aiService) as T
        modelClass.isAssignableFrom(EssayViewModel::class.java) -> EssayViewModel(repository, aiService) as T
        modelClass.isAssignableFrom(CareerViewModel::class.java) -> CareerViewModel(repository, cloudRepo, aiService) as T
        modelClass.isAssignableFrom(ToolsViewModel::class.java) -> ToolsViewModel(repository, cloudRepo, aiService) as T
        else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}

@Composable
private fun ScholarDeskApp(
    user: FirebaseUser?,
    userKey: String,
    repository: ScholarRepository,
    cloudRepo: CloudSyncRepository,
    aiService: GeminiStudyService,
    prefsStore: PreferencesStore,
    networkMonitor: NetworkMonitor,
    darkModeOverride: Boolean?,
    onRequestSignIn: () -> Unit
) {
    val context = LocalContext.current
    val credentialManager = remember(context) { CredentialManager.create(context) }
    val factory = remember(repository, cloudRepo, aiService) {
        ScholarViewModelFactory(repository, cloudRepo, aiService)
    }
    val tutorViewModel: TutorViewModel = viewModel(key = "tutor_$userKey", factory = factory)
    val prepViewModel: ExamPrepViewModel = viewModel(key = "prep_$userKey", factory = factory)
    val essayViewModel: EssayViewModel = viewModel(key = "essay_$userKey", factory = factory)
    val careerViewModel: CareerViewModel = viewModel(key = "career_$userKey", factory = factory)
    val toolsViewModel: ToolsViewModel = viewModel(key = "tools_$userKey", factory = factory)

    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val featureStore = remember(context) { ScholarFeatureStore(context) }
    val plusStore = remember(context) { ScholarPlusStore(context) }

    val isOnline by networkMonitor.isOnline.collectAsStateWithLifecycle()
    val studentName by prefsStore.studentNameFlow.collectAsStateWithLifecycle(initialValue = "")
    val preferredCitation by prefsStore.citationStyleFlow.collectAsStateWithLifecycle(initialValue = CitationStyle.APA)
    val birthDateIso by prefsStore.birthDateIsoFlow.collectAsStateWithLifecycle(initialValue = "")
    val examCategory by prefsStore.examCategoryFlow.collectAsStateWithLifecycle(initialValue = "General")
    val bookmarkedIds by prefsStore.bookmarkedIdsFlow.collectAsStateWithLifecycle(initialValue = emptySet())
    val hindiMode by prefsStore.hindiModeFlow.collectAsStateWithLifecycle(initialValue = false)
    val targetExamName by prefsStore.targetExamNameFlow.collectAsStateWithLifecycle(initialValue = "RSSB CET Grad / RRB NTPC")
    val targetExamDateIso by prefsStore.targetExamDateIsoFlow.collectAsStateWithLifecycle(initialValue = "2027-02-15")
    val contentZoomScale by prefsStore.contentZoomFlow.collectAsStateWithLifecycle(initialValue = CONTENT_ZOOM_DEFAULT)
    val homeStats by repository.homeStats.collectAsStateWithLifecycle(initialValue = HomeStats())
    val recentDecks by prepViewModel.decks.collectAsStateWithLifecycle()
    val allCards by prepViewModel.allCards.collectAsStateWithLifecycle()
    val studyActivity by prepViewModel.studyActivity.collectAsStateWithLifecycle()
    val quizAttempts by prepViewModel.quizAttempts.collectAsStateWithLifecycle()
    val recentEssays by essayViewModel.essays.collectAsStateWithLifecycle()
    val toolsSnackbar by toolsViewModel.snackbarMessage.collectAsStateWithLifecycle()
    val liveTopics by toolsViewModel.liveTopics.collectAsStateWithLifecycle()
    val livePapers by toolsViewModel.livePapers.collectAsStateWithLifecycle()

    val streakDays = remember(studyActivity) { computeStreakDays(studyActivity.map { it.dateKey }) }
    val dueCardsCount = remember(allCards) {
        val now = System.currentTimeMillis()
        allCards.count { it.dueAtMillis <= now }
    }

    var currentTab by remember { mutableStateOf(MainTab.HOME) }
    var prepSubTab by remember { mutableStateOf(PrepSubTab.FLASHCARDS) }
    var careerSubTab by remember { mutableStateOf(CareerSubTab.GOVT_JOBS) }
    var activeOverlay by remember { mutableStateOf<ActiveToolOverlay?>(null) }
    var readingSource by remember { mutableStateOf(ReadingSource.ALL_NOTES) }
    var readingChapterId by remember { mutableStateOf<String?>(null) }
    var readingReturnOverlay by remember { mutableStateOf<ActiveToolOverlay?>(null) }
    var showSettings by remember { mutableStateOf(false) }
    var showUpdateDialog by remember { mutableStateOf(false) }
    var showTranslator by remember { mutableStateOf(false) }

    val openReadingMode: (ReadingSource, String?, ActiveToolOverlay?) -> Unit = { src, chId, returnTo ->
        readingSource = src
        readingChapterId = chId
        readingReturnOverlay = returnTo
        activeOverlay = ActiveToolOverlay.READING_MODE
    }

    val resolvedName = studentName.ifBlank {
        user?.displayName?.substringBefore(" ").orEmpty()
    }

    val lastReadEntry by LastReadTracker.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        repository.seedStarterOfflinePackIfEmpty()
        LastReadTracker.load(context)
    }

    LaunchedEffect(activeOverlay) {
        activeOverlay?.let { ov ->
            val existing = LastReadTracker.state.value?.takeIf { it.overlay == ov }
            LastReadTracker.record(
                context = context,
                overlay = ov,
                detailLabel = existing?.detailLabel.orEmpty(),
                itemIndex = existing?.itemIndex ?: 0
            )
        }
    }

    LaunchedEffect(toolsSnackbar) {
        toolsSnackbar?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            toolsViewModel.consumeSnackbar()
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 840.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = MaterialTheme.colorScheme.background,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = {
                if (!useRail && activeOverlay == null) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        tonalElevation = 1.dp
                    ) {
                        MainTab.entries.forEach { tab ->
                            val selected = currentTab == tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { currentTab = tab },
                                icon = {
                                    Icon(
                                        imageVector = tabIcon(tab, selected),
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label, style = MaterialTheme.typography.labelMedium, maxLines = 1) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                ),
                                modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail && activeOverlay == null) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        MainTab.entries.forEach { tab ->
                            val selected = currentTab == tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { currentTab = tab },
                                icon = {
                                    Icon(
                                        imageVector = tabIcon(tab, selected),
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label) },
                                modifier = Modifier.testTag("rail_tab_${tab.name.lowercase()}")
                            )
                        }
                    }
                }

                PinchToZoomContainer(
                    committedZoom = contentZoomScale,
                    onZoomCommit = { newScale -> scope.launch { prefsStore.setContentZoom(newScale) } },
                    modifier = Modifier.weight(1f).fillMaxSize()
                ) {
                    val overlay = activeOverlay
                    if (overlay != null) {
                        when (overlay) {
                            ActiveToolOverlay.CURRENT_AFFAIRS -> CurrentAffairsScreen(
                                viewModel = toolsViewModel,
                                isOnline = isOnline,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } },
                                bookmarkedIds = bookmarkedIds,
                                onToggleBookmark = { id -> scope.launch { prefsStore.toggleBookmark(id) } },
                                hindiMode = hindiMode,
                                onToggleHindi = { scope.launch { prefsStore.setHindiMode(!hindiMode) } },
                                onOpenReadingMode = { openReadingMode(ReadingSource.CURRENT_AFFAIRS, null, ActiveToolOverlay.CURRENT_AFFAIRS) }
                            )
                            ActiveToolOverlay.SYLLABUS -> SyllabusTrackerScreen(
                                viewModel = toolsViewModel,
                                isOnline = isOnline,
                                onBack = { activeOverlay = null },
                                onAskTutor = { prompt ->
                                    activeOverlay = null
                                    tutorViewModel.startNewThread()
                                    currentTab = MainTab.TUTOR
                                    tutorViewModel.sendMessage(prompt, isOnline)
                                }
                            )
                            ActiveToolOverlay.EXAM_CALENDAR -> ExamCalendarScreen(
                                viewModel = toolsViewModel,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.VOICE_COACH -> VoiceCoachScreen(
                                toolsViewModel = toolsViewModel,
                                isOnline = isOnline,
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.HANDWRITING_SCAN -> HandwritingScannerScreen(
                                toolsViewModel = toolsViewModel,
                                isOnline = isOnline,
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.STUDY_GROUPS -> StudyGroupsScreen(
                                isSignedIn = user != null,
                                toolsViewModel = toolsViewModel,
                                onOpenSignIn = onRequestSignIn,
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.ANALYTICS -> AnalyticsScreen(
                                studyActivity = studyActivity,
                                quizAttempts = quizAttempts,
                                allCards = allCards,
                                onDrillTopic = { prompt ->
                                    activeOverlay = null
                                    tutorViewModel.startNewThread()
                                    currentTab = MainTab.TUTOR
                                    tutorViewModel.sendMessage(prompt, isOnline)
                                },
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.OMR_EVALUATOR -> OmrEvaluatorScreen(
                                toolsViewModel = toolsViewModel,
                                isOnline = isOnline,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } },
                                onOpenSimulator = { activeOverlay = ActiveToolOverlay.OMR_SIMULATOR }
                            )
                            ActiveToolOverlay.SUBJECT_FACTS -> SubjectFactsScreen(
                                toolsViewModel = toolsViewModel,
                                isOnline = isOnline,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } },
                                bookmarkedIds = bookmarkedIds,
                                onToggleBookmark = { id -> scope.launch { prefsStore.toggleBookmark(id) } },
                                onOpenReadingMode = { topicId -> openReadingMode(ReadingSource.ALL_NOTES, topicId, ActiveToolOverlay.SUBJECT_FACTS) }
                            )
                            ActiveToolOverlay.OMR_SIMULATOR -> OmrSimulatorScreen(
                                toolsVm = toolsViewModel,
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.MISTAKE_NOTEBOOK -> MistakeNotebookScreen(
                                toolsVm = toolsViewModel,
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.FOCUS_TIMER -> FocusTimerScreen(
                                toolsVm = toolsViewModel,
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.FORMULA_VAULT -> FormulaVaultScreen(
                                toolsVm = toolsViewModel,
                                isOnline = isOnline,
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.CBT_MOCK -> CbtMockExamScreen(
                                toolsVm = toolsViewModel,
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.REVISION_PLANNER -> RevisionPlannerScreen(
                                toolsVm = toolsViewModel,
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.CUTOFF_ESTIMATOR -> CutoffEstimatorScreen(
                                toolsVm = toolsViewModel,
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.AUDIO_REVISION -> AudioRevisionScreen(
                                toolsVm = toolsViewModel,
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.TYPING_TRAINER -> TypingTrainerScreen(
                                toolsVm = toolsViewModel,
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.PAST_PAPERS -> PastPapersScreen(
                                toolsVm = toolsViewModel,
                                onBack = { activeOverlay = null },
                                isOnline = isOnline,
                                onOpenReadingMode = { isExpected, id ->
                                    openReadingMode(
                                        if (isExpected) ReadingSource.EXPECTED else ReadingSource.PAST_PAPERS,
                                        id,
                                        ActiveToolOverlay.PAST_PAPERS
                                    )
                                }
                            )
                            ActiveToolOverlay.POWER_HUB -> PowerHubScreen(
                                bookmarkedIds = bookmarkedIds,
                                onToggleBookmark = { id -> scope.launch { prefsStore.toggleBookmark(id) } },
                                targetExamName = targetExamName,
                                targetExamDateIso = targetExamDateIso,
                                onSaveTargetExam = { name, date ->
                                    scope.launch {
                                        prefsStore.setTargetExamCountdown(name, date)
                                        snackbarHostState.showSnackbar("Exam countdown updated")
                                    }
                                },
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.NTPC_GRAD_HUB -> NtpcGradHubScreen(
                                bookmarkedIds = bookmarkedIds,
                                onToggleBookmark = { id -> scope.launch { prefsStore.toggleBookmark(id) } },
                                onOpenReadingMode = { packId ->
                                    openReadingMode(ReadingSource.NTPC_PDF, packId, ActiveToolOverlay.NTPC_GRAD_HUB)
                                },
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.READING_MODE -> ReadingModeScreen(
                                initialSource = readingSource,
                                initialChapterId = readingChapterId,
                                liveTopics = liveTopics,
                                livePapers = livePapers,
                                bookmarkedIds = bookmarkedIds,
                                onToggleBookmark = { id -> scope.launch { prefsStore.toggleBookmark(id) } },
                                onBack = {
                                    activeOverlay = readingReturnOverlay
                                    readingReturnOverlay = null
                                }
                            )
                            ActiveToolOverlay.RSSB_CET12_HUB -> RssbCet12HubScreen(
                                bookmarkedIds = bookmarkedIds,
                                onToggleBookmark = { id -> scope.launch { prefsStore.toggleBookmark(id) } },
                                onOpenReadingMode = { isGrad, clusterId ->
                                    openReadingMode(
                                        if (isGrad) ReadingSource.CET_GRAD_PDF else ReadingSource.CET12_PDF,
                                        clusterId,
                                        ActiveToolOverlay.RSSB_CET12_HUB
                                    )
                                },
                                onOpenOmrScanner = { activeOverlay = ActiveToolOverlay.OMR_EVALUATOR },
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.VGU_PGDCA_HUB -> VguPgdcaHubScreen(
                                bookmarkedIds = bookmarkedIds,
                                onToggleBookmark = { id -> scope.launch { prefsStore.toggleBookmark(id) } },
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.VMOU_BLIS_HUB -> VmouBlisHubScreen(
                                bookmarkedIds = bookmarkedIds,
                                onToggleBookmark = { id -> scope.launch { prefsStore.toggleBookmark(id) } },
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.SYLLABUS_CAPSULES -> SyllabusCapsulesScreen(
                                bookmarkedIds = bookmarkedIds,
                                onToggleBookmark = { id -> scope.launch { prefsStore.toggleBookmark(id) } },
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.SUBJECT_EBOOKS -> SubjectEbooksScreen(
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.TEST_SERIES -> SubjectTestSeriesScreen(
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.DETAILED_STUDY_LIBRARY -> DetailedStudyLibraryScreen(
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.STUDENT_TOOLKIT -> StudentToolkitScreen(
                                targetExamName = targetExamName,
                                targetExamDateIso = targetExamDateIso,
                                onSaveTargetExam = { name, date ->
                                    scope.launch {
                                        prefsStore.setTargetExamCountdown(name, date)
                                        snackbarHostState.showSnackbar("Exam target saved & widget updated")
                                    }
                                },
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.AUDIO_AND_CHALLENGE -> AudioChallengeScreen(
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.TRACKER_AND_DOUBTS -> TrackerAndDoubtsScreen(
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.GRAMMAR_MASTER -> GrammarMasterScreen(
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.MONTHLY_CAPSULE_PDF -> MonthlyCapsuleReaderScreen(
                                featureStore = featureStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.RSSB_CET_GRAD_2026 -> RssbCetGrad2026Screen(
                                featureStore = featureStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.LIVE_BANKERSADDA_CA -> LiveBankersAddaScreen(
                                featureStore = featureStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.PRACTICE_ARCADE -> PracticeArcadeScreen(
                                featureStore = featureStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.SMART_REVISION -> SmartRevisionScreen(
                                featureStore = featureStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.STUDY_MASTERY -> StudyMasteryScreen(
                                featureStore = featureStore,
                                onOpenCetGrad2026 = { activeOverlay = ActiveToolOverlay.RSSB_CET_GRAD_2026 },
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.VOCAB_HUB -> BilingualVocabScreen(
                                featureStore = featureStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.RAJASTHAN_GK_HUB -> RajasthanGkMasterScreen(
                                featureStore = featureStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.DAILY_NEWS_HUB -> DailyNewsScreen(
                                featureStore = featureStore,
                                plusStore = plusStore,
                                isOnline = isOnline,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.THE_HINDU_NEWS -> TheHinduNewsScreen(
                                featureStore = featureStore,
                                plusStore = plusStore,
                                isOnline = isOnline,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.FREE_JOB_ALERT -> FreeJobAlertScreen(
                                plusStore = plusStore,
                                onOpenWatchlist = { activeOverlay = ActiveToolOverlay.EXAM_WATCHLIST },
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } },
                                aiService = aiService,
                                isOnline = isOnline
                            )
                            ActiveToolOverlay.GLOBAL_SEARCH -> GlobalSearchScreen(
                                featureStore = featureStore,
                                plusStore = plusStore,
                                onNavigate = { target -> activeOverlay = target },
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.FULL_CET_MOCK -> FullCetMockScreen(
                                featureStore = featureStore,
                                plusStore = plusStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.RAJASTHAN_DISTRICTS -> RajasthanDistrictExplorerScreen(
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.TIMELINE_COMPARE -> NewsTimelineCompareScreen(
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.TYPING_STENO -> TypingStenoScreen(
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.EXAM_WATCHLIST -> ExamWatchlistScreen(
                                plusStore = plusStore,
                                onOpenFreeJobAlert = { activeOverlay = ActiveToolOverlay.FREE_JOB_ALERT },
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.INSIGHTS_RADAR -> WeakTopicRadarScreen(
                                plusStore = plusStore,
                                onOpenCetSyllabus = { activeOverlay = ActiveToolOverlay.RSSB_CET_GRAD_2026 },
                                onOpenPracticeArcade = { activeOverlay = ActiveToolOverlay.PRACTICE_ARCADE },
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.REVISION_REMINDERS -> RevisionRemindersScreen(
                                plusStore = plusStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.INDIA_STATIC_GK -> IndiaStaticGkScreen(
                                featureStore = featureStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.GENERAL_SCIENCE -> GeneralScienceScreen(
                                featureStore = featureStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.GENERAL_COMPUTER -> GeneralComputerScreen(
                                featureStore = featureStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.CUSTOM_MOCK_BUILDER -> CustomMockBuilderScreen(
                                featureStore = featureStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.TREND_ANALYZER -> TrendAnalyzerScreen(
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.STATEMENT_DRILL -> StatementDrillScreen(
                                featureStore = featureStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.SMART_SRS_DECK -> SmartSrsDeckScreen(
                                featureStore = featureStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.MNEMONIC_VAULT -> MnemonicVaultScreen(
                                featureStore = featureStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.RAPID_FIRE_CARDS -> RapidFireCardsScreen(
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.OFFICIAL_LETTER_LAB -> OfficialLetterLabScreen(
                                featureStore = featureStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.MATH_FORMULA_SOLVER -> MathFormulaSolverScreen(
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.STUDY_COUNTDOWN_PLANNER -> StudyCountdownPlannerScreen(
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.VOICE_NOTES_CAPTURE -> VoiceNotesCaptureScreen(
                                featureStore = featureStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.OFFLINE_BACKUP_HUB -> OfflineBackupHubScreen(
                                featureStore = featureStore,
                                plusStore = plusStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.MAP_QUIZ_ATLAS -> MapQuizAtlasScreen(
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.ADAPTIVE_MOCK_ENGINE -> AdaptiveMockEngineScreen(
                                featureStore = featureStore,
                                plusStore = plusStore,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.COMPARISON_MATRICES -> ComparisonMatricesScreen(
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.ELIMINATION_COACH -> EliminationCoachScreen(
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.AUDIO_PODCAST_PLAYER -> AudioPodcastPlayerScreen(
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.CONSTITUTION_DIGEST -> ConstitutionDigestScreen(
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.RAJ_ADMIN_ECONOMY -> RajAdminEconomyScreen(
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.REASONING_DI_LAB -> ReasoningDiLabScreen(
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.SCIENCE_DIAGRAMS_LAB -> ScienceDiagramsLabScreen(
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.CONFUSABLE_HINDI_ENG -> ConfusableHindiEngScreen(
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.ENVIRONMENT_ECOLOGY_HUB -> EnvironmentEcologyHubScreen(
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.DESCRIPTIVE_EVALUATOR -> DescriptiveEvaluatorScreen(
                                onBack = { activeOverlay = null }
                            )
                            ActiveToolOverlay.PHOTO_RESIZER -> PhotoResizerScreen(
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.RESUME_MAKER -> ResumeMakerScreen(
                                aiService = aiService,
                                isOnline = isOnline,
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.IMAGE_PDF_CONVERTER -> ImagePdfConverterScreen(
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.MOBILE_PRINT -> MobilePrintScreen(
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                            ActiveToolOverlay.ADVANCE_CONTENT_VAULT -> AdvanceContentVaultScreen(
                                onBack = { activeOverlay = null },
                                onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                            )
                        }
                    } else when (currentTab) {
                        MainTab.HOME -> HomeScreen(
                            studentName = resolvedName,
                            isOnline = isOnline,
                            stats = homeStats,
                            recentDecks = recentDecks,
                            recentEssays = recentEssays,
                            onOpenTutor = { currentTab = MainTab.TUTOR },
                            onOpenFlashcards = {
                                prepSubTab = PrepSubTab.FLASHCARDS
                                currentTab = MainTab.PREP
                            },
                            onOpenQuizzes = {
                                prepSubTab = PrepSubTab.QUIZZES
                                currentTab = MainTab.PREP
                            },
                            onOpenEssays = { currentTab = MainTab.ESSAYS },
                            onOpenGovtJobs = {
                                careerSubTab = CareerSubTab.GOVT_JOBS
                                currentTab = MainTab.CAREER
                            },
                            onOpenCareerPath = {
                                careerSubTab = CareerSubTab.CAREER_PATH
                                currentTab = MainTab.CAREER
                            },
                            onOpenPaperAi = {
                                careerSubTab = CareerSubTab.PAPER_AI
                                currentTab = MainTab.CAREER
                            },
                            onOpenDeck = { deck ->
                                prepSubTab = PrepSubTab.FLASHCARDS
                                prepViewModel.openDeck(deck)
                                currentTab = MainTab.PREP
                            },
                            onOpenEssay = { essay ->
                                essayViewModel.openEssay(essay)
                                currentTab = MainTab.ESSAYS
                            },
                            onOpenSettings = { showSettings = true },
                            streakDays = streakDays,
                            dueCardsCount = dueCardsCount,
                            isSignedIn = user != null,
                            onOpenSignIn = onRequestSignIn,
                            onOpenToolOverlay = { activeOverlay = it },
                            targetExamName = targetExamName,
                            targetExamDateIso = targetExamDateIso,
                            lastReadEntry = lastReadEntry,
                            onOpenTranslator = { showTranslator = true }
                        )

                        MainTab.TUTOR -> TutorScreen(
                            viewModel = tutorViewModel,
                            isOnline = isOnline,
                            snackbarHostState = snackbarHostState
                        )

                        MainTab.PREP -> ExamPrepScreen(
                            viewModel = prepViewModel,
                            selectedSubTab = prepSubTab,
                            onSelectSubTab = { prepSubTab = it },
                            isOnline = isOnline,
                            snackbarHostState = snackbarHostState,
                            onOpenAnalytics = { activeOverlay = ActiveToolOverlay.ANALYTICS },
                            onOpenHandwritingScan = { activeOverlay = ActiveToolOverlay.HANDWRITING_SCAN },
                            onOpenStudyGroups = { activeOverlay = ActiveToolOverlay.STUDY_GROUPS },
                            onOpenOmrEvaluator = { activeOverlay = ActiveToolOverlay.OMR_EVALUATOR },
                            onOpenSubjectFacts = { activeOverlay = ActiveToolOverlay.SUBJECT_FACTS }
                        )

                        MainTab.CAREER -> CareerHubScreen(
                            viewModel = careerViewModel,
                            selectedSubTab = careerSubTab,
                            onSelectSubTab = { careerSubTab = it },
                            isOnline = isOnline,
                            snackbarHostState = snackbarHostState,
                            onAskTutor = { prompt ->
                                tutorViewModel.startNewThread()
                                currentTab = MainTab.TUTOR
                                tutorViewModel.sendMessage(prompt, isOnline)
                            },
                            onGenerateQuizTopic = { topic ->
                                prepSubTab = PrepSubTab.QUIZZES
                                currentTab = MainTab.PREP
                                prepViewModel.generateAiQuiz(
                                    topic = topic,
                                    subject = "General",
                                    difficulty = "Honors / Exam",
                                    count = 5,
                                    isOnline = isOnline
                                )
                            },
                            onOpenFlashcards = {
                                prepSubTab = PrepSubTab.FLASHCARDS
                                currentTab = MainTab.PREP
                            },
                            birthDateIso = birthDateIso,
                            examCategory = examCategory,
                            onSaveEligibility = { dob, cat ->
                                scope.launch { prefsStore.setEligibilityProfile(dob, cat) }
                            },
                            onOpenExamCalendar = { activeOverlay = ActiveToolOverlay.EXAM_CALENDAR },
                            onOpenSyllabus = { activeOverlay = ActiveToolOverlay.SYLLABUS },
                            onOpenOmrEvaluator = { activeOverlay = ActiveToolOverlay.OMR_EVALUATOR },
                            onOpenSubjectFacts = { activeOverlay = ActiveToolOverlay.SUBJECT_FACTS }
                        )

                        MainTab.ESSAYS -> EssaysScreen(
                            viewModel = essayViewModel,
                            isOnline = isOnline,
                            preferredCitationStyle = preferredCitation,
                            snackbarHostState = snackbarHostState
                        )
                    }
                }
            }
        }
        if (currentTab == MainTab.HOME && activeOverlay == null) {
            FloatingTranslatorPill(
                maxWidthDp = maxWidth.value,
                maxHeightDp = maxHeight.value,
                onClick = { showTranslator = true }
            )
        }
    }

    if (showTranslator && currentTab == MainTab.HOME && activeOverlay == null) {
        GlobalTranslatorBottomSheet(
            isOnline = isOnline,
            featureStore = featureStore,
            onDismiss = { showTranslator = false },
            onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
        )
    }

    val contextForBackup = androidx.compose.ui.platform.LocalContext.current
    val backupSaveLauncher = androidx.activity.compose.rememberLauncherForActivityResult(
        contract = androidx.activity.result.contract.ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            scope.launch {
                runCatching {
                    val json = toolsViewModel.buildBackupJson()
                    contextForBackup.contentResolver.openOutputStream(uri)?.use { out ->
                        out.write(json.toByteArray(Charsets.UTF_8))
                    } ?: error("Could not open backup destination.")
                }.onSuccess {
                    snackbarHostState.showSnackbar("Full offline backup exported!")
                }.onFailure { err ->
                    snackbarHostState.showSnackbar("Backup failed: ${err.localizedMessage}")
                }
            }
        }
    }
    val backupRestoreLauncher = androidx.activity.compose.rememberLauncherForActivityResult(
        contract = androidx.activity.result.contract.ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                runCatching {
                    contextForBackup.contentResolver.openInputStream(uri)?.use { input ->
                        input.bufferedReader(Charsets.UTF_8).readText()
                    } ?: error("Could not read backup file.")
                }.onSuccess { text ->
                    toolsViewModel.restoreBackupJson(text)
                }.onFailure { err ->
                    snackbarHostState.showSnackbar("Could not open file: ${err.localizedMessage}")
                }
            }
        }
    }

    if (showSettings) {
        SettingsBottomSheet(
            studentName = studentName,
            darkModeOverride = darkModeOverride,
            preferredCitation = preferredCitation,
            isOnline = isOnline,
            contentLanguage = com.example.data.LocalStudyLanguage.current,
            contentZoomScale = contentZoomScale,
            signedInName = user?.displayName,
            signedInEmail = user?.email,
            onDismiss = { showSettings = false },
            onSaveStudentName = { name -> scope.launch { prefsStore.setStudentName(name) } },
            onThemeChange = { override -> scope.launch { prefsStore.setThemeMode(override) } },
            onCitationChange = { style -> scope.launch { prefsStore.setCitationStyle(style) } },
            onContentLanguageChange = { lang -> scope.launch { prefsStore.setContentLanguage(lang) } },
            onContentZoomChange = { scale -> scope.launch { prefsStore.setContentZoom(scale) } },
            onExportBackup = { backupSaveLauncher.launch("ScholarDesk_Backup.json") },
            onRestoreBackup = { backupRestoreLauncher.launch(arrayOf("application/json", "text/plain")) },
            onCheckUpdates = { showUpdateDialog = true },
            onDeleteAllLocalData = { toolsViewModel.deleteAllLocalData() },
            onSignIn = if (user == null) onRequestSignIn else null,
            onSignOut = if (user != null) {
                {
                    signOutScholar(
                        credentialManager = credentialManager,
                        scope = scope
                    )
                }
            } else null
        )
    }

    if (showUpdateDialog) {
        AppUpdateDialog(
            onDismiss = { showUpdateDialog = false },
            onMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
        )
    }
}

private fun tabIcon(tab: MainTab, selected: Boolean) = when (tab) {
    MainTab.HOME -> if (selected) Icons.Rounded.Home else Icons.Outlined.Home
    MainTab.TUTOR -> if (selected) Icons.Rounded.AutoAwesome else Icons.Outlined.AutoAwesome
    MainTab.PREP -> if (selected) Icons.Rounded.School else Icons.Outlined.School
    MainTab.CAREER -> if (selected) Icons.Rounded.Work else Icons.Outlined.WorkOutline
    MainTab.ESSAYS -> if (selected) Icons.Rounded.EditNote else Icons.Outlined.EditNote
}
