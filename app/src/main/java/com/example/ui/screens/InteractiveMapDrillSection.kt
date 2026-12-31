package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ContentLanguage
import kotlin.math.hypot

private data class CetGeoMapPin(
    val id: String,
    val labelEn: String,
    val labelHi: String,
    val factEn: String,
    val factHi: String,
    val fx: Float, // 0..1 normalized X inside stylized map
    val fy: Float  // 0..1 normalized Y inside stylized map
)

private val rajasthanPins = listOf(
    CetGeoMapPin("ganganagar", "Ganganagar", "श्रीगंगानगर", "Granary of RJ; Gang Canal (1927) & IGNP terminus area.", "राजस्थान का अन्न का कटोरा; गंग नहर (1927) व IGNP क्षेत्र।", 0.34f, 0.14f),
    CetGeoMapPin("bikaner", "Bikaner", "बीकानेर", "Junagarh Fort, Deshnok Karni Mata, BWhw arid zone & gypsum.", "जूनागढ़ दुर्ग, करणी माता मंदिर, BWhw जलवायु व जिप्सम।", 0.28f, 0.31f),
    CetGeoMapPin("jaisalmer", "Jaisalmer", "जैसलमेर", "Largest district; Sonar Fort, Thar Desert, Sam dunes, Desert NP.", "सबसे बड़ा जिला; सोनार दुर्ग, राष्ट्रीय मरु उद्यान, सम टीले।", 0.14f, 0.45f),
    CetGeoMapPin("jodhpur", "Jodhpur", "जोधपुर", "Mehrangarh Fort, Sun City, High Court HQ, Khejarli (1730).", "मेहरानगढ़ दुर्ग, सूर्य नगरी, उच्च न्यायालय मुख्य पीठ, खेजड़ली।", 0.32f, 0.49f),
    CetGeoMapPin("barmer", "Barmer", "बाड़मेर", "Pachpadra Refinery, Mangala oil field, Tilwara cattle fair.", "पचपदरा रिफाइनरी, मंगला तेल क्षेत्र, तिलवाड़ा पशु मेला।", 0.18f, 0.61f),
    CetGeoMapPin("nagaur", "Nagaur", "नागौर", "1st Panchayati Raj (Bagdari, 2 Oct 1959), Didwana & Degana tungsten.", "प्रथम पंचायती राज (बगदरी 1959), डीडवाना व डेगाना टंगस्टन।", 0.44f, 0.42f),
    CetGeoMapPin("alwar", "Alwar", "अलवर", "Sariska Tiger Reserve, Bala Qila, Musi Maharani Chhatri.", "सरिस्का टाइगर रिजर्व, बाला किला, मूसी महारानी छतरी।", 0.72f, 0.31f),
    CetGeoMapPin("bharatpur", "Bharatpur", "भरतपुर", "Keoladeo Ghana NP (UNESCO & Ramsar), Lohagarh Fort.", "केवलादेव घाना राष्ट्रीय उद्यान (UNESCO/रामसर), लोहागढ़ दुर्ग।", 0.85f, 0.37f),
    CetGeoMapPin("jaipur", "Jaipur", "जयपुर", "Capital; Amber/Nahargarh/Jaigarh, Sambhar Lake (Ramsar), Hawa Mahal.", "राजधानी; आमेर/नाहरगढ़, सांभर झील (रामसर), हवामहल।", 0.63f, 0.40f),
    CetGeoMapPin("ajmer", "Ajmer", "अजमेर", "Revenue Board HQ, RPSC HQ, Pushkar Lake, Adhai Din Ka Jhonpra.", "राजस्व मंडल व RPSC मुख्यालय, पुष्कर झील, अढ़ाई दिन का झोंपड़ा।", 0.51f, 0.50f),
    CetGeoMapPin("sirohi", "Sirohi (Mt Abu)", "सिरोही (माउंट आबू)", "Guru Shikhar (1,722 m), Dilwara Jain Temples, Nakki Lake.", "गुरु शिखर (1,722 मी), दिलवाड़ा जैन मंदिर, नक्की झील।", 0.33f, 0.71f),
    CetGeoMapPin("udaipur", "Udaipur", "उदयपुर", "City of Lakes (Pichola, Fateh Sagar), Zawar zinc-lead, TAD HQ.", "झीलों की नगरी, जावर जस्ता-सीसा खान, TAD मुख्यालय।", 0.43f, 0.76f),
    CetGeoMapPin("chittor", "Chittorgarh", "चित्तौड़गढ़", "Chittor Fort (UNESCO), Vijay Stambh, Padmini Palace.", "चित्तौड़गढ़ दुर्ग (UNESCO), विजय स्तंभ, पद्मिनी महल।", 0.57f, 0.72f),
    CetGeoMapPin("bundi", "Bundi", "बूंदी", "84-Pillared Chhatri, Taragarh Fort, Ramgarh Vishdhari TR.", "84 खंभों की छतरी, तारागढ़ दुर्ग, रामगढ़ विषधारी टाइगर रिजर्व।", 0.65f, 0.61f),
    CetGeoMapPin("kota", "Kota", "कोटा", "Chambal project (Jawahar Sagar/Kota Barrage), Mukundra Hills TR.", "चंबल परियोजना, मुकुंदरा हिल्स टाइगर रिजर्व, शिक्षा नगरी।", 0.72f, 0.66f),
    CetGeoMapPin("banswara", "Banswara", "बांसवाड़ा", "City of 100 Islands, Mahi Bajaj Sagar Dam, Tropic of Cancer (Aw).", "सौ द्वीपों का शहर, माही बजाज सागर बाँध, कर्क रेखा (Aw)।", 0.53f, 0.87f)
)

