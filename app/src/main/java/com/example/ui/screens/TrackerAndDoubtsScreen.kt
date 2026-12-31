package com.example.ui.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.speech.RecognizerIntent
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private const val TRACKER_PREFS = "scholar_tracker_doubts_prefs"
private const val KEY_SCORES_JSON = "mock_scores_json"
private const val KEY_DOUBTS_JSON = "doubt_deck_json"

data class MockScoreLog(
    val id: String,
    val exam: String,
    val date: String,
    val right: Int,
    val wrong: Int,
    val skipped: Int,
    val sillyMistakes: Int
) {
    val total: Int get() = right + wrong + skipped
    val accuracyPct: Int get() = if (right + wrong > 0) (right * 100) / (right + wrong) else 0
    val netPct: Int get() = if (total > 0) (((right - wrong * 0.33f) / total) * 100f).toInt().coerceIn(0, 100) else 0
}

data class DoubtNote(
    val id: String,
    val topic: String,
    val note: String,
    val photoUri: String?,
    val createdAt: String
)

data class ExamAlertItem(
    val titleEn: String,
    val titleHi: String,
    val date: String,
    val category: String
)

private val BUILTIN_EXAM_ALERTS = listOf(
    ExamAlertItem(
        "RSSB CET 10+2 & Graduation Solved Old Papers Updated (18 Papers)",
        "RSSB CET 10+2 एवं स्नातक के 18 हल सहित पुराने पेपर अपडेट किए गए",
        "Dec 2026", "Paper Pack"
    ),
    ExamAlertItem(
        "VGU Online PGDCA & VMOU BLIS Bilingual Viva + TEE Capsules Added",
        "VGU PGDCA एवं VMOU BLIS हेतु द्विभाषी वाइवा और TEE कैप्सूल जोड़े गए",
        "Dec 2026", "Syllabus"
    ),
    ExamAlertItem(
        "RRB NTPC CBT-1/CBT-2 Maths & Science Formula Capsules Ready Offline",
        "RRB NTPC CBT-1/2 गणित व विज्ञान फॉर्मूला कैप्सूल ऑफ़लाइन उपलब्ध",
        "Dec 2026", "Exam Prep"
    )
)

private fun loadScores(prefs: android.content.SharedPreferences?): List<MockScoreLog> {
    val raw = prefs?.getString(KEY_SCORES_JSON, null) ?: return emptyList()
    return runCatching {
        val arr = JSONArray(raw)
        (0 until arr.length()).map { i ->
            val o = arr.getJSONObject(i)
            MockScoreLog(
                o.optString("id"),
                o.optString("exam"),
                o.optString("date"),
                o.optInt("right"),
                o.optInt("wrong"),
                o.optInt("skipped"),
                o.optInt("silly")
            )
        }
    }.getOrDefault(emptyList())
}

private fun saveScores(prefs: android.content.SharedPreferences?, list: List<MockScoreLog>) {
    runCatching {
        val arr = JSONArray()
        list.forEach { s ->
            arr.put(JSONObject().apply {
                put("id", s.id); put("exam", s.exam); put("date", s.date)
                put("right", s.right); put("wrong", s.wrong); put("skipped", s.skipped); put("silly", s.sillyMistakes)
            })
        }
        prefs?.edit()?.putString(KEY_SCORES_JSON, arr.toString())?.apply()
    }
}

private fun loadDoubts(prefs: android.content.SharedPreferences?): List<DoubtNote> {
    val raw = prefs?.getString(KEY_DOUBTS_JSON, null) ?: return emptyList()
    return runCatching {
        val arr = JSONArray(raw)
        (0 until arr.length()).map { i ->
            val o = arr.getJSONObject(i)
            DoubtNote(
                o.optString("id"),
                o.optString("topic"),
                o.optString("note"),
                o.optString("photo").takeIf { it.isNotBlank() },
                o.optString("date")
            )
        }
    }.getOrDefault(emptyList())
}

private fun saveDoubts(prefs: android.content.SharedPreferences?, list: List<DoubtNote>) {
    runCatching {
        val arr = JSONArray()
        list.forEach { d ->
            arr.put(JSONObject().apply {
                put("id", d.id); put("topic", d.topic); put("note", d.note)
                put("photo", d.photoUri.orEmpty()); put("date", d.createdAt)
            })
        }
        prefs?.edit()?.putString(KEY_DOUBTS_JSON, arr.toString())?.apply()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackerAndDoubtsScreen(
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val prefs = remember(context) {
        runCatching { context.getSharedPreferences(TRACKER_PREFS, Context.MODE_PRIVATE) }.getOrNull()
    }
    var tabIndex by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Score Tracker & Doubts", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Trends • Photo Doubts • Exam Alerts (EN + हिंदी)", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("tracker_doubts_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryTabRow(selectedTabIndex = tabIndex) {
                Tab(selected = tabIndex == 0, onClick = { tabIndex = 0 }, text = { Text("Score Trends") }, modifier = Modifier.testTag("tab_score_trends"))
                Tab(selected = tabIndex == 1, onClick = { tabIndex = 1 }, text = { Text("Doubt Deck") }, modifier = Modifier.testTag("tab_doubt_deck"))
                Tab(selected = tabIndex == 2, onClick = { tabIndex = 2 }, text = { Text("Exam Alerts") }, modifier = Modifier.testTag("tab_exam_alerts"))
            }
            when (tabIndex) {
                0 -> ScoreTrackerTab(prefs)
                1 -> DoubtDeckTab(prefs, onShowMessage)
                2 -> ExamAlertsFeedTab(onShowMessage)
            }
        }
    }
}

