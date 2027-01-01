package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.core.DocumentExtractor
import com.example.core.DocumentPhotoToolsEngine
import com.example.core.ResumeDraft
import com.example.core.ResumePdfBuilder
import com.example.core.ResumeTemplate
import com.example.core.loadScaledBitmap
import com.example.data.ai.GeminiStudyService
import kotlinx.coroutines.launch
import java.io.File
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResumeMakerScreen(
    aiService: GeminiStudyService,
    isOnline: Boolean,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var draft by remember { mutableStateOf(ResumeDraft()) }
    var template by remember { mutableStateOf(ResumeTemplate.CLASSIC) }
    var profilePhoto by remember { mutableStateOf<Bitmap?>(null) }
    val attachedImages = remember { mutableStateListOf<Bitmap>() }
    var attachedText by remember { mutableStateOf("") }
    val attachedLabels = remember { mutableStateListOf<String>() }
    var pendingCameraUri by remember { mutableStateOf<Uri?>(null) }
    var isExtracting by remember { mutableStateOf(false) }
    var isExporting by remember { mutableStateOf(false) }
    var exportedPdf by remember { mutableStateOf<File?>(null) }

    val mergeExtractedDraft: (ResumeDraft) -> Unit = { parsed ->
        draft = draft.copy(
            fullName = parsed.fullName.ifBlank { draft.fullName },
            headline = parsed.headline.ifBlank { draft.headline },
            email = parsed.email.ifBlank { draft.email },
            phone = parsed.phone.ifBlank { draft.phone },
            address = parsed.address.ifBlank { draft.address },
            objective = parsed.objective.ifBlank { draft.objective },
            education = listOf(draft.education, parsed.education).filter { it.isNotBlank() }.distinct().joinToString("\n"),
            skills = listOf(draft.skills, parsed.skills).filter { it.isNotBlank() }.distinct().joinToString(", "),
            experience = listOf(draft.experience, parsed.experience).filter { it.isNotBlank() }.distinct().joinToString("\n"),
            certifications = listOf(draft.certifications, parsed.certifications).filter { it.isNotBlank() }.distinct().joinToString("\n"),
            languages = parsed.languages.ifBlank { draft.languages }
        )
    }

    val runExtraction: () -> Unit = {
        if (attachedText.isBlank() && attachedImages.isEmpty()) {
            onShowMessage("Upload a PDF/document, photo, or capture one first / पहले फ़ाइल या फ़ोटो जोड़ें")
        } else {
            isExtracting = true
            scope.launch {
                val aiSuccess = if (isOnline) {
                    runCatching { aiService.extractResumeFields(attachedText, attachedImages.toList()) }
                        .onSuccess {
                            mergeExtractedDraft(it)
                            onShowMessage("Details extracted from your documents! / विवरण तैयार हुए")
                        }
                        .isSuccess
                } else false

                if (!aiSuccess && attachedText.isNotBlank()) {
                    mergeExtractedDraft(ResumePdfBuilder.parseTextIntoDraft(attachedText))
                    onShowMessage("Extracted offline from document text / ऑफ़लाइन पाठ से विवरण जोड़े गए")
                } else if (!aiSuccess) {
                    onShowMessage("Online connection needed to read photo text; you can also edit fields below.")
                }
                isExtracting = false
            }
        }
    }

    val docPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                DocumentExtractor.extractFromUri(context, uri)
                    .onSuccess { src ->
                        if (src.extractedText.isNotBlank()) {
                            attachedText = listOf(attachedText, src.extractedText).filter { it.isNotBlank() }.joinToString("\n\n")
                        }
                        if (src.pageBitmaps.isNotEmpty()) {
                            attachedImages.addAll(src.pageBitmaps.take(4))
                        }
                        attachedLabels.add("${src.name} (${src.infoLabel})")
                        onShowMessage("Attached ${src.name} — tap Extract Details")
                    }
                    .onFailure { onShowMessage("Could not read file: ${it.localizedMessage}") }
            }
        }
    }

    val docPhotosPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickMultipleVisualMedia(maxItems = 5)
    ) { uris ->
        if (uris.isNotEmpty()) {
            scope.launch {
                var added = 0
                uris.forEach { uri ->
                    loadScaledBitmap(context, uri, maxDimension = 1400)?.let {
                        attachedImages.add(it)
                        added++
                    }
                }
                if (added > 0) {
                    attachedLabels.add("$added document photo(s)")
                    onShowMessage("Added $added photo(s) — tap Extract Details")
                }
            }
        }
    }

    val profilePhotoPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                loadScaledBitmap(context, uri, maxDimension = 600)?.let {
                    profilePhoto = it
                    onShowMessage("Profile photo added / पासपोर्ट फ़ोटो जोड़ी गई")
                }
            }
        }
    }

    val takePictureLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { ok ->
        val uri = pendingCameraUri
        if (ok && uri != null) {
            scope.launch {
                loadScaledBitmap(context, uri, maxDimension = 1400)?.let {
                    attachedImages.add(it)
                    attachedLabels.add("Camera capture #${attachedImages.size}")
                    onShowMessage("Document captured — tap Extract Details")
                }
            }
        }
    }

    val launchCamera: () -> Unit = {
        runCatching {
            val (_, uri) = DocumentPhotoToolsEngine.createCameraCaptureTarget(context)
            pendingCameraUri = uri
            takePictureLauncher.launch(uri)
        }.onFailure { onShowMessage("Camera unavailable / कैमरा उपलब्ध नहीं") }
    }

    val cameraPermLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) launchCamera() else onShowMessage("Camera permission denied / कैमरा अनुमति अस्वीकृत")
    }

    val savePdfLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri ->
        val pdf = exportedPdf
        if (uri != null && pdf != null) {
            DocumentPhotoToolsEngine.copyFileToUri(context, pdf, uri)
                .onSuccess { onShowMessage("Resume PDF saved! / रिज़्यूमे PDF सेव हुई") }
                .onFailure { onShowMessage("Save failed: ${it.localizedMessage}") }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Smart Resume Maker", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("दस्तावेज़, फ़ोटो व PDF से बायोडाटा / CV", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("resume_maker_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).testTag("resume_maker_list"),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 1. Source Upload & Camera Card
            item(key = "rm_upload_card") {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.42f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("1. Import Documents, Photos or PDF / दस्तावेज़ जोड़ें", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = {
                                    docPicker.launch(
                                        arrayOf(
                                            "application/pdf",
                                            "text/plain",
                                            "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
                                        )
                                    )
                                },
                                modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("rm_upload_pdf")
                            ) {
                                Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("PDF / Doc", maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = { docPhotosPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
                                modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("rm_upload_photos")
                            ) {
                                Icon(Icons.Rounded.PhotoLibrary, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Photos", maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = {
                                    val granted = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
                                    if (granted) launchCamera() else cameraPermLauncher.launch(Manifest.permission.CAMERA)
                                },
                                modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("rm_camera_capture")
                            ) {
                                Icon(Icons.Rounded.CameraAlt, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Camera", maxLines = 1)
                            }
                        }
                        if (attachedLabels.isNotEmpty()) {
                            Text(
                                "Attached / संलग्न: ${attachedLabels.joinToString(", ")}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = runExtraction,
                                enabled = !isExtracting,
                                modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("rm_extract_btn")
                            ) {
                                if (isExtracting) {
                                    CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.onPrimary)
                                } else {
                                    Icon(Icons.Rounded.DocumentScanner, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Extract Details / भरें")
                                }
                            }
                            OutlinedButton(
                                onClick = { profilePhotoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("rm_profile_photo_btn")
                            ) {
                                Icon(Icons.Rounded.AccountBox, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(if (profilePhoto != null) "Photo ✓" else "DP Photo")
                            }
                        }
                        profilePhoto?.let { photo ->
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Image(bitmap = photo.asImageBitmap(), contentDescription = "Resume photo", contentScale = ContentScale.Crop, modifier = Modifier.size(48.dp))
                                Text("Passport photo will appear on top right of PDF", style = MaterialTheme.typography.labelSmall)
                                TextButton(onClick = { profilePhoto = null }) { Text("Remove") }
                            }
                        }
                    }
                }
            }

            // 2. Template Selector
            item(key = "rm_templates") {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("2. Choose Template / टेम्पलेट चुनें", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ResumeTemplate.entries.forEach { tpl ->
                            FilterChip(
                                selected = template == tpl,
                                onClick = { template = tpl },
                                label = { Text("${tpl.labelEn} / ${tpl.labelHi}") },
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("rm_tpl_${tpl.name.lowercase(Locale.US)}")
                            )
                        }
                    }
                }
            }

            // 3. Editable Resume Form
            item(key = "rm_form") {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("3. Edit Resume Details / विवरण जाँचें व संपादित करें", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        OutlinedTextField(value = draft.fullName, onValueChange = { draft = draft.copy(fullName = it) }, label = { Text("Full Name / पूरा नाम") }, singleLine = true, modifier = Modifier.fillMaxWidth().testTag("rm_name_input"))
                        OutlinedTextField(value = draft.headline, onValueChange = { draft = draft.copy(headline = it) }, label = { Text("Role / Target Post / पद या योग्यता") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                            OutlinedTextField(value = draft.phone, onValueChange = { draft = draft.copy(phone = it) }, label = { Text("Phone / फ़ोन") }, singleLine = true, modifier = Modifier.weight(1f))
                            OutlinedTextField(value = draft.email, onValueChange = { draft = draft.copy(email = it) }, label = { Text("Email / ईमेल") }, singleLine = true, modifier = Modifier.weight(1f))
                        }
                        OutlinedTextField(value = draft.address, onValueChange = { draft = draft.copy(address = it) }, label = { Text("City / Address / पता") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(value = draft.objective, onValueChange = { draft = draft.copy(objective = it) }, label = { Text("Career Objective / उद्देश्य") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(value = draft.education, onValueChange = { draft = draft.copy(education = it) }, label = { Text("Education (one per line) / शैक्षणिक योग्यता") }, minLines = 3, modifier = Modifier.fillMaxWidth().testTag("rm_edu_input"))
                        OutlinedTextField(value = draft.skills, onValueChange = { draft = draft.copy(skills = it) }, label = { Text("Skills & Computer / कौशल व कंप्यूटर") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(value = draft.experience, onValueChange = { draft = draft.copy(experience = it) }, label = { Text("Experience & Projects / अनुभव व प्रोजेक्ट") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(value = draft.certifications, onValueChange = { draft = draft.copy(certifications = it) }, label = { Text("Certifications / प्रमाण-पत्र") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(value = draft.languages, onValueChange = { draft = draft.copy(languages = it) }, label = { Text("Languages / भाषाएँ") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    }
                }
            }

            // 4. Generate, Save & Share PDF
            item(key = "rm_export") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = {
                            isExporting = true
                            scope.launch {
                                ResumePdfBuilder.exportResumePdf(context, draft, template, profilePhoto)
                                    .onSuccess { file ->
                                        exportedPdf = file
                                        onShowMessage("Resume PDF generated (${String.format(Locale.US, "%.1f", file.length() / 1024.0)} KB)!")
                                    }
                                    .onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
                                isExporting = false
                            }
                        },
                        enabled = !isExporting,
                        modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).testTag("rm_generate_pdf_btn")
                    ) {
                        if (isExporting) {
                            CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.onPrimary)
                        } else {
                            Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Generate Resume PDF / रिज़्यूमे PDF बनाएँ")
                        }
                    }

                    exportedPdf?.let { pdf ->
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                            modifier = Modifier.fillMaxWidth().testTag("rm_pdf_ready_card")
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    "PDF Ready / तैयार: ${pdf.name} (${String.format(Locale.US, "%.1f", pdf.length() / 1024.0)} KB)",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Button(
                                        onClick = { savePdfLauncher.launch(pdf.name) },
                                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("rm_save_pdf_btn")
                                    ) {
                                        Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Save / सेव")
                                    }
                                    OutlinedButton(
                                        onClick = { DocumentPhotoToolsEngine.shareFile(context, pdf, "application/pdf", "Share Resume PDF") },
                                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("rm_share_pdf_btn")
                                    ) {
                                        Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Share / शेयर")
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