private val indiaPins = listOf(
    CetGeoMapPin("ladakh", "Zoji La / Ladakh", "ज़ोजिला / लद्दाख", "Connects Srinagar to Leh; Hemis National Park.", "श्रीनगर को लेह से जोड़ने वाला दर्रा; हेमिस राष्ट्रीय उद्यान।", 0.40f, 0.14f),
    CetGeoMapPin("hp", "Rohtang / Bhakra", "रोहतांग / भाखड़ा", "Rohtang Pass (HP); Bhakra Nangal Dam on Sutlej River.", "रोहतांग दर्रा (हिमाचल); सतलज पर भाखड़ा नांगल बाँध।", 0.40f, 0.24f),
    CetGeoMapPin("uk", "Tehri / Lipulekh", "टिहरी / लिपुलेख", "Highest Dam in India (Tehri, Bhagirathi); Jim Corbett NP.", "भारत का सबसे ऊँचा बाँध (टिहरी); जिम कॉर्बेट उद्यान।", 0.48f, 0.28f),
    CetGeoMapPin("rj_in", "Rajasthan (Thar)", "राजस्थान (थार)", "Tropic of Cancer passes via Banswara/Dungarpur; Sambhar Lake.", "कर्क रेखा बांसवाड़ा/डूंगरपुर से गुजरती है; सांभर झील।", 0.31f, 0.39f),
    CetGeoMapPin("guj", "Kandla / Gir", "कांडला / गिर", "Deendayal Port (Kandla), Gir NP (Asiatic Lions), Tropic of Cancer.", "कांडला बंदरगाह, गिर उद्यान (एशियाई शेर), कर्क रेखा।", 0.22f, 0.48f),
    CetGeoMapPin("mp", "Narmada / Bhopal", "नर्मदा / भोपाल", "Dhuandhar Falls, Kanha & Kuno NP, Tropic of Cancer state.", "धुआँधार जलप्रपात, कान्हा व कूनो राष्ट्रीय उद्यान।", 0.43f, 0.49f),
    CetGeoMapPin("sikkim", "Nathu La (Sikkim)", "नाथू ला (सिक्किम)", "Indo-China border pass; Kanchenjunga UNESCO Mixed Site.", "भारत-चीन दर्रा; कंचनजंगा (UNESCO मिश्रित स्थल)।", 0.67f, 0.34f),
    CetGeoMapPin("manipur", "Loktak (Manipur)", "लोकटक (मणिपुर)", "Only floating National Park in world: Keibul Lamjao.", "विश्व का एकमात्र तैरता उद्यान: केबुल लामजाओ।", 0.80f, 0.41f),
    CetGeoMapPin("odisha", "Chilika / Hirakud", "चिलिका / हीराकुंड", "Largest brackish lake (Chilika) & longest dam (Hirakud, Mahanadi).", "सबसे बड़ी खारी झील (चिलिका) व सबसे लंबा बाँध (हीराकुंड)।", 0.62f, 0.56f),
    CetGeoMapPin("mh", "Lonar / JNPT", "लोणार / JNPT", "Crater lake (Lonar) & busiest container port (Mumbai/JNPT).", "क्रेटर झील (लोणार) व प्रमुख बंदरगाह।", 0.32f, 0.61f),
    CetGeoMapPin("ka", "Jog Falls / Bengaluru", "जोग जलप्रपात", "Sharavathi River falls & Western Ghats biodiversity.", "शरावती नदी जलप्रपात एवं पश्चिमी घाट।", 0.36f, 0.75f),
    CetGeoMapPin("tn", "Palk Strait / Rameswaram", "पाक जलडमरूमध्य", "Separates India & Sri Lanka; Gulf of Mannar Biosphere.", "भारत व श्रीलंका को अलग करता है; मन्नार की खाड़ी।", 0.46f, 0.88f)
)

