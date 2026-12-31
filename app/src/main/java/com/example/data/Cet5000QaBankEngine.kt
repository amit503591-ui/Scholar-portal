package com.example.data

import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToInt
import kotlin.math.sqrt

enum class CetQaCategory(
    val id: String,
    val label: String,
    val hindiLabel: String,
    val count: Int
) {
    RJ_GK("cet_q_rj", "Rajasthan GK", "राजस्थान सामान्य ज्ञान", 400),
    POLITY_HIST("cet_q_pol", "Polity & History", "राजव्यवस्था व इतिहास", 400),
    ECON_SCHEMES("cet_q_eco", "Economy & Schemes", "अर्थव्यवस्था व योजनाएँ", 300),
    SCIENCE_TECH("cet_q_sci", "Science & Tech", "विज्ञान व प्रौद्योगिकी", 500),
    COMPUTER_IT("cet_q_comp", "Computer & IT", "कंप्यूटर एवं सूचना प्रौद्योगिकी", 700),
    QUANT_ARITH("cet_q_arith", "Arithmetic Maths", "अंकगणित (CET Maths)", 1200),
    QUANT_ADV("cet_q_adv", "Algebra, 3D & Numbers", "बीजगणित, क्षेत्रमिति व संख्या", 1000),
    REASONING("cet_q_reas", "Logical Reasoning", "तार्किक अभियोग्यता", 900),
    HINDI_LANG("cet_q_hi", "General Hindi", "सामान्य हिंदी", 300),
    ENGLISH_LANG("cet_q_en", "General English", "सामान्य अंग्रेजी", 300)
}

data class CetBankQa(
    val id: String,
    val globalNumber: Int,
    val category: CetQaCategory,
    val formatTag: String,
    val question: String,
    val options: List<String>, // 4 distinct options A–D (+ implicit 5th option E = Not Attempted)
    val correctIndex: Int,
    val explanation: String,
    val hindiHint: String,
    val shortTrick: String
)

object Cet5000QaBankEngine {

    val totalCount: Int = CetQaCategory.entries.sumOf { it.count } // Exact: 6,000 Q&As
    const val PAGE_SIZE: Int = 25

    private val offsets: Map<CetQaCategory, Int> by lazy {
        var acc = 0
        CetQaCategory.entries.associateWith { cat ->
            val start = acc
            acc += cat.count
            start
        }
    }

    fun countFor(category: CetQaCategory?): Int = category?.count ?: totalCount

    fun pageCountFor(category: CetQaCategory?, pageSize: Int = PAGE_SIZE): Int =
        ((countFor(category) + pageSize - 1) / pageSize).coerceAtLeast(1)

    fun loadPage(
        category: CetQaCategory?,
        pageIndex: Int,
        pageSize: Int = PAGE_SIZE
    ): List<CetBankQa> {
        val total = countFor(category)
        val start = (pageIndex.coerceAtLeast(0)) * pageSize
        if (start >= total) return emptyList()
        val end = (start + pageSize).coerceAtMost(total)
        return (start until end).map { idx ->
            if (category != null) {
                buildItem(category, idx)
            } else {
                resolveGlobal(idx)
            }
        }
    }

    /**
     * Bounded search across the 6,000 Q&A bank. Returns up to [maxResults] matches
     * smoothly without blocking the UI thread.
     */
    fun search(
        category: CetQaCategory?,
        query: String,
        maxResults: Int = 60
    ): List<CetBankQa> {
        val q = query.trim()
        if (q.isBlank()) return loadPage(category, 0)
        val cats = if (category != null) listOf(category) else CetQaCategory.entries
        val hits = ArrayList<CetBankQa>(maxResults)
        for (cat in cats) {
            val scanLimit = cat.count
            for (i in 0 until scanLimit) {
                val item = buildItem(cat, i)
                if (
                    item.question.contains(q, ignoreCase = true) ||
                    item.explanation.contains(q, ignoreCase = true) ||
                    item.hindiHint.contains(q, ignoreCase = true) ||
                    item.shortTrick.contains(q, ignoreCase = true) ||
                    item.options.any { it.contains(q, ignoreCase = true) }
                ) {
                    hits.add(item)
                    if (hits.size >= maxResults) return hits
                }
            }
        }
        return hits
    }

    private fun resolveGlobal(globalIdx: Int): CetBankQa {
        var rem = globalIdx
        for (cat in CetQaCategory.entries) {
            if (rem < cat.count) return buildItem(cat, rem)
            rem -= cat.count
        }
        return buildItem(CetQaCategory.RJ_GK, 0)
    }

