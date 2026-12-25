package com.example.data

import com.example.data.model.GeneratedFlashcard
import com.example.data.model.GeneratedQuizQuestion
import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.random.Random

val OFFLINE_DRILL_TOPICS = listOf(
    "Mixed National & State GK",
    "Quant & Arithmetic (Unlimited)",
    "Reasoning & Number Series",
    "Polity & Constitution",
    "History & Freedom Struggle",
    "Geography & Environment",
    "Science & Technology",
    "Economy & Banking",
    "Computer & IT",
    "State PSC Special"
)

object OfflinePracticeBank {

    fun generateQuizQuestions(
        topic: String,
        count: Int,
        seed: Int = Random.nextInt()
    ): List<GeneratedQuizQuestion> {
        val rng = Random(seed)
        val safeCount = count.coerceIn(3, 20)
        val out = mutableListOf<GeneratedQuizQuestion>()

        when {
            topic.contains("Quant", true) || topic.contains("Math", true) -> {
                repeat(safeCount) { i -> out.add(generateQuantQuestion(rng, i)) }
            }
            topic.contains("Reasoning", true) || topic.contains("Series", true) -> {
                repeat(safeCount) { i -> out.add(generateReasoningQuestion(rng, i)) }
            }
            else -> {
                val filteredFacts = filterTopicsByLabel(topic)
                val factQs = buildFactMcqs(filteredFacts, rng, safeCount)
                out.addAll(factQs)
                var padIdx = 0
                while (out.size < safeCount) {
                    out.add(generateQuantQuestion(rng, padIdx++))
                }
            }
        }
        return out.take(safeCount)
    }

    fun generateFlashcards(
        topic: String,
        count: Int,
        seed: Int = Random.nextInt()
    ): List<GeneratedFlashcard> {
        val rng = Random(seed)
        val safeCount = count.coerceIn(4, 24)
        val matching = filterTopicsByLabel(topic)
        val rawFacts = matching.flatMap { t ->
            t.facts.map { fact -> Triple(t.subject, t.topic, fact) }
        }.shuffled(rng)

        val cards = rawFacts.take(safeCount).map { (subj, topicName, fact) ->
            val colon = fact.indexOf(':')
            if (colon in 3..46) {
                GeneratedFlashcard(
                    front = fact.substring(0, colon).trim(),
                    back = fact.substring(colon + 1).trim(),
                    hint = "$subj • $topicName"
                )
            } else {
                GeneratedFlashcard(
                    front = "Key Exam Fact ($topicName)",
                    back = fact,
                    hint = subj
                )
            }
        }.toMutableList()

        if (cards.size < safeCount) {
            repeat(safeCount - cards.size) { idx ->
                val q = generateQuantQuestion(rng, idx)
                val correct = listOf(q.optionA, q.optionB, q.optionC, q.optionD)[q.correctIndex]
                cards.add(
                    GeneratedFlashcard(
                        front = q.question,
                        back = "$correct\n(${q.explanation})",
                        hint = "Offline Quant Drill"
                    )
                )
            }
        }
        return cards.take(safeCount)
    }

    private fun filterTopicsByLabel(label: String) = when {
        label.contains("Mixed", true) || label.contains("All", true) || label.isBlank() -> ExamFactsCatalog.allTopics
        label.contains("Polity", true) -> ExamFactsCatalog.allTopics.filter { it.subject.contains("Polity", true) || it.subject.contains("English", true) }
        label.contains("History", true) -> ExamFactsCatalog.allTopics.filter { it.subject.contains("History", true) }
        label.contains("Geo", true) -> ExamFactsCatalog.allTopics.filter { it.subject.contains("Geo", true) }
        label.contains("Science", true) -> ExamFactsCatalog.allTopics.filter { it.subject.contains("Science", true) }
        label.contains("Economy", true) || label.contains("Bank", true) -> ExamFactsCatalog.allTopics.filter { it.subject.contains("Economy", true) }
        label.contains("Computer", true) -> ExamFactsCatalog.allTopics.filter { it.subject.contains("Computer", true) }
        label.contains("State", true) -> ExamFactsCatalog.allTopics.filter { it.subject.contains("State", true) || it.level == "State" }
        else -> {
            val hits = ExamFactsCatalog.allTopics.filter {
                it.subject.contains(label, true) ||
                    it.topic.contains(label, true) ||
                    it.examTags.any { tag -> tag.contains(label, true) }
            }
            hits.ifEmpty { ExamFactsCatalog.allTopics }
        }
    }

