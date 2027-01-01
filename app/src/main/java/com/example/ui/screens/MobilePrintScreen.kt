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
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.core.DetectedPrinterInfo
import com.example.core.DocumentExtractor
import com.example.core.DocumentPhotoToolsEngine
import com.example.core.MobilePrintEngine
import com.example.core.PrintColorMode
import com.example.core.PrintPageSize
import com.example.core.PrintSourceMode
import com.example.core.PrinterConnectionMode
import com.example.core.loadScaledBitmap
import kotlinx.coroutines.launch
import java.io.File
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MobilePrintScreen(
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var sourceMode by remember { mutableStateOf(PrintSourceMode.PDF) }
    var selectedPdfUri by remember { mutableStateOf<Uri?>(null) }
    var selectedPdfPages by remember { mutableIntStateOf(0) }
    val selectedImages = remember { mutableStateListOf<Bitmap>() }
    var quickText by remember { mutableStateOf("") }
    var jobTitle by remember { mutableStateOf("ScholarDesk Print Job") }
    var pendingCameraUri by remember { mutableStateOf<Uri?>(null) }

    var pageSize by remember { mutableStateOf(PrintPageSize.A4) }
    var landscape by remember { mutableStateOf(false) }
    var colorMode by remember { mutableStateOf(PrintColorMode.COLOR) }
    var copies by remember { mutableIntStateOf(1) }

    var isScanning by remember { mutableStateOf(false) }
    var hasScanned by remember { mutableStateOf(false) }
    val printers = remember { mutableStateListOf<DetectedPrinterInfo>() }
    var selectedPrinterId by remember { mutableStateOf<String?>(null) }

    var isBuilding by remember { mutableStateOf(false) }
    var pendingSavePdf by remember { mutableStateOf<File?>(null) }

    val runPrinterScan: () -> Unit = {
        if (!isScanning) {
            isScanning = true
            scope.launch {
                val found = MobilePrintEngine.scanAllPrinters(context, timeoutMs = 3200L)
                printers.clear()
                printers.addAll(found)
                selectedPrinterId = found.firstOrNull()?.id
                hasScanned = true
                isScanning = false
                if (found.isEmpty()) {
                    onShowMessage("No printer detected — Save as PDF is ready / प्रिंटर नहीं मिला")
                } else {
                    onShowMessage("Detected ${found.size} printer(s) (Wi-Fi / USB)!")
                }
            }
        }
    }

    LaunchedEffect(Unit) {
        // Immediate auto-detect on open (wired USB instantly + wireless mDNS scan)
        runPrinterScan()
    }

    val storageFilePicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                val mime = context.contentResolver.getType(uri).orEmpty().lowercase(Locale.US)
                val name = uri.lastPathSegment?.substringAfterLast('/').orEmpty().ifBlank { "Storage_File" }
                val lower = name.lowercase(Locale.US)
                when {
                    mime.contains("pdf") || lower.endsWith(".pdf") -> {
                        sourceMode = PrintSourceMode.PDF
                        selectedPdfUri = uri
                        selectedPdfPages = DocumentExtractor.countPdfPages(context, uri)
                        jobTitle = name.substringBeforeLast('.')
                        onShowMessage("PDF loaded: $selectedPdfPages page(s) / PDF लोड हुई")
                    }
                    mime.startsWith("image/") || lower.endsWith(".jpg") || lower.endsWith(".jpeg") || lower.endsWith(".png") || lower.endsWith(".webp") -> {
                        loadScaledBitmap(context, uri, maxDimension = 1800)?.let { bmp ->
                            sourceMode = PrintSourceMode.IMAGES
                            selectedImages.add(bmp)
                            jobTitle = name.substringBeforeLast('.')
                            onShowMessage("Image added from storage / इमेज जोड़ी गई")
                        } ?: onShowMessage("Could not load image from storage")
                    }
                    else -> {
                        DocumentExtractor.extractFromUri(context, uri)
                            .onSuccess { src ->
                                if (src.extractedText.isNotBlank()) {
                                    sourceMode = PrintSourceMode.TEXT
                                    quickText = src.extractedText
                                    jobTitle = src.name.substringBeforeLast('.')
                                    onShowMessage("Document text loaded for print / दस्तावेज़ लोड हुआ")
                                } else if (src.pageBitmaps.isNotEmpty()) {
                                    sourceMode = PrintSourceMode.IMAGES
                                    selectedImages.addAll(src.pageBitmaps)
                                    jobTitle = src.name.substringBeforeLast('.')
                                    onShowMessage("Document pages loaded for print")
                                }
                            }
                            .onFailure { onShowMessage("Could not open file: ${it.localizedMessage}") }
                    }
                }
            }
        }
    }

    val pdfPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            selectedPdfUri = uri
            selectedPdfPages = DocumentExtractor.countPdfPages(context, uri)
            jobTitle = uri.lastPathSegment?.substringAfterLast('/')?.substringBeforeLast('.') ?: "Print_Document"
            onShowMessage("PDF ready: $selectedPdfPages page(s)")
        }
    }

    val imagePicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickMultipleVisualMedia(maxItems = 15)
    ) { uris ->
        if (uris.isNotEmpty()) {
            scope.launch {
                uris.forEach { uri ->
                    loadScaledBitmap(context, uri, maxDimension = 1800)?.let { selectedImages.add(it) }
                }
                onShowMessage("Added ${uris.size} photo(s) to print queue")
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
                    sourceMode = PrintSourceMode.IMAGES
                    selectedImages.add(it)
                    onShowMessage("Photo captured for printing / फ़ोटो कैप्चर हुई")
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

    val savePdfLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri ->
        val pdf = pendingSavePdf
        if (uri != null && pdf != null) {
            DocumentPhotoToolsEngine.copyFileToUri(context, pdf, uri)
                .onSuccess { onShowMessage("Saved print-ready PDF! / PDF सेव हो गई") }
                .onFailure { onShowMessage("Save failed: ${it.localizedMessage}") }
        }
    }

    val prepareAndAction: (Boolean) -> Unit = { saveAsPdfOnly ->
        isBuilding = true
        scope.launch {
            MobilePrintEngine.buildPrintReadyPdf(
                context = context,
                sourceMode = sourceMode,
                pageSize = pageSize,
                landscape = landscape,
                colorMode = colorMode,
                pdfUri = selectedPdfUri,
                images = selectedImages.toList(),
                textBody = quickText,
                jobTitle = jobTitle
            ).onSuccess { pdfFile ->
                pendingSavePdf = pdfFile
                if (saveAsPdfOnly) {
                    savePdfLauncher.launch("${pageSize.name}_${colorMode.name}_${pdfFile.name}")
                } else {
                    MobilePrintEngine.launchSystemPrint(
                        context = context,
                        pdfFile = pdfFile,
                        jobName = jobTitle,
                        pageSize = pageSize,
                        landscape = landscape,
                        colorMode = colorMode,
                        copies = copies
                    ).onFailure {
                        onShowMessage("System print unavailable — saving as PDF instead")
                        savePdfLauncher.launch("${pageSize.name}_${pdfFile.name}")
                    }
                }
            }.onFailure { err ->
                onShowMessage(err.localizedMessage ?: "Select a PDF, photo, or text first")
            }
            isBuilding = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Mobile Print Studio", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("Wi-Fi / USB प्रिंटर • A4, A3 • रंगीन / B&W", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("mobile_print_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = runPrinterScan, enabled = !isScanning, modifier = Modifier.testTag("print_rescan_btn")) {
                        if (isScanning) CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                        else Icon(Icons.Rounded.Refresh, contentDescription = "Rescan printers")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).testTag("mobile_print_list"),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 1. Auto-Detect Wireless + Wired Printers Card
            item(key = "mp_printers") {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (printers.isEmpty() && hasScanned) MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
                    else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Connected Printers / प्रिंटर पहचान", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(
                                    if (isScanning) "Scanning Wireless (Wi-Fi/IPP) & Wired (USB)..."
                                    else "${printers.size} auto-detected • System spooler supports all brands",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            TextButton(
                                onClick = runPrinterScan,
                                enabled = !isScanning,
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("print_scan_button")
                            ) {
                                Text(if (isScanning) "Scanning" else "Scan")
                            }
                        }

                        if (printers.isNotEmpty()) {
                            printers.forEach { p ->
                                val chosen = selectedPrinterId == p.id
                                Surface(
                                    color = if (chosen) MaterialTheme.colorScheme.surfaceContainerLowest else MaterialTheme.colorScheme.surface.copy(alpha = 0.6f),
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(if (chosen) 1.5.dp else 1.dp, if (chosen) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant),
                                    onClick = { selectedPrinterId = p.id },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Icon(
                                            if (p.mode == PrinterConnectionMode.WIRELESS) Icons.Rounded.Wifi else Icons.Rounded.Usb,
                                            contentDescription = p.mode.labelEn,
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(p.name, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                                            Text("${p.mode.labelEn} • ${p.protocol} • ${p.detail}", style = MaterialTheme.typography.labelSmall)
                                        }
                                        if (chosen) Icon(Icons.Rounded.CheckCircle, contentDescription = "Selected", tint = MaterialTheme.colorScheme.primary)
                                    }
                                }
                            }
                        } else if (!isScanning && hasScanned) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                                modifier = Modifier.fillMaxWidth().testTag("print_no_printer_card")
                            ) {
                                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(
                                        "No Wi-Fi / USB printer found directly / कोई प्रिंटर नहीं मिला",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        "You can still tap Print to check Mopria / HP / Canon / Epson / Bluetooth services, OR use Save as PDF below.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 2. Document / Content Source (Unified Storage + Camera + Quick Text)
            item(key = "mp_source") {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("1. Choose File from Storage or Camera / फ़ाइल या कैमरा चुनें", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    storageFilePicker.launch(
                                        arrayOf(
                                            "application/pdf",
                                            "image/*",
                                            "text/plain",
                                            "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
                                        )
                                    )
                                },
                                modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("mp_from_storage_btn")
                            ) {
                                Icon(Icons.Rounded.FolderOpen, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Storage / फ़ाइल", maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = {
                                    val granted = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
                                    if (granted) launchCamera() else cameraPermLauncher.launch(Manifest.permission.CAMERA)
                                },
                                modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("mp_camera_btn")
                            ) {
                                Icon(Icons.Rounded.CameraAlt, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Camera / कैमरा", maxLines = 1)
                            }
                        }
                        Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            PrintSourceMode.entries.forEach { m ->
                                FilterChip(
                                    selected = sourceMode == m,
                                    onClick = { sourceMode = m },
                                    label = { Text("${m.labelEn} / ${m.labelHi}") },
                                    modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("mp_src_${m.name.lowercase(Locale.US)}")
                                )
                            }
                        }

                        when (sourceMode) {
                            PrintSourceMode.PDF -> {
                                Button(
                                    onClick = { pdfPicker.launch(arrayOf("application/pdf")) },
                                    modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).testTag("mp_pick_pdf")
                                ) {
                                    Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text(if (selectedPdfPages > 0) "Change PDF ($selectedPdfPages pages)" else "Select PDF File / PDF चुनें")
                                }
                            }
                            PrintSourceMode.IMAGES -> {
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Button(
                                        onClick = { imagePicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
                                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("mp_pick_images")
                                    ) {
                                        Icon(Icons.Rounded.PhotoLibrary, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Photos (${selectedImages.size})")
                                    }
                                    OutlinedButton(
                                        onClick = {
                                            val granted = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
                                            if (granted) launchCamera() else cameraPermLauncher.launch(Manifest.permission.CAMERA)
                                        },
                                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("mp_camera_btn")
                                    ) {
                                        Icon(Icons.Rounded.CameraAlt, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Camera")
                                    }
                                }
                                if (selectedImages.isNotEmpty()) {
                                    TextButton(onClick = { selectedImages.clear() }) {
                                        Text("Clear ${selectedImages.size} photo(s)")
                                    }
                                }
                            }
                            PrintSourceMode.TEXT -> {
                                OutlinedTextField(
                                    value = jobTitle,
                                    onValueChange = { jobTitle = it },
                                    label = { Text("Heading / शीर्षक") },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                OutlinedTextField(
                                    value = quickText,
                                    onValueChange = { quickText = it },
                                    label = { Text("Type or paste text to print / प्रिंट टेक्स्ट") },
                                    minLines = 4,
                                    modifier = Modifier.fillMaxWidth().testTag("mp_text_input")
                                )
                            }
                        }
                    }
                }
            }

            // 3. Page Size, Color / B&W, Orientation & Copies
            item(key = "mp_settings") {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("2. Page Size & Color Mode / पेपर आकार व रंग", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            PrintPageSize.entries.forEach { sz ->
                                FilterChip(
                                    selected = pageSize == sz,
                                    onClick = { pageSize = sz },
                                    label = { Text("${sz.labelEn} (${sz.dimensionsLabel})") },
                                    modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("mp_size_${sz.name.lowercase(Locale.US)}")
                                )
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            PrintColorMode.entries.forEach { cm ->
                                FilterChip(
                                    selected = colorMode == cm,
                                    onClick = { colorMode = cm },
                                    label = { Text("${cm.labelEn} / ${cm.labelHi}") },
                                    modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("mp_color_${cm.name.lowercase(Locale.US)}")
                                )
                            }
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilterChip(
                                    selected = !landscape,
                                    onClick = { landscape = false },
                                    label = { Text("Portrait") },
                                    modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                                )
                                FilterChip(
                                    selected = landscape,
                                    onClick = { landscape = true },
                                    label = { Text("Landscape") },
                                    modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                                )
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconButton(onClick = { copies = (copies - 1).coerceAtLeast(1) }) {
                                    Icon(Icons.Rounded.Remove, contentDescription = "Decrease copies")
                                }
                                Text("$copies×", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                IconButton(onClick = { copies = (copies + 1).coerceAtMost(20) }) {
                                    Icon(Icons.Rounded.Add, contentDescription = "Increase copies")
                                }
                            }
                        }
                    }
                }
            }

            // 4. Primary Actions: Print + Always-Available Save as PDF
            item(key = "mp_actions") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { prepareAndAction(false) },
                        enabled = !isBuilding,
                        modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 50.dp).testTag("mp_print_now_btn")
                    ) {
                        if (isBuilding) {
                            CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.onPrimary)
                        } else {
                            Icon(Icons.Rounded.Print, contentDescription = null, modifier = Modifier.size(20.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Print Now (${pageSize.labelEn}, ${colorMode.labelEn}) / प्रिंट करें")
                        }
                    }
                    OutlinedButton(
                        onClick = { prepareAndAction(true) },
                        enabled = !isBuilding,
                        modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).testTag("mp_save_pdf_btn")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Save as PDF (No Printer Fallback) / PDF सेव करें")
                    }
                }
            }
        }
    }
}
