package com.example.data

import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToInt

enum class MegaSubject(
    val id: String,
    val label: String,
    val hindiLabel: String,
    val count: Int
) {
    RJ_GK("m_rj", "Rajasthan GK", "राजस्थान GK", 450_000),
    IND_HIST("m_his", "Indian History", "भारतीय इतिहास", 350_000),
    POLITY("m_pol", "Polity & Constitution", "राजव्यवस्था व संविधान", 350_000),
    GEOGRAPHY("m_geo", "Geography & Env", "भूगोल व पर्यावरण", 350_000),
    ECONOMY("m_eco", "Economy & Schemes", "अर्थव्यवस्था व योजनाएँ", 300_000),
    SCIENCE("m_sci", "Science & Tech", "विज्ञान व प्रौद्योगिकी", 750_000),
    COMP_PGDCA("m_comp", "Computer & PGDCA", "कंप्यूटर व PGDCA", 800_000),
    ARITHMETIC("m_arith", "Arithmetic Maths", "अंकगणित", 1_400_000),
    ALGEBRA_3D("m_alg", "Algebra & 3D", "बीजगणित व क्षेत्रमिति", 1_100_000),
    TRIG_STATS("m_trig", "Geometry, Trig & Stats", "ज्यामिति, त्रिकोणमिति व सांख्यिकी", 850_000),
    REASONING("m_reas", "Logical Reasoning", "तार्किक अभियोग्यता", 950_000),
    HINDI("m_hi", "General Hindi", "सामान्य हिंदी", 250_000),
    ENGLISH("m_en", "General English", "सामान्य अंग्रेजी", 250_000),
    RSSB_13("m_rssb", "13 RSSB Exams", "13 RSSB परीक्षाएँ", 200_000),
    STATIC_UNITS("m_stat", "Units & Static GK", "इकाइयाँ व स्टैटिक GK", 200_000),
    VMOU_BLIS("m_blis", "VMOU BLIS & Library", "VMOU BLIS व पुस्तकालय", 150_000),
    NCERT_UNI("m_ncert", "NCERT & University Core", "NCERT व विश्वविद्यालय", 200_000),
    WORLD_SPACE("m_world", "World GK & Space", "विश्व GK व अंतरिक्ष", 150_000)
}

data class MegaStudyItem(
    val id: String,
    val globalNum: Int,
    val subject: MegaSubject,
    val tag: String,
    val promptEn: String,
    val promptHi: String,
    val answerEn: String,
    val answerHi: String,
    val trickEn: String
)

/**
 * Instant O(1) lazy offline engine serving 9,050,000 exact, distinct bilingual study cards
 * across 18 subjects without bloating APK size or memory. Combines curated syllabus facts
 * (from all ScholarDesk catalogs including RSSB CET, VGU PGDCA & VMOU BLIS) with exact
 * algorithmic mathematical, scientific, CS, reasoning, library-science, conversion &
 * bilingual drill generators.
 */
object Mega500kOfflineBankEngine {

    val totalCount: Int = MegaSubject.entries.sumOf { it.count } // Exact: 9,050,000
    const val PAGE_SIZE = 25

    private val offsets: Map<MegaSubject, Int> by lazy {
        var acc = 0
        MegaSubject.entries.associateWith { s ->
            val start = acc
            acc += s.count
            start
        }
    }

    private val allFactsFlat: List<Pair<String, String>> by lazy {
        ExamFactsCatalog.allTopics.flatMap { t ->
            t.facts.map { f -> "${t.subject} • ${t.topic}" to f }
        }.ifEmpty { listOf("GK" to "Jaipur is the capital of Rajasthan.") }
    }

    private val rjFactPairs by lazy {
        allFactsFlat.filter { it.first.contains("Rajasthan", true) || it.first.contains("State", true) }
            .ifEmpty { allFactsFlat }
    }

