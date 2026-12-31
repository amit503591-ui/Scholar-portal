package com.example.ui.screens

import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
import com.example.core.rememberStudyAudioPlayer
import kotlinx.coroutines.delay
import kotlin.random.Random

private data class BilingualQuizItem(
    val subject: String,
    val qEn: String,
    val qHi: String,
    val options: List<String>,
    val correctIndex: Int,
    val expEn: String,
    val expHi: String
)

private val CHALLENGE_BANK = listOf(
    BilingualQuizItem(
        "CET • Rajasthan",
        "Which day is celebrated as Rajasthan Day every year?",
        "प्रतिवर्ष राजस्थान दिवस किस तिथि को मनाया जाता है?",
        listOf("30 March / 30 मार्च", "1 November / 1 नवंबर", "18 March / 18 मार्च", "26 January / 26 जनवरी"),
        0,
        "Greater Rajasthan (4th integration stage) was inaugurated on 30 March 1949.",
        "30 मार्च 1949 को वृहत् राजस्थान (चतुर्थ चरण) का गठन हुआ था।"
    ),
    BilingualQuizItem(
        "Polity",
        "Which Constitutional Amendment added 'Socialist' and 'Secular' to the Preamble?",
        "किस संविधान संशोधन द्वारा प्रस्तावना में 'समाजवादी' व 'पंथनिरपेक्ष' जोड़े गए?",
        listOf("44th (1978)", "42nd (1976)", "73rd (1992)", "86th (2002)"),
        1,
        "42nd Amendment (1976) is known as the Mini-Constitution.",
        "42वाँ संशोधन (1976) 'लघु संविधान' कहलाता है।"
    ),
    BilingualQuizItem(
        "RRB NTPC • Science",
        "What is the SI unit of Electric Power?",
        "विद्युत शक्ति का SI मात्रक क्या है?",
        listOf("Joule / जूल", "Watt / वाट", "Volt / वोल्ट", "Ohm / ओम"),
        1,
        "Power = Work / Time = Joule/second = Watt.",
        "शक्ति = कार्य / समय = जूल/सेकंड = वाट।"
    ),
    BilingualQuizItem(
        "VGU PGDCA • DBMS",
        "Which normal form removes Transitive Dependency?",
        "सकर्मक निर्भरता (Transitive Dependency) किस नॉर्मल फॉर्म में हटती है?",
        listOf("1NF", "2NF", "3NF", "UNF"),
        2,
        "3NF requires 2NF plus zero transitive dependency on non-prime attributes.",
        "3NF में 2NF के साथ कोई भी सकर्मक निर्भरता नहीं होती।"
    ),
    BilingualQuizItem(
        "VMOU BLIS • Laws",
        "Who authored the Five Laws of Library Science (1931)?",
        "पुस्तकालय विज्ञान के पाँच सूत्र (1931) किसने प्रतिपादित किए?",
        listOf("Melvil Dewey", "Dr. S.R. Ranganathan", "C.A. Cutter", "W.C.B. Sayers"),
        1,
        "Dr. S.R. Ranganathan is regarded as the Father of Library Science in India.",
        "डॉ. एस.आर. रंगनाथन को भारत में पुस्तकालय विज्ञान का जनक माना जाता है।"
    ),
    BilingualQuizItem(
        "CET • Geography",
        "Which river of Rajasthan is the only perennial river?",
        "राजस्थान की एकमात्र बारहमासी (सदानीरा) नदी कौन सी है?",
        listOf("Luni / लूणी", "Banas / बनास", "Chambal / चंबल", "Mahi / माही"),
        2,
        "Chambal originates at Janapav Hills (MP) and enters Rajasthan at Chaurasigarh.",
        "चंबल जनापाव पहाड़ियों से निकलती है व चौरासीगढ़ से राजस्थान में प्रवेश करती है।"
    ),
    BilingualQuizItem(
        "Computer • Networks",
        "Which port number is used by HTTPS?",
        "HTTPS प्रोटोकॉल किस पोर्ट नंबर का उपयोग करता है?",
        listOf("80", "21", "443", "25"),
        2,
        "HTTPS = 443, HTTP = 80, FTP = 21, SMTP = 25.",
        "HTTPS = 443, HTTP = 80, FTP = 21, SMTP = 25।"
    ),
    BilingualQuizItem(
        "History",
        "In which year was the Quit India Movement launched?",
        "भारत छोड़ो आंदोलन किस वर्ष प्रारंभ हुआ था?",
        listOf("1930", "1940", "1942", "1946"),
        2,
        "Launched on 8 August 1942 at Gowalia Tank Maidan, Bombay.",
        "8 अगस्त 1942 को बम्बई के ग्वालिया टैंक मैदान से प्रारंभ हुआ।"
    ),
    BilingualQuizItem(
        "VMOU BLIS • MARC",
        "Which MARC-21 tag stores the Book Title?",
        "MARC-21 में पुस्तक की आख्या (Title) किस टैग में रखी जाती है?",
        listOf("020", "100", "245", "650"),
        2,
        "020 = ISBN, 100 = Main Author, 245 = Title Statement, 650 = Subject.",
        "020 = ISBN, 100 = लेखक, 245 = आख्या (Title), 650 = विषय।"
    ),
    BilingualQuizItem(
        "RRB NTPC • Maths",
        "Equal distance covered at x & y km/h has average speed equal to:",
        "समान दूरी x और y km/h से तय करने पर औसत चाल क्या होगी?",
        listOf("(x+y)/2", "2xy/(x+y)", "√(xy)", "xy/(x+y)"),
        1,
        "Harmonic mean gives average speed when distances are equal.",
        "समान दूरी होने पर हरात्मक माध्य (2xy/(x+y)) औसत चाल देता है।"
    ),
    BilingualQuizItem(
        "Polity • Emergency",
        "Which Emergency article has never been imposed in India?",
        "भारत में कौन सा आपातकाल अनुच्छेद कभी लागू नहीं हुआ है?",
        listOf("Article 352", "Article 356", "Article 360", "Article 370"),
        2,
        "Article 360 (Financial Emergency) has never been invoked.",
        "अनुच्छेद 360 (वित्तीय आपातकाल) भारत में कभी लागू नहीं हुआ।"
    ),
    BilingualQuizItem(
        "VGU PGDCA • OS",
        "Which CPU scheduling algorithm uses a fixed Time Quantum?",
        "कौन सी CPU शेड्यूलिंग एल्गोरिथ्म निश्चित टाइम क्वांटम का उपयोग करती है?",
        listOf("FCFS", "SJF", "Round-Robin", "LIFO"),
        2,
        "Round-Robin ensures fairness and fast response in time-sharing systems.",
        "राउंड-रॉबिन टाइम-शेयरिंग सिस्टम में समान अवसर देती है।"
    ),
    BilingualQuizItem(
        "CET • History",
        "Who built the famous 36 km wall of Kumbhalgarh Fort?",
        "कुंभलगढ़ दुर्ग की प्रसिद्ध 36 किमी दीवार किसने बनवाई थी?",
        listOf("Rana Sanga", "Rana Kumbha", "Maharana Pratap", "Rao Jodha"),
        1,
        "Built by Maharana Kumbha in the 15th century.",
        "15वीं शताब्दी में महाराणा कुंभा द्वारा निर्मित।"
    ),
    BilingualQuizItem(
        "Science • Biology",
        "Deficiency of Vitamin C causes which disease?",
        "विटामिन C की कमी से कौन सा रोग होता है?",
        listOf("Rickets / रिकेट्स", "Beriberi / बेरी-बेरी", "Scurvy / स्कर्वी", "Goitre / घेंघा"),
        2,
        "Vitamin C (Ascorbic acid) prevents Scurvy.",
        "विटामिन C (एस्कॉर्बिक अम्ल) स्कर्वी से बचाता है।"
    ),
    BilingualQuizItem(
        "Hindi Grammar",
        "Identify the Samas in 'माता-पिता' (Mata-Pita).",
        "'माता-पिता' शब्द में कौन सा समास है?",
        listOf("Dvigu / द्विगु", "Dvandva / द्वंद्व", "Tatpurush / तत्पुरुष", "Bahuvrihi / बहुव्रीहि"),
        1,
        "Both parts carry equal importance joined by 'और'.",
        "दोनों पद प्रधान होते हैं और 'और' का लोप होता है।"
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AudioChallengeScreen(
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    var tabIndex by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Audio Quiz & Challenges", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("EN + हिंदी Split Mode • Offline Peer Codes", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("audio_challenge_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryTabRow(selectedTabIndex = tabIndex) {
                Tab(selected = tabIndex == 0, onClick = { tabIndex = 0 }, text = { Text("Split & Audio Quiz") }, modifier = Modifier.testTag("tab_audio_quiz"))
                Tab(selected = tabIndex == 1, onClick = { tabIndex = 1 }, text = { Text("Peer Challenge") }, modifier = Modifier.testTag("tab_peer_challenge"))
            }
            when (tabIndex) {
                0 -> SplitAudioQuizTab()
                1 -> PeerChallengeTab(onShowMessage = onShowMessage)
            }
        }
    }
}