    private fun buildFactMcqs(
        topics: List<com.example.data.model.ExamFactTopic>,
        rng: Random,
        targetCount: Int
    ): List<GeneratedQuizQuestion> {
        val pairs = topics.flatMap { topic ->
            topic.facts.mapNotNull { fact ->
                val idx = fact.indexOf(':')
                if (idx in 4..48) {
                    Triple(
                        fact.substring(0, idx).trim(),
                        fact.substring(idx + 1).trim(),
                        topic.topic
                    )
                } else null
            }
        }.shuffled(rng)

        if (pairs.size < 4) return emptyList()
        val allAnswers = pairs.map { it.second }.distinct()

        return pairs.take(targetCount).map { (promptKey, rightAns, topicName) ->
            val distractors = allAnswers.filter { it != rightAns }.shuffled(rng).take(3)
            val options = (distractors + rightAns).shuffled(rng)
            GeneratedQuizQuestion(
                question = "[$topicName] Identify the correct match for: $promptKey",
                optionA = options.getOrElse(0) { rightAns },
                optionB = options.getOrElse(1) { "None of the above" },
                optionC = options.getOrElse(2) { "Not applicable" },
                optionD = options.getOrElse(3) { "Cannot be determined" },
                correctIndex = options.indexOf(rightAns).coerceAtLeast(0),
                explanation = "$promptKey: $rightAns"
            )
        }
    }