@Composable
fun InteractiveMapDrillSection(
    modifier: Modifier = Modifier
) {
    var isRajasthan by remember { mutableStateOf(true) }
    var quizMode by remember { mutableStateOf(false) }
    var contentLang by remember { mutableStateOf(ContentLanguage.BOTH) }
    val pins = if (isRajasthan) rajasthanPins else indiaPins
    var selectedPin by remember(isRajasthan) { mutableStateOf(pins.firstOrNull()) }
    var targetIndex by remember(isRajasthan) { mutableIntStateOf(0) }
    var score by remember(isRajasthan) { mutableIntStateOf(0) }
    var tries by remember(isRajasthan) { mutableIntStateOf(0) }
    var feedback by remember(isRajasthan) { mutableStateOf("") }

    val primaryColor = MaterialTheme.colorScheme.primary
    val secondaryColor = MaterialTheme.colorScheme.secondary
    val tertiaryColor = MaterialTheme.colorScheme.tertiary
    val outlineColor = MaterialTheme.colorScheme.outline
    val mapFill = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.32f)

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().widthIn(max = 780.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("INTERACTIVE GEOGRAPHY MAP DRILLS", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Text("Rajasthan & India Key Pins (Forts, Lakes, Passes, Dams)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("Stylized schematic map for rapid CET location recall. Tap any pin to study or switch to Quiz Mode!", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            item {
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = isRajasthan,
                        onClick = { isRajasthan = true },
                        label = { Text("Rajasthan (16)") },
                        modifier = Modifier.testTag("map_select_rj")
                    )
                    FilterChip(
                        selected = !isRajasthan,
                        onClick = { isRajasthan = false },
                        label = { Text("India (12)") },
                        modifier = Modifier.testTag("map_select_india")
                    )
                    FilterChip(
                        selected = quizMode,
                        onClick = {
                            quizMode = !quizMode
                            feedback = ""
                            score = 0
                            tries = 0
                            targetIndex = 0
                        },
                        label = { Text(if (quizMode) "Quiz ON" else "Study Mode") },
                        modifier = Modifier.testTag("map_toggle_quiz")
                    )
                    ContentLanguage.entries.forEach { l ->
                        FilterChip(selected = contentLang == l, onClick = { contentLang = l }, label = { Text(l.label) })
                    }
                }
            }

            if (quizMode) {
                val target = pins[targetIndex % pins.size]
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("TAP ON MAP • Score: $score/$tries", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                            if (contentLang != ContentLanguage.HINDI) Text("Find: ${target.labelEn}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            if (contentLang != ContentLanguage.ENGLISH) Text("खोजें: ${target.labelHi}", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            if (feedback.isNotBlank()) Text(feedback, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }

            item {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(if (isRajasthan) 1.05f else 0.92f)
                            .padding(12.dp)
                            .pointerInput(isRajasthan, quizMode, targetIndex) {
                                detectTapGestures { tap ->
                                    val w = size.width.toFloat()
                                    val h = size.height.toFloat()
                                    val hit = pins.minByOrNull { p ->
                                        hypot(p.fx * w - tap.x, p.fy * h - tap.y)
                                    } ?: return@detectTapGestures
                                    if (hypot(hit.fx * w - tap.x, hit.fy * h - tap.y) > w * 0.14f) return@detectTapGestures
                                    selectedPin = hit
                                    if (quizMode) {
                                        tries++
                                        val target = pins[targetIndex % pins.size]
                                        if (hit.id == target.id) {
                                            score++
                                            feedback = "✓ Correct! ${target.labelEn} (${target.labelHi})"
                                            targetIndex = (targetIndex + 1) % pins.size
                                        } else {
                                            feedback = "✕ You tapped ${hit.labelEn}. Try finding ${target.labelEn}!"
                                        }
                                    }
                                }
                            }
                    ) {
                        val w = size.width
                        val h = size.height
                        val outline = Path()
                        if (isRajasthan) {
                            // Stylized diamond-rhombus outline of Rajasthan
                            outline.moveTo(0.32f * w, 0.06f * h)
                            outline.lineTo(0.49f * w, 0.16f * h)
                            outline.lineTo(0.76f * w, 0.25f * h)
                            outline.lineTo(0.92f * w, 0.38f * h)
                            outline.lineTo(0.78f * w, 0.52f * h)
                            outline.lineTo(0.84f * w, 0.68f * h)
                            outline.lineTo(0.67f * w, 0.78f * h)
                            outline.lineTo(0.55f * w, 0.94f * h)
                            outline.lineTo(0.40f * w, 0.82f * h)
                            outline.lineTo(0.24f * w, 0.71f * h)
                            outline.lineTo(0.08f * w, 0.55f * h)
                            outline.lineTo(0.06f * w, 0.38f * h)
                            outline.close()
                        } else {
                            // Stylized outline of India + Tropic of Cancer
                            outline.moveTo(0.39f * w, 0.07f * h)
                            outline.lineTo(0.51f * w, 0.20f * h)
                            outline.lineTo(0.60f * w, 0.33f * h)
                            outline.lineTo(0.72f * w, 0.30f * h)
                            outline.lineTo(0.89f * w, 0.36f * h)
                            outline.lineTo(0.80f * w, 0.48f * h)
                            outline.lineTo(0.68f * w, 0.47f * h)
                            outline.lineTo(0.65f * w, 0.59f * h)
                            outline.lineTo(0.48f * w, 0.86f * h)
                            outline.lineTo(0.38f * w, 0.93f * h)
                            outline.lineTo(0.29f * w, 0.64f * h)
                            outline.lineTo(0.15f * w, 0.49f * h)
                            outline.lineTo(0.22f * w, 0.37f * h)
                            outline.lineTo(0.33f * w, 0.23f * h)
                            outline.close()
                        }
                        drawPath(outline, color = mapFill)
                        drawPath(outline, color = outlineColor.copy(alpha = 0.7f), style = Stroke(width = 4f))

                        // Reference line: Aravalli diagonal (RJ) or Tropic of Cancer (India)
                        if (isRajasthan) {
                            drawLine(
                                color = tertiaryColor.copy(alpha = 0.55f),
                                start = Offset(0.33f * w, 0.73f * h),
                                end = Offset(0.74f * w, 0.28f * h),
                                strokeWidth = 6f,
                                cap = StrokeCap.Round
                            )
                        } else {
                            drawLine(
                                color = tertiaryColor.copy(alpha = 0.65f),
                                start = Offset(0.16f * w, 0.46f * h),
                                end = Offset(0.85f * w, 0.46f * h),
                                strokeWidth = 4f,
                                cap = StrokeCap.Round
                            )
                        }

                        // Pins
                        pins.forEach { p ->
                            val isSel = selectedPin?.id == p.id
                            val cx = p.fx * w
                            val cy = p.fy * h
                            if (isSel) {
                                drawCircle(color = primaryColor.copy(alpha = 0.22f), radius = 34f, center = Offset(cx, cy))
                            }
                            drawCircle(
                                color = if (isSel) primaryColor else secondaryColor,
                                radius = if (isSel) 18f else 12f,
                                center = Offset(cx, cy)
                            )
                            drawCircle(color = Color.White, radius = 5f, center = Offset(cx, cy))
                        }
                    }
                }
            }

            selectedPin?.let { pin ->
                if (!quizMode || feedback.startsWith("✓")) {
                    item {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                if (contentLang != ContentLanguage.HINDI) Text(pin.labelEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                if (contentLang != ContentLanguage.ENGLISH) Text(pin.labelHi, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                if (contentLang != ContentLanguage.HINDI) Text(pin.factEn, style = MaterialTheme.typography.bodyMedium)
                                if (contentLang != ContentLanguage.ENGLISH) Text(pin.factHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSecondaryContainer)
                            }
                        }
                    }
                }
            }

            item {
                OutlinedButton(
                    onClick = {
                        val nextIdx = (pins.indexOf(selectedPin) + 1) % pins.size
                        selectedPin = pins[nextIdx]
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Cycle Next Pin (${pins.indexOf(selectedPin) + 1}/${pins.size})")
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}
