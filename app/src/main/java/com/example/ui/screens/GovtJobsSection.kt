package com.example.ui.screens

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.FactCheck
import androidx.compose.material.icons.rounded.FilterList
import androidx.compose.material.icons.rounded.Grading
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.AlertDialog
import com.example.data.GOVT_JOB_CATEGORIES
import com.example.data.model.ELIGIBILITY_CATEGORIES
import com.example.data.model.EligibilityCheck
import com.example.data.model.EligibilityStatus
import com.example.data.model.GovtJobInfo
import com.example.data.model.QUALIFICATION_OPTIONS
import com.example.data.model.checkJobEligibility

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun GovtJobsSection(
    jobs: List<GovtJobInfo>,
    searchQuery: String,
    selectedCategory: String,
    selectedQualifications: Set<String>,
    bookmarkedIds: Set<String>,
    bookmarkedOnly: Boolean,
    onSearchChange: (String) -> Unit,
    onSelectCategory: (String) -> Unit,
    onToggleQualification: (String) -> Unit,
    onClearQualifications: () -> Unit,
    onToggleBookmarkedOnly: () -> Unit,
    onToggleBookmark: (GovtJobInfo) -> Unit,
    onAskTutor: (String) -> Unit,
    onGenerateQuiz: (String) -> Unit,
    birthDateIso: String = "",
    examCategory: String = "General",
    onSaveEligibility: (birthDateIso: String, category: String) -> Unit = { _, _ -> },
    onOpenExamCalendar: () -> Unit = {},
    onOpenSyllabus: () -> Unit = {},
    onOpenOmrEvaluator: () -> Unit = {},
    onOpenSubjectFacts: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var selectedJob by remember { mutableStateOf<GovtJobInfo?>(null) }
    var showQualSheet by remember { mutableStateOf(false) }
    var showEligibilityDialog by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxSize()) {
        // Search + Filter Controls
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchChange,
                placeholder = { Text("Search UPSC, SSC, Banking, Rail, Diploma…") },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchChange("") }) {
                            Icon(Icons.Rounded.Close, contentDescription = "Clear search")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("govt_jobs_search_input")
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilterChip(
                    selected = selectedQualifications.isNotEmpty(),
                    onClick = { showQualSheet = true },
                    label = {
                        Text(
                            text = if (selectedQualifications.isEmpty()) "Qualifications"
                            else "Quals (${selectedQualifications.size})",
                            style = MaterialTheme.typography.labelMedium
                        )
                    },
                    leadingIcon = {
                        Icon(
                            Icons.Rounded.FilterList,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                    ),
                    modifier = Modifier.testTag("govt_jobs_qual_filter_chip")
                )

                FilterChip(
                    selected = bookmarkedOnly,
                    onClick = onToggleBookmarkedOnly,
                    label = {
                        Text("Saved (${bookmarkedIds.size})", style = MaterialTheme.typography.labelMedium)
                    },
                    leadingIcon = {
                        Icon(
                            if (bookmarkedOnly) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                    ),
                    modifier = Modifier.testTag("govt_jobs_saved_chip")
                )

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "${jobs.size} roles",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Category chip strip
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                GOVT_JOB_CATEGORIES.forEach { category ->
                    val selected = category == selectedCategory
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectCategory(category) },
                        label = { Text(category, style = MaterialTheme.typography.labelMedium) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.tertiaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    )
                }
            }

            // Eligibility Checker & Companion Tools Strip
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = birthDateIso.isNotBlank(),
                    onClick = { showEligibilityDialog = true },
                    label = {
                        Text(
                            if (birthDateIso.isBlank()) "Check Age Eligibility"
                            else "Eligibility: $examCategory",
                            style = MaterialTheme.typography.labelMedium
                        )
                    },
                    leadingIcon = {
                        Icon(Icons.Rounded.VerifiedUser, contentDescription = null, modifier = Modifier.size(16.dp))
                    },
                    modifier = Modifier.testTag("open_eligibility_checker_chip")
                )
                FilterChip(
                    selected = false,
                    onClick = onOpenExamCalendar,
                    label = { Text("Exam Calendar", style = MaterialTheme.typography.labelMedium) },
                    leadingIcon = {
                        Icon(Icons.Rounded.CalendarMonth, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                )
                FilterChip(
                    selected = false,
                    onClick = onOpenSyllabus,
                    label = { Text("Syllabus Tracker", style = MaterialTheme.typography.labelMedium) },
                    leadingIcon = {
                        Icon(Icons.Rounded.Checklist, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                )
                FilterChip(
                    selected = false,
                    onClick = onOpenSubjectFacts,
                    label = { Text("Exam Facts", style = MaterialTheme.typography.labelMedium) },
                    leadingIcon = {
                        Icon(Icons.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                    },
                    modifier = Modifier.testTag("govt_open_facts_chip")
                )
                FilterChip(
                    selected = false,
                    onClick = onOpenOmrEvaluator,
                    label = { Text("OMR Check", style = MaterialTheme.typography.labelMedium) },
                    leadingIcon = {
                        Icon(Icons.Rounded.FactCheck, contentDescription = null, modifier = Modifier.size(16.dp))
                    },
                    modifier = Modifier.testTag("govt_open_omr_chip")
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        if (jobs.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(28.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AccountBalance,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(44.dp)
                    )
                    Text("No matching government jobs", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = "Try clearing a qualification filter, switching categories, or broadening your search.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (selectedQualifications.isNotEmpty() || selectedCategory != "All" || bookmarkedOnly) {
                        TextButton(onClick = {
                            onClearQualifications()
                            onSelectCategory("All")
                            if (bookmarkedOnly) onToggleBookmarkedOnly()
                            onSearchChange("")
                        }) {
                            Text("Reset all filters")
                        }
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(jobs, key = { it.id }) { job ->
                    val eligibility = if (birthDateIso.isNotBlank()) {
                        checkJobEligibility(job, birthDateIso, examCategory)
                    } else null
                    GovtJobCard(
                        job = job,
                        isBookmarked = job.id in bookmarkedIds,
                        eligibility = eligibility,
                        onClick = { selectedJob = job },
                        onToggleBookmark = { onToggleBookmark(job) }
                    )
                }
                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }

    selectedJob?.let { job ->
        GovtJobDetailSheet(
            job = job,
            isBookmarked = job.id in bookmarkedIds,
            onDismiss = { selectedJob = null },
            onToggleBookmark = { onToggleBookmark(job) },
            onAskTutor = {
                selectedJob = null
                onAskTutor(
                    "Build a focused 4-week study plan and key syllabus breakdown for ${job.title} (${job.organization}). Exam pattern: ${job.examPattern.joinToString(" | ")}"
                )
            },
            onGenerateQuiz = {
                selectedJob = null
                onGenerateQuiz("${job.organization} ${job.title.substringBefore(" (")} Practice")
            }
        )
    }

    if (showQualSheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { showQualSheet = false },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Filter by Qualifications", style = MaterialTheme.typography.headlineSmall)
                        Text(
                            "Select multiple options to see every exam you qualify for.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (selectedQualifications.isNotEmpty()) {
                        TextButton(onClick = onClearQualifications) {
                            Text("Clear")
                        }
                    }
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    QUALIFICATION_OPTIONS.forEach { qual ->
                        val selected = qual in selectedQualifications
                        FilterChip(
                            selected = selected,
                            onClick = { onToggleQualification(qual) },
                            label = { Text(qual, style = MaterialTheme.typography.labelMedium) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        )
                    }
                }
                Button(
                    onClick = { showQualSheet = false },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Apply (${jobs.size} matching roles)")
                }
            }
        }
    }
    if (showEligibilityDialog) {
        var dobInput by remember(birthDateIso) { mutableStateOf(birthDateIso) }
        var categoryPick by remember(examCategory) { mutableStateOf(examCategory) }
        AlertDialog(
            onDismissRequest = { showEligibilityDialog = false },
            title = { Text("Eligibility Quick-Checker") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        "Enter your Date of Birth and reservation category to see age eligibility across every role instantly.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedTextField(
                        value = dobInput,
                        onValueChange = { dobInput = it },
                        label = { Text("Date of Birth (YYYY-MM-DD)") },
                        placeholder = { Text("2001-05-14") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("eligibility_dob_input")
                    )
                    Text("Category", style = MaterialTheme.typography.labelLarge)
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        ELIGIBILITY_CATEGORIES.forEach { cat ->
                            FilterChip(
                                selected = cat == categoryPick,
                                onClick = { categoryPick = cat },
                                label = { Text(cat, style = MaterialTheme.typography.labelSmall) }
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    onSaveEligibility(dobInput, categoryPick)
                    showEligibilityDialog = false
                }) { Text("Check Roles") }
            },
            dismissButton = {
                TextButton(onClick = {
                    onSaveEligibility("", "General")
                    showEligibilityDialog = false
                }) { Text("Clear") }
            }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun GovtJobCard(
    job: GovtJobInfo,
    isBookmarked: Boolean,
    eligibility: EligibilityCheck?,
    onClick: () -> Unit,
    onToggleBookmark: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .testTag("govt_job_card_${job.id}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "${job.category} • ${job.organization}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Text(
                        text = job.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier.testTag("bookmark_job_${job.id}")
                ) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = if (isBookmarked) "Remove bookmark" else "Bookmark job",
                        tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (eligibility != null) {
                val (bg, fg) = when (eligibility.status) {
                    EligibilityStatus.ELIGIBLE -> MaterialTheme.colorScheme.tertiaryContainer to MaterialTheme.colorScheme.onTertiaryContainer
                    EligibilityStatus.RELAXED_ELIGIBLE -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
                    EligibilityStatus.OVER_AGE -> MaterialTheme.colorScheme.errorContainer to MaterialTheme.colorScheme.onErrorContainer
                    else -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
                }
                Surface(color = bg, shape = RoundedCornerShape(8.dp)) {
                    Text(
                        text = "${eligibility.status.label} • ${eligibility.note}",
                        style = MaterialTheme.typography.labelSmall,
                        color = fg,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                JobMetaPill(
                    icon = Icons.Rounded.Payments,
                    text = job.salaryRange.substringBefore("(").trim(),
                    modifier = Modifier.weight(1.2f)
                )
                JobMetaPill(
                    icon = Icons.Rounded.Timer,
                    text = job.ageLimit.substringBefore("•").trim(),
                    modifier = Modifier.weight(0.8f)
                )
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                job.qualificationTags.take(5).forEach { tag ->
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = tag,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            Text(
                text = "Tap for exam pattern, marking scheme, pay level & perks",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun JobMetaPill(
    icon: ImageVector,
    text: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.tertiary,
            modifier = Modifier.size(15.dp)
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GovtJobDetailSheet(
    job: GovtJobInfo,
    isBookmarked: Boolean,
    onDismiss: () -> Unit,
    onToggleBookmark: () -> Unit,
    onAskTutor: () -> Unit,
    onGenerateQuiz: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "${job.category} • ${job.organization}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(text = job.title, style = MaterialTheme.typography.headlineSmall)
                }
                IconButton(onClick = onToggleBookmark) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = if (isBookmarked) "Remove bookmark" else "Save job",
                        tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            DetailInfoBlock(
                icon = Icons.Rounded.School,
                title = "Educational Qualification",
                body = job.educationDetail
            )

            DetailInfoBlock(
                icon = Icons.Rounded.Timer,
                title = "Age Limit & Relaxations",
                body = "${job.ageLimit}\n${job.ageRelaxation}"
            )

            DetailInfoBlock(
                icon = Icons.Rounded.FactCheck,
                title = "Exam Pattern & Stages",
                bulletItems = job.examPattern
            )

            DetailInfoBlock(
                icon = Icons.Rounded.Grading,
                title = "Marking Scheme & Negative Marking",
                body = job.markingScheme
            )

            DetailInfoBlock(
                icon = Icons.Rounded.Payments,
                title = "Salary & Pay Level",
                body = "${job.salaryRange}\nLevel: ${job.payLevel}"
            )

            DetailInfoBlock(
                icon = Icons.Rounded.CardGiftcard,
                title = "Perks & Benefits",
                bulletItems = job.perks
            )

            Surface(
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Prep Note: ${job.selectionNote}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.padding(12.dp)
                )
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onGenerateQuiz,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("job_detail_quiz_button")
                ) {
                    Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Practice Quiz", maxLines = 1)
                }
                Button(
                    onClick = onAskTutor,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("job_detail_tutor_button")
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Prep Plan", maxLines = 1)
                }
            }
        }
    }
}

@Composable
private fun DetailInfoBlock(
    icon: ImageVector,
    title: String,
    body: String = "",
    bulletItems: List<String> = emptyList()
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                    shape = CircleShape,
                    modifier = Modifier.size(28.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(15.dp)
                        )
                    }
                }
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
            }
            if (body.isNotBlank()) {
                Text(
                    text = body,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            bulletItems.forEach { bullet ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Top) {
                    Text("•", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                    Text(
                        text = bullet,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
