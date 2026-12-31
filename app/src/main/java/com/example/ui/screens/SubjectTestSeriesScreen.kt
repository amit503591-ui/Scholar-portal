package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.CetOfflineHubStore
import com.example.core.DocumentExporter
import com.example.core.rememberStudyAudioPlayer
import com.example.data.ContentLanguage
import com.example.data.model.MarkingPreset
import kotlinx.coroutines.delay
import java.util.Locale

data class CbtTestQuestion(
    val qEn: String,
    val qHi: String,
    val options: List<String>,
    val correctIndex: Int,
    val expEn: String,
    val expHi: String
)

data class SubjectTestPack(
    val id: String,
    val subject: String,
    val titleEn: String,
    val titleHi: String,
    val group: String, // "General / Govt", "Rajasthan CET", "VGU PGDCA", "VMOU BLIS"
    val durationMinutes: Int,
    val questions: List<CbtTestQuestion>
)

object SubjectTestSeriesCatalog {
    val packs: List<SubjectTestPack> = listOf(
        SubjectTestPack(
            "ts_polity", "Polity", "Indian Constitution & Polity Test-1", "भारतीय संविधान व राजव्यवस्था टेस्ट-1", "General / Govt", 10,
            listOf(
                CbtTestQuestion("Which Article abolishes Untouchability?", "कौन-सा अनुच्छेद अस्पृश्यता का अंत करता है?", listOf("Art 15", "Art 16", "Art 17", "Art 18"), 2, "Article 17 abolishes untouchability in any form.", "अनुच्छेद 17 अस्पृश्यता को समाप्त करता है।"),
                CbtTestQuestion("President's Ordinance power falls under:", "राष्ट्रपति की अध्यादेश शक्ति किस अनुच्छेद में है?", listOf("Art 110", "Art 123", "Art 200", "Art 213"), 1, "Art 123 = President; Art 213 = Governor.", "अनु. 123 = राष्ट्रपति; 213 = राज्यपाल।"),
                CbtTestQuestion("73rd Amendment Act (1992) gave status to:", "73वें संविधान संशोधन (1992) ने किसे संवैधानिक दर्जा दिया?", listOf("Municipalities", "Panchayati Raj", "GST", "Co-operatives"), 1, "Added Part IX & 11th Schedule (29 subjects).", "भाग IX व 11वीं अनुसूची (29 विषय)।"),
                CbtTestQuestion("Basic Structure Doctrine came from:", "मूल ढाँचा सिद्धान्त किस वाद में आया?", listOf("Golaknath", "Kesavananda Bharati (1973)", "Maneka Gandhi", "S.R. Bommai"), 1, "13-judge bench verdict on 24 April 1973.", "24 अप्रैल 1973 का ऐतिहासिक निर्णय।")
            )
        ),
        SubjectTestPack(
            "ts_history", "History", "Modern & Ancient Indian History Test-1", "भारतीय इतिहास टेस्ट-1", "General / Govt", 10,
            listOf(
                CbtTestQuestion("Harappan dockyard site is located at:", "हड़प्पा का प्राचीन बंदरगाह स्थल कहाँ है?", listOf("Kalibangan", "Lothal", "Banawali", "Rakhigarhi"), 1, "Lothal in Gujarat had a brick tidal dockyard.", "लोथल (गुजरात) में गोदीवाड़ा मिला।"),
                CbtTestQuestion("Battle of Plassey was fought in:", "प्लासी का युद्ध कब हुआ?", listOf("1757", "1764", "1773", "1857"), 0, "23 June 1757: Clive defeated Siraj-ud-Daulah.", "23 जून 1757।"),
                CbtTestQuestion("Purna Swaraj resolution (1929) was passed at:", "पूर्ण स्वराज प्रस्ताव (1929) कहाँ पारित हुआ?", listOf("Calcutta", "Lahore", "Surat", "Karachi"), 1, "Chaired by Jawaharlal Nehru in Lahore.", "लाहौर अधिवेशन (अध्यक्ष: नेहरू)।")
            )
        ),
        SubjectTestPack(
            "ts_geography", "Geography", "Indian & World Geography Test-1", "भारत व विश्व भूगोल टेस्ट-1", "General / Govt", 10,
            listOf(
                CbtTestQuestion("Tropic of Cancer passes through how many Indian states?", "कर्क रेखा भारत के कितने राज्यों से गुजरती है?", listOf("6", "7", "8", "9"), 2, "GJ, RJ, MP, CG, JH, WB, TR, MZ (8 states).", "गुजरात से मिज़ोरम तक 8 राज्य।"),
                CbtTestQuestion("Which river is called 'Dakshin Ganga'?", "किस नदी को 'दक्षिण गंगा' कहा जाता है?", listOf("Krishna", "Godavari", "Kaveri", "Mahanadi"), 1, "Longest peninsular river (~1,465 km).", "प्रायद्वीपीय भारत की सबसे लंबी नदी।"),
                CbtTestQuestion("World's only floating national park sits on:", "विश्व का एकमात्र तैरता राष्ट्रीय उद्यान किस झील पर है?", listOf("Chilika", "Wular", "Loktak", "Sambhar"), 2, "Keibul Lamjao on Loktak Lake (Manipur).", "लोकतक झील (मणिपुर)।")
            )
        ),
        SubjectTestPack(
            "ts_economy", "Economy", "Indian Economy, RBI & Budget Test-1", "भारतीय अर्थव्यवस्था व RBI टेस्ट-1", "General / Govt", 10,
            listOf(
                CbtTestQuestion("NABARD was established in:", "NABARD की स्थापना कब हुई?", listOf("1975", "1982", "1988", "1992"), 1, "12 July 1982 on Sivaraman Committee recommendation.", "12 जुलाई 1982।"),
                CbtTestQuestion("GST Council is constituted under:", "GST परिषद किस अनुच्छेद में है?", listOf("Art 268", "Art 279A", "Art 280", "Art 300A"), 1, "101st Amendment introduced Art 279A.", "101वें संशोधन द्वारा अनु. 279A।"),
                CbtTestQuestion("Priority Sector Lending target for domestic banks:", "घरेलू बैंकों हेतु PSL लक्ष्य:", listOf("25%", "33%", "40%", "50%"), 2, "40% of Adjusted Net Bank Credit (ANBC).", "ANBC का 40%।")
            )
        ),
        SubjectTestPack(
            "ts_science", "Science", "Physics, Chemistry & Biology Test-1", "सामान्य विज्ञान टेस्ट-1", "General / Govt", 10,
            listOf(
                CbtTestQuestion("Liquid non-metal at room temperature:", "कक्ष ताप पर द्रव अधातु:", listOf("Mercury", "Bromine", "Sodium", "Gallium"), 1, "Bromine (Br); liquid metal is Mercury (Hg).", "ब्रोमीन (Br)।"),
                CbtTestQuestion("Core metal in Chlorophyll:", "क्लोरोफिल के केंद्र में कौन-सी धातु है?", listOf("Iron", "Magnesium", "Zinc", "Calcium"), 1, "Chlorophyll = Mg; Haemoglobin = Fe.", "मैग्नीशियम (Mg)।"),
                CbtTestQuestion("SI unit of electric resistance:", "विद्युत प्रतिरोध का SI मात्रक:", listOf("Watt", "Ohm", "Volt", "Joule"), 1, "R = V/I measured in Ohms (Ω).", "ओम (Ω)।")
            )
        ),
        SubjectTestPack(
            "ts_rajasthan", "Rajasthan GK", "Rajasthan History, Geo & Polity Test-1", "राजस्थान सामान्य ज्ञान टेस्ट-1", "Rajasthan CET", 10,
            listOf(
                CbtTestQuestion("First Governor of Rajasthan (1 Nov 1956):", "राजस्थान के प्रथम राज्यपाल (1956):", listOf("Sampurnanand", "Gurumukh Nihal Singh", "Hukum Singh", "Mohanlal Sukhadia"), 1, "Replaced Rajpramukh post on 1 Nov 1956.", "सरदार गुरुमुख निहाल सिंह।"),
                CbtTestQuestion("River called 'Van Ki Asha':", "'वन की आशा' कहलाने वाली नदी:", listOf("Luni", "Banas", "Mahi", "Chambal"), 1, "Originates in Khamnor hills, Rajsamand.", "बनास (खमनोर, राजसमंद)।"),
                CbtTestQuestion("Rajasthan's overall literacy (Census 2011):", "जनगणना 2011 में राजस्थान साक्षरता:", listOf("61.1%", "66.1%", "70.4%", "74.0%"), 1, "Male 79.2%, Female 52.1%.", "66.1%।")
            )
        ),
        SubjectTestPack(
            "ts_maths", "Maths", "Quantitative Aptitude Speed Test-1", "गणित त्वरित टेस्ट-1", "General / Govt", 10,
            listOf(
                CbtTestQuestion("Convert 54 km/h to m/s:", "54 किमी/घं को मी/से में बदलिए:", listOf("10 m/s", "15 m/s", "18 m/s", "20 m/s"), 1, "54 × 5/18 = 15 m/s.", "54 × 5/18 = 15 मी/से।"),
                CbtTestQuestion("If CP = 80% of SP, profit % is:", "क्रय मूल्य विक्रय मूल्य का 80% हो तो लाभ%:", listOf("20%", "25%", "30%", "40%"), 1, "(20/80) × 100 = 25%.", "25%।"),
                CbtTestQuestion("SI on ₹4,000 at 5% p.a. for 2 yrs:", "₹4,000 पर 5% से 2 वर्ष का SI:", listOf("₹200", "₹400", "₹500", "₹600"), 1, "(4000 × 5 × 2)/100 = ₹400.", "₹400।")
            )
        ),
        SubjectTestPack(
            "ts_reasoning", "Reasoning", "Logical Reasoning & Clock/Series Test-1", "रीजनिंग टेस्ट-1", "General / Govt", 10,
            listOf(
                CbtTestQuestion("Clock angle at 3:30:", "3:30 बजे घड़ी सुइयों का कोण:", listOf("60°", "75°", "90°", "105°"), 1, "|30(3) − 5.5(30)| = 75°.", "75°।"),
                CbtTestQuestion("Next in series: 2, 6, 12, 20, 30, ?", "श्रृंखला: 2, 6, 12, 20, 30, ?", listOf("36", "40", "42", "44"), 2, "n(n+1): 6×7 = 42.", "42।"),
                CbtTestQuestion("Odd one out: 121, 144, 169, 210", "भिन्न चुनिए: 121, 144, 169, 210", listOf("121", "144", "169", "210"), 3, "210 is not a perfect square.", "210 पूर्ण वर्ग नहीं है।")
            )
        ),
        SubjectTestPack(
            "ts_hindi", "Hindi", "Hindi Grammar & Official Terms Test-1", "हिंदी व्याकरण एवं पारिभाषिक शब्दावली", "Rajasthan CET", 8,
            listOf(
                CbtTestQuestion("'परोपकार' में कौन-सी संधि है?", "'परोपकार' में कौन-सी संधि है?", listOf("दीर्घ", "गुण", "वृद्धि", "यण"), 1, "पर + उपकार = गुण स्वर संधि (अ+उ=ओ)।", "गुण संधि।"),
                CbtTestQuestion("'Gazette' का हिंदी शब्द:", "'Gazette' का हिंदी शब्द:", listOf("अधिसूचना", "राजपत्र", "परिपत्र", "गणपूर्ति"), 1, "Gazette = राजपत्र।", "राजपत्र।"),
                CbtTestQuestion("'कमल' का पर्यायवाची चुनिए:", "'कमल' का पर्यायवाची:", listOf("जलद", "जलज", "नीरद", "वारिद"), 1, "'ज' = जन्म (जलज = कमल)।", "जलज।")
            )
        ),
        SubjectTestPack(
            "ts_english", "English", "English Grammar & Vocabulary Test-1", "अंग्रेजी व्याकरण व शब्दावली", "General / Govt", 8,
            listOf(
                CbtTestQuestion("One-word for 'Remedy for all diseases':", "'Remedy for all diseases':", listOf("Altruist", "Panacea", "Ephemeral", "Stoic"), 1, "Panacea = universal cure.", "रामबाण औषधि (Panacea)।"),
                CbtTestQuestion("Synonym of 'Ephemeral':", "'Ephemeral' का समानार्थी:", listOf("Permanent", "Short-lived", "Huge", "Silent"), 1, "Ephemeral means lasting a very short time.", "क्षणभंगुर।"),
                CbtTestQuestion("Passive of 'She wrote a poem':", "'She wrote a poem' का Passive:", listOf("A poem is written by her.", "A poem was written by her.", "A poem has written.", "A poem writes."), 1, "Simple Past → was/were + V3.", "was/were + V3।")
            )
        ),
        SubjectTestPack(
            "ts_computer", "Computer / PGDCA", "CS, C, DBMS, SQL & Networks Test-1", "कंप्यूटर एवं PGDCA टेस्ट-1", "VGU PGDCA", 10,
            listOf(
                CbtTestQuestion("Default HTTPS TCP port:", "HTTPS का डिफ़ॉल्ट पोर्ट:", listOf("21", "80", "443", "53"), 2, "HTTPS uses TLS on TCP port 443.", "पोर्ट 443।"),
                CbtTestQuestion("Normal form removing partial dependency:", "आंशिक निर्भरता हटाने वाला NF:", listOf("1NF", "2NF", "3NF", "BCNF"), 1, "2NF eliminates partial functional dependency.", "2NF।"),
                CbtTestQuestion("Time complexity of Binary Search:", "बाइनरी सर्च की समय जटिलता:", listOf("O(1)", "O(log n)", "O(n)", "O(n²)"), 1, "Divides search range in half each step.", "O(log n)।")
            )
        ),
        SubjectTestPack(
            "ts_blis", "Library Sci / BLIS", "VMOU BLIS-01 to 08 Core Test-1", "VMOU BLIS पुस्तकालय विज्ञान टेस्ट-1", "VMOU BLIS", 10,
            listOf(
                CbtTestQuestion("Rajasthan Public Libraries Act year:", "राजस्थान सार्वजनिक पुस्तकालय अधिनियम वर्ष:", listOf("1948", "1972", "2006", "2012"), 2, "Passed in 2006; Madras Act was 1948.", "2006।"),
                CbtTestQuestion("CC connecting symbol for Energy [E]:", "CC में ऊर्जा [E] का चिह्न:", listOf(",", ";", ":", "."), 2, "PMEST = , ; : . '", "कोलन (:)।"),
                CbtTestQuestion("WHO pioneered SDI service (1958)?", "SDI सेवा (1958) किसने दी?", listOf("Ranganathan", "H.P. Luhn", "Dewey", "Garfield"), 1, "Hans Peter Luhn at IBM.", "एच.पी. लुहन।")
            )
        )
    )
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SubjectTestSeriesScreen(
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit = {}
) {
    val context = LocalContext.current
    var activePack by remember { mutableStateOf<SubjectTestPack?>(null) }
    var groupFilter by remember { mutableStateOf("All") }
    var lang by remember { mutableStateOf(ContentLanguage.BOTH) }
    var preset by remember { mutableStateOf(MarkingPreset.STATE_PSC) }
    var currentIdx by remember { mutableIntStateOf(0) }
    var submitted by remember { mutableStateOf(false) }
    var remainingSeconds by remember { mutableIntStateOf(600) }
    val answers = remember { mutableStateMapOf<Int, Int>() }
    val flagged = remember { mutableStateMapOf<Int, Boolean>() }

    BackHandler {
        if (activePack != null) {
            activePack = null
            submitted = false
        } else onBack()
    }

    LaunchedEffect(activePack, submitted) {
        if (activePack != null && !submitted) {
            while (remainingSeconds > 0 && !submitted) {
                delay(1000L)
                remainingSeconds--
            }
            if (remainingSeconds == 0) submitted = true
        }
    }

    val opened = activePack
    if (opened != null) {
        val q = opened.questions.getOrElse(currentIdx) { opened.questions.first() }
        val mins = remainingSeconds / 60
        val secs = remainingSeconds % 60
        val letters = listOf("A", "B", "C", "D")

        // Low-distraction CBT interface
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text(opened.subject, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, maxLines = 1)
                            Text(
                                "Q ${currentIdx + 1}/${opened.questions.size} • ${String.format(Locale.US, "%02d:%02d", mins, secs)}",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (remainingSeconds < 60 && !submitted) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = { activePack = null; submitted = false }) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Exit test")
                        }
                    },
                    actions = {
                        if (!submitted) {
                            OutlinedButton(
                                onClick = { submitted = true },
                                modifier = Modifier.padding(end = 8.dp).testTag("cbt_submit_btn")
                            ) { Text("Submit") }
                        }
                    }
                )
            }
        ) { pad ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(pad),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (submitted) {
                    val correct = opened.questions.indices.count { answers[it] == opened.questions[it].correctIndex }
                    val wrong = opened.questions.indices.count { answers[it] != null && answers[it] != opened.questions[it].correctIndex }
                    val net = (correct * preset.positiveMarks) - (wrong * preset.negativeMarks)
                    item {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("RESULT SUMMARY", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                Text(
                                    "Score: ${String.format(Locale.US, "%.2f", net)}  •  Correct: $correct  •  Wrong: $wrong  •  Skipped: ${opened.questions.size - correct - wrong}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Button(onClick = {
                                    val body = opened.questions.mapIndexed { idx, item ->
                                        val userAns = answers[idx]?.let { letters.getOrElse(it) { "?" } } ?: "Skipped"
                                        "Q${idx + 1}. ${item.qEn}\nYour Ans: $userAns | Correct: ${letters.getOrElse(item.correctIndex) { "?" }}\nExp: ${item.expEn}"
                                    }.joinToString("\n\n")
                                    DocumentExporter.exportPdfAndShare(context, "${opened.titleEn} — Report", "Score: $net (${preset.label})", body)
                                        .onFailure { onShowMessage("Export failed: ${it.localizedMessage}") }
                                }) {
                                    Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Export Score Sheet PDF")
                                }
                            }
                        }
                    }
                    items(opened.questions.indices.toList()) { idx ->
                        val item = opened.questions[idx]
                        val ok = answers[idx] == item.correctIndex
                        Surface(
                            color = if (ok) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
                            else MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.35f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text("Q${idx + 1}. ${item.qEn}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                                Text("Ans: (${letters.getOrElse(item.correctIndex) { "?" }}) ${item.options.getOrElse(item.correctIndex) { "" }}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                                Text(item.expEn, style = MaterialTheme.typography.bodySmall)
                                if (lang != ContentLanguage.ENGLISH) Text(item.expHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                } else {
                    // Clean CBT Palette strip
                    item {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            opened.questions.indices.forEach { idx ->
                                val isCur = idx == currentIdx
                                val isAns = answers[idx] != null
                                val isFlag = flagged[idx] == true
                                Surface(
                                    color = when {
                                        isCur -> MaterialTheme.colorScheme.primary
                                        isFlag -> MaterialTheme.colorScheme.tertiaryContainer
                                        isAns -> MaterialTheme.colorScheme.primaryContainer
                                        else -> MaterialTheme.colorScheme.surfaceContainerHigh
                                    },
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .clip(RoundedCornerShape(8.dp))
                                        .clickable { currentIdx = idx }
                                ) {
                                    Box(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp), contentAlignment = Alignment.Center) {
                                        Text(
                                            "${idx + 1}",
                                            fontWeight = FontWeight.Bold,
                                            color = if (isCur) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }
                    }
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            ContentLanguage.entries.forEach { l ->
                                FilterChip(selected = lang == l, onClick = { lang = l }, label = { Text(l.label) })
                            }
                        }
                    }
                    item {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                if (lang != ContentLanguage.HINDI) Text(q.qEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                if (lang != ContentLanguage.ENGLISH && q.qHi != q.qEn) Text(q.qHi, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary)
                                q.options.forEachIndexed { i, opt ->
                                    val sel = answers[currentIdx] == i
                                    Surface(
                                        color = if (sel) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(if (sel) 1.5.dp else 1.dp, if (sel) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant),
                                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable { answers[currentIdx] = i }
                                    ) {
                                        Text("${letters.getOrElse(i) { "?" }}) $opt", style = MaterialTheme.typography.bodyLarge, fontWeight = if (sel) FontWeight.Bold else FontWeight.Normal, modifier = Modifier.padding(14.dp))
                                    }
                                }
                            }
                        }
                    }
                    item {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(onClick = { answers.remove(currentIdx) }) { Text("Clear") }
                            OutlinedButton(onClick = { flagged[currentIdx] = !(flagged[currentIdx] ?: false) }) {
                                Icon(Icons.Rounded.Flag, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (flagged[currentIdx] == true) "Unflag" else "Mark Review")
                            }
                            if (currentIdx > 0) {
                                OutlinedButton(onClick = { currentIdx-- }) { Text("Prev") }
                            }
                            if (currentIdx + 1 < opened.questions.size) {
                                Button(onClick = { currentIdx++ }) { Text("Save & Next") }
                            } else {
                                Button(onClick = { submitted = true }) { Text("Finish Test") }
                            }
                        }
                    }
                }
            }
        }
        return
    }

    val groups = listOf("All", "General / Govt", "Rajasthan CET", "VGU PGDCA", "VMOU BLIS")
    val filtered = remember(groupFilter) {
        SubjectTestSeriesCatalog.packs.filter { groupFilter == "All" || it.group == groupFilter }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("All-Subject Test Series", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("test_series_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { pad ->
        Box(modifier = Modifier.fillMaxSize().padding(pad), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().widthIn(max = 780.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Surface(color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("CLEAN CBT INTERFACE • 100% OFFLINE", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            Text("12 Subject-Wise Timed Tests (All Tracks)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text("Question palette, mark-for-review, negative marking presets, EN/हिंदी toggle & PDF scorecards.", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
                item {
                    Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        groups.forEach { g ->
                            FilterChip(selected = groupFilter == g, onClick = { groupFilter = g }, label = { Text(g) })
                        }
                    }
                }
                item {
                    Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        MarkingPreset.entries.forEach { mp ->
                            FilterChip(selected = preset == mp, onClick = { preset = mp }, label = { Text(mp.label) })
                        }
                    }
                }
                items(filtered, key = { it.id }) { pack ->
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(12.dp), modifier = Modifier.size(44.dp)) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(Icons.Rounded.Quiz, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                                }
                            }
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(pack.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(pack.titleHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Icon(Icons.Rounded.Timer, contentDescription = null, modifier = Modifier.size(14.dp))
                                    Text("${pack.durationMinutes} min • ${pack.questions.size} Qs • ${pack.group}", style = MaterialTheme.typography.labelSmall)
                                }
                            }
                            Button(
                                onClick = {
                                    answers.clear()
                                    flagged.clear()
                                    currentIdx = 0
                                    submitted = false
                                    remainingSeconds = pack.durationMinutes * 60
                                    activePack = pack
                                },
                                modifier = Modifier.testTag("start_ts_${pack.id}")
                            ) { Text("Start") }
                        }
                    }
                }
                item { Spacer(modifier = Modifier.height(24.dp)) }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectEbooksScreen(
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit = {}
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val audioPlayer = rememberStudyAudioPlayer()
    val hubStore = remember(context) { CetOfflineHubStore(context.applicationContext) }
    var showAudio by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Offline eBooks Library", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("ebooks_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { pad ->
        SubjectBooksSection(
            audioPlayer = audioPlayer,
            onShowMessage = onShowMessage,
            hubStore = hubStore,
            onOpenCommuteAudio = { showAudio = true },
            modifier = Modifier.padding(pad)
        )
    }

    if (showAudio) {
        CommuteAudioPlayerDialog(
            audioPlayer = audioPlayer,
            hubStore = hubStore,
            onDismiss = { showAudio = false }
        )
    }
}
