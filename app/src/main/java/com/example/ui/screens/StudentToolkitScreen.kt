package com.example.ui.screens

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import com.example.core.PrintableSheetExporter
import com.example.core.ScholarDeskWidgetProvider
import com.example.data.DetailedExamStudyCatalog
import com.example.data.StudyTrack
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit
import kotlin.math.ceil
import kotlin.math.roundToInt

private const val TOOLKIT_PREFS = "scholar_student_toolkit"
private const val KEY_SRS_JSON = "srs_queue_json"
private const val KEY_CHECKLIST = "exam_day_checklist_done"
private const val KEY_TARGET_DONE = "daily_target_done_set"
private const val KEY_TARGET_DATE_STAMP = "daily_target_stamp"
private const val KEY_MISSED_DAYS = "daily_target_missed_days"

data class SrsItem(
    val id: String,
    val subject: String,
    val questionEn: String,
    val questionHi: String,
    val answerEn: String,
    val answerHi: String,
    val stageDays: Int, // 0, 1, 3, 7, 14
    val dueMillis: Long,
    val tag: String = "Weak Area"
)

private val DEFAULT_SRS_ITEMS = listOf(
    SrsItem(
        "srs_1", "Rajasthan History",
        "On which date was Greater Rajasthan (4th stage of integration) formed?",
        "वृहत् राजस्थान (एकीकरण का चौथा चरण) किस तिथि को गठित हुआ?",
        "30 March 1949 (Rajasthan Day).",
        "30 मार्च 1949 (राजस्थान दिवस)।",
        0, 0L, "High Yield"
    ),
    SrsItem(
        "srs_2", "Polity",
        "Which Article empowers the Supreme Court to issue 5 Writs?",
        "कौन सा अनुच्छेद सर्वोच्च न्यायालय को 5 रिट जारी करने की शक्ति देता है?",
        "Article 32 (Heart & Soul of Constitution).",
        "अनुच्छेद 32 (संविधान की आत्मा)।",
        0, 0L, "Repeated"
    ),
    SrsItem(
        "srs_3", "VGU PGDCA • DBMS",
        "What is the key difference between DELETE and TRUNCATE in SQL?",
        "SQL में DELETE और TRUNCATE के बीच मुख्य अंतर क्या है?",
        "DELETE is DML (supports WHERE & ROLLBACK); TRUNCATE is DDL (removes all rows fast).",
        "DELETE एक DML कमांड है (WHERE/ROLLBACK संभव); TRUNCATE एक DDL कमांड है।",
        0, 0L, "Viva"
    ),
    SrsItem(
        "srs_4", "VMOU BLIS • CC6",
        "What is the connecting symbol for Time [T] in Colon Classification 6th Ed.?",
        "कोलन वर्गीकरण (CC6) में समय [T] का योजक चिह्न क्या है?",
        "Single inverted comma / Apostrophe ( ' ).",
        "एकल उद्धरण चिह्न / अपॉस्ट्रॉफी ( ' )।",
        0, 0L, "Practical"
    ),
    SrsItem(
        "srs_5", "RRB NTPC • Science",
        "What is the chemical formula of Plaster of Paris?",
        "प्लास्टर ऑफ पेरिस का रासायनिक सूत्र क्या है?",
        "CaSO4 · ½H2O (Calcium Sulphate Hemihydrate).",
        "CaSO4 · ½H2O (कैल्शियम सल्फेट हेमीहाइड्रेट)।",
        0, 0L, "Guessed"
    ),
    SrsItem(
        "srs_6", "Maths Shortcut",
        "What is the formula for 2-year difference between CI and SI?",
        "2 वर्ष के चक्रवृद्धि ब्याज (CI) और साधारण ब्याज (SI) का अंतर सूत्र क्या है?",
        "CI − SI = P × (R / 100)².",
        "CI − SI = मूलधन × (दर / 100)²।",
        0, 0L, "Formula"
    )
)

private data class VivaCard(
    val category: String,
    val qEn: String,
    val qHi: String,
    val aEn: String,
    val aHi: String
)