@Composable
private fun ScoreTrackerTab(prefs: android.content.SharedPreferences?) {
    var scores by remember { mutableStateOf(loadScores(prefs)) }
    var exam by remember { mutableStateOf("CET 10+2 Mock") }
    var rightStr by remember { mutableStateOf("92") }
    var wrongStr by remember { mutableStateOf("24") }
    var skipStr by remember { mutableStateOf("34") }
    var sillyStr by remember { mutableStateOf("8") }

    val primaryColor = MaterialTheme.colorScheme.primary
    val tertiaryColor = MaterialTheme.colorScheme.tertiary

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Log Mock / Shift Score", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    OutlinedTextField(value = exam, onValueChange = { exam = it }, label = { Text("Exam / Shift Name") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        OutlinedTextField(value = rightStr, onValueChange = { rightStr = it }, label = { Text("Right") }, singleLine = true, modifier = Modifier.weight(1f))
                        OutlinedTextField(value = wrongStr, onValueChange = { wrongStr = it }, label = { Text("Wrong") }, singleLine = true, modifier = Modifier.weight(1f))
                        OutlinedTextField(value = skipStr, onValueChange = { skipStr = it }, label = { Text("Skip") }, singleLine = true, modifier = Modifier.weight(1f))
                        OutlinedTextField(value = sillyStr, onValueChange = { sillyStr = it }, label = { Text("Silly") }, singleLine = true, modifier = Modifier.weight(1f))
                    }
                    Button(
                        onClick = {
                            val r = rightStr.toIntOrNull() ?: 0
                            val w = wrongStr.toIntOrNull() ?: 0
                            val sk = skipStr.toIntOrNull() ?: 0
                            val sil = sillyStr.toIntOrNull() ?: 0
                            if (r + w + sk > 0) {
                                val entry = MockScoreLog(
                                    id = "sc_${System.currentTimeMillis()}",
                                    exam = exam.ifBlank { "Mock Test" },
                                    date = SimpleDateFormat("dd MMM", Locale.US).format(Date()),
                                    right = r, wrong = w, skipped = sk, sillyMistakes = sil
                                )
                                val next = listOf(entry) + scores
                                scores = next
                                saveScores(prefs, next)
                            }
                        },
                        modifier = Modifier.fillMaxWidth().testTag("log_score_btn")
                    ) { Text("Add Score Entry") }
                }
            }
        }

        if (scores.size >= 2) {
            item {
                val ordered = scores.reversed()
                val avgNet = ordered.map { it.netPct }.average().toInt()
                val estPercentile = (avgNet * 0.92f + 12f).coerceIn(10f, 99f).toInt()
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Score Trend • Avg Net $avgNet% • Est. ${estPercentile}th %ile", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                        Canvas(modifier = Modifier.fillMaxWidth().height(120.dp)) {
                            val stepX = if (ordered.size > 1) size.width / (ordered.size - 1) else size.width
                            val path = Path()
                            ordered.forEachIndexed { idx, log ->
                                val x = idx * stepX
                                val y = size.height - (log.netPct / 100f) * (size.height - 16f) - 8f
                                if (idx == 0) path.moveTo(x, y) else path.lineTo(x, y)
                                drawCircle(color = tertiaryColor, radius = 6f, center = Offset(x, y))
                            }
                            drawPath(path = path, color = primaryColor, style = Stroke(width = 4f))
                        }
                    }
                }
            }
        }

        items(scores, key = { it.id }) { s ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("${s.exam} (${s.date})", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(
                            "Right ${s.right} • Wrong ${s.wrong} (Silly ${s.sillyMistakes}) • Skip ${s.skipped}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("${s.accuracyPct}% Acc", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        Text("Net ${s.netPct}%", style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun DoubtDeckTab(prefs: android.content.SharedPreferences?, onShowMessage: (String) -> Unit) {
    var doubts by remember { mutableStateOf(loadDoubts(prefs)) }
    var topic by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var selectedPhotoUri by remember { mutableStateOf<Uri?>(null) }

    val photoPicker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        selectedPhotoUri = uri
    }
    val voiceLauncher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { res ->
        val spoken = res.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull()
        if (!spoken.isNullOrBlank()) {
            note = if (note.isBlank()) spoken else "$note $spoken"
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Offline Photo Doubt Deck & Voice Notes", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    OutlinedTextField(value = topic, onValueChange = { topic = it }, label = { Text("Syllabus Topic / विषय") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = note, onValueChange = { note = it }, label = { Text("Doubt note or memo / अपना प्रश्न लिखें") }, modifier = Modifier.fillMaxWidth())
                    if (selectedPhotoUri != null) {
                        AsyncImage(
                            model = selectedPhotoUri,
                            contentDescription = "Selected doubt photo",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxWidth().height(120.dp)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(
                            onClick = {
                                photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                            },
                            modifier = Modifier.weight(1f).testTag("pick_doubt_photo_btn")
                        ) {
                            Icon(Icons.Rounded.Image, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Photo")
                        }
                        OutlinedButton(
                            onClick = {
                                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                                    putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                                    putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak your doubt note (EN / हिंदी)")
                                }
                                runCatching { voiceLauncher.launch(intent) }
                                    .onFailure { onShowMessage("Voice input unavailable on this device — type note directly.") }
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Rounded.Mic, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Voice")
                        }
                        Button(
                            onClick = {
                                if (topic.isNotBlank() || note.isNotBlank() || selectedPhotoUri != null) {
                                    val entry = DoubtNote(
                                        id = "dt_${System.currentTimeMillis()}",
                                        topic = topic.ifBlank { "General Doubt" },
                                        note = note.trim(),
                                        photoUri = selectedPhotoUri?.toString(),
                                        createdAt = SimpleDateFormat("dd MMM yyyy", Locale.US).format(Date())
                                    )
                                    val next = listOf(entry) + doubts
                                    doubts = next
                                    saveDoubts(prefs, next)
                                    topic = ""; note = ""; selectedPhotoUri = null
                                }
                            },
                            modifier = Modifier.weight(1f).testTag("save_doubt_btn")
                        ) { Text("Save") }
                    }
                }
            }
        }

        items(doubts, key = { it.id }) { d ->
            Card(shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text("${d.topic} • ${d.createdAt}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        IconButton(onClick = {
                            val next = doubts.filterNot { it.id == d.id }
                            doubts = next
                            saveDoubts(prefs, next)
                        }) {
                            Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete doubt")
                        }
                    }
                    if (!d.photoUri.isNullOrBlank()) {
                        AsyncImage(
                            model = Uri.parse(d.photoUri),
                            contentDescription = "Doubt attachment",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxWidth().height(150.dp)
                        )
                    }
                    if (d.note.isNotBlank()) {
                        Text(d.note, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun ExamAlertsFeedTab(onShowMessage: (String) -> Unit) {
    val scope = rememberCoroutineScope()
    var alerts by remember { mutableStateOf(BUILTIN_EXAM_ALERTS) }
    var isRefreshing by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Exam & Syllabus Alerts Feed", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text("Bilingual notices & paper-pack updates (use Settings to check app updates).", style = MaterialTheme.typography.bodySmall)
                    }
                    FilledTonalButton(
                        enabled = !isRefreshing,
                        onClick = {
                            isRefreshing = true
                            scope.launch {
                                val fetched = withContext(Dispatchers.IO) {
                                    runCatching {
                                        val conn = (URL("https://raw.githubusercontent.com/amit503591-ui/Scholar-portal/main/exam_alerts.json").openConnection() as HttpURLConnection).apply {
                                            connectTimeout = 5000
                                            readTimeout = 5000
                                        }
                                        val code = conn.responseCode
                                        if (code !in 200..299) return@runCatching null
                                        val text = conn.inputStream.bufferedReader().readText()
                                        val arr = JSONArray(text)
                                        (0 until arr.length()).map { i ->
                                            val o = arr.getJSONObject(i)
                                            ExamAlertItem(
                                                o.optString("titleEn"),
                                                o.optString("titleHi"),
                                                o.optString("date"),
                                                o.optString("category", "Notice")
                                            )
                                        }.takeIf { it.isNotEmpty() }
                                    }.getOrNull()
                                }
                                isRefreshing = false
                                if (fetched != null) {
                                    alerts = fetched + BUILTIN_EXAM_ALERTS
                                    onShowMessage("Exam alerts refreshed!")
                                } else {
                                    onShowMessage("Showing verified offline alerts.")
                                }
                            }
                        }
                    ) { Text(if (isRefreshing) "..." else "Refresh") }
                }
            }
        }

        items(alerts) { a ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("${a.category} • ${a.date}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    Text(a.titleEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                    if (a.titleHi.isNotBlank()) {
                        Text(a.titleHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}