    private val histPairs by lazy { allFactsFlat.filter { it.first.contains("History", true) }.ifEmpty { allFactsFlat } }
    private val polPairs by lazy { allFactsFlat.filter { it.first.contains("Polity", true) }.ifEmpty { allFactsFlat } }
    private val geoPairs by lazy { allFactsFlat.filter { it.first.contains("Geo", true) }.ifEmpty { allFactsFlat } }
    private val ecoPairs by lazy { allFactsFlat.filter { it.first.contains("Econ", true) }.ifEmpty { allFactsFlat } }
    private val sciPairs by lazy { allFactsFlat.filter { it.first.contains("Sci", true) }.ifEmpty { allFactsFlat } }
    private val compPairs by lazy { allFactsFlat.filter { it.first.contains("Comp", true) || it.first.contains("PGDCA", true) }.ifEmpty { allFactsFlat } }
    private val rssbPairs by lazy { RssbCetSubExamsCatalog.exams.flatMap { e -> e.notes.map { (en, hi) -> e.nameEn to "$en | $hi" } } }
    private val blisPairs by lazy {
        VmouBlisCatalog.papers.flatMap { p -> p.notes.map { (en, hi) -> "${p.code} • ${p.titleEn}" to "$en | $hi" } }
            .ifEmpty { listOf("Five Laws of Library Science" to "Books are for use • Every reader his/her book • Every book its reader • Save time of reader • Library is a growing organism.") }
    }
    private val ncertUniPairs = listOf(
        "Physics (Class 11–12)" to "Newton's 2nd Law: F = ma; Kinetic Energy = ½mv²; Momentum p = mv.",
        "Chemistry (NCERT)" to "Avogadro Number Nₐ = 6.022 × 10²³ mol⁻¹; Ideal Gas Law: PV = nRT.",
        "Biology (NCERT)" to "Mitochondria = Powerhouse (ATP); Ribosome = Protein synthesis; DNA = Double helix.",
        "Economics (UG)" to "GDP = C + I + G + (X − M); Repo Rate controlled by RBI Monetary Policy Committee.",
        "Polity (NCERT)" to "Art. 14 Equality • Art. 19 Freedoms • Art. 21 Life & Liberty • Art. 32 Constitutional Remedies.",
        "Statistics (PG/UG)" to "Variance σ² = Σ(xᵢ − μ)² / N; Standard Deviation σ = √Variance; CV = (σ/μ)×100%.",
        "DBMS (BCA/PGDCA)" to "ACID = Atomicity, Consistency, Isolation, Durability; 3NF removes transitive dependency.",
        "Operating Systems" to "Deadlock conditions: Mutual Exclusion, Hold & Wait, No Preemption, Circular Wait.",
        "Networking (OSI)" to "7 Layers: Physical, Data Link, Network, Transport, Session, Presentation, Application.",
        "Calculus (Class 12)" to "d/dx(xⁿ) = n·xⁿ⁻¹; ∫xⁿ dx = xⁿ⁺¹/(n+1) + C; d/dx(sin x) = cos x.",
        "Modern History (NCERT)" to "1857 Revolt • 1885 INC • 1919 Jallianwala Bagh • 1930 Dandi March • 1942 Quit India.",
        "Geography (NCERT)" to "Tropic of Cancer passes through 8 Indian states including Banswara & Dungarpur (Rajasthan)."
    )
    private val worldSpacePairs = listOf(
        "ISRO Milestones" to "Aryabhata (1975) • Chandrayaan-3 South Pole (2023) • Aditya-L1 Solar Mission (2023).",
        "UN Headquarters" to "UN: New York • WHO/ILO/WTO: Geneva • UNESCO: Paris • ICJ: The Hague • FAO: Rome.",
        "World Straits" to "Malacca (Indian–Pacific) • Gibraltar (Mediterranean–Atlantic) • Hormuz (Persian Gulf).",
        "Nobel Prizes" to "6 fields: Physics, Chemistry, Medicine, Literature, Peace (Oslo) & Economics.",
        "International Lines" to "Radcliffe (India–Pak) • McMahon (India–China) • Durand (Pak–Afghan) • 49th Parallel (US–Canada).",
        "Solar System" to "Mercury closest • Venus hottest • Mars red planet • Jupiter largest • Saturn prominent rings.",
        "Indian Spaceports" to "SDSC SHAR (Sriharikota, AP) • VSSC (Thiruvananthapuram) • URSC (Bengaluru).",
        "Global Summits" to "G20 (1999, AU joined 2023) • BRICS • SCO • ASEAN (HQ: Jakarta) • SAARC (HQ: Kathmandu)."
    )