    fun buildItem(category: CetQaCategory, idx: Int): CetBankQa {
        val globalNumber = (offsets[category] ?: 0) + idx + 1
        return when (category) {
            CetQaCategory.RJ_GK -> buildPairMcq(category, globalNumber, idx, Cet5000GkPacks.rajasthanPairs, "Rajasthan GK")
            CetQaCategory.POLITY_HIST -> buildPairMcq(category, globalNumber, idx, Cet5000GkPacks.polityHistoryPairs, "Polity / History")
            CetQaCategory.ECON_SCHEMES -> buildEconomyQa(globalNumber, idx)
            CetQaCategory.SCIENCE_TECH -> buildScienceQa(globalNumber, idx)
            CetQaCategory.COMPUTER_IT -> buildComputerQa(globalNumber, idx)
            CetQaCategory.QUANT_ARITH -> buildArithmeticQa(globalNumber, idx)
            CetQaCategory.QUANT_ADV -> buildAdvancedQuantQa(globalNumber, idx)
            CetQaCategory.REASONING -> buildReasoningQa(globalNumber, idx)
            CetQaCategory.HINDI_LANG -> buildPairMcq(category, globalNumber, idx, Cet5000GkPacks.hindiPairs, "हिंदी व्याकरण")
            CetQaCategory.ENGLISH_LANG -> buildPairMcq(category, globalNumber, idx, Cet5000GkPacks.englishPairs, "English")
        }
    }

    /**
     * Generates clean forward, reverse, Statement I & II, and Incorrect-Statement MCQs
     * from a curated bilingual fact pool using same-group distractors.
     */
    private fun buildPairMcq(
        category: CetQaCategory,
        globalNum: Int,
        idx: Int,
        pool: List<CetFactPair>,
        domainLabel: String
    ): CetBankQa {
        val size = pool.size
        val item = pool[idx % size]
        val round = idx / size
        val distractorBase = pool.indices.filter { it != idx % size }
        val sameGroup = distractorBase.filter { pool[it].groupTag == item.groupTag }
        val chosenPool = if (sameGroup.size >= 3) sameGroup else distractorBase

        val d1 = pool[chosenPool[(idx + 1 + round) % chosenPool.size]]
        val d2 = pool[chosenPool[(idx + 2 + round * 2) % chosenPool.size]]
        val d3 = pool[chosenPool[(idx + 3 + round * 3) % chosenPool.size]]

        val mode = round % 4
        return when (mode) {
            0 -> {
                val rawOpts = listOf(item.answerValue, d1.answerValue, d2.answerValue, d3.answerValue).distinct()
                val (opts, ansIdx) = placeOptions(item.answerValue, rawOpts, idx)
                CetBankQa(
                    id = "${category.id}_$idx",
                    globalNumber = globalNum,
                    category = category,
                    formatTag = "$domainLabel • Direct",
                    question = "Identify the correct match for: ${item.promptKey}",
                    options = opts,
                    correctIndex = ansIdx,
                    explanation = "${item.promptKey} → ${item.answerValue}.",
                    hindiHint = item.hindiNote,
                    shortTrick = item.shortTrick
                )
            }
            1 -> {
                val rawOpts = listOf(item.promptKey, d1.promptKey, d2.promptKey, d3.promptKey).distinct()
                val (opts, ansIdx) = placeOptions(item.promptKey, rawOpts, idx + 1)
                CetBankQa(
                    id = "${category.id}_$idx",
                    globalNumber = globalNum,
                    category = category,
                    formatTag = "$domainLabel • Reverse",
                    question = "Which of the following corresponds to '${item.answerValue}'?",
                    options = opts,
                    correctIndex = ansIdx,
                    explanation = "'${item.answerValue}' corresponds to ${item.promptKey}.",
                    hindiHint = item.hindiNote,
                    shortTrick = item.shortTrick
                )
            }
            2 -> {
                val truthA = (idx % 2 == 0)
                val truthB = ((idx / 2) % 2 == 0)
                val stmtA = if (truthA) {
                    "${item.promptKey} is associated with ${item.answerValue}."
                } else {
                    "${item.promptKey} is associated with ${d1.answerValue}."
                }
                val stmtB = if (truthB) {
                    "${d2.promptKey} is associated with ${d2.answerValue}."
                } else {
                    "${d2.promptKey} is associated with ${d3.answerValue}."
                }
                val ansIdx = when {
                    truthA && !truthB -> 0
                    !truthA && truthB -> 1
                    truthA && truthB -> 2
                    else -> 3
                }
                CetBankQa(
                    id = "${category.id}_$idx",
                    globalNumber = globalNum,
                    category = category,
                    formatTag = "Statement I & II",
                    question = "Evaluate:\nStatement I: $stmtA\nStatement II: $stmtB",
                    options = listOf("Only I is correct", "Only II is correct", "Both I and II are correct", "Neither I nor II is correct"),
                    correctIndex = ansIdx,
                    explanation = "Fact 1: ${item.promptKey} → ${item.answerValue}. Fact 2: ${d2.promptKey} → ${d2.answerValue}.",
                    hindiHint = "${item.hindiNote} | ${d2.hindiNote}",
                    shortTrick = item.shortTrick
                )
            }
            else -> {
                val wrongPair = "${item.promptKey} — ${d1.answerValue}"
                val rightPairs = listOf(
                    "${d1.promptKey} — ${d1.answerValue}",
                    "${d2.promptKey} — ${d2.answerValue}",
                    "${d3.promptKey} — ${d3.answerValue}"
                )
                val (opts, ansIdx) = placeOptions(wrongPair, listOf(wrongPair) + rightPairs, idx + 2)
                CetBankQa(
                    id = "${category.id}_$idx",
                    globalNumber = globalNum,
                    category = category,
                    formatTag = "Not Correctly Matched",
                    question = "Which of the following pairs is NOT correctly matched?",
                    options = opts,
                    correctIndex = ansIdx,
                    explanation = "Incorrect pair: ${item.promptKey} actually matches '${item.answerValue}', not '${d1.answerValue}'.",
                    hindiHint = item.hindiNote,
                    shortTrick = item.shortTrick
                )
            }
        }
    }

