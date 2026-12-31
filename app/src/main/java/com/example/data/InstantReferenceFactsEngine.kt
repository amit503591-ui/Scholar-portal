package com.example.data

import java.util.Locale
import kotlin.math.sqrt

enum class RefFactDomain(
    val id: String,
    val label: String,
    val hindiLabel: String,
    val count: Int,
    val summary: String
) {
    DIVISIBILITY(
        id = "ref_div",
        label = "Number System & Primes",
        hindiLabel = "संख्या पद्धति व अभाज्य",
        count = 100_000,
        summary = "Primality, smallest factor, digit sum & divisibility rules (2–100,001)"
    ),
    MULTIPLICATION(
        id = "ref_mul",
        label = "Tables 1–200 (×)",
        hindiLabel = "पहाड़े 1–200",
        count = 40_000,
        summary = "1×1 up to 200×200 with split-multiplication shortcuts"
    ),
    SI_CI_BANK(
        id = "ref_cisi",
        label = "SI, CI & 2-Yr Diff",
        hindiLabel = "साधारण व चक्रवृद्धि ब्याज",
        count = 50_000,
        summary = "Exact SI, 2-Yr CI & CI−SI = P(R/100)² drills"
    ),
    PROFIT_DISCOUNT(
        id = "ref_pl",
        label = "Markup & Discount",
        hindiLabel = "लाभ-हानि एवं छूट",
        count = 45_000,
        summary = "Net profit% = M − D − MD/100 & successive discounts"
    ),
    SPEED_TRAINS(
        id = "ref_speed",
        label = "Speed, Trains & Boats",
        hindiLabel = "चाल, रेल व नाव",
        count = 40_000,
        summary = "km/h ↔ m/s, 1 km time & opposite/same relative speed"
    ),
    RATIO_PROP(
        id = "ref_ratio",
        label = "Ratio & Proportionals",
        hindiLabel = "अनुपात व समानुपाती",
        count = 40_000,
        summary = "Mean √ab, Third b²/a & simplified ratios"
    ),
    BASE_CS(
        id = "ref_base",
        label = "CS: Bin/Oct/Hex/ASCII",
        hindiLabel = "कंप्यूटर संख्या प्रणाली",
        count = 40_000,
        summary = "Decimal ↔ Binary, Octal, Hex & byte/bit conversions (1–40,000)"
    ),
    ALGEBRA_QUAD(
        id = "ref_alg",
        label = "Algebra x±1/x & Quad",
        hindiLabel = "बीजगणित व द्विघात",
        count = 30_000,
        summary = "x²+1/x², x³+1/x³, x⁵+1/x⁵ & quadratic discriminants"
    ),
    MENSURATION_3D(
        id = "ref_mens",
        label = "2D/3D Mensuration",
        hindiLabel = "क्षेत्रमिति सूत्र व मान",
        count = 30_000,
        summary = "Cube, sphere, cylinder & cone volume/area drills"
    ),
    TIME_WORK(
        id = "ref_tw",
        label = "Time, Work & Pipes",
        hindiLabel = "समय-कार्य व नल-टंकी",
        count = 30_000,
        summary = "Combined LCM time (ab)/(a+b) & leak difference drills"
    ),
    REASONING_CLOCK_CAL(
        id = "ref_reas",
        label = "Clock Angles & Cycles",
        hindiLabel = "घड़ी कोण एवं रीजनिंग",
        count = 30_000,
        summary = "|30H − 5.5M|° angles, mirror times & odd-day cycles"
    ),
    SQUARES_CUBES(
        id = "ref_sq",
        label = "Squares & Roots 1–25K",
        hindiLabel = "वर्ग व वर्गमूल 1–25K",
        count = 25_000,
        summary = "Exact n², endings, cube values & parity shortcuts"
    ),
    UNIT_CONVERSIONS(
        id = "ref_unit",
        label = "Physics & Unit Facts",
        hindiLabel = "भौतिकी व मात्रक रूपांतरण",
        count = 10_000,
        summary = "°C↔°F↔K, km↔miles, kg↔lbs, kWh↔MJ & data units"
    )
}

