package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.DocumentExporter
import com.example.data.CurrentAffairsOneLinerCatalog
import com.example.data.ExamFactsCatalog
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.hypot
import kotlin.math.roundToInt

private data class DrillQuestion(
    val section: String,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

private data class MapPin(
    val id: String,
    val name: String,
    val clue: String,
    val region: String, // "Rajasthan" or "India"
    val relX: Float, // 0f..1f
    val relY: Float  // 0f..1f
)

private val SPEED_DRILLS = mapOf(
    "Maths Speed" to listOf(
        DrillQuestion("Maths Speed", "A train 180 m long crosses a pole in 9 sec. Speed in km/h?", listOf("54", "64", "72", "80"), 2, "180/9 = 20 m/s × 18/5 = 72 km/h."),
        DrillQuestion("Maths Speed", "25% of 240 + 10% of 300 = ?", listOf("80", "90", "95", "100"), 1, "60 + 30 = 90."),
        DrillQuestion("Maths Speed", "CI − SI for ₹8,000 at 5% p.a. for 2 years?", listOf("₹15", "₹20", "₹25", "₹40"), 1, "P(R/100)² = 8000 × 0.0025 = ₹20."),
        DrillQuestion("Maths Speed", "Clock angle at 4:00 sharp?", listOf("90°", "110°", "120°", "150°"), 2, "4 × 30° = 120°."),
        DrillQuestion("Maths Speed", "CP = ₹400, SP = ₹500. Profit %?", listOf("20%", "25%", "30%", "15%"), 1, "100/400 × 100 = 25%.")
    ),
    "Hindi Vyakaran" to listOf(
        DrillQuestion("Hindi Vyakaran", "'विद्यालय' में कौन-सी संधि है?", listOf("दीर्घ", "गुण", "वृद्धि", "यण"), 0, "विद्या + आलय = दीर्घ स्वर संधि।"),
        DrillQuestion("Hindi Vyakaran", "'त्रिभुज' में कौन-सा समास है?", listOf("द्वन्द्व", "द्विगु", "अव्ययीभाव", "कर्मधारय"), 1, "पहला पद संख्यावाचक → द्विगु समास।"),
        DrillQuestion("Hindi Vyakaran", "'अनिल' का सही अर्थ है:", listOf("आग", "हवा", "पानी", "प्रकाश"), 1, "अनिल = हवा; अनल = आग।"),
        DrillQuestion("Hindi Vyakaran", "शुद्ध वर्तनी चुनें:", listOf("उज्वल", "उज्ज्वल", "उजज्वल", "ऊज्ज्वल"), 1, "सही रूप: उज्ज्वल।"),
        DrillQuestion("Hindi Vyakaran", "'Gazette' का हिंदी पारिभाषिक शब्द?", listOf("ज्ञापन", "राजपत्र", "निविदा", "स्थगन"), 1, "Gazette = राजपत्र; Tender = निविदा।")
    ),
    "BCI CS & SQL" to listOf(
        DrillQuestion("BCI CS & SQL", "Usable hosts in a /26 IPv4 subnet?", listOf("30", "62", "64", "126"), 1, "2⁶ − 2 = 62 usable host IPs."),
        DrillQuestion("BCI CS & SQL", "Which SQL clause runs FIRST logically?", listOf("SELECT", "WHERE", "FROM", "HAVING"), 2, "FROM/JOIN runs before WHERE, GROUP BY, HAVING, SELECT."),
        DrillQuestion("BCI CS & SQL", "Worst-case time of Merge Sort?", listOf("O(n)", "O(n log n)", "O(n²)", "O(log n)"), 1, "Always O(n log n)."),
        DrillQuestion("BCI CS & SQL", "Universal logic gates pair?", listOf("AND/OR", "XOR/XNOR", "NAND/NOR", "NOT/AND"), 2, "NAND and NOR can build any gate."),
        DrillQuestion("BCI CS & SQL", "Port number of HTTPS?", listOf("21", "53", "80", "443"), 3, "HTTPS uses TCP port 443.")
    ),
    "Rajasthan GK" to listOf(
        DrillQuestion("Rajasthan GK", "Highest peak of Aravalli range?", listOf("Ser", "Guru Shikhar", "Achalgarh", "Taragarh"), 1, "Guru Shikhar (1,722 m, Mount Abu)."),
        DrillQuestion("Rajasthan GK", "River crossing Tropic of Cancer twice?", listOf("Luni", "Chambal", "Mahi", "Banas"), 2, "Mahi crosses Tropic of Cancer twice."),
        DrillQuestion("Rajasthan GK", "Rajasthan's 5th Tiger Reserve?", listOf("Sariska", "Dholpur–Karauli", "Mukundra", "Ramgarh"), 1, "Notified in 2023."),
        DrillQuestion("Rajasthan GK", "Only PVTG tribe in Rajasthan?", listOf("Bhil", "Meena", "Sahariya", "Garasia"), 2, "Sahariya (Baran district)."),
        DrillQuestion("Rajasthan GK", "First Panchayati Raj site (2 Oct 1959)?", listOf("Jaipur", "Nagaur", "Ajmer", "Sikar"), 1, "Bagdari village, Nagaur.")
    )
)

private val MAP_PINS = listOf(
    // Rajasthan Pins (stylized relative positions inside polygon)
    MapPin("rj_jaisalmer", "Jaisalmer", "Sonar Quila, Desert National Park & Sevan grass", "Rajasthan", 0.17f, 0.44f),
    MapPin("rj_bikaner", "Bikaner", "Junagarh Fort, Karni Mata Deshnoke & Camel Centre", "Rajasthan", 0.35f, 0.25f),
    MapPin("rj_ganganagar", "Sri Ganganagar", "'Grain Basket of Rajasthan', Gang Canal", "Rajasthan", 0.41f, 0.10f),
    MapPin("rj_jodhpur", "Jodhpur", "Mehrangarh Fort, High Court Principal Seat & Khejarli", "Rajasthan", 0.35f, 0.47f),
    MapPin("rj_jaipur", "Jaipur", "Pink City, Walled City UNESCO, Jantar Mantar & RSSB HQ", "Rajasthan", 0.66f, 0.39f),
    MapPin("rj_sambhar", "Sambhar / Ajmer", "India's largest inland salt lake & RPSC HQ nearby", "Rajasthan", 0.56f, 0.46f),
    MapPin("rj_bharatpur", "Bharatpur", "Keoladeo Ghana National Park (UNESCO & Ramsar)", "Rajasthan", 0.85f, 0.39f),
    MapPin("rj_ranthambore", "Ranthambore", "1st Tiger Reserve of Rajasthan (Sawai Madhopur)", "Rajasthan", 0.75f, 0.55f),
    MapPin("rj_udaipur", "Udaipur", "City of Lakes, Zawar Mines & Jhamarkotra", "Rajasthan", 0.42f, 0.77f),
    MapPin("rj_kota", "Kota", "Hadoti Plateau, Chambal Barrage & Mukundra Hills", "Rajasthan", 0.69f, 0.72f),
    // India Pins
    MapPin("in_delhi", "New Delhi", "Northern Railway HQ & National Capital", "India", 0.44f, 0.27f),
    MapPin("in_jaipur", "Jaipur (NWR)", "North Western Railway HQ & Pink City", "India", 0.37f, 0.37f),
    MapPin("in_mumbai", "Mumbai (CR/WR)", "Central & Western Railway HQ, CSMT UNESCO", "India", 0.29f, 0.61f),
    MapPin("in_kolkata", "Kolkata (ER/SER)", "Eastern Railway HQ & Sundarbans Delta", "India", 0.71f, 0.50f),
    MapPin("in_chennai", "Chennai (ICF)", "Southern Railway HQ & Vande Bharat ICF", "India", 0.49f, 0.79f),
    MapPin("in_guwahati", "Guwahati / Kaziranga", "Northeast Frontier Railway & One-horned Rhino", "India", 0.84f, 0.37f)
)

fun computeDaysUntil(isoDate: String): Long? {
    return runCatching {
        val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val target = fmt.parse(isoDate.trim()) ?: return null
        val diff = target.time - Date().time
        (diff / (1000L * 60 * 60 * 24))
    }.getOrNull()
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun PowerHubScreen(
    bookmarkedIds: Set<String>,
    onToggleBookmark: (String) -> Unit,
    targetExamName: String,
    targetExamDateIso: String,
    onSaveTargetExam: (String, String) -> Unit,
    onOpenUpdateDialog: () -> Unit,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    var tabIndex by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Study Power-Ups",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("power_hub_back")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = onOpenUpdateDialog, modifier = Modifier.testTag("power_hub_check_updates")) {
                        Icon(Icons.Rounded.SystemUpdate, contentDescription = "Check GitHub updates")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryTabRow(selectedTabIndex = tabIndex) {
                Tab(selected = tabIndex == 0, onClick = { tabIndex = 0 }, text = { Text("Drills", fontWeight = FontWeight.Bold) })
                Tab(selected = tabIndex == 1, onClick = { tabIndex = 1 }, text = { Text("Map Quiz", fontWeight = FontWeight.Bold) })
                Tab(selected = tabIndex == 2, onClick = { tabIndex = 2 }, text = { Text("Strategy", fontWeight = FontWeight.Bold) })
                Tab(selected = tabIndex == 3, onClick = { tabIndex = 3 }, text = { Text("Saved (${bookmarkedIds.size})", fontWeight = FontWeight.Bold) })
            }

            when (tabIndex) {
                0 -> SpeedDrillsTab()
                1 -> MapQuizTab()
                2 -> StrategyAndCountdownTab(
                    targetExamName = targetExamName,
                    targetExamDateIso = targetExamDateIso,
                    onSaveTargetExam = onSaveTargetExam,
                    onOpenUpdateDialog = onOpenUpdateDialog
                )
                3 -> BookmarksTab(
                    bookmarkedIds = bookmarkedIds,
                    onToggleBookmark = onToggleBookmark,
                    onExportPdf = { title, body ->
                        DocumentExporter.exportPdfAndShare(context, title, "ScholarDesk Revise-Later Cram Sheet", body)
                            .onFailure { onShowMessage("Export failed: ${it.localizedMessage}") }
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SpeedDrillsTab() {
    var selectedSection by remember { mutableStateOf(SPEED_DRILLS.keys.first()) }
    var running by remember { mutableStateOf(false) }
    var finished by remember { mutableStateOf(false) }
    var qIndex by remember { mutableIntStateOf(0) }
    var correctCount by remember { mutableIntStateOf(0) }
    var secondsLeft by remember { mutableIntStateOf(180) }
    var selectedOpt by remember { mutableStateOf<Int?>(null) }

    val questions = SPEED_DRILLS[selectedSection].orEmpty()

    LaunchedEffect(running, finished) {
        while (running && !finished && secondsLeft > 0) {
            delay(1000)
            secondsLeft--
            if (secondsLeft == 0) finished = true
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Timed Sectional Speed Drills", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("3-minute rapid sprints with live timer and instant accuracy feedback.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(8.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SPEED_DRILLS.keys.forEach { sec ->
                    FilterChip(
                        selected = selectedSection == sec,
                        onClick = {
                            selectedSection = sec
                            running = false
                            finished = false
                            qIndex = 0
                            correctCount = 0
                            selectedOpt = null
                            secondsLeft = 180
                        },
                        label = { Text(sec) }
                    )
                }
            }
        }

        if (!running && !finished) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("$selectedSection Sprint", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("${questions.size} rapid questions • 3:00 countdown • Tracks seconds/question.", style = MaterialTheme.typography.bodyMedium)
                        Button(
                            onClick = {
                                running = true
                                finished = false
                                qIndex = 0
                                correctCount = 0
                                selectedOpt = null
                                secondsLeft = 180
                            },
                            modifier = Modifier.testTag("start_speed_drill_btn")
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Start Drill")
                        }
                    }
                }
            }
        } else if (finished) {
            val elapsed = (180 - secondsLeft).coerceAtLeast(1)
            val avgSec = elapsed.toFloat() / questions.size.coerceAtLeast(1)
            val pct = (correctCount * 100f / questions.size.coerceAtLeast(1)).roundToInt()
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Drill Complete!", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Score: $correctCount / ${questions.size} ($pct% accuracy)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text("Time used: ${elapsed}s • Avg pace: ${String.format(Locale.US, "%.1f", avgSec)}s / question", style = MaterialTheme.typography.bodyMedium)
                        OutlinedButton(onClick = {
                            running = false
                            finished = false
                            qIndex = 0
                            correctCount = 0
                            selectedOpt = null
                            secondsLeft = 180
                        }) {
                            Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Try Another Drill")
                        }
                    }
                }
            }
        } else {
            val q = questions[qIndex]
            val mins = secondsLeft / 60
            val secs = secondsLeft % 60
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Question ${qIndex + 1} / ${questions.size}", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    Surface(color = MaterialTheme.colorScheme.tertiaryContainer, shape = RoundedCornerShape(8.dp)) {
                        Text(
                            String.format(Locale.US, "⏱ %02d:%02d", mins, secs),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(q.prompt, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        q.options.forEachIndexed { idx, opt ->
                            val picked = selectedOpt != null
                            val isChosen = selectedOpt == idx
                            val isRight = idx == q.correctIndex
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = when {
                                    picked && isRight -> MaterialTheme.colorScheme.primaryContainer
                                    picked && isChosen && !isRight -> MaterialTheme.colorScheme.errorContainer
                                    else -> MaterialTheme.colorScheme.surface
                                },
                                border = BorderStroke(1.dp, if (isChosen || (picked && isRight)) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable(enabled = !picked) {
                                        selectedOpt = idx
                                        if (idx == q.correctIndex) correctCount++
                                    }
                            ) {
                                Text(opt, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(12.dp))
                            }
                        }
                        if (selectedOpt != null) {
                            Text(q.explanation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                            Button(onClick = {
                                if (qIndex + 1 < questions.size) {
                                    qIndex++
                                    selectedOpt = null
                                } else {
                                    finished = true
                                }
                            }) {
                                Text(if (qIndex + 1 < questions.size) "Next Question" else "Finish Sprint")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MapQuizTab() {
    var region by remember { mutableStateOf("Rajasthan") }
    val pins = remember(region) { MAP_PINS.filter { it.region == region } }
    var targetIdx by remember(region) { mutableIntStateOf(0) }
    var feedback by remember(region) { mutableStateOf<String?>(null) }
    var score by remember(region) { mutableIntStateOf(0) }
    var attempts by remember(region) { mutableIntStateOf(0) }
    val targetPin = pins[targetIdx % pins.size]

    val mapBg = MaterialTheme.colorScheme.surfaceContainerHigh
    val outline = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)
    val pinColor = MaterialTheme.colorScheme.secondary
    val activePinColor = MaterialTheme.colorScheme.primary

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                listOf("Rajasthan", "India").forEach { r ->
                    FilterChip(selected = region == r, onClick = { region = r }, label = { Text("$r Map") })
                }
                Spacer(Modifier.weight(1f))
                Text("Score: $score / $attempts", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
            }
        }
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Rounded.Map, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text("Tap the pin for: ${targetPin.name}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    }
                    Text("Clue: ${targetPin.clue}", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
        item {
            Surface(
                color = mapBg,
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, outline.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth().aspectRatio(1.1f)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Canvas(
                        modifier = Modifier
                            .fillMaxSize()
                            .pointerInput(pins, targetPin) {
                                detectTapGestures { tap ->
                                    val closest = pins.minByOrNull { pin ->
                                        val px = pin.relX * size.width
                                        val py = pin.relY * size.height
                                        hypot(tap.x - px, tap.y - py)
                                    } ?: return@detectTapGestures
                                    val dist = hypot(tap.x - closest.relX * size.width, tap.y - closest.relY * size.height)
                                    if (dist <= 65f) {
                                        attempts++
                                        if (closest.id == targetPin.id) {
                                            score++
                                            feedback = "Spot on! ${targetPin.name} — ${targetPin.clue}"
                                            targetIdx = (targetIdx + 1) % pins.size
                                        } else {
                                            feedback = "That pin is ${closest.name}. Try finding ${targetPin.name}!"
                                        }
                                    }
                                }
                            }
                    ) {
                        val path = Path()
                        if (region == "Rajasthan") {
                            path.moveTo(size.width * 0.41f, size.height * 0.06f)
                            path.lineTo(size.width * 0.72f, size.height * 0.24f)
                            path.lineTo(size.width * 0.90f, size.height * 0.40f)
                            path.lineTo(size.width * 0.78f, size.height * 0.62f)
                            path.lineTo(size.width * 0.72f, size.height * 0.84f)
                            path.lineTo(size.width * 0.45f, size.height * 0.91f)
                            path.lineTo(size.width * 0.24f, size.height * 0.72f)
                            path.lineTo(size.width * 0.08f, size.height * 0.46f)
                            path.lineTo(size.width * 0.24f, size.height * 0.23f)
                            path.close()
                        } else {
                            path.moveTo(size.width * 0.42f, size.height * 0.06f)
                            path.lineTo(size.width * 0.62f, size.height * 0.25f)
                            path.lineTo(size.width * 0.92f, size.height * 0.34f)
                            path.lineTo(size.width * 0.78f, size.height * 0.50f)
                            path.lineTo(size.width * 0.55f, size.height * 0.76f)
                            path.lineTo(size.width * 0.45f, size.height * 0.94f)
                            path.lineTo(size.width * 0.33f, size.height * 0.72f)
                            path.lineTo(size.width * 0.20f, size.height * 0.46f)
                            path.lineTo(size.width * 0.32f, size.height * 0.22f)
                            path.close()
                        }
                        drawPath(path, color = outline.copy(alpha = 0.14f))
                        drawPath(path, color = outline, style = Stroke(width = 4f))

                        pins.forEach { pin ->
                            val cx = pin.relX * size.width
                            val cy = pin.relY * size.height
                            drawCircle(color = Color.White, radius = 18f, center = Offset(cx, cy))
                            drawCircle(
                                color = if (feedback?.startsWith("Spot on") == true && pin.id == targetPin.id) activePinColor else pinColor,
                                radius = 12f,
                                center = Offset(cx, cy)
                            )
                        }
                    }
                }
            }
        }
        feedback?.let { msg ->
            item {
                Text(
                    msg,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = if (msg.startsWith("Spot on")) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                )
            }
        }
        item {
            Text("Pin Legend (tap map pins above to answer):", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(pins.joinToString(" • ") { it.name }, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun StrategyAndCountdownTab(
    targetExamName: String,
    targetExamDateIso: String,
    onSaveTargetExam: (String, String) -> Unit,
    onOpenUpdateDialog: () -> Unit
) {
    var penaltyMode by remember { mutableStateOf("1/3 (RSSB/RRB/UPSC)") }
    var attempted by remember { mutableFloatStateOf(80f) }
    var accuracyPct by remember { mutableFloatStateOf(65f) }
    var examNameInput by remember(targetExamName) { mutableStateOf(targetExamName) }
    var examDateInput by remember(targetExamDateIso) { mutableStateOf(targetExamDateIso) }

    val negRatio = when {
        penaltyMode.startsWith("1/3") -> 1f / 3f
        penaltyMode.startsWith("1/4") -> 0.25f
        else -> 0f
    }
    val breakEvenPct = (negRatio / (1f + negRatio)) * 100f
    val correctEst = (attempted * accuracyPct / 100f).roundToInt()
    val wrongEst = (attempted.roundToInt() - correctEst).coerceAtLeast(0)
    val netScore = correctEst - wrongEst * negRatio
    val daysLeft = computeDaysUntil(targetExamDateIso)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Rounded.Speed, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text("Negative-Marking Strategy Coach", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("1/3 (RSSB/RRB/UPSC)", "1/4 (SSC/IBPS/Pashu)", "No Negative (CET)").forEach { mode ->
                            FilterChip(selected = penaltyMode == mode, onClick = { penaltyMode = mode }, label = { Text(mode) })
                        }
                    }
                    Text("Attempted Questions: ${attempted.roundToInt()}", style = MaterialTheme.typography.labelLarge)
                    Slider(value = attempted, onValueChange = { attempted = it }, valueRange = 10f..150f)
                    Text("Expected Accuracy: ${accuracyPct.roundToInt()}%", style = MaterialTheme.typography.labelLarge)
                    Slider(value = accuracyPct, onValueChange = { accuracyPct = it }, valueRange = 15f..100f)

                    Surface(color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f), shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                "Projected Net: ${String.format(Locale.US, "%.2f", netScore)} marks (✓ $correctEst • ✗ $wrongEst)",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "Break-even accuracy for guessing: ${String.format(Locale.US, "%.1f", breakEvenPct)}%",
                                style = MaterialTheme.typography.bodySmall
                            )
                            Text(
                                when {
                                    negRatio == 0f -> "Zero negative marking — attempt 100% of questions!"
                                    accuracyPct >= 50f -> "50-50 eliminated guesses are PROFITABLE (expected gain positive). Blind 4-option guesses are risky."
                                    accuracyPct > breakEvenPct -> "Slightly above break-even — tighten accuracy on silly mistakes to jump rank."
                                    else -> "Below break-even! Reduce wild guesses and lock high-confidence questions first."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Target Exam Countdown", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    if (daysLeft != null) {
                        Text(
                            if (daysLeft >= 0) "$daysLeft days left for $targetExamName" else "Target date passed — set your next exam!",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    OutlinedTextField(
                        value = examNameInput,
                        onValueChange = { examNameInput = it },
                        label = { Text("Target Exam Name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = examDateInput,
                        onValueChange = { examDateInput = it },
                        label = { Text("Exam Date (YYYY-MM-DD)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(onClick = { onSaveTargetExam(examNameInput, examDateInput) }) {
                        Text("Save Countdown")
                    }
                }
            }
        }

        item {
            OutlinedButton(
                onClick = onOpenUpdateDialog,
                modifier = Modifier.fillMaxWidth().testTag("strategy_check_updates_btn")
            ) {
                Icon(Icons.Rounded.SystemUpdate, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Check for App Updates (GitHub)")
            }
        }
    }
}

@Composable
private fun BookmarksTab(
    bookmarkedIds: Set<String>,
    onToggleBookmark: (String) -> Unit,
    onExportPdf: (String, String) -> Unit
) {
    val savedTopics = remember(bookmarkedIds) {
        ExamFactsCatalog.allTopics.filter { bookmarkedIds.contains(it.id) }
    }
    val savedOneLiners = remember(bookmarkedIds) {
        CurrentAffairsOneLinerCatalog.items.filter { bookmarkedIds.contains(it.id) }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Revise Later Queue", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("${savedTopics.size} study topics • ${savedOneLiners.size} one-liners saved", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                if (savedTopics.isNotEmpty() || savedOneLiners.isNotEmpty()) {
                    OutlinedButton(onClick = {
                        val body = buildString {
                            if (savedTopics.isNotEmpty()) {
                                appendLine("=== SAVED STUDY TOPICS ===")
                                savedTopics.forEach { t ->
                                    appendLine("\n• ${t.topic} [${t.subject}]")
                                    t.facts.forEach { f -> appendLine("  - $f") }
                                }
                            }
                            if (savedOneLiners.isNotEmpty()) {
                                appendLine("\n=== SAVED CURRENT AFFAIRS ONE-LINERS ===")
                                savedOneLiners.forEachIndexed { i, o ->
                                    appendLine("${i + 1}. ${o.question}\n   Ans: ${o.answer}")
                                }
                            }
                        }
                        onExportPdf("ScholarDesk Saved Cram Sheet", body)
                    }) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(5.dp))
                        Text("PDF")
                    }
                }
            }
        }

        if (savedTopics.isEmpty() && savedOneLiners.isEmpty()) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow), shape = RoundedCornerShape(16.dp)) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Rounded.Bookmark, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text("Nothing bookmarked yet", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text("Tap the bookmark icon on any Study Facts topic or Current Affairs One-Liner to build your personal pre-exam cram list.", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        } else {
            items(savedTopics, key = { "t_${it.id}" }) { t ->
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow), shape = RoundedCornerShape(14.dp)) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(t.topic, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                            IconButton(onClick = { onToggleBookmark(t.id) }) {
                                Icon(Icons.Rounded.DeleteOutline, contentDescription = "Remove bookmark")
                            }
                        }
                        t.facts.take(3).forEach { f ->
                            Text("• $f", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
            items(savedOneLiners, key = { "o_${it.id}" }) { o ->
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow), shape = RoundedCornerShape(14.dp)) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(o.question, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                            IconButton(onClick = { onToggleBookmark(o.id) }) {
                                Icon(Icons.Rounded.DeleteOutline, contentDescription = "Remove bookmark")
                            }
                        }
                        Text("Ans: ${o.answer}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    }
}