    private fun buildEconomyQa(globalNum: Int, idx: Int): CetBankQa {
        val curated = Cet5000GkPacks.economyPairs
        return if (idx < 200) {
            buildPairMcq(CetQaCategory.ECON_SCHEMES, globalNum, idx, curated, "Economy / Schemes")
        } else {
            val k = idx - 200
            val fiscal = 12000 + (k * 450)
            val interest = 2500 + ((k % 35) * 180)
            val primary = fiscal - interest
            val ans = "₹$primary Cr"
            val optsRaw = listOf(ans, "₹${primary + 450} Cr", "₹${fiscal + interest} Cr", "₹${(primary - 360).coerceAtLeast(100)} Cr")
            val (opts, ansIdx) = placeOptions(ans, optsRaw, idx)
            CetBankQa(
                id = "cet_q_eco_$idx",
                globalNumber = globalNum,
                category = CetQaCategory.ECON_SCHEMES,
                formatTag = "Fiscal Formula",
                question = "If Fiscal Deficit is ₹$fiscal Cr and Interest Payments are ₹$interest Cr, what is the Primary Deficit?",
                options = opts,
                correctIndex = ansIdx,
                explanation = "Primary Deficit = Fiscal Deficit − Interest Payments = $fiscal − $interest = ₹$primary Cr.",
                hindiHint = "प्राथमिक घाटा = राजकोषीय घाटा − ब्याज भुगतान",
                shortTrick = "Subtract interest payments directly."
            )
        }
    }

    private fun buildScienceQa(globalNum: Int, idx: Int): CetBankQa {
        val cat = CetQaCategory.SCIENCE_TECH
        return when {
            idx < 260 -> buildPairMcq(cat, globalNum, idx, Cet5000GkPacks.sciencePairs, "Science")
            idx < 340 -> {
                val el = Cet5000GkPacks.elements30[(idx - 260) % Cet5000GkPacks.elements30.size]
                val mode = (idx - 260) / Cet5000GkPacks.elements30.size
                val pool = Cet5000GkPacks.elements30
                val d1 = pool[(idx + 3) % pool.size]
                val d2 = pool[(idx + 7) % pool.size]
                val d3 = pool[(idx + 11) % pool.size]
                if (mode % 2 == 0) {
                    val ans = "${el.name} (${el.sym})"
                    val (opts, ansIdx) = placeOptions(ans, listOf(ans, "${d1.name} (${d1.sym})", "${d2.name} (${d2.sym})", "${d3.name} (${d3.sym})"), idx)
                    CetBankQa(
                        id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                        formatTag = "Periodic Table",
                        question = "Which chemical element has atomic number Z = ${el.z}?",
                        options = opts, correctIndex = ansIdx,
                        explanation = "Z = ${el.z} is ${el.name} (symbol ${el.sym}), category: ${el.cat}.",
                        hindiHint = "परमाणु क्रमांक ${el.z} = ${el.name} (${el.sym})",
                        shortTrick = "Memorize Z=1..30 pairs by group (${el.cat})."
                    )
                } else {
                    val ans = "Z = ${el.z}"
                    val (opts, ansIdx) = placeOptions(ans, listOf(ans, "Z = ${d1.z}", "Z = ${d2.z}", "Z = ${d3.z}"), idx)
                    CetBankQa(
                        id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                        formatTag = "Periodic Table",
                        question = "What is the atomic number (protons) of ${el.name} (${el.sym})?",
                        options = opts, correctIndex = ansIdx,
                        explanation = "${el.name} (${el.sym}) has ${el.z} protons — ${el.cat}.",
                        hindiHint = "${el.name} का परमाणु क्रमांक ${el.z}",
                        shortTrick = "Atomic # = number of protons."
                    )
                }
            }
            idx < 420 -> {
                val c = -20 + ((idx - 340) * 2)
                val f = (c * 9.0 / 5.0) + 32.0
                val ans = "${fmt(f)} °F"
                val (opts, ansIdx) = placeOptions(ans, listOf(ans, "${fmt(f + 18)} °F", "${fmt(f - 9)} °F", "${fmt(c + 32.0)} °F"), idx)
                CetBankQa(
                    id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                    formatTag = "Physics Numeric",
                    question = "Convert $c °C into degrees Fahrenheit (°F):",
                    options = opts, correctIndex = ansIdx,
                    explanation = "F = (9/5)C + 32 = (9/5)×($c) + 32 = ${fmt(f)} °F (Kelvin = ${fmt(c + 273.15)} K).",
                    hindiHint = "सूत्र: F = (9/5)C + 32",
                    shortTrick = "Multiply by 1.8 and add 32."
                )
            }
            else -> {
                val k = idx - 420
                val iAmp = (k % 10) + 1
                val rOhm = ((k / 10) + 1) * 5 + (k % 4)
                val v = iAmp * rOhm
                val p = v * iAmp
                val ans = "$v V (Power = $p W)"
                val (opts, ansIdx) = placeOptions(ans, listOf(ans, "${v + rOhm} V (Power = ${p + v} W)", "${iAmp + rOhm} V (Power = ${iAmp * 2} W)", "${(v - iAmp).coerceAtLeast(1)} V (Power = ${p / 2 + 1} W)"), idx)
                CetBankQa(
                    id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                    formatTag = "Ohm's Law & Power",
                    question = "A circuit carries current I = $iAmp A through resistance R = $rOhm Ω. Find Voltage (V) and Power (P):",
                    options = opts, correctIndex = ansIdx,
                    explanation = "V = I × R = $iAmp × $rOhm = $v V. Power P = V × I = $v × $iAmp = $p W.",
                    hindiHint = "ओम नियम: V = IR एवं शक्ति P = VI",
                    shortTrick = "V = IR, then P = V × I."
                )
            }
        }
    }