@Composable
private fun SplitAudioQuizTab() {
    val player = rememberStudyAudioPlayer()
    var index by remember { mutableIntStateOf(0) }
    var isRunning by remember { mutableStateOf(false) }
    var phase by remember { mutableStateOf("QUESTION") } // QUESTION, PAUSE, ANSWER
    var pauseSec by remember { mutableIntStateOf(5) }
    var countdown by remember { mutableIntStateOf(0) }

    val item = CHALLENGE_BANK[index % CHALLENGE_BANK.size]

    LaunchedEffect(isRunning, index, pauseSec) {
        if (!isRunning) {
            countdown = 0
            return@LaunchedEffect
        }
        phase = "QUESTION"
        player.play("aq_q_$index", "${item.qEn}. ${item.qHi}")
        delay(5500L)
        if (!isRunning) return@LaunchedEffect

        phase = "PAUSE"
        for (s in pauseSec downTo 1) {
            countdown = s
            delay(1000L)
            if (!isRunning) return@LaunchedEffect
        }
        countdown = 0

        phase = "ANSWER"
        player.play("aq_a_$index", "Answer: ${item.options[item.correctIndex]}. ${item.expEn} ${item.expHi}")
        delay(6500L)
        if (isRunning) {
            index = (index + 1) % CHALLENGE_BANK.size
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            isRunning = false
            player.stop()
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        val isWide = maxWidth >= 600.dp
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text("Commute Audio Quiz (${index + 1}/${CHALLENGE_BANK.size})", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        AssistChip(onClick = {}, label = { Text(if (phase == "PAUSE") "Think ${countdown}s" else phase) })
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text("Think pause:", style = MaterialTheme.typography.labelSmall)
                        listOf(3, 5, 8).forEach { sec ->
                            FilterChip(selected = pauseSec == sec, onClick = { pauseSec = sec }, label = { Text("${sec}s") })
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        Button(
                            onClick = {
                                if (isRunning) {
                                    isRunning = false
                                    player.stop()
                                } else {
                                    isRunning = true
                                }
                            },
                            modifier = Modifier.weight(1f).testTag("audio_quiz_play_btn")
                        ) {
                            Icon(if (isRunning) Icons.Rounded.Pause else Icons.Rounded.PlayArrow, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text(if (isRunning) "Pause" else "Start Hands-Free")
                        }
                        OutlinedButton(onClick = { index = (index + 1) % CHALLENGE_BANK.size }) {
                            Text("Next")
                        }
                    }
                }
            }

            if (isWide) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    LanguagePane(
                        title = "ENGLISH",
                        subject = item.subject,
                        question = item.qEn,
                        answer = item.options[item.correctIndex],
                        explanation = item.expEn,
                        showAnswer = phase == "ANSWER" || !isRunning,
                        modifier = Modifier.weight(1f)
                    )
                    LanguagePane(
                        title = "हिंदी (HINDI)",
                        subject = item.subject,
                        question = item.qHi,
                        answer = item.options[item.correctIndex],
                        explanation = item.expHi,
                        showAnswer = phase == "ANSWER" || !isRunning,
                        modifier = Modifier.weight(1f)
                    )
                }
            } else {
                LanguagePane(
                    title = "ENGLISH",
                    subject = item.subject,
                    question = item.qEn,
                    answer = item.options[item.correctIndex],
                    explanation = item.expEn,
                    showAnswer = phase == "ANSWER" || !isRunning,
                    modifier = Modifier.fillMaxWidth()
                )
                LanguagePane(
                    title = "हिंदी (HINDI)",
                    subject = item.subject,
                    question = item.qHi,
                    answer = item.options[item.correctIndex],
                    explanation = item.expHi,
                    showAnswer = phase == "ANSWER" || !isRunning,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun LanguagePane(
    title: String,
    subject: String,
    question: String,
    answer: String,
    explanation: String,
    showAnswer: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("$title • $subject", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text(question, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            if (showAnswer) {
                Surface(
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text("✓ $answer", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                        Text(explanation, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun PeerChallengeTab(onShowMessage: (String) -> Unit) {
    val context = LocalContext.current
    var codeInput by remember { mutableStateOf("") }
    var activeCode by remember { mutableStateOf<String?>(null) }
    var answers by remember { mutableStateOf<Map<Int, Int>>(emptyMap()) }
    var submitted by remember { mutableStateOf(false) }

    val activeQuiz = remember(activeCode) {
        val code = activeCode ?: return@remember emptyList()
        val parts = code.uppercase().trim().split("-")
        val seed = parts.getOrNull(2)?.toLongOrNull() ?: code.hashCode().toLong()
        val count = parts.getOrNull(3)?.toIntOrNull()?.coerceIn(5, CHALLENGE_BANK.size) ?: 10
        CHALLENGE_BANK.shuffled(Random(seed)).take(count)
    }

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
                    Text("Offline Peer Challenge Codes", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(
                        "No internet or login required! Share a code on WhatsApp/Telegram so friends get the exact same bilingual EN + हिंदी questions.",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        Button(
                            onClick = {
                                val seed = Random.nextInt(1000, 9999)
                                val code = "SD-MIX-$seed-10"
                                activeCode = code
                                codeInput = code
                                answers = emptyMap()
                                submitted = false
                            },
                            modifier = Modifier.weight(1f).testTag("generate_challenge_code_btn")
                        ) { Text("New 10Q Code") }
                        OutlinedButton(
                            onClick = {
                                val code = activeCode ?: return@OutlinedButton
                                val shareText = "Challenge me on ScholarDesk! Open Audio Quiz & Challenges → Peer Challenge and enter code: $code (Offline EN + हिंदी)"
                                val intent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_TEXT, shareText)
                                }
                                runCatching { context.startActivity(Intent.createChooser(intent, "Share Challenge Code")) }
                                    .onFailure { onShowMessage("Code: $code") }
                            },
                            enabled = activeCode != null,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Share Code")
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        OutlinedTextField(
                            value = codeInput,
                            onValueChange = { codeInput = it },
                            label = { Text("Paste friend's code (e.g. SD-MIX-4821-10)") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        FilledTonalButton(
                            onClick = {
                                if (codeInput.isNotBlank()) {
                                    activeCode = codeInput.trim().uppercase()
                                    answers = emptyMap()
                                    submitted = false
                                }
                            }
                        ) { Text("Load") }
                    }
                }
            }
        }

        if (activeCode != null && activeQuiz.isNotEmpty()) {
            item {
                if (submitted) {
                    val correct = activeQuiz.indices.count { answers[it] == activeQuiz[it].correctIndex }
                    val pct = (correct * 100) / activeQuiz.size
                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("Result for $activeCode: $correct/${activeQuiz.size} ($pct%)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            OutlinedButton(onClick = {
                                val text = "I scored $correct/${activeQuiz.size} ($pct%) on ScholarDesk Challenge $activeCode! Beat my score!"
                                val intent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_TEXT, text)
                                }
                                runCatching { context.startActivity(Intent.createChooser(intent, "Share Score")) }
                            }) { Text("Share Score Card") }
                        }
                    }
                } else {
                    Text("Active Code: $activeCode (${activeQuiz.size} Questions • EN + हिंदी)", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                }
            }

            itemsIndexed(activeQuiz) { idx, q ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Q${idx + 1}. ${q.qEn}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        Text(q.qHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                        q.options.forEachIndexed { oIdx, opt ->
                            val picked = answers[idx] == oIdx
                            val isRight = submitted && oIdx == q.correctIndex
                            val isWrongPick = submitted && picked && !isRight
                            OutlinedButton(
                                onClick = { if (!submitted) answers = answers + (idx to oIdx) },
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = when {
                                        isRight -> MaterialTheme.colorScheme.tertiaryContainer
                                        isWrongPick -> MaterialTheme.colorScheme.errorContainer
                                        picked -> MaterialTheme.colorScheme.primaryContainer
                                        else -> MaterialTheme.colorScheme.surface
                                    }
                                ),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(opt, modifier = Modifier.fillMaxWidth())
                            }
                        }
                        if (submitted) {
                            Text("${q.expEn} | ${q.expHi}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            if (!submitted) {
                item {
                    Button(
                        onClick = { submitted = true },
                        modifier = Modifier.fillMaxWidth().testTag("submit_peer_challenge_btn")
                    ) { Text("Submit & Compare Score") }
                }
            }
        }
    }
}
