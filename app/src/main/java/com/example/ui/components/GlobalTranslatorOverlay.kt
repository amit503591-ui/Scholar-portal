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
import com.example.data.TranslatorLexiconCatalog
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

/**
 * Draggable global EN⇄HI Translator pill rendered on Home.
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
    // 0 = Synonyms/Antonyms, 1 = पर्यायवाची, 2 = विलोमशब्द, 3 = मुहावरे
    var lexiconTab by remember { mutableIntStateOf(0) }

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
        listOf("Benevolent", "Diligent", "Abundant", "कमल", "सूर्य", "उत्कर्ष", "अंगूठा दिखाना")
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
            .padding(bottom = 28.dp),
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
                    Text("EN ⇄ हिंदी Translator & Lexicon", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(
                        "Synonyms • Antonyms • पर्यायवाची • विलोमशब्द • मुहावरे",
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
            label = { Text("Type or paste English / हिंदी word or sentence") },
            placeholder = { Text("e.g. Benevolent, कमल, उत्कर्ष, मुहावरा...") },
            minLines = 2,
            maxLines = 4,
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
                Text(if (isLoading) "Translating..." else "Translate & Synonyms")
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

        // Result card WITH Synonyms, Antonyms, पर्यायवाची, विलोमशब्द & मुहावरे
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
                                val full = buildString {
                                    append("${res.sourceText} → ${res.translatedText}")
                                    if (res.synonyms.isNotEmpty()) append("\nSynonyms: ${res.synonyms.joinToString(", ")}")
                                    if (res.antonyms.isNotEmpty()) append("\nAntonyms: ${res.antonyms.joinToString(", ")}")
                                    if (res.paryayvachi.isNotEmpty()) append("\nपर्यायवाची: ${res.paryayvachi.joinToString(", ")}")
                                    if (res.vilom.isNotEmpty()) append("\nविलोमशब्द: ${res.vilom.joinToString(", ")}")
                                    if (res.muhavare.isNotEmpty()) append("\nमुहावरे: ${res.muhavare.joinToString(" | ")}")
                                }
                                clipboard.setText(AnnotatedString(full))
                                onShowMessage("Copied with synonyms & antonyms")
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
                    if (res.synonyms.isNotEmpty()) {
                        LexiconBadgeBlock("Synonyms / समानार्थी", res.synonyms.joinToString(" • "))
                    }
                    if (res.antonyms.isNotEmpty()) {
                        LexiconBadgeBlock("Antonyms / विपरीतार्थक", res.antonyms.joinToString(" • "))
                    }
                    if (res.paryayvachi.isNotEmpty()) {
                        LexiconBadgeBlock("पर्यायवाची शब्द", res.paryayvachi.joinToString(" • "))
                    }
                    if (res.vilom.isNotEmpty()) {
                        LexiconBadgeBlock("विलोमशब्द", res.vilom.joinToString(" • "))
                    }
                    if (res.muhavare.isNotEmpty()) {
                        LexiconBadgeBlock("संबंधित मुहावरे / लोकोक्तियाँ", res.muhavare.joinToString("\n"))
                    }
                }
            }
        }

        // Session history
        if (history.isNotEmpty()) {
            Text("Recent Translations", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
            history.take(4).forEach { h ->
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

        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

        // Most Asked Exam Lexicon Browser inside Home Translator
        Text(
            "Most Asked Exam Bank / सर्वाधिक पूछे गए शब्द",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf(
                0 to "Syn & Ant (25)",
                1 to "पर्यायवाची (25)",
                2 to "विलोमशब्द (25)",
                3 to "मुहावरे व लोकोक्ति (25)"
            ).forEach { (idx, label) ->
                FilterChip(
                    selected = lexiconTab == idx,
                    onClick = { lexiconTab = idx },
                    label = { Text(label) },
                    modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("lexicon_tab_$idx")
                )
            }
        }

        when (lexiconTab) {
            0 -> TranslatorLexiconCatalog.englishSynAnt.forEach { e ->
                Surface(
                    onClick = {
                        input = e.word
                        runTranslate(e.word, TranslationDirection.EN_TO_HI)
                    },
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text("${e.word} — ${e.meaningHi}", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                        Text("Syn: ${e.synonyms.joinToString(", ")}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                        Text("Ant: ${e.antonyms.joinToString(", ")}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                    }
                }
            }
            1 -> TranslatorLexiconCatalog.hindiParyayvachi.forEach { p ->
                Surface(
                    onClick = {
                        input = p.word
                        runTranslate(p.word, TranslationDirection.HI_TO_EN)
                    },
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text("${p.word} (${p.meaningEn})", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                        Text(p.synonyms.joinToString(" • "), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
            2 -> TranslatorLexiconCatalog.hindiVilom.forEach { v ->
                Surface(
                    onClick = {
                        input = v.word
                        runTranslate(v.word, TranslationDirection.HI_TO_EN)
                    },
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("${v.word}  ↔  ${v.antonym}", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                        Text(v.meaningEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            else -> TranslatorLexiconCatalog.hindiMuhavare.forEach { m ->
                Surface(
                    onClick = {
                        clipboard.setText(AnnotatedString("${m.idiom} — ${m.meaningHi} (${m.meaningEn})"))
                        onShowMessage("मुहावरा कॉपी हुआ")
                    },
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(m.idiom, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Text("${m.meaningHi} • ${m.meaningEn}", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun LexiconBadgeBlock(label: String, value: String) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.78f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(label, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(value, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
        }
    }
}