    private fun buildComputerQa(globalNum: Int, idx: Int): CetBankQa {
        val cat = CetQaCategory.COMPUTER_IT
        return when {
            idx < 220 -> buildPairMcq(cat, globalNum, idx, Cet5000GkPacks.computerPairs, "Computer")
            idx < 460 -> {
                val n = 10 + (idx - 220) * 3
                val bin = n.toString(2)
                val hex = n.toString(16).uppercase(Locale.US)
                if (idx % 2 == 0) {
                    val (opts, ansIdx) = placeOptions(bin, listOf(bin, (n + 1).toString(2), (n + 2).toString(2), (n - 1).coerceAtLeast(1).toString(2)), idx)
                    CetBankQa(
                        id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                        formatTag = "Number System",
                        question = "What is the Binary equivalent of Decimal $n?",
                        options = opts, correctIndex = ansIdx,
                        explanation = "Decimal $n = Binary $bin (Octal ${n.toString(8)}, Hex $hex).",
                        hindiHint = "दशमलव $n को 2 से लगातार भाग दें → $bin",
                        shortTrick = "Repeatedly divide by 2 and read remainders bottom-up."
                    )
                } else {
                    val (opts, ansIdx) = placeOptions(hex, listOf(hex, (n + 3).toString(16).uppercase(Locale.US), (n + 16).toString(16).uppercase(Locale.US), (n - 2).coerceAtLeast(1).toString(16).uppercase(Locale.US)), idx)
                    CetBankQa(
                        id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                        formatTag = "Hex Conversion",
                        question = "Convert Decimal $n into Hexadecimal (Base-16):",
                        options = opts, correctIndex = ansIdx,
                        explanation = "$n ÷ 16 = ${n / 16} remainder ${n % 16} → Hex $hex.",
                        hindiHint = "10=A, 11=B, 12=C, 13=D, 14=E, 15=F",
                        shortTrick = "Divide by 16; map 10–15 to A–F."
                    )
                }
            }
            else -> {
                val n = idx - 459
                val unitStep = n % 3
                val (qText, ans, exp) = when (unitStep) {
                    0 -> {
                        val kb = (n / 3 + 1) * 4
                        Triple("How many Bytes are equal to $kb KB (binary)?", "${kb * 1024} Bytes", "$kb × 1,024 = ${kb * 1024} Bytes.")
                    }
                    1 -> {
                        val bytes = (n / 3 + 1) * 8
                        Triple("How many Nibbles are there in $bytes Bytes?", "${bytes * 2} Nibbles", "1 Byte = 8 bits = 2 Nibbles ⇒ $bytes × 2 = ${bytes * 2}.")
                    }
                    else -> {
                        val gb = (n / 3 + 1)
                        Triple("$gb GB equals how many MB (binary)?", "${gb * 1024} MB", "1 GB = 1,024 MB ⇒ $gb × 1,024 = ${gb * 1024} MB.")
                    }
                }
                val baseVal = ans.substringBefore(" ").toIntOrNull() ?: 1024
                val suffix = ans.substringAfter(" ")
                val (opts, ansIdx) = placeOptions(
                    ans,
                    listOf(ans, "${baseVal + 100} $suffix", "${baseVal * 2} $suffix", "${(baseVal / 2).coerceAtLeast(1)} $suffix"),
                    idx
                )
                CetBankQa(
                    id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                    formatTag = "Memory Units",
                    question = qText, options = opts, correctIndex = ansIdx,
                    explanation = exp,
                    hindiHint = "1 बाइट = 2 निबल = 8 बिट; 1 KB = 1024 B; 1 GB = 1024 MB",
                    shortTrick = "Binary steps always multiply by 1024 (2¹⁰)."
                )
            }
        }
    }