private val VIVA_FLASHCARDS = listOf(
    VivaCard(
        "PGDCA • C/OOP",
        "What are the 4 pillars of Object-Oriented Programming?",
        "ऑब्जेक्ट-ओरिएंटेड प्रोग्रामिंग (OOP) के 4 मुख्य स्तंभ क्या हैं?",
        "Encapsulation, Abstraction, Inheritance, Polymorphism.",
        "एनकैप्सुलेशन, एब्स्ट्रैक्शन, इनहेरिटेंस और पॉलीमॉर्फिज़्म।"
    ),
    VivaCard(
        "PGDCA • SQL",
        "Why is 3NF used in database design?",
        "डेटाबेस डिज़ाइन में 3NF का उपयोग क्यों किया जाता है?",
        "To eliminate transitive dependency and prevent update/insert/delete anomalies.",
        "सकर्मक निर्भरता (Transitive Dependency) हटाने और डेटा विसंगतियाँ रोकने हेतु।"
    ),
    VivaCard(
        "PGDCA • OS",
        "What are the 4 necessary conditions for Deadlock?",
        "डेडलॉक होने की 4 आवश्यक शर्तें कौन सी हैं?",
        "Mutual Exclusion, Hold & Wait, No Preemption, Circular Wait.",
        "म्यूचुअल एक्सक्लूज़न, होल्ड एंड वेट, नो प्रीएम्पशन, सर्कुलर वेट।"
    ),
    VivaCard(
        "BLIS • CC6/DDC",
        "Write the 5 fundamental categories (PMEST) with CC6 symbols.",
        "PMEST की 5 मूलभूत श्रेणियाँ और उनके CC6 योजक चिह्न लिखें।",
        "Personality [,] • Matter [;] • Energy [:] • Space [.] • Time [']",
        "व्यक्तित्व [,] • पदार्थ [;] • ऊर्जा [:] • स्थान [.] • समय [']"
    ),
    VivaCard(
        "BLIS • Cataloguing",
        "How many sections are there in a CCC Main Entry?",
        "CCC की मुख्य प्रविष्टि में कितने अनुभाग (Sections) होते हैं?",
        "6 sections: Leading, Heading, Title, Note, Accession Number, Tracing (back).",
        "6 अनुभाग: अग्र, शीर्षक, आख्या, टिप्पणी, परिग्रहण संख्या तथा संकेत (पीछे)।"
    ),
    VivaCard(
        "BLIS • IT/MARC",
        "Distinguish between KOHA, SOUL, and DSpace.",
        "KOHA, SOUL और DSpace के बीच अंतर स्पष्ट करें।",
        "KOHA = open-source ILS; SOUL = INFLIBNET ILS; DSpace = digital repository.",
        "KOHA = ओपन सोर्स ILS; SOUL = INFLIBNET सॉफ्टवेयर; DSpace = डिजिटल रिपॉजिटरी।"
    )
)

private val EXAM_CHECKLIST_ITEMS = listOf(
    "chk_admit" to ("Printed Admit Card (2 copies) + Photo ID (Aadhaar/PAN/DL)" to "प्रवेश पत्र की 2 प्रतियाँ + मूल फोटो पहचान पत्र"),
    "chk_photos" to ("2 recent passport-size photographs" to "2 नवीनतम पासपोर्ट आकार की फोटो"),
    "chk_pens" to ("2 transparent blue/black ballpoint pens" to "2 पारदर्शी नीले/काले बॉलपॉइंट पेन"),
    "chk_dress" to ("Exam dress code checked (no watch/metallic jewellery/gadgets)" to "ड्रेस कोड की जांच (घड़ी/गहने/इलेक्ट्रॉनिक वस्तुएँ वर्जित)"),
    "chk_route" to ("Exam centre route verified & reporting time (60 min early)" to "परीक्षा केंद्र का मार्ग एवं 60 मिनट पूर्व उपस्थिति"),
    "chk_sleep" to ("Light revision only & 7+ hours sleep before exam day" to "परीक्षा से पूर्व हल्का रिवीजन एवं 7+ घंटे की नींद")
)