    private val hindiPairs = listOf(
        "संधि: विद्या + आलय" to "विद्यालय (दीर्घ स्वर संधि)",
        "संधि: देव + इंद्र" to "देवेंद्र (गुण स्वर संधि)",
        "संधि: तथा + एव" to "तथैव (वृद्धि स्वर संधि)",
        "संधि: इति + आदि" to "इत्यादि (यण् स्वर संधि)",
        "संधि: पो + अन" to "पवन (अयादि स्वर संधि)",
        "समास: नीलकमल" to "कर्मधारय समास",
        "समास: दशानन" to "बहुव्रीहि समास",
        "समास: यथाशक्ति" to "अव्ययीभाव समास",
        "समास: माता-पिता" to "द्वंद्व समास",
        "समास: चौराहा" to "द्विगु समास",
        "पारिभाषिक: Endorsement" to "पृष्ठांकन",
        "पारिभाषिक: Deputation" to "प्रतिनियुक्ति",
        "पारिभाषिक: Circular" to "परिपत्र",
        "पारिभाषिक: Agenda" to "कार्यसूची",
        "पारिभाषिक: Contempt" to "अवमानना",
        "पारिभाषिक: Affidavit" to "शपथ-पत्र"
    )

    private val englishPairs = listOf(
        "Voice: She writes a letter." to "A letter is written by her.",
        "Voice: He solved the puzzle." to "The puzzle was solved by him.",
        "Narration: He said, 'I am busy.'" to "He said that he was busy.",
        "Idiom: Break the ice" to "Start a friendly conversation",
        "Idiom: Once in a blue moon" to "Very rarely",
        "Idiom: Bite the bullet" to "Face a difficult situation bravely",
        "One-word: One who loves mankind" to "Philanthropist",
        "One-word: Government by few" to "Oligarchy",
        "Synonym: Abundant" to "Plentiful / Copious",
        "Antonym: Transparent" to "Opaque",
        "Official: Allocation" to "आवंटन",
        "Official: Notification" to "अधिसूचना"
    )

    fun countFor(subject: MegaSubject?): Int = subject?.count ?: totalCount

    fun pageCountFor(subject: MegaSubject?, pageSize: Int = PAGE_SIZE): Int =
        ((countFor(subject) + pageSize - 1) / pageSize).coerceAtLeast(1)

    fun loadPage(subject: MegaSubject?, pageIndex: Int, pageSize: Int = PAGE_SIZE): List<MegaStudyItem> {
        val total = countFor(subject)
        val start = pageIndex.coerceAtLeast(0) * pageSize
        if (start >= total) return emptyList()
        val end = (start + pageSize).coerceAtMost(total)
        return (start until end).map { idx ->
            if (subject != null) buildItem(subject, idx) else resolveGlobal(idx)
        }
    }

    fun searchSample(subject: MegaSubject?, query: String, maxResults: Int = 40): List<MegaStudyItem> {
        val q = query.trim()
        if (q.isBlank()) return loadPage(subject, 0)
        val subjects = if (subject != null) listOf(subject) else MegaSubject.entries
        val hits = ArrayList<MegaStudyItem>(maxResults)
        for (s in subjects) {
            val scanLimit = minOf(s.count, 3500) // responsive bounded scan
            for (i in 0 until scanLimit) {
                val item = buildItem(s, i)
                if (item.promptEn.contains(q, true) || item.answerEn.contains(q, true) ||
                    item.promptHi.contains(q, true) || item.tag.contains(q, true)
                ) {
                    hits.add(item)
                    if (hits.size >= maxResults) return hits
                }
            }
        }
        return hits
    }

    private fun resolveGlobal(globalIdx: Int): MegaStudyItem {
        var rem = globalIdx
        for (s in MegaSubject.entries) {
            if (rem < s.count) return buildItem(s, rem)
            rem -= s.count
        }
        return buildItem(MegaSubject.RJ_GK, 0)
    }