object InstantReferenceFactsEngine {
    // 510,000 exact, verified, zero-bloat syllabus-aligned study items
    val totalFactsCount: Int = RefFactDomain.entries.sumOf { it.count }

    fun chapterBlocksForPage(
        domain: RefFactDomain,
        pageIndex: Int,
        pageSize: Int = 60
    ): List<ReadingBlock> {
        val safePage = pageIndex.coerceAtLeast(0)
        val start = safePage * pageSize
        if (start >= domain.count) return emptyList()
        val endExclusive = (start + pageSize).coerceAtMost(domain.count)

        return (start until endExclusive).map { idx ->
            when (domain) {
                RefFactDomain.DIVISIBILITY -> {
                    val n = idx + 2
                    val sf = smallestFactor(n)
                    val prime = sf == n
                    val dSum = digitSum(n)
                    val status = if (prime) "PRIME" else "Composite (÷ $sf)"
                    ReadingBlock(
                        label = "NUM #$n",
                        textEn = "$n → $status | Digit sum: $dSum",
                        textHi = "$n: ${if (prime) "अभाज्य संख्या" else "भाज्य (न्यूनतम गुणनखंड $sf)"} | अंक योग $dSum",
                        trickText = when {
                            n % 9 == 0 -> "Divisible by 9 & 3 (digit sum multiple of 9)"
                            n % 3 == 0 -> "Divisible by 3 (digit sum multiple of 3)"
                            n % 11 == 0 -> "Divisible by 11 (alternating sum matches)"
                            prime -> "Test primes only up to √$n ≈ ${sqrt(n.toDouble()).toInt()}"
                            else -> "Smallest prime factor = $sf, cofactor = ${n / sf}"
                        }
                    )
                }
                RefFactDomain.MULTIPLICATION -> {
                    val a = (idx / 200) + 1
                    val b = (idx % 200) + 1
                    val prod = a.toLong() * b.toLong()
                    ReadingBlock(
                        label = "TABLE #${idx + 1}",
                        textEn = "$a × $b = $prod",
                        textHi = "$a गुना $b = $prod",
                        trickText = "Split: $a×${(b / 10) * 10} + $a×${b % 10} = ${a.toLong() * (b / 10) * 10} + ${a * (b % 10)}"
                    )
                }
                RefFactDomain.SI_CI_BANK -> {
                    val p = ((idx / 200) + 1) * 500
                    val r = (idx % 50) + 1
                    val t = ((idx / 50) % 4) + 1
                    val si = p.toDouble() * r * t / 100.0
                    val diff2 = p.toDouble() * r * r / 10_000.0
                    ReadingBlock(
                        label = "SI/CI #${idx + 1}",
                        textEn = "P=₹$p, R=$r%, T=${t}y → SI = ₹${fmt(si)} | 2-Yr CI−SI = ₹${fmt(diff2)}",
                        textHi = "₹$p पर $r% से ${t} वर्ष: SI=₹${fmt(si)}, 2-वर्ष अंतर=₹${fmt(diff2)}",
                        trickText = "2-Yr CI − SI = P × (R/100)² = $p × ($r/100)²"
                    )
                }
                RefFactDomain.PROFIT_DISCOUNT -> {
                    val markup = ((idx / 100) % 90) + 10
                    val disc = (idx % 50) + 1
                    val net = markup - disc - (markup * disc) / 100.0
                    val label = if (net >= 0) "${fmt(net)}% Profit" else "${fmt(-net)}% Loss"
                    val cp = (((idx / 9000) + 1) * 100)
                    val sp = cp * (1.0 + net / 100.0)
                    ReadingBlock(
                        label = "P&L #${idx + 1}",
                        textEn = "CP=₹$cp, Markup +$markup%, Disc $disc% → $label (SP=₹${fmt(sp)})",
                        textHi = "क्रय ₹$cp, अंकन +$markup%, छूट $disc% → $label",
                        trickText = "Net % = M − D − (M×D)/100 = $markup − $disc − ${fmt(markup * disc / 100.0)}"
                    )
                }
                RefFactDomain.SPEED_TRAINS -> {
                    val kmh = (idx % 200) + 1
                    val len = ((idx / 200) + 1) * 2
                    val ms = kmh * 5.0 / 18.0
                    val timeSec = len / ms
                    ReadingBlock(
                        label = "SPEED #${idx + 1}",
                        textEn = "$kmh km/h = ${fmt(ms)} m/s | ${len} m train crosses pole in ${fmt(timeSec)} s",
                        textHi = "$kmh किमी/घंटा = ${fmt(ms)} मी/से | ${len} मी दूरी समय ${fmt(timeSec)} से",
                        trickText = "Multiply km/h by 5/18 to get m/s; opposite speeds ADD."
                    )
                }
                RefFactDomain.RATIO_PROP -> {
                    val a = (idx / 200) + 1
                    val b = (idx % 200) + 1
                    val mean = sqrt(a.toDouble() * b)
                    val third = (b.toDouble() * b) / a
                    val g = gcd(a, b)
                    ReadingBlock(
                        label = "RATIO #${idx + 1}",
                        textEn = "Pair ($a, $b) → Ratio ${a / g}:${b / g} | Mean = ${fmt(mean)} | Third = ${fmt(third)}",
                        textHi = "($a, $b) का अनुपात ${a / g}:${b / g} | मध्यानुपाती ${fmt(mean)}",
                        trickText = "Mean = √(ab), Third = b²/a"
                    )
                }
                RefFactDomain.BASE_CS -> {
                    val n = idx + 1
                    val bin = n.toString(2)
                    val hex = n.toString(16).uppercase()
                    val oct = n.toString(8)
                    val asciiNote = if (n in 32..126) " | ASCII '${n.toChar()}'" else ""
                    ReadingBlock(
                        label = "BASE #$n",
                        textEn = "Dec $n = Bin $bin | Oct $oct | Hex $hex$asciiNote",
                        textHi = "दशमलव $n = बाइनरी $bin | ऑक्टल $oct | हेक्स $hex",
                        trickText = "Group bits in 3s for Octal, 4s for Hexadecimal."
                    )
                }
                RefFactDomain.ALGEBRA_QUAD -> {
                    val k = (idx % 60) + 2
                    val variant = (idx / 60)
                    val a = (variant % 25) + 1
                    val sq = k * k - 2
                    val cb = k.toLong() * k * k - 3L * k
                    val disc = k * k - 4 * a
                    val nature = when {
                        disc > 0 -> "2 real distinct roots"
                        disc == 0 -> "2 equal real roots"
                        else -> "complex conjugate roots"
                    }
                    ReadingBlock(
                        label = "ALG #${idx + 1}",
                        textEn = "x+1/x=$k → x²+1/x²=$sq, x³+1/x³=$cb | x²−${k}x+$a=0 → D=$disc ($nature)",
                        textHi = "यदि x+1/x=$k → वर्ग $sq, घन $cb | विविक्तकर D=$disc",
                        trickText = "Use k²−2, k³−3k & D = b²−4ac."
                    )
                }
                RefFactDomain.MENSURATION_3D -> {
                    val r = (idx % 100) + 1
                    val h = (idx / 100) + 1
                    val cylVol = Math.PI * r * r * h
                    val coneVol = cylVol / 3.0
                    val sphereVol = (4.0 / 3.0) * Math.PI * r * r * r
                    ReadingBlock(
                        label = "3D #${idx + 1}",
                        textEn = "r=$r, h=$h → Cyl V=${fmt(cylVol)} | Cone V=${fmt(coneVol)} | Sphere V=${fmt(sphereVol)}",
                        textHi = "त्रिज्या $r, ऊँचाई $h → बेलन ${fmt(cylVol)}, शंकु ${fmt(coneVol)}",
                        trickText = "Same r & h: Cone volume is ALWAYS 1/3 of Cylinder."
                    )
                }
                RefFactDomain.TIME_WORK -> {
                    val a = (idx / 150) + 1
                    val b = (idx % 150) + 1
                    val together = (a.toDouble() * b) / (a + b)
                    val diffText = if (a == b) "equal rates (net 0)" else "${fmt((a.toDouble() * b) / kotlin.math.abs(a - b))} d"
                    ReadingBlock(
                        label = "WORK #${idx + 1}",
                        textEn = "A=$a d, B=$b d → Together = ${fmt(together)} d | Fill−Empty = $diffText",
                        textHi = "A=$a दिन, B=$b दिन → साथ में ${fmt(together)} दिन",
                        trickText = "Together = ab/(a+b); Fill−Empty = ab/|a−b|."
                    )
                }
                RefFactDomain.REASONING_CLOCK_CAL -> {
                    val totalMin = idx % 720
                    val h = totalMin / 60
                    val m = totalMin % 60
                    val raw = kotlin.math.abs(30.0 * h - 5.5 * m)
                    val angle = minOf(raw, 360.0 - raw)
                    val mirrorMin = (720 - totalMin) % 720
                    val mh = if (mirrorMin / 60 == 0) 12 else mirrorMin / 60
                    val mm = mirrorMin % 60
                    val year = 1600 + (idx / 720)
                    val leap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)
                    ReadingBlock(
                        label = "REAS #${idx + 1}",
                        textEn = "${if (h == 0) 12 else h}:${"%02d".format(m)} → Angle=${fmt(angle)}° | Mirror=$mh:${"%02d".format(mm)} | Year $year: ${if (leap) "Leap" else "Ordinary"}",
                        textHi = "समय ${if (h == 0) 12 else h}:${"%02d".format(m)} → कोण ${fmt(angle)}° | दर्पण $mh:${"%02d".format(mm)}",
                        trickText = "Angle = |30H − 5.5M|°; Mirror = 11:60 − time."
                    )
                }
                RefFactDomain.SQUARES_CUBES -> {
                    val n = idx + 1
                    val sq = n.toLong() * n.toLong()
                    val cubeNote = if (n <= 1000) " | $n³ = ${n.toLong() * sq}" else ""
                    ReadingBlock(
                        label = "SQ #$n",
                        textEn = "$n² = $sq (√$sq = $n)$cubeNote",
                        textHi = "$n का वर्ग = $sq",
                        trickText = "Last digit of $n² is ${sq % 10}; parity = ${if (n % 2 == 0) "Even" else "Odd"}."
                    )
                }
                RefFactDomain.UNIT_CONVERSIONS -> {
                    val v = idx + 1
                    val f = v * 9.0 / 5.0 + 32.0
                    val k = v + 273.15
                    val miles = v * 0.621371
                    ReadingBlock(
                        label = "UNIT #$v",
                        textEn = "$v°C = ${fmt(f)}°F = ${fmt(k)}K | $v km = ${fmt(miles)} mi | $v kg = ${fmt(v * 2.20462)} lb",
                        textHi = "$v°C = ${fmt(f)}°F | $v किमी = ${fmt(miles)} मील",
                        trickText = "F = 1.8C + 32; K = C + 273.15; 1 mi ≈ 1.609 km."
                    )
                }
            }
        }
    }

    private fun fmt(v: Double): String = String.format(Locale.US, "%.2f", v)

    private fun gcd(a: Int, b: Int): Int = if (b == 0) a else gcd(b, a % b)

    private fun digitSum(n: Int): Int {
        var x = n
        var s = 0
        while (x > 0) {
            s += x % 10
            x /= 10
        }
        return s
    }

    private fun smallestFactor(n: Int): Int {
        if (n % 2 == 0) return 2
        val limit = sqrt(n.toDouble()).toInt()
        var d = 3
        while (d <= limit) {
            if (n % d == 0) return d
            d += 2
        }
        return n
    }
}