private fun loadSrs(prefs: android.content.SharedPreferences?): List<SrsItem> {
    val raw = prefs?.getString(KEY_SRS_JSON, null)
    if (raw.isNullOrBlank()) return DEFAULT_SRS_ITEMS
    return runCatching {
        val arr = JSONArray(raw)
        if (arr.length() == 0) return DEFAULT_SRS_ITEMS
        (0 until arr.length()).map { i ->
            val o = arr.getJSONObject(i)
            SrsItem(
                id = o.optString("id", "srs_$i"),
                subject = o.optString("subject", "General"),
                questionEn = o.optString("qEn"),
                questionHi = o.optString("qHi"),
                answerEn = o.optString("aEn"),
                answerHi = o.optString("aHi"),
                stageDays = o.optInt("stage", 0),
                dueMillis = o.optLong("dueMillis", 0L),
                tag = o.optString("tag", "Weak Area")
            )
        }
    }.getOrDefault(DEFAULT_SRS_ITEMS)
}

private fun saveSrs(prefs: android.content.SharedPreferences?, items: List<SrsItem>) {
    runCatching {
        val arr = JSONArray()
        items.forEach { it ->
            arr.put(
                JSONObject().apply {
                    put("id", it.id)
                    put("subject", it.subject)
                    put("qEn", it.questionEn)
                    put("qHi", it.questionHi)
                    put("aEn", it.answerEn)
                    put("aHi", it.answerHi)
                    put("stage", it.stageDays)
                    put("dueMillis", it.dueMillis)
                    put("tag", it.tag)
                }
            )
        }
        prefs?.edit()?.putString(KEY_SRS_JSON, arr.toString())?.apply()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentToolkitScreen(
    targetExamName: String,
    targetExamDateIso: String,
    onSaveTargetExam: (String, String) -> Unit,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val prefs = remember(context) {
        runCatching { context.getSharedPreferences(TOOLKIT_PREFS, Context.MODE_PRIVATE) }.getOrNull()
    }

    var tabIndex by remember { mutableIntStateOf(0) }
    var srsItems by remember { mutableStateOf(loadSrs(prefs)) }
    val now = System.currentTimeMillis()
    val dueCount = remember(srsItems, now) { srsItems.count { it.dueMillis <= now } }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Student Toolkit (EN + हिंदी)", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(
                            "$dueCount due in Revision Queue • Offline & Bilingual",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("toolkit_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryScrollableTabRow(selectedTabIndex = tabIndex, edgePadding = 12.dp) {
                Tab(selected = tabIndex == 0, onClick = { tabIndex = 0 }, text = { Text("SRS Queue ($dueCount)") }, modifier = Modifier.testTag("toolkit_tab_srs"))
                Tab(selected = tabIndex == 1, onClick = { tabIndex = 1 }, text = { Text("Daily Plan") }, modifier = Modifier.testTag("toolkit_tab_plan"))
                Tab(selected = tabIndex == 2, onClick = { tabIndex = 2 }, text = { Text("Printable PDF") }, modifier = Modifier.testTag("toolkit_tab_pdf"))
                Tab(selected = tabIndex == 3, onClick = { tabIndex = 3 }, text = { Text("Checklist & Viva") }, modifier = Modifier.testTag("toolkit_tab_viva"))
            }

            when (tabIndex) {
                0 -> SrsQueueTab(
                    items = srsItems,
                    onUpdate = { next ->
                        srsItems = next
                        saveSrs(prefs, next)
                        ScholarDeskWidgetProvider.refreshAllWidgets(context)
                    },
                    onShowMessage = onShowMessage
                )
                1 -> DailyPlanTab(
                    targetExamName = targetExamName,
                    targetExamDateIso = targetExamDateIso,
                    prefs = prefs,
                    onSaveTargetExam = { name, date ->
                        onSaveTargetExam(name, date)
                        runCatching {
                            val millis = SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(date)?.time ?: 0L
                            if (millis > 0L) ScholarDeskWidgetProvider.updateWidgetExamCountdown(context, name, millis)
                        }
                    },
                    onPinWidget = {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            runCatching {
                                val mgr = AppWidgetManager.getInstance(context)
                                val provider = ComponentName(context, ScholarDeskWidgetProvider::class.java)
                                if (mgr.isRequestPinAppWidgetSupported) {
                                    mgr.requestPinAppWidget(provider, null, null)
                                    onShowMessage("Follow prompt to pin ScholarDesk widget!")
                                } else {
                                    onShowMessage("Long-press your home screen → Widgets → ScholarDesk.")
                                }
                            }.onFailure {
                                onShowMessage("Long-press your home screen → Widgets → ScholarDesk.")
                            }
                        } else {
                            onShowMessage("Long-press your home screen → Widgets → ScholarDesk.")
                        }
                    }
                )
                2 -> PrintableSheetsTab(
                    srsItems = srsItems,
                    onShowMessage = onShowMessage
                )
                3 -> ChecklistAndVivaTab(prefs = prefs)
            }
        }
    }
}