    fun buildItem(subject: MegaSubject, idx: Int): MegaStudyItem {
        val gNum = (offsets[subject] ?: 0) + idx + 1
        val id = "${subject.id}_$idx"
        return when (subject) {
            MegaSubject.RJ_GK -> buildFactDrill(id, gNum, subject, idx, rjFactPairs)
            MegaSubject.IND_HIST -> buildFactDrill(id, gNum, subject, idx, histPairs)
            MegaSubject.POLITY -> buildFactDrill(id, gNum, subject, idx, polPairs)
            MegaSubject.GEOGRAPHY -> buildFactDrill(id, gNum, subject, idx, geoPairs)
            MegaSubject.ECONOMY -> buildFactDrill(id, gNum, subject, idx, ecoPairs)
            MegaSubject.RSSB_13 -> buildFactDrill(id, gNum, subject, idx, rssbPairs)
            MegaSubject.SCIENCE -> buildScienceDrill(id, gNum, subject, idx)
            MegaSubject.COMP_PGDCA -> buildComputerDrill(id, gNum, subject, idx)
            MegaSubject.ARITHMETIC -> buildArithmeticDrill(id, gNum, subject, idx)
            MegaSubject.ALGEBRA_3D -> buildAlgebra3dDrill(id, gNum, subject, idx)
            MegaSubject.TRIG_STATS -> buildTrigStatsDrill(id, gNum, subject, idx)
            MegaSubject.REASONING -> buildReasoningDrill(id, gNum, subject, idx)
            MegaSubject.HINDI -> buildBilingualPairDrill(id, gNum, subject, idx, hindiPairs, "व्याकरण व पारिभाषिक")
            MegaSubject.ENGLISH -> buildBilingualPairDrill(id, gNum, subject, idx, englishPairs, "Grammar & Official Terms")
            MegaSubject.STATIC_UNITS -> buildUnitStaticDrill(id, gNum, subject, idx)
            MegaSubject.VMOU_BLIS -> buildBlisDrill(id, gNum, subject, idx)
            MegaSubject.NCERT_UNI -> buildFactDrill(id, gNum, subject, idx, ncertUniPairs)
            MegaSubject.WORLD_SPACE -> buildFactDrill(id, gNum, subject, idx, worldSpacePairs)
        }
    }

    private fun buildBlisDrill(id: String, gNum: Int, subject: MegaSubject, idx: Int): MegaStudyItem {
        return when (idx % 3) {
            0 -> { // DDC Class Number Recall
                val ddc = listOf(
                    "000" to "Computer Science, Information & General Works",
                    "100" to "Philosophy & Psychology",
                    "200" to "Religion",
                    "300" to "Social Sciences",
                    "400" to "Language",
                    "500" to "Pure Sciences",
                    "600" to "Technology & Applied Sciences",
                    "700" to "Arts & Recreation",
                    "800" to "Literature",
                    "900" to "History & Geography"
                )
                val main = ddc[idx % ddc.size]
                val sub = (idx / ddc.size) % 100
                val code = "${main.first.first()}${sub.toString().padStart(2, '0')}"
                MegaStudyItem(id, gNum, subject, "DDC Schedule Drill", "Identify the DDC Main Class & subdivision for call range $code.", "DDC वर्ग संख्या $code किस मुख्य वर्ग के अंतर्गत है?", "${main.first} — ${main.second} (Sub-range $code)", "${main.first} — ${main.second}", "DDC has 10 Main Classes (000–900) by Melvil Dewey (1876).")
            }
            1 -> { // Book Number / Accession / MARC Tag
                val tags = listOf(
                    "020" to "ISBN", "082" to "DDC Call Number", "100" to "Personal Author (Main Entry)",
                    "245" to "Title & Statement of Responsibility", "250" to "Edition Statement",
                    "260" to "Publication / Imprint", "300" to "Physical Description (Pages/Size)",
                    "650" to "Subject Added Entry — Topical Term", "700" to "Added Entry — Personal Name"
                )
                val (tag, desc) = tags[(idx / 3) % tags.size]
                val setNo = (idx / 27) + 1
                MegaStudyItem(id, gNum, subject, "MARC-21 • Set #$setNo", "What bibliographic field is represented by MARC-21 Tag $tag?", "MARC-21 टैग $tag किस ग्रंथपरक विवरण को दर्शाता है?", desc, desc, "Mnemonic: 1XX Main • 2XX Title/Pub • 3XX Physical • 6XX Subject")
            }
            else -> buildFactDrill(id, gNum, subject, idx / 3, blisPairs)
        }
    }

