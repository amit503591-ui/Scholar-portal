package com.example.ui.screens

import android.graphics.Bitmap
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.rounded.AddPhotoAlternate
import androidx.compose.material.icons.rounded.Analytics
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.FactCheck
import androidx.compose.material.icons.rounded.HelpOutline
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.UploadFile
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.DocumentExporter
import com.example.core.loadScaledBitmap
import com.example.core.loadThumbnailBitmap
import com.example.data.model.EvaluatedQuestionItem
import com.example.data.model.MarkingPreset
import com.example.data.model.PaperOmrEvaluationResult
import com.example.ui.components.OfflineNoticeBanner
import com.example.ui.viewmodel.ToolStatus
import com.example.ui.viewmodel.ToolsViewModel
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material3.TextButton
import java.io.File
import kotlinx.coroutines.launch
import java.util.Locale

private enum class OmrMode(val code: String, val label: String) {
    SOLVE("SOLVE_PAPER", "Solve Paper"),
    CHECK_OMR("CHECK_OMR", "Check OMR Sheet")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OmrEvaluatorScreen(
    toolsViewModel: ToolsViewModel,
    isOnline: Boolean,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit,
    onOpenSimulator: (() -> Unit)? = null
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val status by toolsViewModel.status.collectAsStateWithLifecycle()
    val result by toolsViewModel.omrResult.collectAsStateWithLifecycle()

    var mode by remember { mutableStateOf(OmrMode.CHECK_OMR) }
    var examTitle by remember { mutableStateOf("") }
    var paperUrl by remember { mutableStateOf("") }
    var questionOrKeyText by remember { mutableStateOf("") }
    var studentResponsesText by remember { mutableStateOf("") }
    val questionUris = remember { mutableStateListOf<Uri>() }
    val questionThumbs = remember { mutableStateListOf<Bitmap?>() }
    var cachedPdfFile by remember { mutableStateOf<File?>(null) }
    var cachedPdfPages by remember { mutableStateOf(0) }
    var cachedPdfName by remember { mutableStateOf("") }
    var omrBitmap by remember { mutableStateOf<Bitmap?>(null) }

    var useCustomMarking by remember { mutableStateOf(false) }
    var selectedPreset by remember { mutableStateOf(MarkingPreset.NEET_JEE) }
    var customPositive by remember { mutableStateOf("4") }
    var customNegative by remember { mutableStateOf("1") }

    val resolvedPositive = if (useCustomMarking) {
        customPositive.toFloatOrNull()?.coerceAtLeast(0f) ?: 1f
    } else selectedPreset.positiveMarks

    val resolvedNegative = if (useCustomMarking) {
        customNegative.toFloatOrNull()?.coerceAtLeast(0f) ?: 0f
    } else selectedPreset.negativeMarks

    val questionPhotoPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickMultipleVisualMedia(maxItems = 50)
    ) { uris: List<Uri> ->
        if (uris.isNotEmpty()) {
            scope.launch {
                val remaining = (60 - questionUris.size).coerceAtLeast(0)
                val toAdd = uris.take(remaining)
                toAdd.forEach { uri ->
                    questionUris.add(uri)
                    questionThumbs.add(loadThumbnailBitmap(context, uri, maxDimension = 180))
                }
                if (uris.size > remaining) {
                    onShowMessage("Added $remaining pages (max 60 pages per run).")
                } else {
                    onShowMessage("Added ${toAdd.size} page(s) • Total ${questionUris.size}")
                }
            }
        }
    }