@Composable
private fun SrsQueueTab(
    items: List<SrsItem>,
    onUpdate: (List<SrsItem>) -> Unit,
    onShowMessage: (String) -> Unit
) {
    var revealedId by remember { mutableStateOf<String?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }
    val now = System.currentTimeMillis()
    val sorted = remember(items, now) {
        items.sortedWith(compareBy<SrsItem> { if (it.dueMillis <= now) 0 else 1 }.thenBy { it.dueMillis })
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().testTag("srs_queue_list"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Spaced Repetition (1d → 3d → 7d → 14d)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(
                            "Tough & guessed questions resurface automatically in English + हिंदी.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    FilledTonalButton(onClick = { showAddDialog = true }, modifier = Modifier.testTag("srs_add_btn")) {
                        Text("+ Add")
                    }
                }
            }
        }

        items(sorted, key = { it.id }) { item ->
            val isDue = item.dueMillis <= now
            val isRevealed = revealedId == item.id
            Card(
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(
                    1.dp,
                    if (isDue) MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                    else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text("${item.subject} • ${item.tag}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        Text(
                            if (isDue) "DUE NOW" else "Next in ${item.stageDays}d",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isDue) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.tertiary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(item.questionEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                    if (item.questionHi.isNotBlank()) {
                        Text(item.questionHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                    }

                    if (!isRevealed) {
                        OutlinedButton(onClick = { revealedId = item.id }, modifier = Modifier.fillMaxWidth()) {
                            Text("Show Answer / उत्तर देखें")
                        }
                    } else {
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(item.answerEn, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                                if (item.answerHi.isNotBlank()) {
                                    Text(item.answerHi, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                            listOf("1d" to 1, "3d" to 3, "7d" to 7, "14d" to 14).forEach { (label, days) ->
                                FilledTonalButton(
                                    onClick = {
                                        val nextDue = System.currentTimeMillis() + TimeUnit.DAYS.toMillis(days.toLong())
                                        onUpdate(items.map { if (it.id == item.id) it.copy(stageDays = days, dueMillis = nextDue) else it })
                                        revealedId = null
                                        onShowMessage("Scheduled for review in $label!")
                                    },
                                    contentPadding = PaddingValues(horizontal = 6.dp, vertical = 8.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(label, style = MaterialTheme.typography.labelSmall)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        var subject by remember { mutableStateOf("General") }
        var qEn by remember { mutableStateOf("") }
        var qHi by remember { mutableStateOf("") }
        var aEn by remember { mutableStateOf("") }
        var aHi by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("Add Weak-Area Card (EN + हिंदी)") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    OutlinedTextField(value = subject, onValueChange = { subject = it }, label = { Text("Subject") }, singleLine = true)
                    OutlinedTextField(value = qEn, onValueChange = { qEn = it }, label = { Text("Question (English)") })
                    OutlinedTextField(value = qHi, onValueChange = { qHi = it }, label = { Text("प्रश्न (हिंदी)") })
                    OutlinedTextField(value = aEn, onValueChange = { aEn = it }, label = { Text("Answer (English)") })
                    OutlinedTextField(value = aHi, onValueChange = { aHi = it }, label = { Text("उत्तर (हिंदी)") })
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (qEn.isNotBlank() && aEn.isNotBlank()) {
                            val newItem = SrsItem(
                                id = "srs_${System.currentTimeMillis()}",
                                subject = subject.ifBlank { "General" },
                                questionEn = qEn.trim(),
                                questionHi = qHi.trim(),
                                answerEn = aEn.trim(),
                                answerHi = aHi.trim(),
                                stageDays = 0,
                                dueMillis = 0L,
                                tag = "Custom"
                            )
                            onUpdate(listOf(newItem) + items)
                            showAddDialog = false
                        }
                    }
                ) { Text("Save") }
            },
            dismissButton = { TextButton(onClick = { showAddDialog = false }) { Text("Cancel") } }
        )
    }
}

@Composable
private fun DailyPlanTab(
    targetExamName: String,
    targetExamDateIso: String,
    prefs: android.content.SharedPreferences?,
    onSaveTargetExam: (String, String) -> Unit,
    onPinWidget: () -> Unit
) {
    val presets = listOf(
        "RSSB CET 10+2" to "2027-02-20",
        "RSSB CET Grad" to "2027-03-05",
        "RRB NTPC" to "2027-02-15",
        "VGU PGDCA Sem" to "2027-01-25",
        "VMOU BLIS TEE" to "2027-01-30",
        "SSC CGL" to "2027-04-10"
    )
    var examName by remember(targetExamName) { mutableStateOf(targetExamName) }
    var examDate by remember(targetExamDateIso) { mutableStateOf(targetExamDateIso) }
    var missedDays by remember { mutableIntStateOf(prefs?.getInt(KEY_MISSED_DAYS, 0) ?: 0) }
    val todayStamp = remember { SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date()) }
    var doneTasks by remember {
        val savedStamp = prefs?.getString(KEY_TARGET_DATE_STAMP, "") ?: ""
        val loaded = if (savedStamp == todayStamp) {
            prefs?.getStringSet(KEY_TARGET_DONE, emptySet())?.toSet() ?: emptySet()
        } else emptySet()
        mutableStateOf(loaded)
    }

    val daysLeft = remember(examDate) {
        runCatching {
            val d = SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(examDate) ?: return@runCatching 30L
            TimeUnit.MILLISECONDS.toDays(d.time - System.currentTimeMillis()).coerceAtLeast(1L)
        }.getOrDefault(30L)
    }
    val catchUpBoost = (missedDays * 10).coerceAtMost(40)
    val dailyMcqs = when {
        daysLeft <= 15 -> 80
        daysLeft <= 45 -> 60
        else -> 40
    } + catchUpBoost
    val dailyPaperMin = ceil(30.0 + missedDays * 5).roundToInt().coerceAtMost(60)

    val dailyTasks = listOf(
        "task_mcq" to ("Solve $dailyMcqs MCQs (bilingual EN + हिंदी)" to "आज $dailyMcqs बहुविकल्पीय प्रश्न हल करें"),
        "task_capsule" to ("Revise 1 Syllabus Capsule & CA Digest" to "1 सिलेबस कैप्सूल और करेंट अफेयर्स डाइजेस्ट पढ़ें"),
        "task_paper" to ("1 Old Paper section ($dailyPaperMin min timed)" to "1 पुराना पेपर सेक्शन ($dailyPaperMin मिनट समयबद्ध)"),
        "task_typing" to ("15 min Typing / Viva / Flashcard drill" to "15 मिनट टाइपिंग / वाइवा / फ्लैशकार्ड अभ्यास")
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("$daysLeft Days Left • $examName", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(
                        "Pick target exam (auto-adjusts daily workload if you miss a day):",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        presets.forEach { (n, d) ->
                            FilterChip(
                                selected = examName == n,
                                onClick = {
                                    examName = n
                                    examDate = d
                                    onSaveTargetExam(n, d)
                                },
                                label = { Text(n) }
                            )
                        }
                    }
                    OutlinedTextField(value = examName, onValueChange = { examName = it }, label = { Text("Custom Exam Name") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = examDate, onValueChange = { examDate = it }, label = { Text("Exam Date (YYYY-MM-DD)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Button(onClick = { onSaveTargetExam(examName, examDate) }, modifier = Modifier.weight(1f)) {
                            Text("Save Target")
                        }
                        OutlinedButton(onClick = onPinWidget, modifier = Modifier.weight(1f).testTag("pin_widget_btn")) {
                            Icon(Icons.Rounded.Widgets, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Pin Widget")
                        }
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Missed a day? Auto-adjust target ($missedDays d)", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    OutlinedButton(onClick = {
                        missedDays = (missedDays - 1).coerceAtLeast(0)
                        prefs?.edit()?.putInt(KEY_MISSED_DAYS, missedDays)?.apply()
                    }) { Text("−") }
                    OutlinedButton(onClick = {
                        missedDays = (missedDays + 1).coerceAtMost(5)
                        prefs?.edit()?.putInt(KEY_MISSED_DAYS, missedDays)?.apply()
                    }) { Text("+") }
                }
            }
        }

        items(dailyTasks, key = { it.first }) { (id, texts) ->
            val checked = id in doneTasks
            Card(
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().clickable {
                    val next = if (checked) doneTasks - id else doneTasks + id
                    doneTasks = next
                    prefs?.edit()
                        ?.putString(KEY_TARGET_DATE_STAMP, todayStamp)
                        ?.putStringSet(KEY_TARGET_DONE, next)
                        ?.apply()
                }
            ) {
                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Checkbox(checked = checked, onCheckedChange = null)
                    Column(modifier = Modifier.weight(1f)) {
                        Text(texts.first, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        Text(texts.second, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    }
}

@Composable
private fun PrintableSheetsTab(
    srsItems: List<SrsItem>,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    var selectedTrack by remember { mutableStateOf(StudyTrack.ALL) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("One-Tap Printable A4 Cheat Sheets", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(
                        "2-column print-ready bilingual (English + हिंदी) revision PDFs with zero blank space.",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        StudyTrack.entries.forEach { tr ->
                            FilterChip(
                                selected = selectedTrack == tr,
                                onClick = { selectedTrack = tr },
                                label = { Text(tr.label) }
                            )
                        }
                    }
                    Button(
                        onClick = {
                            val mods = DetailedExamStudyCatalog.modules.filter { selectedTrack == StudyTrack.ALL || it.track == selectedTrack }
                            val entries = mods.map { m ->
                                "${m.track.badge} • ${m.titleEn} / ${m.titleHi}" to buildString {
                                    m.keyPointsEn.zip(m.keyPointsHi).forEach { (en, hi) ->
                                        appendLine("• $en\n  $hi")
                                    }
                                }
                            }
                            PrintableSheetExporter.exportTwoColumnCheatSheet(
                                context,
                                "ScholarDesk_${selectedTrack.badge}_CheatSheet",
                                "Bilingual EN + हिंदी • ${mods.size} High-Yield Modules",
                                entries
                            ).onFailure { onShowMessage("Export failed: ${it.localizedMessage}") }
                        },
                        modifier = Modifier.fillMaxWidth().testTag("export_2col_cheatsheet_btn")
                    ) {
                        Icon(Icons.Rounded.Print, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Export 2-Column A4 PDF (EN + हिंदी)")
                    }
                }
            }
        }

        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Cut-Out Flashcard Grid PDF", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(
                        "8 bilingual cards per A4 page with dashed cut lines — export your Weak-Area SRS queue or PGDCA/BLIS Viva deck!",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(
                            onClick = {
                                val cards = srsItems.map { s ->
                                    "${s.questionEn}\n${s.questionHi}" to "${s.answerEn}\n${s.answerHi}"
                                }
                                PrintableSheetExporter.exportCutOutFlashcards(context, "WeakArea_SRS_Cards", cards)
                                    .onFailure { onShowMessage("Export failed: ${it.localizedMessage}") }
                            },
                            modifier = Modifier.weight(1f)
                        ) { Text("SRS Deck PDF") }
                        Button(
                            onClick = {
                                val cards = VIVA_FLASHCARDS.map { v ->
                                    "${v.qEn}\n${v.qHi}" to "${v.aEn}\n${v.aHi}"
                                }
                                PrintableSheetExporter.exportCutOutFlashcards(context, "PGDCA_BLIS_Viva_Cards", cards)
                                    .onFailure { onShowMessage("Export failed: ${it.localizedMessage}") }
                            },
                            modifier = Modifier.weight(1f)
                        ) { Text("Viva Deck PDF") }
                    }
                }
            }
        }
    }
}

@Composable
private fun ChecklistAndVivaTab(prefs: android.content.SharedPreferences?) {
    var checkedSet by remember {
        mutableStateOf(prefs?.getStringSet(KEY_CHECKLIST, emptySet())?.toSet() ?: emptySet())
    }
    var attempted by remember { mutableFloatStateOf(90f) }
    var accuracy by remember { mutableFloatStateOf(72f) }
    var negFactor by remember { mutableFloatStateOf(0.33f) }
    var flippedIds by remember { mutableStateOf(setOf<Int>()) }

    val right = (attempted * accuracy / 100f).roundToInt()
    val wrong = (attempted.roundToInt() - right).coerceAtLeast(0)
    val netScore = right - (wrong * negFactor)
    val breakEven = (negFactor / (1f + negFactor)) * 100f

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Exam-Day Checklist / परीक्षा दिवस जांच सूची", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
        items(EXAM_CHECKLIST_ITEMS, key = { it.first }) { (id, pair) ->
            val checked = id in checkedSet
            Card(
                modifier = Modifier.fillMaxWidth().clickable {
                    val next = if (checked) checkedSet - id else checkedSet + id
                    checkedSet = next
                    prefs?.edit()?.putStringSet(KEY_CHECKLIST, next)?.apply()
                }
            ) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Checkbox(checked = checked, onCheckedChange = null)
                    Column(modifier = Modifier.weight(1f)) {
                        Text(pair.first, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        Text(pair.second, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Safe-Attempt Negative Marking Calculator", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf("0 (No Neg)" to 0f, "−1/4" to 0.25f, "−1/3" to 0.33f).forEach { (l, v) ->
                            FilterChip(selected = negFactor == v, onClick = { negFactor = v }, label = { Text(l) })
                        }
                    }
                    Text("Attempted: ${attempted.roundToInt()} Qs • Accuracy: ${accuracy.roundToInt()}%", style = MaterialTheme.typography.bodySmall)
                    Slider(value = attempted, onValueChange = { attempted = it }, valueRange = 20f..150f)
                    Slider(value = accuracy, onValueChange = { accuracy = it }, valueRange = 20f..100f)
                    Text(
                        "Expected Net Score: ${"%.2f".format(netScore)}  (Right $right, Wrong $wrong) • Break-even accuracy: ${"%.1f".format(breakEven)}%",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        item {
            Text("PGDCA Practical & BLIS Viva Rapid-Fire (Tap to flip)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
        items(VIVA_FLASHCARDS.size) { idx ->
            val card = VIVA_FLASHCARDS[idx]
            val flipped = idx in flippedIds
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (flipped) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                    else MaterialTheme.colorScheme.surfaceContainerLowest
                ),
                modifier = Modifier.fillMaxWidth().clickable {
                    flippedIds = if (flipped) flippedIds - idx else flippedIds + idx
                }
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("${card.category} • ${if (flipped) "ANSWER" else "QUESTION"}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    if (!flipped) {
                        Text(card.qEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        Text(card.qHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                    } else {
                        Text(card.aEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        Text(card.aHi, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}
