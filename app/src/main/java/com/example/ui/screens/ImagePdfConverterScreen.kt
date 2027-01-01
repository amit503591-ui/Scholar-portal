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
import androidx.compose.foundation.lazy.items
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
import com.example.core.ConvertedPdfResult
import com.example.core.DocumentExtractor
import com.example.core.DocumentPhotoToolsEngine
import com.example.core.OutputImageFormat
import com.example.core.PdfImagePageResult
import com.example.core.PdfPagePreset
import com.example.core.loadScaledBitmap
import kotlinx.coroutines.launch
import java.io.File
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImagePdfConverterScreen(
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var activeTab by remember { mutableIntStateOf(0) } // 0 = Image -> PDF, 1 = PDF -> Image

    // --- Image -> PDF State ---
    val selectedImages = remember { mutableStateListOf<Bitmap>() }
    var pagePreset by remember { mutableStateOf(PdfPagePreset.A4) }
    var pdfSizeCapText by remember { mutableStateOf("500") } // blank = No limit
    var isConvertingPdf by remember { mutableStateOf(false) }
    var convertedPdf by remember { mutableStateOf<ConvertedPdfResult?>(null) }
    var pendingCameraUri by remember { mutableStateOf<Uri?>(null) }

    // --- PDF -> Image State ---
    var selectedPdfUri by remember { mutableStateOf<Uri?>(null) }
    var selectedPdfPages by remember { mutableIntStateOf(0) }
    var fromPageText by remember { mutableStateOf("1") }
    var toPageText by remember { mutableStateOf("1") }
    var outputFormat by remember { mutableStateOf(OutputImageFormat.JPEG) }
    var maxDimPx by remember { mutableIntStateOf(1200) }
    var imgMaxKbText by remember { mutableStateOf("200") }
    var isConvertingImgs by remember { mutableStateOf(false) }
    val renderedPages = remember { mutableStateListOf<PdfImagePageResult>() }
    var pendingSaveFile by remember { mutableStateOf<Pair<File, String>?>(null) }

    val multiImagePicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickMultipleVisualMedia(maxItems = 20)
    ) { uris ->
        if (uris.isNotEmpty()) {
            scope.launch {
                uris.forEach { uri ->
                    loadScaledBitmap(context, uri, maxDimension = 1800)?.let { selectedImages.add(it) }
                }
                convertedPdf = null
                onShowMessage("Added ${uris.size} image(s) / इमेज जोड़ी गईं")
            }
        }
    }

    val takePictureLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { ok ->
        val uri = pendingCameraUri
        if (ok && uri != null) {
            scope.launch {
                loadScaledBitmap(context, uri, maxDimension = 1800)?.let {
                    selectedImages.add(it)
                    convertedPdf = null
                    onShowMessage("Page captured / पृष्ठ कैप्चर हुआ")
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
        if (granted) launchCamera() else onShowMessage("Camera permission denied")
    }

    val pdfPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            selectedPdfUri = uri
            val count = DocumentExtractor.countPdfPages(context, uri)
            selectedPdfPages = count
            fromPageText = "1"
            toPageText = count.coerceAtMost(10).coerceAtLeast(1).toString()
            renderedPages.clear()
            onShowMessage(if (count > 0) "PDF loaded: $count pages" else "Could not read PDF pages")
        }
    }

    val savePdfLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri ->
        val pdf = convertedPdf?.file
        if (uri != null && pdf != null) {
            DocumentPhotoToolsEngine.copyFileToUri(context, pdf, uri)
                .onSuccess { onShowMessage("PDF saved! / PDF सेव हो गई") }
                .onFailure { onShowMessage("Save failed: ${it.localizedMessage}") }
        }
    }

    val saveImageLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument(outputFormat.mimeType)
    ) { uri ->
        val pending = pendingSaveFile
        if (uri != null && pending != null) {
            DocumentPhotoToolsEngine.copyFileToUri(context, pending.first, uri)
                .onSuccess { onShowMessage("Image saved! / इमेज सेव हुई") }
                .onFailure { onShowMessage("Save failed: ${it.localizedMessage}") }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Image ⇄ PDF Converter", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("आकार नियंत्रण (KB/MB) सहित कन्वर्टर", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("converter_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryTabRow(selectedTabIndex = activeTab) {
                Tab(
                    selected = activeTab == 0,
                    onClick = { activeTab = 0 },
                    text = { Text("Image → PDF", maxLines = 1) },
                    modifier = Modifier.testTag("conv_tab_img_to_pdf")
                )
                Tab(
                    selected = activeTab == 1,
                    onClick = { activeTab = 1 },
                    text = { Text("PDF → Image", maxLines = 1) },
                    modifier = Modifier.testTag("conv_tab_pdf_to_img")
                )
            }

            if (activeTab == 0) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().testTag("conv_img_to_pdf_list"),
                    contentPadding = PaddingValues(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item(key = "i2p_actions") {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = { multiImagePicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
                                modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("i2p_add_images")
                            ) {
                                Icon(Icons.Rounded.AddPhotoAlternate, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Add Photos")
                            }
                            OutlinedButton(
                                onClick = {
                                    val granted = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
                                    if (granted) launchCamera() else cameraPermLauncher.launch(Manifest.permission.CAMERA)
                                },
                                modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("i2p_camera")
                            ) {
                                Icon(Icons.Rounded.CameraAlt, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Camera")
                            }
                        }
                    }

                    item(key = "i2p_options") {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("Page Size & Target PDF Size / पृष्ठ व अधिकतम आकार", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    PdfPagePreset.entries.forEach { preset ->
                                        FilterChip(
                                            selected = pagePreset == preset,
                                            onClick = { pagePreset = preset },
                                            label = { Text("${preset.labelEn} / ${preset.labelHi}") },
                                            modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("i2p_page_${preset.name.lowercase(Locale.US)}")
                                        )
                                    }
                                }
                                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf("" to "No Limit", "100" to "≤100 KB", "200" to "≤200 KB", "500" to "≤500 KB", "1024" to "≤1 MB").forEach { (kb, lbl) ->
                                        FilterChip(
                                            selected = pdfSizeCapText == kb,
                                            onClick = { pdfSizeCapText = kb },
                                            label = { Text(lbl) },
                                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                                        )
                                    }
                                }
                                OutlinedTextField(
                                    value = pdfSizeCapText,
                                    onValueChange = { pdfSizeCapText = it.filter(Char::isDigit).take(5) },
                                    label = { Text("Custom Max PDF Size (KB) / कस्टम अधिकतम KB") },
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth().testTag("i2p_max_kb_input")
                                )
                                Button(
                                    onClick = {
                                        if (selectedImages.isEmpty()) {
                                            onShowMessage("Add at least 1 photo first / पहले फ़ोटो चुनें")
                                            return@Button
                                        }
                                        isConvertingPdf = true
                                        scope.launch {
                                            DocumentPhotoToolsEngine.imagesToPdf(
                                                context = context,
                                                bitmaps = selectedImages.toList(),
                                                pagePreset = pagePreset,
                                                targetMaxKb = pdfSizeCapText.toIntOrNull()
                                            ).onSuccess {
                                                convertedPdf = it
                                                onShowMessage("Created PDF (${it.pageCount} pages • ${String.format(Locale.US, "%.1f", it.sizeKb)} KB)")
                                            }.onFailure {
                                                onShowMessage("Conversion failed: ${it.localizedMessage}")
                                            }
                                            isConvertingPdf = false
                                        }
                                    },
                                    enabled = !isConvertingPdf,
                                    modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).testTag("i2p_convert_btn")
                                ) {
                                    if (isConvertingPdf) {
                                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.onPrimary)
                                    } else {
                                        Text("Convert ${selectedImages.size} Image(s) to PDF / PDF बनाएँ")
                                    }
                                }
                            }
                        }
                    }

                    convertedPdf?.let { pdf ->
                        item(key = "i2p_result") {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                                modifier = Modifier.fillMaxWidth().testTag("i2p_result_card")
                            ) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text(
                                        "PDF Ready: ${pdf.pageCount} page(s) • ${String.format(Locale.US, "%.1f", pdf.sizeKb)} KB (Quality ${pdf.qualityUsed}%)",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                                        Button(
                                            onClick = { savePdfLauncher.launch(pdf.file.name) },
                                            modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("i2p_save_btn")
                                        ) { Text("Save PDF / सेव") }
                                        OutlinedButton(
                                            onClick = { DocumentPhotoToolsEngine.shareFile(context, pdf.file, "application/pdf", "Share PDF") },
                                            modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("i2p_share_btn")
                                        ) { Text("Share / शेयर") }
                                    }
                                }
                            }
                        }
                    }

                    if (selectedImages.isNotEmpty()) {
                        items(selectedImages.size, key = { idx -> "img_$idx" }) { idx ->
                            val bmp = selectedImages[idx]
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Image(bitmap = bmp.asImageBitmap(), contentDescription = "Page ${idx + 1}", contentScale = ContentScale.Crop, modifier = Modifier.size(60.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("Page ${idx + 1} / पृष्ठ ${idx + 1}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                        Text("${bmp.width}×${bmp.height} px", style = MaterialTheme.typography.labelSmall)
                                    }
                                    if (idx > 0) {
                                        IconButton(onClick = {
                                            val item = selectedImages.removeAt(idx)
                                            selectedImages.add(idx - 1, item)
                                            convertedPdf = null
                                        }) { Icon(Icons.Rounded.ArrowUpward, contentDescription = "Move Up") }
                                    }
                                    IconButton(onClick = {
                                        selectedImages.removeAt(idx)
                                        convertedPdf = null
                                    }) { Icon(Icons.Rounded.Delete, contentDescription = "Remove") }
                                }
                            }
                        }
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().testTag("conv_pdf_to_img_list"),
                    contentPadding = PaddingValues(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item(key = "p2i_picker") {
                        Button(
                            onClick = { pdfPicker.launch(arrayOf("application/pdf")) },
                            modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).testTag("p2i_pick_pdf")
                        ) {
                            Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text(if (selectedPdfPages > 0) "Change PDF ($selectedPdfPages pages)" else "Select PDF File / PDF चुनें")
                        }
                    }

                    item(key = "p2i_options") {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("Output Image Size & Format / इमेज आकार व फ़ॉर्मैट", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                                    OutlinedTextField(
                                        value = fromPageText,
                                        onValueChange = { fromPageText = it.filter(Char::isDigit).take(4) },
                                        label = { Text("From Page") },
                                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                        singleLine = true,
                                        modifier = Modifier.weight(1f)
                                    )
                                    OutlinedTextField(
                                        value = toPageText,
                                        onValueChange = { toPageText = it.filter(Char::isDigit).take(4) },
                                        label = { Text("To Page") },
                                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                        singleLine = true,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf(800 to "Small (800px)", 1200 to "Medium (1200px)", 1800 to "High (1800px)").forEach { (px, lbl) ->
                                        FilterChip(
                                            selected = maxDimPx == px,
                                            onClick = { maxDimPx = px },
                                            label = { Text(lbl) },
                                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                                        )
                                    }
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutputImageFormat.entries.forEach { fmt ->
                                        FilterChip(
                                            selected = outputFormat == fmt,
                                            onClick = { outputFormat = fmt },
                                            label = { Text(fmt.label) },
                                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                                        )
                                    }
                                }
                                OutlinedTextField(
                                    value = imgMaxKbText,
                                    onValueChange = { imgMaxKbText = it.filter(Char::isDigit).take(5) },
                                    label = { Text("Target Max KB per Image (blank = No Limit)") },
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth().testTag("p2i_max_kb_input")
                                )
                                Button(
                                    onClick = {
                                        val uri = selectedPdfUri
                                        if (uri == null) {
                                            onShowMessage("Select a PDF file first / पहले PDF चुनें")
                                            return@Button
                                        }
                                        isConvertingImgs = true
                                        scope.launch {
                                            DocumentPhotoToolsEngine.pdfToImages(
                                                context = context,
                                                pdfUri = uri,
                                                startPageOneBased = fromPageText.toIntOrNull() ?: 1,
                                                endPageOneBased = toPageText.toIntOrNull() ?: 1,
                                                maxSidePx = maxDimPx,
                                                maxKbPerImage = imgMaxKbText.toIntOrNull(),
                                                format = outputFormat
                                            ).onSuccess { pages ->
                                                renderedPages.clear()
                                                renderedPages.addAll(pages)
                                                onShowMessage("Converted ${pages.size} page(s) to ${outputFormat.label}!")
                                            }.onFailure {
                                                onShowMessage("PDF→Image failed: ${it.localizedMessage}")
                                            }
                                            isConvertingImgs = false
                                        }
                                    },
                                    enabled = !isConvertingImgs,
                                    modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).testTag("p2i_convert_btn")
                                ) {
                                    if (isConvertingImgs) {
                                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.onPrimary)
                                    } else {
                                        Text("Convert PDF Pages to Images / इमेज बनाएँ")
                                    }
                                }
                            }
                        }
                    }

                    if (renderedPages.size > 1) {
                        item(key = "p2i_share_all") {
                            OutlinedButton(
                                onClick = {
                                    DocumentPhotoToolsEngine.shareMultipleFiles(
                                        context,
                                        renderedPages.map { it.file },
                                        outputFormat.mimeType,
                                        "Share Converted Pages"
                                    )
                                },
                                modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp)
                            ) {
                                Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text("Share All ${renderedPages.size} Images / सभी शेयर करें")
                            }
                        }
                    }

                    items(renderedPages, key = { "out_${it.pageNumber}" }) { page ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    "Page ${page.pageNumber} • ${page.widthPx}×${page.heightPx} px • ${String.format(Locale.US, "%.1f", page.sizeKb)} KB (${page.format.label})",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Image(
                                    bitmap = page.previewBitmap.asImageBitmap(),
                                    contentDescription = "Converted page ${page.pageNumber}",
                                    contentScale = ContentScale.Fit,
                                    modifier = Modifier.fillMaxWidth().heightIn(max = 220.dp)
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                                    Button(
                                        onClick = {
                                            pendingSaveFile = page.file to page.format.mimeType
                                            saveImageLauncher.launch("Page_${page.pageNumber}.${page.format.extension}")
                                        },
                                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                                    ) { Text("Save / सेव") }
                                    OutlinedButton(
                                        onClick = { DocumentPhotoToolsEngine.shareFile(context, page.file, page.format.mimeType, "Share Page ${page.pageNumber}") },
                                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                                    ) { Text("Share / शेयर") }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
