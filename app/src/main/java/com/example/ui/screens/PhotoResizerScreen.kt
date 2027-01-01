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
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.core.DocumentPhotoToolsEngine
import com.example.core.OutputImageFormat
import com.example.core.ResizedImageResult
import com.example.core.loadScaledBitmap
import kotlinx.coroutines.launch
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhotoResizerScreen(
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var sourceBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var sourceFileKb by remember { mutableStateOf<Double?>(null) }
    var pendingCameraUri by remember { mutableStateOf<Uri?>(null) }

    var widthText by remember { mutableStateOf("350") }
    var heightText by remember { mutableStateOf("450") }
    var maxKbText by remember { mutableStateOf("50") }
    var lockAspect by remember { mutableStateOf(true) }
    var selectedFormat by remember { mutableStateOf(OutputImageFormat.JPEG) }
    var selectedPresetId by remember { mutableStateOf("passport") }
    var isProcessing by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf<ResizedImageResult?>(null) }

    val loadSourceUri: (Uri) -> Unit = { uri ->
        scope.launch {
            val sizeBytes = runCatching {
                context.contentResolver.openAssetFileDescriptor(uri, "r")?.use { it.length }
            }.getOrNull()
            sourceFileKb = sizeBytes?.takeIf { it > 0 }?.div(1024.0)
            val bmp = loadScaledBitmap(context, uri, maxDimension = 2400)
            if (bmp != null) {
                sourceBitmap = bmp
                result = null
                if (selectedPresetId == "custom") {
                    widthText = bmp.width.toString()
                    heightText = bmp.height.toString()
                }
                onShowMessage("Photo loaded (${bmp.width}×${bmp.height} px) / फ़ोटो लोड हुई")
            } else {
                onShowMessage("Could not load selected photo / फ़ोटो लोड नहीं हो सकी")
            }
        }
    }

    val photoPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri -> if (uri != null) loadSourceUri(uri) }

    val takePictureLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { ok ->
        val uri = pendingCameraUri
        if (ok && uri != null) loadSourceUri(uri)
    }

    val launchCamera: () -> Unit = {
        runCatching {
            val (_, uri) = DocumentPhotoToolsEngine.createCameraCaptureTarget(context)
            pendingCameraUri = uri
            takePictureLauncher.launch(uri)
        }.onFailure {
            onShowMessage("Camera not available / कैमरा उपलब्ध नहीं है")
        }
    }

    val cameraPermLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) launchCamera() else onShowMessage("Camera permission denied / कैमरा अनुमति अस्वीकृत")
    }

    val saveLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument(selectedFormat.mimeType)
    ) { uri ->
        val res = result
        if (uri != null && res != null) {
            DocumentPhotoToolsEngine.copyFileToUri(context, res.tempFile, uri)
                .onSuccess { onShowMessage("Saved resized photo! / फ़ोटो सेव हो गई") }
                .onFailure { onShowMessage("Save failed: ${it.localizedMessage}") }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Photo Resizer & Compressor", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("फ़ोटो आकार व KB कम करें • Exam Forms", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("photo_resizer_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).testTag("photo_resizer_list"),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "pr_sources") {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = { photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("pr_pick_photo")
                    ) {
                        Icon(Icons.Rounded.PhotoLibrary, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Upload / अपलोड")
                    }
                    OutlinedButton(
                        onClick = {
                            val granted = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
                            if (granted) launchCamera() else cameraPermLauncher.launch(Manifest.permission.CAMERA)
                        },
                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("pr_camera_btn")
                    ) {
                        Icon(Icons.Rounded.CameraAlt, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Camera / कैमरा")
                    }
                }
            }

            item(key = "pr_presets") {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Exam Presets / परीक्षा आकार प्रीसेट", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Row(
                        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        DocumentPhotoToolsEngine.examPhotoPresets.forEach { preset ->
                            FilterChip(
                                selected = selectedPresetId == preset.id,
                                onClick = {
                                    selectedPresetId = preset.id
                                    widthText = preset.widthPx.toString()
                                    heightText = preset.heightPx.toString()
                                    maxKbText = preset.maxKb.toString()
                                    selectedFormat = preset.format
                                    lockAspect = preset.id != "signature"
                                },
                                label = { Text("${preset.labelEn} (${preset.widthPx}×${preset.heightPx}, ≤${preset.maxKb}KB)") },
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("pr_preset_${preset.id}")
                            )
                        }
                        FilterChip(
                            selected = selectedPresetId == "custom",
                            onClick = { selectedPresetId = "custom" },
                            label = { Text("Custom / कस्टम") },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("pr_preset_custom")
                        )
                    }
                }
            }

            item(key = "pr_dims") {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Dimensions & File Size / आयाम और अधिकतम KB", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                            OutlinedTextField(
                                value = widthText,
                                onValueChange = { widthText = it.filter(Char::isDigit).take(4); selectedPresetId = "custom" },
                                label = { Text("Width (px) / चौड़ाई") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                singleLine = true,
                                modifier = Modifier.weight(1f).testTag("pr_width_input")
                            )
                            OutlinedTextField(
                                value = heightText,
                                onValueChange = { heightText = it.filter(Char::isDigit).take(4); selectedPresetId = "custom" },
                                label = { Text("Height (px) / ऊँचाई") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                singleLine = true,
                                modifier = Modifier.weight(1f).testTag("pr_height_input")
                            )
                        }
                        OutlinedTextField(
                            value = maxKbText,
                            onValueChange = { maxKbText = it.filter(Char::isDigit).take(5); selectedPresetId = "custom" },
                            label = { Text("Target Max Size (KB) / अधिकतम आकार (खाली = मूल)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("pr_max_kb_input")
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Lock Aspect Ratio / अनुपात बनाए रखें", style = MaterialTheme.typography.bodySmall)
                            Switch(checked = lockAspect, onCheckedChange = { lockAspect = it }, modifier = Modifier.testTag("pr_aspect_switch"))
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutputImageFormat.entries.forEach { fmt ->
                                FilterChip(
                                    selected = selectedFormat == fmt,
                                    onClick = { selectedFormat = fmt },
                                    label = { Text(fmt.label) },
                                    modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("pr_fmt_${fmt.name.lowercase(Locale.US)}")
                                )
                            }
                        }
                        Button(
                            onClick = {
                                val src = sourceBitmap
                                if (src == null) {
                                    onShowMessage("Upload or capture a photo first / पहले फ़ोटो चुनें")
                                    return@Button
                                }
                                isProcessing = true
                                scope.launch {
                                    DocumentPhotoToolsEngine.resizeImage(
                                        context = context,
                                        source = src,
                                        targetWidthPx = widthText.toIntOrNull(),
                                        targetHeightPx = heightText.toIntOrNull(),
                                        lockAspectRatio = lockAspect,
                                        maxKb = maxKbText.toIntOrNull(),
                                        format = selectedFormat
                                    ).onSuccess {
                                        result = it
                                        onShowMessage("Resized to ${it.widthPx}×${it.heightPx} • ${String.format(Locale.US, "%.1f", it.sizeKb)} KB")
                                    }.onFailure {
                                        onShowMessage("Resize failed: ${it.localizedMessage}")
                                    }
                                    isProcessing = false
                                }
                            },
                            enabled = !isProcessing,
                            modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).testTag("pr_apply_btn")
                        ) {
                            if (isProcessing) {
                                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.onPrimary)
                            } else {
                                Icon(Icons.Rounded.PhotoSizeSelectLarge, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text("Resize Photo / आकार बदलें")
                            }
                        }
                    }
                }
            }

            sourceBitmap?.let { src ->
                item(key = "pr_original_preview") {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            val origKbLabel = sourceFileKb?.let { " • ${String.format(Locale.US, "%.1f", it)} KB" }.orEmpty()
                            Text("Original / मूल फ़ोटो: ${src.width}×${src.height} px$origKbLabel", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                            Image(
                                bitmap = src.asImageBitmap(),
                                contentDescription = "Original photo preview",
                                contentScale = ContentScale.Fit,
                                modifier = Modifier.fillMaxWidth().heightIn(max = 220.dp)
                            )
                        }
                    }
                }
            }

            result?.let { res ->
                item(key = "pr_result_preview") {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)),
                        modifier = Modifier.fillMaxWidth().testTag("pr_result_card")
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                "Output / तैयार फ़ोटो: ${res.widthPx}×${res.heightPx} px • ${String.format(Locale.US, "%.1f", res.sizeKb)} KB (${res.format.label}, Q${res.qualityUsed}%)",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Image(
                                bitmap = res.previewBitmap.asImageBitmap(),
                                contentDescription = "Resized photo preview",
                                contentScale = ContentScale.Fit,
                                modifier = Modifier.fillMaxWidth().heightIn(max = 220.dp)
                            )
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                Button(
                                    onClick = { saveLauncher.launch("ScholarDesk_${res.widthPx}x${res.heightPx}.${res.format.extension}") },
                                    modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("pr_save_btn")
                                ) {
                                    Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Save / सेव")
                                }
                                OutlinedButton(
                                    onClick = { DocumentPhotoToolsEngine.shareFile(context, res.tempFile, res.format.mimeType, "Share Resized Photo") },
                                    modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("pr_share_btn")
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