    private fun buildArithmeticQa(globalNum: Int, idx: Int): CetBankQa {
        val cat = CetQaCategory.QUANT_ARITH
        return when (idx % 6) {
            0 -> { // Markup & Discount
                val m = 15 + ((idx / 6) % 45)
                val d = 5 + ((idx / 30) % 25)
                val net = m - d - (m * d) / 100.0
                val ans = if (net >= 0) "${fmt(net)}% Profit" else "${fmt(-net)}% Loss"
                val (opts, ansIdx) = placeOptions(
                    ans,
                    listOf(ans, "${fmt(abs(m - d.toDouble()))}% Profit", "${fmt(abs(net) + 2.5)}% Profit", "${fmt(abs(net) + 1.0)}% Loss"),
                    idx
                )
                CetBankQa(
                    id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                    formatTag = "Profit & Discount",
                    question = "A shopkeeper marks goods $m% above CP and allows a $d% discount. Find net profit/loss %:",
                    options = opts, correctIndex = ansIdx,
                    explanation = "Net% = $m − $d − ($m × $d)/100 = ${fmt(net)}%.",
                    hindiHint = "सूत्र: M − D − (M×D)/100",
                    shortTrick = "Never just subtract M − D; subtract MD/100 too."
                )
            }
            1 -> { // 2-Year CI - SI difference
                val p = 1000 + ((idx / 6) % 50) * 500
                val r = 4 + ((idx / 12) % 16)
                val diff = p.toDouble() * r * r / 10_000.0
                val ans = "₹${fmt(diff)}"
                val (opts, ansIdx) = placeOptions(ans, listOf(ans, "₹${fmt(diff + r * 2)}", "₹${fmt(diff * 2)}", "₹${fmt((diff - r).coerceAtLeast(1.0))}"), idx)
                CetBankQa(
                    id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                    formatTag = "CI vs SI (2 Yrs)",
                    question = "Find the difference between 2-year Compound Interest and Simple Interest on ₹$p at $r% p.a.:",
                    options = opts, correctIndex = ansIdx,
                    explanation = "CI − SI = P(R/100)² = $p × ($r/100)² = ₹${fmt(diff)}.",
                    hindiHint = "2 वर्ष का अंतर = P × (R/100)²",
                    shortTrick = "Square R, divide by 10,000, multiply by P."
                )
            }
            2 -> { // Speed km/h -> m/s + Train pole time
                val kmh = 18 + ((idx / 6) % 25) * 9 // Clean multiples of 9 or 18
                val ms = kmh * 5.0 / 18.0
                val len = (100 + ((idx / 18) % 20) * 20)
                val tSec = len / ms
                val ans = "${fmt(tSec)} s"
                val (opts, ansIdx) = placeOptions(ans, listOf(ans, "${fmt(tSec + 4.0)} s", "${fmt(tSec + 8.0)} s", "${fmt((tSec - 3.0).coerceAtLeast(1.0))} s"), idx)
                CetBankQa(
                    id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                    formatTag = "Trains & Speed",
                    question = "A $len m long train runs at $kmh km/h. How long does it take to cross a stationary pole?",
                    options = opts, correctIndex = ansIdx,
                    explanation = "Speed = $kmh × 5/18 = ${fmt(ms)} m/s. Time = $len ÷ ${fmt(ms)} = ${fmt(tSec)} s.",
                    hindiHint = "चाल (मी/से) = किमी/घंटा × 5/18",
                    shortTrick = "Convert km/h to m/s with ×5/18 first."
                )
            }
            3 -> { // Ratio: Mean & Third Proportional
                val a = 2 + ((idx / 6) % 18)
                val k = 2 + ((idx / 24) % 9)
                val b = a * k // Guarantees clean integer/simple third proportional
                val third = (b * b) / a
                val ans = "$third"
                val (opts, ansIdx) = placeOptions(ans, listOf(ans, "${third + a}", "${third + b}", "${(third - a).coerceAtLeast(1)}"), idx)
                CetBankQa(
                    id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                    formatTag = "Ratio & Proportion",
                    question = "Find the third proportional to $a and $b:",
                    options = opts, correctIndex = ansIdx,
                    explanation = "Third proportional = b² / a = ($b × $b) / $a = $third.",
                    hindiHint = "तृतीयानुपाती = b² / a",
                    shortTrick = "Square the second number and divide by the first."
                )
            }
            4 -> { // Time & Work combined
                val a = 6 + ((idx / 6) % 24)
                val b = 8 + ((idx / 12) % 20)
                val together = (a.toDouble() * b) / (a + b)
                val ans = "${fmt(together)} days"
                val (opts, ansIdx) = placeOptions(ans, listOf(ans, "${fmt(together + 2.0)} days", "${fmt((a + b) / 2.0)} days", "${fmt((together - 1.5).coerceAtLeast(0.5))} days"), idx)
                CetBankQa(
                    id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                    formatTag = "Time & Work",
                    question = "A finishes a work in $a days and B in $b days. Together they will finish it in:",
                    options = opts, correctIndex = ansIdx,
                    explanation = "Combined time = (a × b)/(a + b) = (${a * b})/(${a + b}) = ${fmt(together)} days.",
                    hindiHint = "संयुक्त समय = (a×b) / (a+b)",
                    shortTrick = "Product divided by sum!"
                )
            }
            else -> { // Simple Interest
                val p = 800 + ((idx / 6) % 40) * 400
                val r = 5 + ((idx / 12) % 15)
                val t = 2 + (idx % 4)
                val si = p * r * t / 100.0
                val ans = "₹${fmt(si)}"
                val (opts, ansIdx) = placeOptions(ans, listOf(ans, "₹${fmt(si + p * 0.05)}", "₹${fmt(si + r * 10)}", "₹${fmt((si - p * 0.04).coerceAtLeast(10.0))}"), idx)
                CetBankQa(
                    id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                    formatTag = "Simple Interest",
                    question = "Calculate Simple Interest on ₹$p at $r% per annum for $t years:",
                    options = opts, correctIndex = ansIdx,
                    explanation = "SI = (P × R × T)/100 = ($p × $r × $t)/100 = ₹${fmt(si)}.",
                    hindiHint = "साधारण ब्याज = (मूलधन × दर × समय) / 100",
                    shortTrick = "Multiply R×T first to get total % of P."
                )
            }
        }
    }

