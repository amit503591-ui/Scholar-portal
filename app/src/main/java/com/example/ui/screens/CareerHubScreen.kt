package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.CareerSubTab
import com.example.ui.components.ConnectivityPill
import com.example.ui.viewmodel.CareerViewModel

@Composable
fun CareerHubScreen(
    viewModel: CareerViewModel,
    selectedSubTab: CareerSubTab,
    onSelectSubTab: (CareerSubTab) -> Unit,
    isOnline: Boolean,
    snackbarHostState: SnackbarHostState,
    onAskTutor: (String) -> Unit,
    onGenerateQuizTopic: (String) -> Unit,
    onOpenFlashcards: () -> Unit,
    birthDateIso: String = "",
    examCategory: String = "General",
    onSaveEligibility: (birthDateIso: String, category: String) -> Unit = { _, _ -> },
    onOpenExamCalendar: () -> Unit = {},
    onOpenSyllabus: () -> Unit = {},
    onOpenOmrEvaluator: () -> Unit = {},
    onOpenSubjectFacts: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.consumeSnackbar()
        }
    }

    val jobs by viewModel.filteredJobs.collectAsStateWithLifecycle()
    val jobSearch by viewModel.jobSearchQuery.collectAsStateWithLifecycle()
    val jobCategory by viewModel.selectedJobCategory.collectAsStateWithLifecycle()
    val selectedQuals by viewModel.selectedQualifications.collectAsStateWithLifecycle()
    val bookmarkedIds by viewModel.bookmarkedJobIds.collectAsStateWithLifecycle()
    val bookmarkedOnly by viewModel.bookmarkedOnly.collectAsStateWithLifecycle()

    val focusGoal by viewModel.focusGoal.collectAsStateWithLifecycle()
    val careerAiState by viewModel.careerAiState.collectAsStateWithLifecycle()
    val activeCareerResult by viewModel.activeCareerResult.collectAsStateWithLifecycle()
    val savedCareerPlans by viewModel.savedCareerPlans.collectAsStateWithLifecycle()

    val sources by viewModel.sources.collectAsStateWithLifecycle()
    val isExtracting by viewModel.isExtractingSource.collectAsStateWithLifecycle()
    val paperAiState by viewModel.paperAiState.collectAsStateWithLifecycle()
    val activePaperTitle by viewModel.activePaperTitle.collectAsStateWithLifecycle()
    val activePaperResult by viewModel.activePaperResult.collectAsStateWithLifecycle()
    val savedPaperAnalyses by viewModel.savedPaperAnalyses.collectAsStateWithLifecycle()

    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_career_banner)
    } else null

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
        ) {
            // Compact Editorial Header
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Career & Exams",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Govt jobs, career roadmaps & paper analyzer",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    ConnectivityPill(isOnline = isOnline)
                }

                // Compact Hero Banner
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(92.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        AsyncImage(
                            model = R.drawable.img_career_banner,
                            contentDescription = "Career pathways and exam preparation banner",
                            placeholder = previewPainter,
                            error = previewPainter,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(RoundedCornerShape(18.dp))
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        0f to MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                                        0.65f to MaterialTheme.colorScheme.surface.copy(alpha = 0.65f),
                                        1f to Color.Transparent
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .padding(horizontal = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = when (selectedSubTab) {
                                    CareerSubTab.GOVT_JOBS -> "All Government Jobs Guide"
                                    CareerSubTab.CAREER_PATH -> "Multi-Qualification Planner"
                                    CareerSubTab.PAPER_AI -> "AI Paper & Link Comparator"
                                },
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = when (selectedSubTab) {
                                    CareerSubTab.GOVT_JOBS -> "Qualifications, age limits, exam patterns, salary & perks"
                                    CareerSubTab.CAREER_PATH -> "Combine diplomas, certs & degrees for tailored paths"
                                    CareerSubTab.PAPER_AI -> "Spot the most asked topics & questions across files"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Segmented Sub-Navigation
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    CareerSubTab.entries.forEachIndexed { index, subTab ->
                        SegmentedButton(
                            selected = selectedSubTab == subTab,
                            onClick = { onSelectSubTab(subTab) },
                            shape = SegmentedButtonDefaults.itemShape(
                                index = index,
                                count = CareerSubTab.entries.size
                            ),
                            modifier = Modifier.testTag("career_subtab_${subTab.name.lowercase()}")
                        ) {
                            Text(
                                text = subTab.label,
                                style = MaterialTheme.typography.labelMedium,
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            // Active Sub-Section
            Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                when (selectedSubTab) {
                    CareerSubTab.GOVT_JOBS -> GovtJobsSection(
                        jobs = jobs,
                        searchQuery = jobSearch,
                        selectedCategory = jobCategory,
                        selectedQualifications = selectedQuals,
                        bookmarkedIds = bookmarkedIds,
                        bookmarkedOnly = bookmarkedOnly,
                        onSearchChange = viewModel::updateJobSearch,
                        onSelectCategory = viewModel::selectJobCategory,
                        onToggleQualification = viewModel::toggleQualification,
                        onClearQualifications = viewModel::clearQualifications,
                        onToggleBookmarkedOnly = viewModel::toggleBookmarkedOnly,
                        onToggleBookmark = viewModel::toggleBookmark,
                        onAskTutor = onAskTutor,
                        onGenerateQuiz = onGenerateQuizTopic,
                        birthDateIso = birthDateIso,
                        examCategory = examCategory,
                        onSaveEligibility = onSaveEligibility,
                        onOpenExamCalendar = onOpenExamCalendar,
                        onOpenSyllabus = onOpenSyllabus,
                        onOpenOmrEvaluator = onOpenOmrEvaluator,
                        onOpenSubjectFacts = onOpenSubjectFacts
                    )

                    CareerSubTab.CAREER_PATH -> CareerPathSection(
                        selectedQualifications = selectedQuals,
                        focusGoal = focusGoal,
                        aiState = careerAiState,
                        activeResult = activeCareerResult,
                        savedPlans = savedCareerPlans,
                        isOnline = isOnline,
                        onToggleQualification = viewModel::toggleQualification,
                        onClearQualifications = viewModel::clearQualifications,
                        onSelectFocusGoal = viewModel::selectFocusGoal,
                        onGenerateRoadmap = { interests -> viewModel.generateCareerRoadmap(interests, isOnline) },
                        onClearError = viewModel::clearCareerError,
                        onOpenSavedPlan = viewModel::openSavedCareerPlan,
                        onDeleteSavedPlan = viewModel::deleteSavedCareerPlan,
                        onJumpToGovtJobs = { onSelectSubTab(CareerSubTab.GOVT_JOBS) },
                        onJumpToPaperAi = { onSelectSubTab(CareerSubTab.PAPER_AI) }
                    )

                    CareerSubTab.PAPER_AI -> PaperAnalyzerSection(
                        sources = sources,
                        isExtracting = isExtracting,
                        aiState = paperAiState,
                        activeTitle = activePaperTitle,
                        activeResult = activePaperResult,
                        savedAnalyses = savedPaperAnalyses,
                        isOnline = isOnline,
                        onAddUri = { uri -> viewModel.addSourceFromUri(context, uri) },
                        onAddUrl = { url -> viewModel.addSourceFromUrl(url, isOnline) },
                        onAddPastedText = viewModel::addPastedText,
                        onRemoveSource = viewModel::removeSource,
                        onClearSources = viewModel::clearSources,
                        onCompare = { exam -> viewModel.compareSources(exam, isOnline) },
                        onClearError = viewModel::clearPaperError,
                        onOpenSavedAnalysis = viewModel::openSavedPaperAnalysis,
                        onDeleteSavedAnalysis = viewModel::deleteSavedPaperAnalysis,
                        onSaveToFlashcards = { result, title ->
                            viewModel.savePaperResultToFlashcards(result, title, onOpenFlashcards)
                        },
                        onAskTutor = onAskTutor,
                        onGenerateQuiz = onGenerateQuizTopic
                    )
                }
            }
        }
    }
}
