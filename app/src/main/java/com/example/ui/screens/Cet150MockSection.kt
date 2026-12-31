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
import androidx.compose.material3.Slider
import com.example.core.CetOfflineHubStore
import com.example.core.MockHistoryRecord
import com.example.data.Cet5000QaBankEngine
import com.example.data.CetBankQa
import com.example.data.CetQaBilingualHelper
import com.example.data.CetQaCategory
import com.example.data.ContentLanguage
import com.example.data.RssbCetSubExamsCatalog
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
    val timePerQ = remember { mutableStateMapOf<Int, Int>() }
    var adaptiveCatMode by remember { mutableStateOf(false) }
    var catRating by remember { mutableIntStateOf(1200) }
    var shiftDifficultyPct by remember { mutableIntStateOf(0) } // -8..+8% normalization adjustment
    var selectedNormCat by remember { mutableStateOf("OBC/EWS") }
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
        val avgSec = if (total > 0) timePerQ.values.sum().toDouble() / total else 0.0
        val rushedWrong = mockQuestions.indices.count { i ->
            val r = responses[i]
            val t = timePerQ[i] ?: 0
            r != null && r != 4 && r != mockQuestions[i].correctIndex && t in 1..9
        }
        val slowTrap = mockQuestions.indices.count { i -> (timePerQ[i] ?: 0) >= 95 }
        val summary = String.format(
            Locale.US,
            "%dQ%s: %.2f/%.0f (%s) • %d ✓, %d ✕, %d E, %d Blank%s",
            total, if (adaptiveCatMode) " [CAT]" else "", rawMarks, maxMarks, "$pct%", correct, wrong, skippedE, blank,
            if (dq) " [DQ >10% Blank]" else ""
        )
        hubStore.recordMockScore(if (dq) 0 else pct, summary)
        hubStore.recordMockAttempt(
            MockHistoryRecord(
                id = "m_${System.currentTimeMillis()}",
                timestamp = System.currentTimeMillis(),
                totalQ = total,
                netMarks = rawMarks,
                maxMarks = maxMarks,
                correct = correct,
                wrong = wrong,
                blank = blank,
                skippedE = skippedE,
                avgSecPerQ = avgSec,
                rushedCount = rushedWrong,
                slowCount = slowTrap,
                isCatMode = adaptiveCatMode
            )
        )
        hubStore.recordQaSolved(correct + wrong)
        phase = MockPhase.RESULT
    }

    LaunchedEffect(phase) {
        if (phase == MockPhase.ACTIVE) {
            while (remainingSeconds > 0 && phase == MockPhase.ACTIVE) {
                delay(1000L)
                remainingSeconds--
                timePerQ[currentIndex] = (timePerQ[currentIndex] ?: 0) + 1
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
                            Text("Mock Mode:", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilterChip(
                                    selected = !adaptiveCatMode,
                                    onClick = { adaptiveCatMode = false },
                                    label = { Text("Standard Blueprint") },
                                    modifier = Modifier.testTag("mock_mode_standard")
                                )
                                FilterChip(
                                    selected = adaptiveCatMode,
                                    onClick = { adaptiveCatMode = true },
                                    label = { Text("Adaptive CAT") },
                                    modifier = Modifier.testTag("mock_mode_cat")
                                )
                            }
                            if (adaptiveCatMode) {
                                Text("CAT Mode adapts question complexity dynamically based on your live streak and estimates your mastery rating (1000–2200).", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Button(
                                onClick = {
                                    seed++
                                    mockQuestions = buildMockPaper(targetLength, seed)
                                    responses.clear()
                                    timePerQ.clear()
                                    catRating = 1200
                                    currentIndex = 0
                                    remainingSeconds = (targetLength * 72) // 150 * 72s = 10800s = exact 3 hours
                                    phase = MockPhase.ACTIVE
                                },
                                modifier = Modifier.fillMaxWidth().testTag("mock_start_btn")
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Start $targetLength-Q ${if (adaptiveCatMode) "Adaptive CAT " else ""}Mock")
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
                                        "Q Time: ${timePerQ[currentIndex] ?: 0}s${if (adaptiveCatMode) " • CAT Rating: $catRating" else ""} • Blank: $blankCount/$total" +
                                            if (dqWarning) " — DQ RISK! Mark (E)" else "",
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
                                                .clickable {
                                                    val firstPick = responses[currentIndex] == null
                                                    responses[currentIndex] = oIdx
                                                    if (adaptiveCatMode && firstPick) {
                                                        val isOk = oIdx == qa.correctIndex
                                                        catRating = (catRating + if (isOk) 28 else -22).coerceIn(1000, 2200)
                                                        if (currentIndex + 1 < mockQuestions.size && responses[currentIndex + 1] == null) {
                                                            val nextCat = qa.category
                                                            val stride = if (isOk) 97 else 13
                                                            val nextItem = Cet5000QaBankEngine.buildItem(nextCat, ((seed * 31 + currentIndex * stride + catRating) % nextCat.count).let { if (it < 0) -it else it })
                                                            mockQuestions = mockQuestions.toMutableList().also { it[currentIndex + 1] = nextItem }
                                                        }
                                                    }
                                                }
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

                    // Time-Spent Heatmap & Guessing Detector
                    item {
                        val rushedWrong = mockQuestions.indices.count { i ->
                            val r = responses[i]
                            val t = timePerQ[i] ?: 0
                            r != null && r != 4 && r != mockQuestions[i].correctIndex && t in 1..9
                        }
                        val slowCount = mockQuestions.indices.count { i -> (timePerQ[i] ?: 0) >= 95 }
                        val avgS = if (total > 0) timePerQ.values.sum().toDouble() / total else 0.0
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("TIME-SPENT HEATMAP & GUESSING DETECTOR", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                                Text(
                                    String.format(Locale.US, "Avg %.1fs/Q (Ideal CET pace: 72s/Q) • Rushed wrong (<10s): %d • Slow traps (≥95s): %d", avgS, rushedWrong, slowCount),
                                    style = MaterialTheme.typography.bodySmall
                                )
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    mockQuestions.indices.take(60).forEach { i ->
                                        val sec = timePerQ[i] ?: 0
                                        val cellColor = when {
                                            sec == 0 -> MaterialTheme.colorScheme.surfaceVariant
                                            sec < 20 -> MaterialTheme.colorScheme.primaryContainer
                                            sec <= 72 -> MaterialTheme.colorScheme.secondaryContainer
                                            sec < 95 -> MaterialTheme.colorScheme.tertiaryContainer
                                            else -> MaterialTheme.colorScheme.errorContainer
                                        }
                                        Surface(color = cellColor, shape = RoundedCornerShape(4.dp), modifier = Modifier.size(22.dp)) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Text("${i + 1}", style = MaterialTheme.typography.labelSmall)
                                            }
                                        }
                                    }
                                }
                                Text("Legend: Neutral=0s • Blue=<20s • Teal=20–72s • Amber=73–94s • Red=≥95s trap", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }

                    // Negative-Marking Risk Lab
                    item {
                        val safeIfSkippedWrong = correct * 2.0
                        val expected5050 = rawMarks + (skippedE * (0.5 * 2.0 - 0.5 / 3.0))
                        val gainFromSkipping = safeIfSkippedWrong - rawMarks
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("NEGATIVE-MARKING RISK LAB", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                Text(String.format(Locale.US, "• Actual Net Score: %.2f marks", rawMarks), style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                                Text(String.format(Locale.US, "• If all %d wrong/blank were skipped with (E): %.2f (+%.2f marks)", wrong + blank, safeIfSkippedWrong, gainFromSkipping), style = MaterialTheme.typography.bodySmall)
                                Text(String.format(Locale.US, "• Expected value if %d skipped (E) guessed at 50/50 odds: %.2f marks", skippedE, expected5050), style = MaterialTheme.typography.bodySmall)
                                Text("Break-even confidence for +2 / −⅓ marking: >14.3% accuracy beats blind skip (Option E).", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }

                    // CET Normalization & Safe-Score Simulator
                    item {
                        val rawPct = ((rawMarks.coerceAtLeast(0.0) / maxMarks) * 100.0)
                        val scaled300 = (rawPct / 100.0) * 300.0
                        val catBonus = when (selectedNormCat) { "General" -> 0.0; "OBC/EWS" -> -8.0; else -> -22.0 }
                        val normalized300 = (scaled300 + (shiftDifficultyPct * 2.4)).coerceIn(0.0, 300.0)
                        val safeCutoff = 195.0 + catBonus
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("CET NORMALIZATION & SAFE-SCORE SIMULATOR", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.tertiary)
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    listOf("General", "OBC/EWS", "SC/ST").forEach { c ->
                                        FilterChip(selected = selectedNormCat == c, onClick = { selectedNormCat = c }, label = { Text(c) })
                                    }
                                }
                                Text("Shift Difficulty Adjustment: ${if (shiftDifficultyPct >= 0) "+" else ""}$shiftDifficultyPct% (${if (shiftDifficultyPct > 0) "Hard shift boost" else if (shiftDifficultyPct < 0) "Easy shift penalty" else "Balanced"})", style = MaterialTheme.typography.bodySmall)
                                Slider(value = shiftDifficultyPct.toFloat(), onValueChange = { shiftDifficultyPct = it.roundToInt() }, valueRange = -8f..8f, steps = 15)
                                Text(
                                    String.format(Locale.US, "Projected CET Score (/300): %.1f • Indicative Safe Band ($selectedNormCat): %.0f+", normalized300, safeCutoff),
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    if (normalized300 >= safeCutoff) "Status: Strong position for top RSSB sub-exams (${RssbCetSubExamsCatalog.exams.take(4).joinToString(", ") { it.nameEn }})."
                                    else "Status: Below typical safe band (~${String.format(Locale.US, "%.0f", safeCutoff - normalized300)} marks needed). Focus on weak categories first!",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                Text("Note: Indicative estimate only; official normalization uses RSSB Z-score formula across real shifts.", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