    private fun generateQuantQuestion(rng: Random, index: Int): GeneratedQuizQuestion {
        return when (index % 8) {
            0 -> {
                // Percentage calculation
                val pct = listOf(12, 15, 18, 20, 24, 25, 30, 35, 40, 45, 60, 75).random(rng)
                val base = rng.nextInt(12, 95) * 20
                val ans = (base * pct) / 100
                makeNumericMcq(
                    question = "What is $pct% of $base?",
                    answer = ans,
                    spread = maxOf(12, ans / 8),
                    rng = rng,
                    explanation = "$pct% of $base = ($pct / 100) × $base = $ans."
                )
            }
            1 -> {
                // Simple Interest
                val p = rng.nextInt(2, 18) * 1000
                val r = rng.nextInt(4, 15)
                val t = rng.nextInt(2, 6)
                val si = (p * r * t) / 100
                makeNumericMcq(
                    question = "Find the Simple Interest on ₹$p at $r% per annum for $t years.",
                    answer = si,
                    spread = maxOf(100, si / 6),
                    rng = rng,
                    unitPrefix = "₹",
                    explanation = "SI = (P × R × T) / 100 = ($p × $r × $t) / 100 = ₹$si."
                )
            }
            2 -> {
                // Profit / Loss SP
                val cp = rng.nextInt(4, 40) * 50
                val profitPct = listOf(10, 12, 15, 20, 25, 30).random(rng)
                val sp = cp + (cp * profitPct) / 100
                makeNumericMcq(
                    question = "An article bought for ₹$cp is sold at a profit of $profitPct%. Find its Selling Price.",
                    answer = sp,
                    spread = maxOf(30, cp / 10),
                    rng = rng,
                    unitPrefix = "₹",
                    explanation = "SP = CP × (1 + $profitPct/100) = $cp + ${(cp * profitPct) / 100} = ₹$sp."
                )
            }
            3 -> {
                // Average speed for equal distances
                val x = listOf(20, 30, 40, 60).random(rng)
                val y = listOf(30, 40, 60, 120).filter { it != x }.random(rng)
                val avg = (2.0 * x * y) / (x + y)
                val rounded = (avg * 10).roundToInt() / 10.0
                val opts = listOf(
                    "$rounded km/h",
                    "${((x + y) / 2.0)} km/h",
                    "${(((avg + 6) * 10).roundToInt() / 10.0)} km/h",
                    "${((maxOf(4.0, avg - 5) * 10).roundToInt() / 10.0)} km/h"
                ).distinct().toMutableList()
                while (opts.size < 4) opts.add("${(rounded + opts.size * 3.5)} km/h")
                opts.shuffle(rng)
                GeneratedQuizQuestion(
                    question = "A car covers equal distances at $x km/h and $y km/h. What is its average speed?",
                    optionA = opts[0],
                    optionB = opts[1],
                    optionC = opts[2],
                    optionD = opts[3],
                    correctIndex = opts.indexOf("$rounded km/h"),
                    explanation = "Average speed = 2xy / (x + y) = (2 × $x × $y) / (${x + y}) = $rounded km/h."
                )
            }
            4 -> {
                // CI - SI for 2 years
                val p = listOf(2500, 4000, 5000, 8000, 10000, 12000, 15000, 20000).random(rng)
                val r = listOf(5, 8, 10, 12, 15, 20).random(rng)
                val diff = (p * (r / 100.0).pow(2)).roundToInt()
                makeNumericMcq(
                    question = "What is the difference between Compound Interest and Simple Interest on ₹$p at $r% p.a. for 2 years?",
                    answer = diff,
                    spread = maxOf(8, diff / 4),
                    rng = rng,
                    unitPrefix = "₹",
                    explanation = "CI − SI (2 yrs) = P(r/100)² = $p × ($r/100)² = ₹$diff."
                )
            }
            5 -> {
                // Clock angle
                val h = rng.nextInt(1, 12)
                val m = listOf(0, 10, 15, 20, 30, 40, 45, 50).random(rng)
                val rawAngle = abs(30.0 * h - 5.5 * m)
                val angle = minOf(rawAngle, 360.0 - rawAngle)
                val angleStr = if (angle % 1.0 == 0.0) "${angle.toInt()}°" else "$angle°"
                val opts = mutableListOf(angleStr, "${(angle + 15).toInt()}°", "${abs(angle - 12.5)}°", "${(angle + 30).toInt()}°")
                    .distinct().toMutableList()
                while (opts.size < 4) opts.add("${(angle + opts.size * 7).toInt()}°")
                opts.shuffle(rng)
                GeneratedQuizQuestion(
                    question = "Find the smaller angle between the hour and minute hands of a clock at $h:${m.toString().padStart(2, '0')}.",
                    optionA = opts[0],
                    optionB = opts[1],
                    optionC = opts[2],
                    optionD = opts[3],
                    correctIndex = opts.indexOf(angleStr),
                    explanation = "Angle = |30H − 5.5M| = |${30 * h} − ${5.5 * m}| = $rawAngle° → smaller angle = $angleStr."
                )
            }
            6 -> {
                // Successive percentage change
                val a = listOf(10, 15, 20, 25, 30).random(rng)
                val b = listOf(-10, -20, 10, 15, 20).random(rng)
                val net = a + b + (a * b) / 100
                val sign = if (b >= 0) "increased by $b%" else "decreased by ${abs(b)}%"
                makeNumericMcq(
                    question = "A number is first increased by $a% and then $sign. What is the net percentage change?",
                    answer = net,
                    spread = 6,
                    rng = rng,
                    unitSuffix = "%",
                    explanation = "Net % = a + b + (ab/100) = $a + ($b) + (${a * b}/100) = $net%."
                )
            }
            else -> {
                // Ratio share
                val r1 = rng.nextInt(2, 6)
                val r2 = rng.nextInt(3, 8)
                val part = rng.nextInt(15, 80) * 10
                val total = part * (r1 + r2)
                val larger = part * maxOf(r1, r2)
                makeNumericMcq(
                    question = "Divide ₹$total in the ratio $r1:$r2. What is the larger share?",
                    answer = larger,
                    spread = maxOf(50, part),
                    rng = rng,
                    unitPrefix = "₹",
                    explanation = "1 unit = $total / (${r1 + r2}) = $part. Larger share = ${maxOf(r1, r2)} × $part = ₹$larger."
                )
            }
        }
    }