    private fun buildFactDrill(id: String, gNum: Int, subject: MegaSubject, idx: Int, pool: List<Pair<String, String>>): MegaStudyItem {
        val (tag, fact) = pool[idx % pool.size]
        val round = (idx / pool.size) + 1
        val modes = listOf("High-Yield Fact", "Statement Recall", "Revision Drill", "Quick Check")
        val mode = modes[(idx / pool.size) % modes.size]
        val cleanFact = fact.trim()
        return MegaStudyItem(
            id = id,
            globalNum = gNum,
            subject = subject,
            tag = "$mode • Set #$round",
            promptEn = when ((idx / pool.size) % 3) {
                0 -> "[$tag] Key Revision Point #$round: State the verified exam fact."
                1 -> "Verify for $tag (Drill #$round): What must you remember?"
                else -> "Rapid Flashcard • ${subject.label} (#$round): Recall core note."
            },
            promptHi = "${subject.hindiLabel} पुनरावृत्ति #$round: मुख्य तथ्य याद करें।",
            answerEn = cleanFact,
            answerHi = CetQaBilingualHelper.toHindiText(cleanFact),
            trickEn = "Anchor dates, articles & district names together."
        )
    }

    private fun buildBilingualPairDrill(id: String, gNum: Int, subject: MegaSubject, idx: Int, pool: List<Pair<String, String>>, subTag: String): MegaStudyItem {
        val (q, a) = pool[idx % pool.size]
        val rev = (idx / pool.size) % 2 == 1
        val set = (idx / pool.size) + 1
        return MegaStudyItem(
            id = id,
            globalNum = gNum,
            subject = subject,
            tag = "$subTag • Set #$set",
            promptEn = if (!rev) "Identify: $q" else "Reverse Recall: Which term/rule matches → $a ?",
            promptHi = if (!rev) "पहचानिए: $q" else "व्युत्क्रम प्रश्न: किससे संबंधित है → $a ?",
            answerEn = if (!rev) a else q,
            answerHi = if (!rev) a else q,
            trickEn = "Practice both direct & reverse directions for CET."
        )
    }

    private fun buildArithmeticDrill(id: String, gNum: Int, subject: MegaSubject, idx: Int): MegaStudyItem {
        return when (idx % 5) {
            0 -> { // Simple Interest
                val p = 1000 + ((idx * 17) % 900) * 50
                val r = 4 + (idx % 12)
                val t = 1 + ((idx / 5) % 6)
                val si = (p.toLong() * r * t) / 100.0
                MegaStudyItem(id, gNum, subject, "Simple Interest", "Find SI on ₹$p at $r% p.a. for $t year(s).", "₹$p पर $r% वार्षिक दर से $t वर्ष का साधारण ब्याज?", String.format(Locale.US, "SI = ₹%.2f (Amount = ₹%.2f)", si, p + si), String.format(Locale.US, "ब्याज = ₹%.2f", si), "SI = (P × R × T) / 100")
            }
            1 -> { // CI - SI 2 years
                val p = 2000 + ((idx * 23) % 800) * 100
                val r = 5 + (idx % 15)
                val diff = p * (r / 100.0) * (r / 100.0)
                MegaStudyItem(id, gNum, subject, "CI vs SI (2 Yrs)", "2-year CI − SI difference on ₹$p at $r%?", "₹$p पर $r% से 2 वर्ष के CI व SI का अंतर?", String.format(Locale.US, "₹%.2f", diff), String.format(Locale.US, "₹%.2f", diff), "Diff = P × (R/100)²")
            }
            2 -> { // Profit & Loss
                val cp = 200 + ((idx * 13) % 1500) * 5
                val pct = 5 + (idx % 45)
                val isProfit = idx % 2 == 0
                val sp = if (isProfit) cp * (100 + pct) / 100.0 else cp * (100 - pct) / 100.0
                val lbl = if (isProfit) "profit" else "loss"
                MegaStudyItem(id, gNum, subject, "Profit & Loss", "CP = ₹$cp, $pct% $lbl. Find SP.", "क्रय मूल्य ₹$cp, $pct% ${if (isProfit) "लाभ" else "हानि"}। विक्रय मूल्य?", String.format(Locale.US, "SP = ₹%.2f", sp), String.format(Locale.US, "विक्रय मूल्य = ₹%.2f", sp), "SP = CP × (100 ± %) / 100")
            }
            3 -> { // Speed / Distance / Time
                val speedKmh = 18 + (idx % 90)
                val mins = 10 + ((idx / 5) % 110)
                val ms = speedKmh * 5.0 / 18.0
                val distKm = speedKmh * (mins / 60.0)
                MegaStudyItem(id, gNum, subject, "Speed & Distance", "Speed $speedKmh km/h for $mins min → find m/s & distance.", "चाल $speedKmh किमी/घं, समय $mins मिनट → दूरी व मी/से?", String.format(Locale.US, "%.2f m/s • %.2f km", ms, distKm), String.format(Locale.US, "%.2f मी/से • %.2f किमी", ms, distKm), "km/h × 5/18 = m/s")
            }
            else -> { // Ratio & Proportional
                val a = 2 + (idx % 35)
                val b = a * (2 + (idx % 5))
                val third = (b.toLong() * b) / a
                MegaStudyItem(id, gNum, subject, "Ratio & Proportion", "Find the third proportional to $a and $b.", "$a और $b का तृतीयानुपाती ज्ञात करें।", "$third", "$third", "Third prop = b² / a")
            }
        }
    }