    private fun buildAdvancedQuantQa(globalNum: Int, idx: Int): CetBankQa {
        val cat = CetQaCategory.QUANT_ADV
        return when (idx % 5) {
            0 -> { // Algebra x + 1/x
                val k = 3 + (idx / 5) % 45
                val sq = k * k - 2
                val cube = k.toLong() * k * k - 3L * k
                val askCube = ((idx / 5) % 2 == 1)
                if (askCube) {
                    val ans = "$cube"
                    val (opts, ansIdx) = placeOptions(ans, listOf(ans, "${cube + 3 * k}", "${cube + 2}", "${cube - k}"), idx)
                    CetBankQa(
                        id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                        formatTag = "Algebra (Cube)",
                        question = "If x + 1/x = $k, find the value of x³ + 1/x³:",
                        options = opts, correctIndex = ansIdx,
                        explanation = "x³ + 1/x³ = k³ − 3k = $k³ − 3($k) = $cube.",
                        hindiHint = "सूत्र: k³ − 3k",
                        shortTrick = "Cube k and subtract 3k."
                    )
                } else {
                    val ans = "$sq"
                    val (opts, ansIdx) = placeOptions(ans, listOf(ans, "${sq + 4}", "${sq + 2}", "${sq - 2}"), idx)
                    CetBankQa(
                        id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                        formatTag = "Algebra (Square)",
                        question = "If x + 1/x = $k, find the value of x² + 1/x²:",
                        options = opts, correctIndex = ansIdx,
                        explanation = "x² + 1/x² = k² − 2 = ${k * k} − 2 = $sq.",
                        hindiHint = "सूत्र: k² − 2",
                        shortTrick = "Square k and subtract 2."
                    )
                }
            }
            1 -> { // Mensuration 3D Cylinder/Cone/Cube
                val r = 7 * (1 + (idx / 5) % 6)
                val h = 3 + (idx / 10) % 20
                val cylVol = 22L * (r / 7) * r * h
                val coneVol = (cylVol / 3.0)
                val isCone = ((idx / 5) % 2 == 1)
                val ans = if (isCone) "${fmt(coneVol)} cm³" else "$cylVol cm³"
                val (opts, ansIdx) = placeOptions(
                    ans,
                    if (isCone) listOf(ans, "$cylVol cm³", "${fmt(coneVol * 2)} cm³", "${fmt(coneVol + r * 5)} cm³")
                    else listOf(ans, "${fmt(coneVol)} cm³", "${cylVol + 2 * r} cm³", "${cylVol - 44} cm³"),
                    idx
                )
                CetBankQa(
                    id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                    formatTag = "3D Mensuration",
                    question = "Using π = 22/7, find the volume of a ${if (isCone) "cone" else "cylinder"} with radius r = $r cm and height h = $h cm:",
                    options = opts, correctIndex = ansIdx,
                    explanation = if (isCone) "Cone V = (1/3)πr²h = (1/3)×$cylVol = ${fmt(coneVol)} cm³." else "Cylinder V = πr²h = (22/7)×$r²×$h = $cylVol cm³.",
                    hindiHint = if (isCone) "शंकु आयतन = (1/3)πr²h" else "बेलन आयतन = πr²h",
                    shortTrick = "Cone volume is always 1/3 of same-base cylinder."
                )
            }
            2 -> { // Primes & Smallest Factor
                val n = 101 + (idx / 5) * 2
                val sf = smallestFactor(n)
                val isPrime = sf == n
                val ans = if (isPrime) "Prime number" else "Composite (divisible by $sf)"
                val (opts, ansIdx) = placeOptions(
                    ans,
                    listOf("Prime number", "Composite (divisible by $sf)", "Multiple of 2", "Multiple of 10"),
                    idx
                )
                CetBankQa(
                    id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                    formatTag = "Number System",
                    question = "Classify the integer $n:",
                    options = opts, correctIndex = ansIdx,
                    explanation = if (isPrime) "$n has no divisor ≤ √$n ≈ ${sqrt(n.toDouble()).toInt()}, so it is Prime." else "$n = $sf × ${n / sf}.",
                    hindiHint = if (isPrime) "$n अभाज्य संख्या है" else "$n भाज्य है ($sf से विभाज्य)",
                    shortTrick = "Test primes only up to √$n."
                )
            }
            3 -> { // Quadratic Discriminant
                val b = 4 + (idx / 5) % 25
                val c = 2 + (idx / 15) % 30
                val d = b * b - 4 * c
                val nature = when {
                    d > 0 -> "Two distinct real roots (D=$d)"
                    d == 0 -> "Two equal real roots (D=0)"
                    else -> "No real roots (D=$d)"
                }
                val (opts, ansIdx) = placeOptions(
                    nature,
                    listOf(
                        "Two distinct real roots (D=$d)",
                        "Two equal real roots (D=0)",
                        "No real roots (D=$d)",
                        "Infinite roots"
                    ).distinct().let { list ->
                        if (list.size == 4) list else list + "Exactly one zero"
                    },
                    idx
                )
                CetBankQa(
                    id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                    formatTag = "Quadratic Eq.",
                    question = "Find the discriminant & nature of roots for x² − ${b}x + $c = 0:",
                    options = opts, correctIndex = ansIdx,
                    explanation = "D = b² − 4ac = ${b * b} − ${4 * c} = $d.",
                    hindiHint = "विविक्तकर D = b² − 4ac",
                    shortTrick = "D>0 distinct, D=0 equal, D<0 imaginary."
                )
            }
            else -> { // Arithmetic Progression n-th term
                val a = 2 + (idx / 5) % 25
                val d = 2 + (idx / 10) % 12
                val n = 8 + (idx % 20)
                val tn = a + (n - 1) * d
                val ans = "$tn"
                val (opts, ansIdx) = placeOptions(ans, listOf(ans, "${tn + d}", "${tn - d}", "${a + n * d}"), idx)
                CetBankQa(
                    id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                    formatTag = "AP Series",
                    question = "Find the ${n}th term of the AP: $a, ${a + d}, ${a + 2 * d}, …",
                    options = opts, correctIndex = ansIdx,
                    explanation = "Tₙ = a + (n−1)d = $a + ${n - 1}×$d = $tn.",
                    hindiHint = "सूत्र: Tₙ = a + (n−1)d",
                    shortTrick = "Multiply (n−1) by common difference d, then add a."
                )
            }
        }
    }