    private fun generateReasoningQuestion(rng: Random, index: Int): GeneratedQuizQuestion {
        return when (index % 4) {
            0 -> {
                // Arithmetic progression
                val start = rng.nextInt(3, 25)
                val diff = rng.nextInt(4, 15)
                val seq = (0..4).map { start + it * diff }
                val ans = start + 5 * diff
                makeNumericMcq(
                    question = "Find the next term in the series: ${seq.joinToString(", ")}, ?",
                    answer = ans,
                    spread = diff,
                    rng = rng,
                    explanation = "Each term increases by +$diff. Next term = ${seq.last()} + $diff = $ans."
                )
            }
            1 -> {
                // Squares / n^2 + k
                val k = rng.nextInt(1, 5)
                val start = rng.nextInt(1, 4)
                val seq = (start until start + 5).map { it * it + k }
                val nextN = start + 5
                val ans = nextN * nextN + k
                makeNumericMcq(
                    question = "Complete the number series: ${seq.joinToString(", ")}, ?",
                    answer = ans,
                    spread = 7,
                    rng = rng,
                    explanation = "Pattern is n² + $k. Next term = ${nextN}² + $k = $ans."
                )
            }
            2 -> {
                // Linear letter shift coding
                val shift = rng.nextInt(2, 5)
                val words = listOf("EXAM", "BOOK", "GOAL", "MIND", "RANK", "CODE", "TIME", "TEST")
                val w = words.random(rng)
                val encoded = w.map { ch -> 'A' + ((ch - 'A' + shift) % 26) }.joinToString("")
                val d1 = w.map { ch -> 'A' + ((ch - 'A' + shift + 1) % 26) }.joinToString("")
                val d2 = w.map { ch -> 'A' + ((ch - 'A' + shift - 1 + 26) % 26) }.joinToString("")
                val d3 = w.map { ch -> 'A' + ((ch - 'A' + shift + 2) % 26) }.joinToString("")
                val opts = listOf(encoded, d1, d2, d3).shuffled(rng)
                GeneratedQuizQuestion(
                    question = "If every letter is shifted forward by +$shift positions in the alphabet, how is '$w' coded?",
                    optionA = opts[0],
                    optionB = opts[1],
                    optionC = opts[2],
                    optionD = opts[3],
                    correctIndex = opts.indexOf(encoded),
                    explanation = "Shifting each letter of $w by +$shift gives $encoded."
                )
            }
            else -> {
                // Multiplier + constant series
                val start = rng.nextInt(2, 7)
                val mult = 2
                val add = rng.nextInt(1, 4)
                val seq = mutableListOf(start)
                repeat(4) { seq.add(seq.last() * mult + add) }
                val ans = seq.last() * mult + add
                makeNumericMcq(
                    question = "Find the missing next number: ${seq.joinToString(", ")}, ?",
                    answer = ans,
                    spread = 6,
                    rng = rng,
                    explanation = "Rule: next = (previous × $mult) + $add. So ${seq.last()} × $mult + $add = $ans."
                )
            }
        }
    }

    private fun makeNumericMcq(
        question: String,
        answer: Int,
        spread: Int,
        rng: Random,
        unitPrefix: String = "",
        unitSuffix: String = "",
        explanation: String
    ): GeneratedQuizQuestion {
        val candidates = mutableSetOf(answer)
        val step = maxOf(1, spread)
        var tries = 0
        while (candidates.size < 4 && tries < 20) {
            val delta = listOf(-2, -1, 1, 2, 3).random(rng) * step
            candidates.add(answer + delta)
            tries++
        }
        while (candidates.size < 4) candidates.add(answer + candidates.size)
        val list = candidates.toList().shuffled(rng)
        fun fmt(v: Int) = "$unitPrefix$v$unitSuffix"
        return GeneratedQuizQuestion(
            question = question,
            optionA = fmt(list[0]),
            optionB = fmt(list[1]),
            optionC = fmt(list[2]),
            optionD = fmt(list[3]),
            correctIndex = list.indexOf(answer).coerceAtLeast(0),
            explanation = explanation
        )
    }
}