    val omrPhotoPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            scope.launch {
                omrBitmap = loadScaledBitmap(context, uri, maxDimension = 1280)
            }
        }
    }

    val documentPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            toolsViewModel.extractDocumentTextForOmr(
                context = context,
                uri = uri,
                onExtracted = { extracted, fileName ->
                    questionOrKeyText = extracted.take(120_000)
                    if (examTitle.isBlank()) {
                        examTitle = fileName.substringBeforeLast('.').take(48)
                    }
                },
                onPdfLoaded = { file, pages, fileName ->
                    cachedPdfFile = file
                    cachedPdfPages = pages
                    cachedPdfName = fileName
                    if (examTitle.isBlank()) {
                        examTitle = fileName.substringBeforeLast('.').take(48)
                    }
                }
            )
        }
    }

    val isLoading = status is ToolStatus.Loading

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Top bar
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("omr_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Paper Solver & OMR Check",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Text(
                            text = "Scan papers for solutions or verify OMR marks & deductions",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            if (!isOnline) {
                item {
                    OfflineNoticeBanner(
                        visible = true,
                        message = "Offline Smart Mode: paste Answer Key (1:A, 2:B…) & Student Answers (1:A, 2:C…) to check marks offline. Reconnect to scan photos/PDFs or fetch links."
                    )
                }
            }

            // Mode toggle
            item {
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    OmrMode.entries.forEachIndexed { idx, entry ->
                        SegmentedButton(
                            selected = mode == entry,
                            onClick = { mode = entry },
                            shape = SegmentedButtonDefaults.itemShape(idx, OmrMode.entries.size),
                            modifier = Modifier.testTag("omr_mode_${entry.name.lowercase()}")
                        ) {
                            Text(entry.label, maxLines = 1)
                        }
                    }
                }
            }

            // Exam title
            item {
                OutlinedTextField(
                    value = examTitle,
                    onValueChange = { examTitle = it },
                    label = { Text("Exam / Paper Title (optional)") },
                    placeholder = { Text("e.g., SSC CGL Mock 4, NEET Bio Set B, BPSC Prelims") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("omr_exam_title_input")
                )
            }

            // Question Paper / Answer Key Input Card
            item {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                Icons.Rounded.Description,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (mode == OmrMode.CHECK_OMR) {
                                        "1. Question Paper or Answer Key"
                                    } else {
                                        "Question Paper Pages or Text"
                                    },
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = "Upload 30+ photos (up to 60), import multi-page PDF/DOCX, fetch from link, or paste key",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    questionPhotoPicker.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("omr_pick_question_photos_button")
                            ) {
                                Icon(Icons.Rounded.AddPhotoAlternate, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(if (questionUris.isEmpty()) "Add Photos (60)" else "Add More (${questionUris.size})", maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = {
                                    documentPicker.launch(
                                        arrayOf(
                                            "application/pdf",
                                            "text/plain",
                                            "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
                                        )
                                    )
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("omr_pick_doc_button")
                            ) {
                                Icon(Icons.Rounded.UploadFile, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("PDF / DOC", maxLines = 1)
                            }
                        }

                        // Fetch question paper or answer key directly from link
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = paperUrl,
                                onValueChange = { paperUrl = it },
                                label = { Text("Fetch from link (PDF / DOCX / web)") },
                                placeholder = { Text("https://example.com/paper.pdf") },
                                leadingIcon = { Icon(Icons.Rounded.Link, contentDescription = null) },
                                singleLine = true,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("omr_url_input")
                            )
                            Button(
                                onClick = {
                                    toolsViewModel.fetchOmrPaperFromUrl(
                                        context = context,
                                        rawUrl = paperUrl,
                                        isOnline = isOnline,
                                        onTextLoaded = { txt, name ->
                                            questionOrKeyText = txt.take(120_000)
                                            if (examTitle.isBlank()) examTitle = name.substringBeforeLast('.').take(48)
                                        },
                                        onPdfLoaded = { file, pages, name ->
                                            cachedPdfFile = file
                                            cachedPdfPages = pages
                                            cachedPdfName = name
                                            if (examTitle.isBlank()) examTitle = name.substringBeforeLast('.').take(48)
                                        }
                                    )
                                },
                                enabled = !isLoading && paperUrl.isNotBlank(),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .height(54.dp)
                                    .testTag("omr_fetch_url_button")
                            ) {
                                Text("Fetch")
                            }
                        }

                        if (cachedPdfFile != null && cachedPdfPages > 0) {
                            Surface(
                                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "PDF ready: $cachedPdfName ($cachedPdfPages pages — scanned in batches of 4)",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                                        modifier = Modifier.weight(1f)
                                    )
                                    IconButton(onClick = {
                                        cachedPdfFile = null
                                        cachedPdfPages = 0
                                        cachedPdfName = ""
                                    }) {
                                        Icon(Icons.Rounded.Close, contentDescription = "Remove PDF")
                                    }
                                }
                            }
                        }

                        if (questionUris.isNotEmpty()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${questionUris.size} photo page(s) queued (max 60, processed 4 per batch)",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                TextButton(onClick = {
                                    questionUris.clear()
                                    questionThumbs.clear()
                                }) {
                                    Text("Clear all")
                                }
                            }
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                itemsIndexed(questionUris) { idx, _ ->
                                    val thumb = questionThumbs.getOrNull(idx)
                                    Box {
                                        if (thumb != null) {
                                            Image(
                                                bitmap = thumb.asImageBitmap(),
                                                contentDescription = "Question paper page ${idx + 1}",
                                                contentScale = ContentScale.Crop,
                                                modifier = Modifier
                                                    .size(76.dp)
                                                    .clip(RoundedCornerShape(10.dp))
                                            )
                                        } else {
                                            Surface(
                                                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                                                shape = RoundedCornerShape(10.dp),
                                                modifier = Modifier.size(76.dp)
                                            ) {
                                                Box(contentAlignment = Alignment.Center) {
                                                    Text("P${idx + 1}", style = MaterialTheme.typography.labelMedium)
                                                }
                                            }
                                        }
                                        Surface(
                                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                                            shape = RoundedCornerShape(6.dp),
                                            modifier = Modifier
                                                .align(Alignment.BottomStart)
                                                .padding(3.dp)
                                        ) {
                                            Text(
                                                text = "#${idx + 1}",
                                                style = MaterialTheme.typography.labelSmall,
                                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                                            )
                                        }
                                        IconButton(
                                            onClick = {
                                                questionUris.removeAt(idx)
                                                if (idx < questionThumbs.size) questionThumbs.removeAt(idx)
                                            },
                                            modifier = Modifier.align(Alignment.TopEnd)
                                        ) {
                                            Surface(
                                                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                                                shape = RoundedCornerShape(12.dp)
                                            ) {
                                                Icon(
                                                    Icons.Rounded.Close,
                                                    contentDescription = "Remove page ${idx + 1}",
                                                    modifier = Modifier
                                                        .padding(3.dp)
                                                        .size(14.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        OutlinedTextField(
                            value = questionOrKeyText,
                            onValueChange = { questionOrKeyText = it },
                            label = {
                                Text(
                                    if (mode == OmrMode.CHECK_OMR) "Paste questions or answer key (works offline!)"
                                    else "Paste questions (optional)"
                                )
                            },
                            placeholder = {
                                Text("Example: 1:B, 2:A, 3:D, 4:C … or paste full MCQs")
                            },
                            minLines = 3,
                            maxLines = 6,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("omr_key_text_input")
                        )
                    }
                }
            }

            // Student OMR Sheet Upload + Marking Scheme (CHECK_OMR mode)
            if (mode == OmrMode.CHECK_OMR) {
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        shape = RoundedCornerShape(20.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    Icons.Rounded.FactCheck,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "2. Student OMR / Answer Sheet",
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Text(
                                        text = "Take a bright, flat photo of the darkened bubbles or ticked sheet",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            OutlinedButton(
                                onClick = {
                                    omrPhotoPicker.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("omr_pick_sheet_button")
                            ) {
                                Icon(Icons.Rounded.AddPhotoAlternate, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(if (omrBitmap == null) "Upload OMR / Answer Sheet Photo" else "Change OMR Sheet Photo")
                            }

                            omrBitmap?.let { bmp ->
                                Box(modifier = Modifier.fillMaxWidth()) {
                                    Image(
                                        bitmap = bmp.asImageBitmap(),
                                        contentDescription = "Uploaded OMR answer sheet",
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(180.dp)
                                            .clip(RoundedCornerShape(14.dp))
                                    )
                                    IconButton(
                                        onClick = { omrBitmap = null },
                                        modifier = Modifier.align(Alignment.TopEnd)
                                    ) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                                            shape = RoundedCornerShape(12.dp)
                                        ) {
                                            Icon(
                                                Icons.Outlined.Delete,
                                                contentDescription = "Remove OMR sheet",
                                                modifier = Modifier
                                                    .padding(4.dp)
                                                    .size(18.dp)
                                            )
                                        }
                                    }
                                }
                            }

                            OutlinedTextField(
                                value = studentResponsesText,
                                onValueChange = { studentResponsesText = it },
                                label = { Text("Or enter marked answers (works 100% offline!)") },
                                placeholder = { Text("1:A, 2:C, 3:BLANK, 4:B, 5:MULTIPLE …") },
                                minLines = 2,
                                maxLines = 4,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("omr_student_answers_text_input")
                            )
                        }
                    }
                }

                // Marking scheme card
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        shape = RoundedCornerShape(20.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text("3. Marking Scheme", style = MaterialTheme.typography.titleMedium)
                            Text(
                                text = "Active: +${fmtMark(resolvedPositive)} for Correct • −${fmtMark(resolvedNegative)} Deduction for Wrong • 0 Unattempted",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                MarkingPreset.entries.forEach { preset ->
                                    FilterChip(
                                        selected = !useCustomMarking && selectedPreset == preset,
                                        onClick = {
                                            useCustomMarking = false
                                            selectedPreset = preset
                                        },
                                        label = {
                                            Text(
                                                "${preset.label} (${preset.detail.substringBefore(" (")})",
                                                style = MaterialTheme.typography.labelSmall
                                            )
                                        }
                                    )
                                }
                                FilterChip(
                                    selected = useCustomMarking,
                                    onClick = { useCustomMarking = true },
                                    label = { Text("Custom", style = MaterialTheme.typography.labelSmall) },
                                    modifier = Modifier.testTag("omr_custom_marking_chip")
                                )
                            }

                            if (useCustomMarking) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    OutlinedTextField(
                                        value = customPositive,
                                        onValueChange = { customPositive = it },
                                        label = { Text("Positive (+)") },
                                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                        singleLine = true,
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("omr_custom_pos_input")
                                    )
                                    OutlinedTextField(
                                        value = customNegative,
                                        onValueChange = { customNegative = it },
                                        label = { Text("Negative (−)") },
                                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                        singleLine = true,
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("omr_custom_neg_input")
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Primary Evaluate Button
            item {
                Button(
                    onClick = {
                        toolsViewModel.evaluatePaperOrOmrBatched(
                            context = context,
                            mode = mode.code,
                            questionUris = questionUris.toList(),
                            cachedPdfFile = cachedPdfFile,
                            pdfPageCount = cachedPdfPages,
                            omrSheetImage = if (mode == OmrMode.CHECK_OMR) omrBitmap else null,
                            questionOrKeyText = questionOrKeyText,
                            studentResponsesText = studentResponsesText,
                            examTitle = examTitle,
                            positiveMarks = resolvedPositive,
                            negativeMarks = resolvedNegative,
                            isOnline = isOnline
                        )
                    },
                    enabled = !isLoading,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("omr_evaluate_button")
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text((status as? ToolStatus.Loading)?.label ?: "Analyzing…")
                    } else {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            if (mode == OmrMode.CHECK_OMR) "Check OMR & Calculate Final Score"
                            else "Scan & Show All Answers"
                        )
                    }
                }
            }

            // Error Banner
            if (status is ToolStatus.Error) {
                item {
                    val err = (status as ToolStatus.Error).message
                    Surface(
                        color = MaterialTheme.colorScheme.errorContainer,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                Icons.Rounded.ErrorOutline,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onErrorContainer
                            )
                            Text(
                                err,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(onClick = { toolsViewModel.clearError() }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Dismiss error")
                            }
                        }
                    }
                }
            }

            // Evaluation Results
            result?.let { eval ->
                item {
                    OmrResultsHeaderCard(
                        result = eval,
                        onExportPdf = {
                            val text = toolsViewModel.formatOmrResultText(eval)
                            DocumentExporter.exportPdfAndShare(
                                context,
                                eval.examTitle.ifBlank { "OMR Evaluation" },
                                if (eval.mode == "CHECK_OMR") "OMR Score Report • +${fmtMark(eval.positivePerQuestion)}/−${fmtMark(eval.negativePerQuestion)}"
                                else "Question Paper Solutions",
                                text
                            ).onFailure { onShowMessage("Could not export PDF.") }
                        },
                        onExportDocx = {
                            val text = toolsViewModel.formatOmrResultText(eval)
                            DocumentExporter.exportDocxAndShare(
                                context,
                                eval.examTitle.ifBlank { "OMR Evaluation" },
                                if (eval.mode == "CHECK_OMR") "OMR Score Report" else "Question Paper Solutions",
                                text
                            ).onFailure { onShowMessage("Could not export DOCX.") }
                        },
                        onSaveNotes = { toolsViewModel.saveOmrResultToNotes(eval) },
                        onLogAnalytics = { toolsViewModel.logOmrAttemptToAnalytics(eval) },
                        onSaveMistakes = { toolsViewModel.saveWrongItemsToMistakes(eval, "OMR") },
                        onPrintBlank = {
                            DocumentExporter.exportBlankOmrPdfAndShare(
                                context,
                                eval.examTitle.ifBlank { "Exam OMR" },
                                maxOf(50, eval.totalQuestions)
                            ).onFailure { onShowMessage("Could not generate blank OMR PDF.") }
                        },
                        onOpenSimulator = onOpenSimulator
                    )
                }

                item {
                    Text(
                        text = if (eval.mode == "CHECK_OMR") {
                            "Question-by-Question Audit (${eval.totalQuestions})"
                        } else {
                            "Solved Answers & Explanations (${eval.totalQuestions})"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }

                items(eval.items, key = { "q_${it.questionNumber}_${it.status}" }) { item ->
                    EvaluatedQuestionCard(
                        item = item,
                        isOmrMode = eval.mode == "CHECK_OMR",
                        positiveMarks = eval.positivePerQuestion,
                        negativeMarks = eval.negativePerQuestion
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun OmrResultsHeaderCard(
    result: PaperOmrEvaluationResult,
    onExportPdf: () -> Unit,
    onExportDocx: () -> Unit,
    onSaveNotes: () -> Unit,
    onLogAnalytics: () -> Unit,
    onSaveMistakes: () -> Unit,
    onPrintBlank: () -> Unit,
    onOpenSimulator: (() -> Unit)?
) {
    Surface(
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("omr_result_scorecard")
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = result.examTitle.ifBlank { "Evaluation Result" },
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            if (result.summary.isNotBlank()) {
                Text(
                    text = result.summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                )
            }

            if (result.mode == "CHECK_OMR") {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Bottom
                        ) {
                            Column {
                                Text(
                                    text = "Final Net Score",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = "${fmtMark(result.finalScore)} / ${fmtMark(result.maxMarks)}",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Surface(
                                color = MaterialTheme.colorScheme.tertiaryContainer,
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(
                                    text = "${result.accuracyPct}% Accuracy",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }

                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ScoreMetricBox(
                                label = "Positive Marks",
                                value = "+${fmtMark(result.totalPositiveMarks)}",
                                valueColor = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.weight(1f)
                            )
                            ScoreMetricBox(
                                label = "Neg. Deduction",
                                value = "−${fmtMark(result.totalNegativeDeduction)}",
                                valueColor = MaterialTheme.colorScheme.error,
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ScoreMetricBox(
                                label = "Correct",
                                value = "${result.correctCount}",
                                valueColor = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.weight(1f)
                            )
                            ScoreMetricBox(
                                label = "Wrong",
                                value = "${result.wrongCount}",
                                valueColor = MaterialTheme.colorScheme.error,
                                modifier = Modifier.weight(1f)
                            )
                            ScoreMetricBox(
                                label = "Blank/Invalid",
                                value = "${result.unattemptedCount}",
                                valueColor = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            } else {
                Text(
                    text = "${result.totalQuestions} questions solved with step-by-step explanations.",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(onClick = onExportPdf) {
                    Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("PDF")
                }
                OutlinedButton(onClick = onExportDocx) {
                    Icon(Icons.Rounded.Description, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("DOCX")
                }
                OutlinedButton(onClick = onSaveNotes) {
                    Icon(Icons.Rounded.BookmarkAdd, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Save Note")
                }
                if (result.mode == "CHECK_OMR") {
                    Button(onClick = onLogAnalytics) {
                        Icon(Icons.Rounded.Analytics, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Log Score")
                    }
                    OutlinedButton(onClick = onSaveMistakes) {
                        Icon(Icons.Rounded.BookmarkAdd, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Save Wrong Qs")
                    }
                }
                OutlinedButton(onClick = onPrintBlank) {
                    Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Blank OMR PDF")
                }
                if (onOpenSimulator != null) {
                    OutlinedButton(onClick = onOpenSimulator) {
                        Text("Bubble Simulator")
                    }
                }
            }
        }
    }
}

@Composable
private fun ScoreMetricBox(
    label: String,
    value: String,
    valueColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                color = valueColor,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun EvaluatedQuestionCard(
    item: EvaluatedQuestionItem,
    isOmrMode: Boolean,
    positiveMarks: Float,
    negativeMarks: Float
) {
    val upperStatus = item.status.uppercase(Locale.US)
    val (badgeBg, badgeFg, badgeIcon, markDelta) = when (upperStatus) {
        "CORRECT" -> Quadruple(
            MaterialTheme.colorScheme.tertiaryContainer,
            MaterialTheme.colorScheme.onTertiaryContainer,
            Icons.Rounded.CheckCircle,
            "+${fmtMark(positiveMarks)}"
        )
        "WRONG" -> Quadruple(
            MaterialTheme.colorScheme.errorContainer,
            MaterialTheme.colorScheme.onErrorContainer,
            Icons.Rounded.ErrorOutline,
            "−${fmtMark(negativeMarks)}"
        )
        "SOLVED" -> Quadruple(
            MaterialTheme.colorScheme.primaryContainer,
            MaterialTheme.colorScheme.onPrimaryContainer,
            Icons.Rounded.CheckCircle,
            ""
        )
        else -> Quadruple(
            MaterialTheme.colorScheme.secondaryContainer,
            MaterialTheme.colorScheme.onSecondaryContainer,
            Icons.Rounded.HelpOutline,
            "0.00"
        )
    }

    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Q${item.questionNumber}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Surface(color = badgeBg, shape = RoundedCornerShape(8.dp)) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(badgeIcon, contentDescription = null, tint = badgeFg, modifier = Modifier.size(14.dp))
                            Text(upperStatus, style = MaterialTheme.typography.labelSmall, color = badgeFg)
                        }
                    }
                }
                if (isOmrMode && markDelta.isNotBlank()) {
                    Text(
                        text = "$markDelta marks",
                        style = MaterialTheme.typography.labelLarge,
                        color = badgeFg,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            if (item.questionText.isNotBlank()) {
                Text(
                    text = item.questionText,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            if (isOmrMode) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Marked: ${item.markedAnswer.ifBlank { "BLANK" }}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Correct: ${item.correctAnswer}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.tertiary,
                        fontWeight = FontWeight.Bold
                    )
                }
            } else {
                Surface(
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = "Answer: ${item.correctAnswer}",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }

            if (item.explanation.isNotBlank()) {
                Text(
                    text = item.explanation,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

private data class Quadruple<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

private fun fmtMark(value: Float): String = String.format(Locale.US, "%.2f", value)