    private fun buildReasoningQa(globalNum: Int, idx: Int): CetBankQa {
        val cat = CetQaCategory.REASONING
        return when (idx % 5) {
            0 -> { // Clock Angle
                val h = 1 + (idx / 5) % 12
                val m = ((idx / 5) * 5) % 60
                val raw = abs(30.0 * h - 5.5 * m)
                val angle = if (raw > 180.0) 360.0 - raw else raw
                val ans = "${fmt(angle)}°"
                val (opts, ansIdx) = placeOptions(ans, listOf(ans, "${fmt((angle + 15.0).coerceAtMost(180.0))}°", "${fmt((angle + 30.0).coerceAtMost(180.0))}°", "${fmt(abs(angle - 12.5))}°"), idx)
                CetBankQa(
                    id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                    formatTag = "Clock Angle",
                    question = "Find the smaller angle between hour and minute hands at $h:${m.toString().padStart(2, '0')}:",
                    options = opts, correctIndex = ansIdx,
                    explanation = "θ = |30H − 5.5M| = |${30 * h} − ${fmt(5.5 * m)}| → smaller angle = ${fmt(angle)}°.",
                    hindiHint = "सूत्र: |30H − 5.5M|°",
                    shortTrick = "If result >180°, subtract from 360°."
                )
            }
            1 -> { // Mirror Time
                val h = 1 + (idx / 5) % 11
                val m = 1 + ((idx / 5) * 7) % 59
                val mh = 11 - h
                val mm = 60 - m
                val ans = "${if (mh == 0) 12 else mh}:${mm.toString().padStart(2, '0')}"
                val (opts, ansIdx) = placeOptions(
                    ans,
                    listOf(ans, "${((mh + 1) % 12).let { if (it == 0) 12 else it }}:${mm.toString().padStart(2, '0')}", "${if (mh == 0) 12 else mh}:${((mm + 10) % 60).toString().padStart(2, '0')}", "${if (mh == 0) 12 else mh}:${((mm + 30) % 60).toString().padStart(2, '0')}"),
                    idx
                )
                CetBankQa(
                    id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                    formatTag = "Mirror Image Time",
                    question = "If a clock shows $h:${m.toString().padStart(2, '0')}, what time appears in a vertical mirror?",
                    options = opts, correctIndex = ansIdx,
                    explanation = "Subtract from 11:60 → 11:60 − $h:${m.toString().padStart(2, '0')} = $ans.",
                    hindiHint = "दर्पण समय = 11:60 − वास्तविक समय",
                    shortTrick = "Use 11:60 (or 23:60 for 12-hour edge)."
                )
            }
            2 -> { // Direction & Shortest Distance (Pythagorean triples)
                val triples = listOf(Triple(3, 4, 5), Triple(5, 12, 13), Triple(8, 15, 17), Triple(7, 24, 25), Triple(9, 40, 41))
                val t = triples[(idx / 5) % triples.size]
                val scale = 1 + (idx / 25) % 8
                val a = t.first * scale
                val b = t.second * scale
                val c = t.third * scale
                val ans = "$c km (North-East)"
                val (opts, ansIdx) = placeOptions(ans, listOf(ans, "${a + b} km (North-East)", "${c + scale} km (South-West)", "${(c - scale).coerceAtLeast(1)} km (North-West)"), idx)
                CetBankQa(
                    id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                    formatTag = "Direction Sense",
                    question = "A student walks $a km North, then turns right and walks $b km East. Shortest distance & direction from start?",
                    options = opts, correctIndex = ansIdx,
                    explanation = "√($a² + $b²) = √(${a * a + b * b}) = $c km North-East.",
                    hindiHint = "पाइथागोरस: √(a² + b²)",
                    shortTrick = "Spot scaled triple (${t.first}, ${t.second}, ${t.third}) × $scale."
                )
            }
            3 -> { // Order & Ranking
                val left = 4 + (idx / 5) % 35
                val right = 5 + (idx / 10) % 30
                val total = left + right - 1
                val ans = "$total students"
                val (opts, ansIdx) = placeOptions(ans, listOf(ans, "${total + 1} students", "${total - 1} students", "${total + 2} students"), idx)
                CetBankQa(
                    id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                    formatTag = "Ranking & Order",
                    question = "In a row, Ravi ranks ${left}th from the left and ${right}th from the right. Total students in the row?",
                    options = opts, correctIndex = ansIdx,
                    explanation = "Total = Left + Right − 1 = $left + $right − 1 = $total.",
                    hindiHint = "कुल = बायाँ + दायाँ − 1",
                    shortTrick = "Add both ranks and subtract 1 (Ravi counted twice)."
                )
            }
            else -> { // Letter Coding Sum (A=1..Z=26)
                val shift = 1 + (idx / 5) % 5
                val c1 = ('A'.code + (idx / 5) % 18).toChar()
                val c2 = ('A'.code + ((idx / 5) + 4) % 18).toChar()
                val c3 = ('A'.code + ((idx / 5) + 8) % 18).toChar()
                val codeWord = "$c1$c2$c3"
                val shifted = "${(c1 + shift)}${(c2 + shift)}${(c3 + shift)}"
                val (opts, ansIdx) = placeOptions(
                    shifted,
                    listOf(shifted, "${(c1 + shift + 1)}${(c2 + shift)}${(c3 + shift)}", "${(c1 + shift)}${(c2 + shift + 1)}${(c3 + shift)}", "${(c1 + shift)}${(c2 + shift)}${(c3 + shift + 2)}"),
                    idx
                )
                CetBankQa(
                    id = "${cat.id}_$idx", globalNumber = globalNum, category = cat,
                    formatTag = "Coding-Decoding",
                    question = "In a +$shift alphabetical shift code, how is '$codeWord' written?",
                    options = opts, correctIndex = ansIdx,
                    explanation = "Each letter shifts forward by +$shift: $c1→${c1 + shift}, $c2→${c2 + shift}, $c3→${c3 + shift}.",
                    hindiHint = "प्रत्येक अक्षर में +$shift जोड़ें (EJOTY नियम)",
                    shortTrick = "Use E=5, J=10, O=15, T=20, Y=25 anchor positions."
                )
            }
        }
    }

