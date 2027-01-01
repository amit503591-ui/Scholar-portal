package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.core.ScholarFeatureStore
import com.example.core.StudyHighlight
import com.example.core.TranslationDirection
import com.example.core.TranslationResult
import com.example.core.TranslatorEngine
import com.example.core.rememberStudyAudioPlayer
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

/**
 * Draggable global EN⇄HI Translator pill rendered over every screen in ScholarDesk.
 */
@Composable
fun FloatingTranslatorPill(
    maxWidthDp: Float,
    maxHeightDp: Float,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val density = LocalDensity.current
    val pillW = with(density) { 88.dp.toPx() }
    val pillH = with(density) { 48.dp.toPx() }
    val maxWPx = with(density) { maxWidthDp.dp.toPx() }
    val maxHPx = with(density) { maxHeightDp.dp.toPx() }
    val padPx = with(density) { 10.dp.toPx() }

    var offsetX by remember(maxWPx) { mutableFloatStateOf((maxWPx - pillW - padPx).coerceAtLeast(padPx)) }
    var offsetY by remember(maxHPx) { mutableFloatStateOf((maxHPx - pillH - with(density) { 132.dp.toPx() }).coerceAtLeast(padPx * 6)) }

    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,
        shadowElevation = 6.dp,
        tonalElevation = 4.dp,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.22f)),
        modifier = modifier
            .offset { IntOffset(offsetX.roundToInt(), offsetY.roundToInt()) }
            .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
            .pointerInput(maxWPx, maxHPx) {
                detectDragGestures { change, dragAmount ->
                    change.consume()
                    offsetX = (offsetX + dragAmount.x).coerceIn(padPx, (maxWPx - pillW - padPx).coerceAtLeast(padPx))
                    offsetY = (offsetY + dragAmount.y).coerceIn(padPx * 5, (maxHPx - pillH - padPx * 2).coerceAtLeast(padPx * 5))
                }
            }
            .testTag("global_translator_fab")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                Icons.Rounded.Translate,
                contentDescription = "Open EN-HI Translator",
                modifier = Modifier.size(18.dp)
            )
            Text(
                "EN⇄हि",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GlobalTranslatorBottomSheet(
    isOnline: Boolean,
    featureStore: ScholarFeatureStore,
    onDismiss: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        modifier = Modifier.testTag("translator_sheet")
    ) {
        TranslatorSheetContent(
            isOnline = isOnline,
            featureStore = featureStore,
            onShowMessage = onShowMessage,
            onClose = onDismiss
        )
    }
}

