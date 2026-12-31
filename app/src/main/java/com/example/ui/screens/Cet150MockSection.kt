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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.CetOfflineHubStore
import com.example.data.Cet5000QaBankEngine
import com.example.data.CetBankQa
import com.example.data.CetQaBilingualHelper
import com.example.data.CetQaCategory
import com.example.data.ContentLanguage
import kotlinx.coroutines.delay
import java.util.Locale
import kotlin.math.roundToInt

private enum class MockPhase { SETUP, ACTIVE, RESULT }

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Cet150MockSection(
    hubStore: CetOfflineHubStore,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var phase by remember { mutableStateOf(MockPhase.SETUP) }
    var targetLength by remember { mutableIntStateOf(150) }
    var contentLang by remember { mutableStateOf(ContentLanguage.BOTH) }
    var mockQuestions by remember { mutableStateOf<List<CetBankQa>>(emptyList()) }
    var seed by remember { mutableIntStateOf(1) }
    var currentIndex by remember { mutableIntStateOf(0) }
    // -1 / absent = all 5 circles BLANK (triggers -1/3 penalty & >10% disqualification!), 0..3 = A..D, 4 = E (safe skip)
    val responses = remember { mutableStateMapOf<Int, Int>() }
    var remainingSeconds by remember { mutableIntStateOf(180 * 60) }
    var showPalette by remember { mutableStateOf(false) }

    fun buildMockPaper(count: Int, runSeed: Int): List<CetBankQa> {
        val weights = listOf(
            CetQaCategory.RJ_GK to 0.22,
            CetQaCategory.POLITY_HIST to 0.16,
            CetQaCategory.ECON_SCHEMES to 0.10,
            CetQaCategory.SCIENCE_TECH to 0.10,
            CetQaCategory.COMPUTER_IT to 0.10,
            CetQaCategory.QUANT_ARITH to 0.08,
            CetQaCategory.QUANT_ADV to 0.04,
            CetQaCategory.REASONING to 0.08,
            CetQaCategory.HINDI_LANG to 0.06,
            CetQaCategory.ENGLISH_LANG to 0.06
        )
        val out = mutableListOf<CetBankQa>()
        weights.forEach { (cat, w) ->
            val takeN = (count * w).roundToInt().coerceAtLeast(1)
            for (k in 0 until takeN) {
                val idx = ((runSeed * 37) + k * 7) % cat.count
                out.add(Cet5000QaBankEngine.buildItem(cat, idx))
            }
        }
        var extra = 0
        while (out.size < count) {
            val cat = CetQaCategory.entries[extra % CetQaCategory.entries.size]
            out.add(Cet5000QaBankEngine.buildItem(cat, (runSeed * 19 + extra * 11) % cat.count))
            extra++
        }
        return out.take(count)
    }

    fun submitMock() {
        val total = mockQuestions.size.coerceAtLeast(1)
        var correct = 0
        var wrong = 0
        var blank = 0
        var skippedE = 0
        mockQuestions.forEachIndexed { idx, qa ->
            when (val r = responses[idx]) {
                null -> blank++
                4 -> skippedE++
                qa.correctIndex -> correct++
                else -> wrong++
            }
        }
        val maxMarks = total * 2.0
        val rawMarks = (correct * 2.0) - (wrong / 3.0) - (blank / 3.0)
        val pct = ((rawMarks.coerceAtLeast(0.0) / maxMarks) * 100.0).roundToInt()
        val dq = blank > total * 0.10
        val summary = String.format(
            Locale.US,
            "%dQ: %.2f/%.0f (%s) • %d ✓, %d ✕, %d E, %d Blank%s",
            total, rawMarks, maxMarks, "$pct%", correct, wrong, skippedE, blank,
            if (dq) " [DQ >10% Blank]" else ""
        )
        hubStore.recordMockScore(if (dq) 0 else pct, summary)
        hubStore.recordQaSolved(correct + wrong)
        phase = MockPhase.RESULT
    }

    LaunchedEffect(phase) {
        if (phase == MockPhase.ACTIVE) {
            while (remainingSeconds > 0 && phase == MockPhase.ACTIVE) {
                delay(1000L)
                remainingSeconds--
            }
            if (remainingSeconds <= 0 && phase == MockPhase.ACTIVE) {
                submitMock()
            }
        }
    }

    fun formatTimer(sec: Int): String {
        val h = sec / 3600
        val m = (sec % 3600) / 60
        val s = sec % 60
        return String.format(Locale.US, "%02d:%02d:%02d", h, m, s)
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().widthIn(max = 780.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when (phase) {
                MockPhase.SETUP -> {
                    item {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                            shape = RoundedCornerShape(18.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    "RSMSSB CET TIMED OMR SIMULATOR",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    "Full 150Q Mock with 5th Option (E) Rules",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "• +2 marks for Correct • −1/3 mark for Wrong • −1/3 mark for leaving ALL 5 circles blank\n• Darken (E) to safely skip with 0 penalty\n• Leaving >10% questions blank causes DISQUALIFICATION",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Select Mock Length:", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                listOf(30 to "30 Qs (36m)", 50 to "50 Qs (60m)", 100 to "100 Qs (2h)", 150 to "150 Qs (3h)").forEach { (len, lbl) ->
                                    FilterChip(
                                        selected = targetLength == len,
                                        onClick = { targetLength = len },
                                        label = { Text(lbl) },
                                        modifier = Modifier.testTag("mock_len_$len")
                                    )
                                }
                            }
                            Text("Question Language:", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                ContentLanguage.entries.forEach { l ->
                                    FilterChip(
                                        selected = contentLang == l,
                                        onClick = { contentLang = l },
                                        label = { Text(l.label) }
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Button(
                                onClick = {
                                    seed++
                                    mockQuestions = buildMockPaper(targetLength, seed)
                                    responses.clear()
                                    currentIndex = 0
                                    remainingSeconds = (targetLength * 72) // 150 * 72s = 10800s = exact 3 hours
                                    phase = MockPhase.ACTIVE
                                },
                                modifier = Modifier.fillMaxWidth().testTag("mock_start_btn")
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Start $targetLength-Question CET Mock")
                            }
                        }
                    }
                }

                MockPhase.ACTIVE -> {
                    val total = mockQuestions.size
                    val blankCount = (0 until total).count { responses[it] == null }
                    val dqWarning = blankCount > (total * 0.10)
                    val qa = mockQuestions.getOrNull(currentIndex)
                    val letters = listOf("A", "B", "C", "D")

                    item {
                        Surface(
                            color = if (dqWarning) MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f)
                            else MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Icon(Icons.Rounded.Timer, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Text(formatTimer(remainingSeconds), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    }
                                    Text("Q ${currentIndex + 1}/$total", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    OutlinedButton(onClick = { showPalette = true }, modifier = Modifier.testTag("mock_palette_btn")) {
                                        Icon(Icons.Rounded.GridView, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Palette")
                                    }
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    if (dqWarning) {
                                        Icon(Icons.Rounded.WarningAmber, contentDescription = null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(16.dp))
                                    }
                                    Text(
                                        "Blank: $blankCount/$total (${(blankCount * 100) / total.coerceAtLeast(1)}%) • Max safe blank: ${(total * 0.10).toInt()}" +
                                            if (dqWarning) " — DISQUALIFICATION RISK! Mark (E)" else "",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (dqWarning) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSecondaryContainer,
                                        fontWeight = if (dqWarning) FontWeight.Bold else FontWeight.Normal
                                    )
                                }
                            }
                        }
                    }

                    if (qa != null) {
                        val picked = responses[currentIndex]
                        val qHi = CetQaBilingualHelper.toHindiText(qa.question)
                        item {
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                shape = RoundedCornerShape(18.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Text(
                                        "${qa.category.label} / ${qa.category.hindiLabel} • ${qa.formatTag}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                    if (contentLang != ContentLanguage.HINDI) {
                                        Text("Q${currentIndex + 1}. ${qa.question}", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                                    }
                                    if (contentLang != ContentLanguage.ENGLISH) {
                                        val hi = if (qHi != qa.question) qHi else qa.hindiHint.ifBlank { qa.question }
                                        Text(hi, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Medium)
                                    }
                                    qa.options.forEachIndexed { oIdx, opt ->
                                        val oHi = CetQaBilingualHelper.optionToHindi(opt)
                                        val selected = picked == oIdx
                                        Surface(
                                            color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                                            shape = RoundedCornerShape(12.dp),
                                            border = BorderStroke(if (selected) 2.dp else 1.dp, if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clip(RoundedCornerShape(12.dp))
                                                .clickable { responses[currentIndex] = oIdx }
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Text("${letters.getOrElse(oIdx) { "?" }})", fontWeight = FontWeight.Bold)
                                                Text(
                                                    when (contentLang) {
                                                        ContentLanguage.ENGLISH -> opt
                                                        ContentLanguage.HINDI -> oHi
                                                        ContentLanguage.BOTH -> if (oHi != opt) "$opt / $oHi" else opt
                                                    },
                                                    style = MaterialTheme.typography.bodyMedium
                                                )
                                            }
                                        }
                                    }
                                    // Mandatory 5th Option (E)
                                    val ePicked = picked == 4
                                    Surface(
                                        color = if (ePicked) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(if (ePicked) 2.dp else 1.dp, if (ePicked) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.outlineVariant),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(12.dp))
                                            .clickable { responses[currentIndex] = 4 }
                                    ) {
                                        Text(
                                            "E) Question Not Attempted / प्रश्न अनुत्तरित (0 penalty safe skip)",
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = if (ePicked) FontWeight.Bold else FontWeight.Medium,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp)
                                        )
                                    }
                                    if (picked != null) {
                                        TextButton(onClick = { responses.remove(currentIndex) }) {
                                            Text("Clear Response (Make Blank)")
                                        }
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            OutlinedButton(
                                onClick = { if (currentIndex > 0) currentIndex-- },
                                enabled = currentIndex > 0
                            ) {
                                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Prev")
                            }
                            if (currentIndex + 1 < total) {
                                Button(onClick = { currentIndex++ }) {
                                    Text("Next")
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                                }
                            } else {
                                Button(onClick = { submitMock() }, modifier = Modifier.testTag("mock_submit_btn")) {
                                    Text("Submit Mock")
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedButton(onClick = { submitMock() }, modifier = Modifier.fillMaxWidth()) {
                            Text("Finish & Calculate CET Score Now")
                        }
                    }
                }

                MockPhase.RESULT -> {
                    val total = mockQuestions.size.coerceAtLeast(1)
                    var correct = 0
                    var wrong = 0
                    var blank = 0
                    var skippedE = 0
                    val catStats = mutableMapOf<CetQaCategory, Pair<Int, Int>>() // (correct, total)
                    mockQuestions.forEachIndexed { idx, qa ->
                        val cur = catStats[qa.category] ?: (0 to 0)
                        val isOk = responses[idx] == qa.correctIndex
                        catStats[qa.category] = (cur.first + if (isOk) 1 else 0) to (cur.second + 1)
                        when (val r = responses[idx]) {
                            null -> blank++
                            4 -> skippedE++
                            qa.correctIndex -> correct++
                            else -> wrong++
                        }
                    }
                    val maxMarks = total * 2.0
                    val rawMarks = (correct * 2.0) - (wrong / 3.0) - (blank / 3.0)
                    val disqualified = blank > total * 0.10

                    item {
                        Surface(
                            color = if (disqualified) MaterialTheme.colorScheme.errorContainer
                            else MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(18.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    if (disqualified) "DISQUALIFIED (>10% Blank Rule)" else "MOCK SCORECARD",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = if (disqualified) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    String.format(Locale.US, "Net Score: %.2f / %.0f Marks", rawMarks, maxMarks),
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "Correct: $correct (+${correct * 2}) • Wrong: $wrong (−${String.format(Locale.US, "%.2f", wrong / 3.0)}) • Blank: $blank (−${String.format(Locale.US, "%.2f", blank / 3.0)}) • Option E Skip: $skippedE (0 penalty)",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }

                    item {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("SECTION-WISE ACCURACY", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                catStats.entries.forEach { (cat, pair) ->
                                    val acc = if (pair.second > 0) (pair.first * 100) / pair.second else 0
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        Text("${cat.label} (${cat.hindiLabel})", style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                                        Text("${pair.first}/${pair.second} ($acc%)", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    var saved = 0
                                    mockQuestions.forEachIndexed { idx, qa ->
                                        val r = responses[idx]
                                        if (r != qa.correctIndex && r != 4) {
                                            hubStore.addOrBumpMistake(
                                                id = "mock_${qa.id}",
                                                titleEn = qa.question,
                                                titleHi = qa.hindiHint.ifBlank { CetQaBilingualHelper.toHindiText(qa.question) },
                                                answerEn = "${qa.options.getOrElse(qa.correctIndex) { "" }} — ${qa.explanation}",
                                                answerHi = qa.hindiHint.ifBlank { CetQaBilingualHelper.toHindiText(qa.explanation) },
                                                sourceTag = qa.category.label
                                            )
                                            saved++
                                        }
                                    }
                                    onShowMessage("Saved $saved mistakes/blanks to SM-2 Revision Queue")
                                },
                                modifier = Modifier.fillMaxWidth().testTag("mock_save_mistakes_btn")
                            ) {
                                Icon(Icons.Rounded.Save, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Save Mistakes & Blanks to SM-2 Queue")
                            }
                            OutlinedButton(
                                onClick = { phase = MockPhase.SETUP },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Rounded.Refresh, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Start New Mock Test")
                            }
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }

    if (showPalette) {
        AlertDialog(
            onDismissRequest = { showPalette = false },
            title = { Text("Question Palette (${mockQuestions.size})") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Primary = A–D • Tertiary = E (Safe Skip) • Neutral = Blank", style = MaterialTheme.typography.labelSmall)
                    HorizontalDivider()
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        mockQuestions.indices.forEach { idx ->
                            val r = responses[idx]
                            val bg = when (r) {
                                null -> MaterialTheme.colorScheme.surfaceVariant
                                4 -> MaterialTheme.colorScheme.tertiaryContainer
                                else -> MaterialTheme.colorScheme.primaryContainer
                            }
                            Surface(
                                color = bg,
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable {
                                        currentIndex = idx
                                        showPalette = false
                                    }
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text("${idx + 1}", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showPalette = false }) { Text("Close") }
            }
        )
    }
}