    private fun placeOptions(
        correct: String,
        candidates: List<String>,
        seed: Int
    ): Pair<List<String>, Int> {
        val unique = candidates.distinct().toMutableList()
        var filler = 1
        while (unique.size < 4) {
            val f = "None of these ($filler)"
            if (f !in unique) unique.add(f)
            filler++
        }
        val four = unique.take(4).toMutableList()
        if (correct !in four) four[0] = correct
        val targetPos = (seed and 0x7fffffff) % 4
        val curPos = four.indexOf(correct)
        if (curPos != targetPos) {
            val tmp = four[targetPos]
            four[targetPos] = correct
            four[curPos] = tmp
        }
        return four to targetPos
    }

    private fun smallestFactor(n: Int): Int {
        if (n < 2) return n
        if (n % 2 == 0) return 2
        if (n % 3 == 0) return 3
        var i = 5
        while (i * i <= n) {
            if (n % i == 0) return i
            if (n % (i + 2) == 0) return i + 2
            i += 6
        }
        return n
    }

    private fun fmt(value: Double): String {
        val rounded = (value * 100.0).roundToInt() / 100.0
        return if (abs(rounded - rounded.toLong()) < 1e-6) {
            rounded.toLong().toString()
        } else {
            String.format(Locale.US, "%.2f", rounded)
        }
    }
}