    private fun buildAlgebra3dDrill(id: String, gNum: Int, subject: MegaSubject, idx: Int): MegaStudyItem {
        return when (idx % 4) {
            0 -> { // Cube/Cuboid volume
                val l = 3 + (idx % 40)
                val b = 2 + ((idx / 4) % 30)
                val h = 2 + ((idx / 120) % 20)
                val vol = l * b * h
                val tsa = 2 * (l * b + b * h + h * l)
                MegaStudyItem(id, gNum, subject, "3D Cuboid", "Cuboid ${l}×${b}×${h} cm → Volume & TSA?", "घनाभ ${l}×${b}×${h} सेमी → आयतन व कुल पृष्ठ क्षेत्रफल?", "Vol = $vol cm³ • TSA = $tsa cm²", "आयतन = $vol घन सेमी • क्षेत्रफल = $tsa वर्ग सेमी", "V=lbh, TSA=2(lb+bh+hl)")
            }
            1 -> { // Squares & Identities (Long-safe for 9M+ range)
                val a = 10L + (idx % 1200)
                val b = 1L + ((idx / 1200) % 900)
                val ans = (a + b) * (a + b)
                MegaStudyItem(id, gNum, subject, "Algebra Identity", "Evaluate ($a + $b)² using algebraic identity.", "($a + $b)² का मान ज्ञात करें।", "$ans", "$ans", "(a+b)² = a² + 2ab + b²")
            }
            2 -> { // AP Sum
                val a = 2L + (idx % 50)
                val d = 2L + ((idx / 50) % 25)
                val n = 5L + ((idx / 1250) % 100)
                val sum = n * (2 * a + (n - 1) * d) / 2
                MegaStudyItem(id, gNum, subject, "AP Series", "AP: a=$a, d=$d, n=$n → Sum of n terms?", "समांतर श्रेणी: a=$a, d=$d, n=$n → योग?", "Sₙ = $sum", "योग = $sum", "Sₙ = n/2 × [2a + (n−1)d]")
            }
            else -> { // Quadratic Discriminant
                val a = 1 + (idx % 5)
                val b = 2 + ((idx / 5) % 20)
                val c = 1 + ((idx / 100) % 15)
                val disc = b * b - 4 * a * c
                val nature = when { disc > 0 -> "2 distinct real roots"; disc == 0 -> "2 equal real roots"; else -> "No real roots" }
                MegaStudyItem(id, gNum, subject, "Quadratic", "Roots nature of ${a}x² + ${b}x + $c = 0?", "${a}x² + ${b}x + $c = 0 के मूलों की प्रकृति?", "D=$disc → $nature", "विविक्तकर D=$disc → $nature", "D = b² − 4ac")
            }
        }
    }