@Composable
fun TranslatorSheetContent(
    isOnline: Boolean,
    featureStore: ScholarFeatureStore,
    onShowMessage: (String) -> Unit,
    onClose: () -> Unit
) {
    val scope = rememberCoroutineScope()
    @Suppress("DEPRECATION")
    val clipboard = LocalClipboardManager.current
    val player = rememberStudyAudioPlayer()

    var input by remember { mutableStateOf("") }
    var direction by remember { mutableStateOf(TranslationDirection.AUTO) }
    var isLoading by remember { mutableStateOf(false) }
    var currentResult by remember { mutableStateOf<TranslationResult?>(null) }
    val history = remember { mutableStateListOf<TranslationResult>() }

    fun runTranslate(textOverride: String? = null, dirOverride: TranslationDirection? = null) {
        val textToTranslate = (textOverride ?: input).trim()
        if (textToTranslate.isEmpty()) return
        val dir = dirOverride ?: direction
        isLoading = true
        scope.launch {
            val res = TranslatorEngine.translate(textToTranslate, dir, isOnline)
            currentResult = res
            if (res.translatedText.isNotBlank()) {
                history.removeAll { it.sourceText.equals(res.sourceText, ignoreCase = true) }
                history.add(0, res)
                if (history.size > 10) history.removeAt(history.lastIndex)
            }
            isLoading = false
        }
    }

    val quickSamples = remember {
        listOf("Notification", "Amendment", "Benevolent", "पर्यावरण", "संविधान", "अधिसूचना")
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
            .padding(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(10.dp)) {
                    Icon(
                        Icons.Rounded.Translate,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(7.dp).size(20.dp)
                    )
                }
                Column {
                    Text("EN ⇄ हिंदी Translator", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(
                        if (isOnline) "Live AI + Offline Exam Glossary" else "Offline Exam Glossary Mode",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            IconButton(onClick = onClose, modifier = Modifier.testTag("translator_close_btn")) {
                Icon(Icons.Rounded.Close, contentDescription = "Close Translator")
            }
        }

        // Direction chips + Swap
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TranslationDirection.entries.forEach { dir ->
                FilterChip(
                    selected = direction == dir,
                    onClick = { direction = dir },
                    label = { Text(dir.label) },
                    modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("translator_dir_${dir.name.lowercase()}")
                )
            }
            IconButton(
                onClick = {
                    val prev = currentResult
                    if (prev != null && prev.translatedText.isNotBlank()) {
                        input = prev.translatedText
                        val nextDir = if (prev.resolvedDirection == TranslationDirection.EN_TO_HI) {
                            TranslationDirection.HI_TO_EN
                        } else {
                            TranslationDirection.EN_TO_HI
                        }
                        direction = nextDir
                        runTranslate(input, nextDir)
                    } else {
                        direction = when (direction) {
                            TranslationDirection.EN_TO_HI -> TranslationDirection.HI_TO_EN
                            TranslationDirection.HI_TO_EN -> TranslationDirection.EN_TO_HI
                            TranslationDirection.AUTO -> TranslationDirection.HI_TO_EN
                        }
                    }
                },
                modifier = Modifier.testTag("translator_swap_btn")
            ) {
                Icon(Icons.Rounded.SwapHoriz, contentDescription = "Swap Languages")
            }
        }

        // Input Box
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Type or paste English / हिंदी text") },
            placeholder = { Text("e.g. Fundamental Rights or लोक प्रशासन") },
            minLines = 2,
            maxLines = 5,
            trailingIcon = {
                if (input.isNotEmpty()) {
                    IconButton(onClick = { input = "" }) {
                        Icon(Icons.Rounded.Clear, contentDescription = "Clear text")
                    }
                }
            },
            modifier = Modifier.fillMaxWidth().testTag("translator_input")
        )

        // Action row: Paste + Translate
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
                onClick = {
                    val pasted = clipboard.getText()?.text.orEmpty().trim()
                    if (pasted.isNotEmpty()) {
                        input = pasted
                        runTranslate(pasted)
                    } else {
                        onShowMessage("Clipboard is empty")
                    }
                },
                modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("translator_paste_btn")
            ) {
                Icon(Icons.Rounded.ContentPaste, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Paste")
            }
            Button(
                onClick = { runTranslate() },
                enabled = input.isNotBlank() && !isLoading,
                modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("translator_submit_btn")
            ) {
                if (isLoading) {
                    CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.onPrimary)
                } else {
                    Icon(Icons.Rounded.Translate, contentDescription = null, modifier = Modifier.size(18.dp))
                }
                Spacer(Modifier.width(6.dp))
                Text(if (isLoading) "Translating..." else "Translate")
            }
        }

        // Quick sample chips
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            quickSamples.forEach { sample ->
                AssistChip(
                    onClick = {
                        input = sample
                        runTranslate(sample, TranslationDirection.AUTO)
                    },
                    label = { Text(sample, style = MaterialTheme.typography.labelSmall) },
                    modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("translator_chip_$sample")
                )
            }
        }

        // Result card
        currentResult?.let { res ->
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)),
                modifier = Modifier.fillMaxWidth().testTag("translator_result_card")
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            "${res.resolvedDirection.label} • ${res.sourceLabel}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Row {
                            IconButton(onClick = {
                                player.toggle("tr_${res.hashCode()}", res.translatedText)
                            }) {
                                Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Listen", modifier = Modifier.size(18.dp))
                            }
                            IconButton(onClick = {
                                clipboard.setText(AnnotatedString(res.translatedText))
                                onShowMessage("Translation copied")
                            }) {
                                Icon(Icons.Rounded.ContentCopy, contentDescription = "Copy", modifier = Modifier.size(18.dp))
                            }
                            IconButton(onClick = {
                                val ok = featureStore.addHighlight(
                                    StudyHighlight(
                                        "tr_${res.sourceText.lowercase().hashCode()}",
                                        "Translator EN⇄HI",
                                        res.sourceText,
                                        res.translatedText,
                                        res.note
                                    )
                                )
                                onShowMessage(if (ok) "Saved to Highlights" else "Already saved")
                            }) {
                                Icon(Icons.Rounded.BookmarkAdd, contentDescription = "Save to Highlights", modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                    Text(
                        res.translatedText,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.testTag("translator_output_text")
                    )
                    if (res.note.isNotBlank()) {
                        Text(
                            res.note,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Session history
        if (history.isNotEmpty()) {
            Text("Recent Translations", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
            history.take(5).forEach { h ->
                Surface(
                    onClick = {
                        input = h.sourceText
                        currentResult = h
                    },
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(h.sourceText, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(h.translatedText, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        Text(h.resolvedDirection.label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}