    private fun buildTrigStatsDrill(id: String, gNum: Int, subject: MegaSubject, idx: Int): MegaStudyItem {
        return when (idx % 3) {
            0 -> { // Polygon Interior Angle Sum
                val n = 3 + (idx % 50)
                val sum = (n - 2) * 180
                val each = sum.toDouble() / n
                MegaStudyItem(id, gNum, subject, "Polygon Geometry", "Regular polygon with $n sides → Sum & each interior angle?", "$n भुजाओं वाले समबहुभुज का अंतःकोण योग व प्रत्येक कोण?", String.format(Locale.US, "Sum=%d° • Each=%.1f°", sum, each), String.format(Locale.US, "योग=%d° • प्रत्येक=%.1f°", sum, each), "Sum = (n−2) × 180°")
            }
            1 -> { // Mean & Range
                val base = 10 + (idx % 120)
                val step = 2 + ((idx / 120) % 15)
                val nums = listOf(base, base + step, base + 2 * step, base + 3 * step, base + 4 * step)
                val mean = base + 2 * step
                val range = 4 * step
                MegaStudyItem(id, gNum, subject, "Statistics", "Data ${nums.joinToString(", ")} → Mean & Range?", "आँकड़ों ${nums.joinToString(", ")} का माध्य व परिसर?", "Mean=$mean • Median=$mean • Range=$range", "माध्य=$mean • माध्यिका=$mean • परिसर=$range", "Symmetric AP: Mean = Median = mid term")
            }
            else -> { // Pythagorean Hypotenuse / Trig
                val scale = 1L + (idx % 50000)
                val triplets = listOf(Triple(3L, 4L, 5L), Triple(5L, 12L, 13L), Triple(8L, 15L, 17L), Triple(7L, 24L, 25L))
                val (x, y, z) = triplets[(idx / 3) % triplets.size]
                MegaStudyItem(id, gNum, subject, "Right Triangle", "Legs ${x * scale} & ${y * scale} → Hypotenuse & Area?", "लंब ${x * scale}, आधार ${y * scale} → कर्ण व क्षेत्रफल?", "Hyp=${z * scale} • Area=${(x * scale * y * scale) / 2}", "कर्ण=${z * scale} • क्षेत्रफल=${(x * scale * y * scale) / 2}", "Memorize (3,4,5), (5,12,13), (8,15,17), (7,24,25)")
            }
        }
    }

    private fun buildReasoningDrill(id: String, gNum: Int, subject: MegaSubject, idx: Int): MegaStudyItem {
        return when (idx % 4) {
            0 -> { // Clock angle
                val h = 1 + (idx % 12)
                val m = (idx / 12) % 60
                val raw = abs(30 * h - 5.5 * m)
                val ang = minOf(raw, 360.0 - raw)
                MegaStudyItem(id, gNum, subject, "Clock Angle", "Smaller angle between hands at $h:${m.toString().padStart(2, '0')}?", "$h:${m.toString().padStart(2, '0')} पर सुइयों के बीच छोटा कोण?", String.format(Locale.US, "%.1f°", ang), String.format(Locale.US, "%.1f°", ang), "θ = |30H − 5.5M|")
            }
            1 -> { // Mirror clock
                val h = 1 + (idx % 11)
                val m = (idx / 11) % 60
                val totalMin = 12 * 60 - (h * 60 + m)
                val mh = (totalMin / 60).let { if (it == 0) 12 else it }
                val mm = totalMin % 60
                MegaStudyItem(id, gNum, subject, "Mirror Time", "Mirror image of clock showing $h:${m.toString().padStart(2, '0')}?", "$h:${m.toString().padStart(2, '0')} का दर्पण प्रतिबिंब समय?", "$mh:${mm.toString().padStart(2, '0')}", "$mh:${mm.toString().padStart(2, '0')}", "Subtract from 11:60 (or 23:60)")
            }
            2 -> { // Linear Ranking
                val left = 1 + (idx % 60)
                val right = 1 + ((idx / 60) % 60)
                val total = left + right - 1
                MegaStudyItem(id, gNum, subject, "Ranking", "Ranked ${left}th from left & ${right}th from right → Total in row?", "बाएँ से ${left}वाँ और दाएँ से ${right}वाँ → कुल संख्या?", "$total students", "$total विद्यार्थी", "Total = Left + Right − 1")
            }
            else -> { // Number series
                val start = 1 + (idx % 30)
                val diff = 2 + ((idx / 30) % 15)
                val seq = (0..4).map { start + it * diff }
                MegaStudyItem(id, gNum, subject, "Number Series", "Next term in ${seq.dropLast(1).joinToString(", ")}, __ ?", "श्रेणी में अगला पद: ${seq.dropLast(1).joinToString(", ")}, __ ?", "${seq.last()}", "${seq.last()}", "Constant difference +$diff")
            }
        }
    }

    private fun buildScienceDrill(id: String, gNum: Int, subject: MegaSubject, idx: Int): MegaStudyItem {
        return when (idx % 3) {
            0 -> { // Ohm's Law
                val cur = 1 + (idx % 40)
                val res = 2 + ((idx / 40) % 50)
                val v = cur * res
                val p = v * cur
                MegaStudyItem(id, gNum, subject, "Ohm's Law", "I = ${cur}A, R = ${res}Ω → Find Voltage & Power.", "धारा ${cur}A, प्रतिरोध ${res}Ω → विभवांतर व शक्ति?", "V = ${v}V • P = ${p}W", "V = ${v} वोल्ट • P = ${p} वाट", "V = IR, P = VI = I²R")
            }
            1 -> { // Celsius -> Fahrenheit -> Kelvin
                val c = -20 + (idx % 180)
                val f = c * 9.0 / 5.0 + 32
                val k = c + 273.15
                MegaStudyItem(id, gNum, subject, "Temperature", "Convert $c°C into °F and Kelvin.", "$c°C को °F व केल्विन में बदलें।", String.format(Locale.US, "%.1f°F • %.2f K", f, k), String.format(Locale.US, "%.1f°F • %.2f K", f, k), "F = 9C/5 + 32, K = C + 273.15")
            }
            else -> buildFactDrill(id, gNum, subject, idx / 3, sciPairs)
        }
    }

    private fun buildComputerDrill(id: String, gNum: Int, subject: MegaSubject, idx: Int): MegaStudyItem {
        return when (idx % 3) {
            0 -> { // Decimal -> Binary / Octal / Hex
                val n = 1 + idx % 524_288
                MegaStudyItem(id, gNum, subject, "Base Conversion", "Convert Decimal $n to Binary, Octal & Hex.", "दशमलव $n को बाइनरी, ऑक्टल व हेक्स में बदलें।", "Bin: ${n.toString(2)} • Oct: ${n.toString(8)} • Hex: ${n.toString(16).uppercase(Locale.US)}", "Bin: ${n.toString(2)} • Hex: ${n.toString(16).uppercase(Locale.US)}", "Group binary bits by 3 (Oct) or 4 (Hex)")
            }
            1 -> { // Memory Units
                val kb = 1L + (idx % 131_072)
                MegaStudyItem(id, gNum, subject, "Memory Units", "$kb KB equals how many Bytes & Bits?", "$kb KB कितने बाइट व बिट होते हैं?", "${kb * 1024L} Bytes • ${kb * 1024L * 8L} Bits", "${kb * 1024L} बाइट्स", "1 KB = 1024 B, 1 B = 8 bits")
            }
            else -> buildFactDrill(id, gNum, subject, idx / 3, compPairs)
        }
    }

    private fun buildUnitStaticDrill(id: String, gNum: Int, subject: MegaSubject, idx: Int): MegaStudyItem {
        return when (idx % 3) {
            0 -> { // Hectare / Acre / Bigha (Patwari!)
                val ha = 1 + (idx % 2500)
                val acres = ha * 2.471
                val sqM = ha * 10_000L
                MegaStudyItem(id, gNum, subject, "Land Units", "$ha Hectare(s) = ? sq m & Acres.", "$ha हेक्टेयर में कितने वर्ग मी व एकड़?", String.format(Locale.US, "%d sq m • %.2f Acres", sqM, acres), String.format(Locale.US, "%d वर्ग मी • %.2f एकड़", sqM, acres), "1 ha = 10,000 m² ≈ 2.471 acres")
            }
            1 -> { // km -> m / miles
                val km = 1 + (idx % 2500)
                MegaStudyItem(id, gNum, subject, "Metric Units", "$km km = ? metres & miles.", "$km किमी को मीटर व मील में बदलें।", String.format(Locale.US, "%d m • %.2f miles", km * 1000L, km * 0.6214), String.format(Locale.US, "%d मी • %.2f मील", km * 1000L, km * 0.6214), "1 km ≈ 0.6214 mile")
            }
            else -> buildFactDrill(id, gNum, subject, idx / 3, allFactsFlat)
        }
    }
}
