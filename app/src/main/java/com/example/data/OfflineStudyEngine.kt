package com.example.data

import com.example.data.local.EssayEntity
import com.example.data.local.FlashcardEntity
import com.example.data.local.QuizEntity
import com.example.data.local.StudyNoteEntity
import com.example.data.model.EssayFeedback
import com.example.data.model.EssayType
import com.example.data.model.EvaluatedQuestionItem
import com.example.data.model.PaperOmrEvaluationResult
import com.example.data.model.StudyMode
import com.example.data.model.countWords
import java.util.Locale
import kotlin.math.abs
import kotlin.math.sqrt

object OfflineStudyEngine {

    private val stopWords = setOf(
        "the", "and", "for", "that", "this", "with", "what", "when", "where", "which",
        "who", "whom", "how", "why", "are", "was", "were", "have", "has", "had", "from",
        "about", "into", "explain", "tell", "give", "show", "please", "help", "can", "you",
        "your", "more", "some", "does", "did", "is", "in", "on", "of", "to", "a", "an", "by"
    )

    private val transitionWords = listOf(
        "however", "therefore", "moreover", "furthermore", "consequently", "meanwhile",
        "although", "whereas", "nevertheless", "similarly", "for example", "for instance",
        "in addition", "on the other hand", "in conclusion", "thus", "hence", "because"
    )

    fun answerOffline(
        query: String,
        mode: StudyMode,
        subject: String,
        notes: List<StudyNoteEntity>,
        cards: List<FlashcardEntity>,
        essays: List<EssayEntity>,
        quizzes: List<QuizEntity>
    ): String {
        val mathAnswer = trySolveMathOffline(query)
        val tokens = tokenize(query)

        val scoredHits = mutableListOf<Pair<Int, String>>()

        // 1. Search ExamFactsCatalog
        ExamFactsCatalog.allTopics.forEach { topic ->
            topic.facts.forEach { fact ->
                val text = "${topic.subject} ${topic.topic} ${topic.examTags.joinToString(" ")} $fact"
                val score = scoreMatch(tokens, text)
                if (score > 0) {
                    scoredHits.add(
                        (score + if (topic.subject.equals(subject, true)) 2 else 0) to
                            "**[${topic.subject} — ${topic.topic}]**\n$fact"
                    )
                }
            }
        }

        // 2. Search GovtJobsCatalog
        GovtJobsCatalog.allJobs.forEach { job ->
            val blob = "${job.title} ${job.organization} ${job.category} ${job.educationDetail} ${job.ageLimit} ${job.markingScheme} ${job.salaryRange}"
            val score = scoreMatch(tokens, blob)
            if (score > 0) {
                scoredHits.add(
                    score to "**[Govt Job: ${job.title} — ${job.organization}]**\n" +
                        "• Eligibility: ${job.educationDetail}\n" +
                        "• Age Limit: ${job.ageLimit}\n" +
                        "• Marking: ${job.markingScheme}\n" +
                        "• Salary: ${job.salaryRange}"
                )
            }
        }

        // 3. Search user's saved offline notes
        notes.forEach { note ->
            val score = scoreMatch(tokens, "${note.title} ${note.subject} ${note.content} ${note.summary}")
            if (score > 0) {
                val snippet = note.summary.ifBlank { note.content.take(260) }
                scoredHits.add((score + 1) to "**[Your Saved Note: ${note.title}]**\n$snippet")
            }
        }

        // 4. Search saved flashcards
        cards.forEach { card ->
            val score = scoreMatch(tokens, "${card.front} ${card.back} ${card.hint}")
            if (score > 0) {
                scoredHits.add(score to "**[Saved Flashcard]**\nQ: ${card.front}\nA: ${card.back}")
            }
        }

        // 5. Search saved quizzes/essays briefly
        essays.forEach { e ->
            val score = scoreMatch(tokens, "${e.title} ${e.thesis} ${e.essayType}")
            if (score > 0 && e.thesis.isNotBlank()) {
                scoredHits.add(score to "**[Your Essay: ${e.title}]**\nThesis: ${e.thesis}")
            }
        }
        quizzes.forEach { q ->
            val score = scoreMatch(tokens, "${q.title} ${q.subject}")
            if (score > 0) {
                scoredHits.add(score to "**[Saved Quiz Ready Offline]** ${q.title} (${q.totalQuestions} Qs)")
            }
        }

        val topHits = scoredHits.sortedByDescending { it.first }.map { it.second }.distinct().take(6)

        return buildString {
            appendLine("> **Offline Smart Mode** — answered on-device from your offline library, facts vault & math solver (no internet used).")
            appendLine()

            if (mathAnswer != null) {
                appendLine("### Step-by-Step Math Solution")
                appendLine(mathAnswer)
                appendLine()
            }

            if (topHits.isNotEmpty()) {
                appendLine(
                    when (mode) {
                        StudyMode.SOCRATIC -> "### Clues to Help You Think It Through"
                        StudyMode.QUIZ_ME -> "### Relevant Exam Material for Practice"
                        StudyMode.SUMMARIZE -> "### Key Revision Summary"
                        StudyMode.EXPLAIN -> "### Best Offline Matches"
                    }
                )
                topHits.forEachIndexed { idx, hit ->
                    appendLine("${idx + 1}. $hit")
                    appendLine()
                }
            } else if (mathAnswer == null) {
                appendLine("I couldn't find an exact local match for \"$query\" inside the offline vault yet.")
                appendLine()
                appendLine("Try these offline tools right now:")
                appendLine("• Ask about **Constitutional Articles, Amendments, Rivers, Vitamins, SI Units, RBI, Freedom Struggle, Computer/IT, Pedagogy, or any Indian State PSC**.")
                appendLine("• Enter a calculation like `15% of 840`, `SI 5000 8 3`, `CI 10000 10 2`, `sqrt 144`, `quad 1 -5 6`, or `(45 + 35) * 2`.")
                appendLine("• Open **Exam Prep → Offline Practice** to generate unlimited Quant, Reasoning, or GK quizzes & flashcards with zero internet.")
                appendLine("• Reconnect briefly whenever you want full cloud Gemini explanations or photo scanning.")
            }
        }.trim()
    }

    fun trySolveMathOffline(input: String): String? {
        val cleaned = input.trim().lowercase(Locale.US)

        // Percentage: "15% of 840"
        Regex("(\\d+(?:\\.\\d+)?)\\s*%\\s*of\\s*(\\d+(?:\\.\\d+)?)").find(cleaned)?.let { m ->
            val pct = m.groupValues[1].toDouble()
            val base = m.groupValues[2].toDouble()
            val res = (pct / 100.0) * base
            return "($pct ÷ 100) × $base = **${fmt(res)}**"
        }

        // Simple Interest: "si 5000 8 3"
        Regex("^si\\s+(\\d+(?:\\.\\d+)?)\\s+(\\d+(?:\\.\\d+)?)\\s+(\\d+(?:\\.\\d+)?)$").find(cleaned)?.let { m ->
            val p = m.groupValues[1].toDouble()
            val r = m.groupValues[2].toDouble()
            val t = m.groupValues[3].toDouble()
            val si = (p * r * t) / 100.0
            return "SI = (P × R × T) / 100 = ($p × $r × $t) / 100 = **${fmt(si)}**\nTotal Amount = **${fmt(p + si)}**"
        }

        // Compound Interest: "ci 10000 10 2"
        Regex("^ci\\s+(\\d+(?:\\.\\d+)?)\\s+(\\d+(?:\\.\\d+)?)\\s+(\\d+(?:\\.\\d+)?)$").find(cleaned)?.let { m ->
            val p = m.groupValues[1].toDouble()
            val r = m.groupValues[2].toDouble()
            val t = m.groupValues[3].toDouble()
            val amount = p * Math.pow(1.0 + r / 100.0, t)
            val ci = amount - p
            return "Amount = P(1 + R/100)^T = **${fmt(amount)}**\nCompound Interest = **${fmt(ci)}**"
        }

        // Square root: "sqrt 144"
        Regex("^sqrt\\s*\\(?(\\d+(?:\\.\\d+)?)\\)?$").find(cleaned)?.let { m ->
            val x = m.groupValues[1].toDouble()
            return "√$x = **${fmt(sqrt(x))}**"
        }

        // Quadratic: "quad a b c"
        Regex("^quad\\s+(-?\\d+(?:\\.\\d+)?)\\s+(-?\\d+(?:\\.\\d+)?)\\s+(-?\\d+(?:\\.\\d+)?)$").find(cleaned)?.let { m ->
            val a = m.groupValues[1].toDouble()
            val b = m.groupValues[2].toDouble()
            val c = m.groupValues[3].toDouble()
            if (a == 0.0) return "Not a quadratic equation (a cannot be 0)."
            val d = b * b - 4 * a * c
            return when {
                d > 0 -> {
                    val r1 = (-b + sqrt(d)) / (2 * a)
                    val r2 = (-b - sqrt(d)) / (2 * a)
                    "Discriminant D = b² − 4ac = **${fmt(d)}**\nTwo real roots: x₁ = **${fmt(r1)}**, x₂ = **${fmt(r2)}**"
                }
                d == 0.0 -> "D = 0 → Repeated real root: x = **${fmt(-b / (2 * a))}**"
                else -> "D = ${fmt(d)} (< 0) → Complex conjugate roots: ${fmt(-b / (2 * a))} ± ${fmt(sqrt(abs(d)) / (2 * a))}i"
            }
        }

        // Pure arithmetic expression: e.g. "(45 + 35) * 2 / 4"
        if (cleaned.matches(Regex("[0-9.+\\-*/()\\s^]+")) && cleaned.any { it in "+-*/^" }) {
            val value = runCatching { evalArithmetic(cleaned) }.getOrNull()
            if (value != null && value.isFinite()) {
                return "`$cleaned` = **${fmt(value)}**"
            }
        }
        return null
    }

    fun summarizeOffline(title: String, content: String): String {
        val sentences = content.split(Regex("(?<=[.!?])\\s+|\\n+"))
            .map { it.trim() }
            .filter { it.length >= 18 }
        if (sentences.isEmpty()) return content.take(240)
        if (sentences.size <= 3) return sentences.joinToString("\n• ", prefix = "• ")

        val allTokens = tokenize(content)
        val freq = allTokens.groupingBy { it }.eachCount()
        val ranked = sentences.mapIndexed { idx, s ->
            val score = tokenize(s).sumOf { freq[it] ?: 0 } + (if (idx == 0) 2 else 0)
            Triple(idx, score, s)
        }.sortedByDescending { it.second }
            .take(4)
            .sortedBy { it.first }
            .map { it.third }

        return buildString {
            appendLine("[Offline Summary — ${title.ifBlank { "Study Note" }}]")
            ranked.forEach { appendLine("• $it") }
        }.trim()
    }

    fun buildOfflineOutline(
        title: String,
        type: EssayType,
        prompt: String,
        thesis: String,
        targetWords: Int
    ): String {
        val introWords = (targetWords * 0.12).toInt().coerceAtLeast(50)
        val bodyEach = (targetWords * 0.25).toInt().coerceAtLeast(80)
        val concWords = (targetWords * 0.13).toInt().coerceAtLeast(50)
        return buildString {
            appendLine("# Offline Outline — ${title.ifBlank { type.label }}")
            appendLine("*(Generated locally offline; target ~$targetWords words)*")
            appendLine()
            appendLine("## I. Introduction (~$introWords words)")
            appendLine("- Hook: Open with a concrete observation or exam-relevant statistic about ${prompt.ifBlank { title }}.")
            appendLine("- Context: Define key terms and explain why the issue matters today.")
            appendLine("- Thesis: ${thesis.ifBlank { "State one crisp, arguable central claim with 2–3 supporting pillars." }}")
            appendLine()
            appendLine("## II. Body Paragraph 1 (~$bodyEach words) — Core Argument")
            appendLine("- Topic sentence linking directly to your thesis.")
            appendLine("- Supporting evidence, data point, article, or historical example.")
            appendLine("- Explain *why* this evidence proves your point.")
            appendLine()
            appendLine("## III. Body Paragraph 2 (~$bodyEach words) — Deeper Analysis")
            appendLine("- Economic, social, constitutional, or scientific perspective.")
            appendLine("- Compare two viewpoints or show cause-and-effect.")
            appendLine()
            appendLine("## IV. Body Paragraph 3 (~$bodyEach words) — Counterargument & Way Forward")
            appendLine("- Acknowledge one valid limitation or opposing view fairly.")
            appendLine("- Rebut with practical policy solutions or balanced judgment.")
            appendLine()
            appendLine("## V. Conclusion (~$concWords words)")
            appendLine("- Restate thesis in fresh wording (no copy-paste).")
            appendLine("- Close with a memorable forward-looking takeaway.")
        }.trim()
    }

    fun reviewOfflineEssay(
        title: String,
        thesis: String,
        content: String,
        targetWords: Int
    ): EssayFeedback {
        val words = countWords(content)
        val paragraphs = content.split(Regex("\\n\\s*\\n")).count { it.trim().isNotEmpty() }.coerceAtLeast(1)
        val sentences = content.split(Regex("[.!?]+")).count { it.trim().length > 5 }.coerceAtLeast(1)
        val avgSentenceLen = words.toFloat() / sentences
        val lower = content.lowercase(Locale.US)
        val transitionsFound = transitionWords.count { lower.contains(it) }
        val ratio = (words.toFloat() / targetWords.coerceAtLeast(1)).coerceIn(0f, 1.3f)

        val thesisScore = when {
            thesis.length >= 40 -> 86
            thesis.length >= 15 -> 72
            else -> 52
        }
        val structureScore = (50 + paragraphs * 10 + transitionsFound * 4).coerceIn(45, 95)
        val evidenceScore = (50 + (if (Regex("\\d").containsMatchIn(content)) 18 else 0) + (ratio * 22).toInt()).coerceIn(45, 92)
        val clarityScore = when {
            avgSentenceLen in 12f..24f -> 88
            avgSentenceLen in 8f..29f -> 76
            else -> 62
        }
        val overall = (thesisScore + structureScore + evidenceScore + clarityScore) / 4

        val strengths = mutableListOf<String>()
        if (paragraphs >= 3) strengths.add("Good multi-paragraph layout ($paragraphs paragraphs detected).")
        if (transitionsFound >= 2) strengths.add("Clear flow using $transitionsFound transition phrases.")
        if (avgSentenceLen in 12f..24f) strengths.add("Balanced sentence length (~${avgSentenceLen.toInt()} words/sentence).")
        if (strengths.isEmpty()) strengths.add("Draft started ($words words). Keep expanding each core idea.")

        val improvements = mutableListOf<String>()
        if (words < targetWords * 0.85) improvements.add("Add ~${(targetWords - words).coerceAtLeast(20)} more words to meet your $targetWords-word target.")
        if (thesis.isBlank()) improvements.add("Add a clear, debatable thesis statement in the Thesis box.")
        if (paragraphs < 4) improvements.add("Split into Intro, 2–3 Body paragraphs, and Conclusion.")
        if (!Regex("\\d").containsMatchIn(content)) improvements.add("Support at least one claim with concrete data, year, or constitutional/policy citation.")

        val tips = mutableListOf<String>()
        if (transitionsFound < 2) tips.add("Use connectors like 'However', 'Moreover', 'Therefore', and 'For instance'.")
        if (avgSentenceLen > 25f) tips.add("Break up very long sentences to improve exam readability.")
        tips.add("Proofread once aloud offline to catch repeated words or missing punctuation.")

        return EssayFeedback(
            overallScore = overall,
            thesisScore = thesisScore,
            structureScore = structureScore,
            evidenceScore = evidenceScore,
            clarityScore = clarityScore,
            summary = "Offline Smart Review: $words/$targetWords words • $paragraphs paragraphs • $transitionsFound transition markers (reconnect anytime for deep AI grading).",
            strengths = strengths,
            improvements = improvements,
            grammarTips = tips
        )
    }

    /**
     * Parses answer key / marked sheet text offline in formats like:
     * "1:A, 2:B, 3:C" or "1. A\n2. B\n3. BLANK" or "1 A 2 D 3 C"
     */
    fun parseAnswerMap(raw: String): Map<Int, String> {
        val map = linkedMapOf<Int, String>()
        val pattern = Regex("(?:Q\\s*)?(\\d{1,3})\\s*[.:)\\-=\\s]\\s*(BLANK|MULTIPLE|SKIP|INVALID|[A-Ea-e])(?=\\b|[^A-Za-z])", RegexOption.IGNORE_CASE)
        pattern.findAll(raw).forEach { m ->
            val qNum = m.groupValues[1].toIntOrNull() ?: return@forEach
            val ans = m.groupValues[2].uppercase(Locale.US)
            map[qNum] = if (ans == "SKIP") "BLANK" else ans
        }
        return map
    }

    fun evaluateOmrOfflineFromText(
        answerKeyText: String,
        studentResponsesText: String,
        examTitle: String,
        positiveMarks: Float,
        negativeMarks: Float
    ): PaperOmrEvaluationResult? {
        val keyMap = parseAnswerMap(answerKeyText)
        val studentMap = parseAnswerMap(studentResponsesText)
        if (keyMap.isEmpty() || studentMap.isEmpty()) return null

        val allNums = (keyMap.keys + studentMap.keys).distinct().sorted()
        val items = allNums.map { qNum ->
            val correct = keyMap[qNum] ?: "-"
            val marked = studentMap[qNum] ?: "BLANK"
            val status = when {
                correct == "-" -> "UNATTEMPTED"
                marked == "BLANK" -> "UNATTEMPTED"
                marked == "MULTIPLE" || marked == "INVALID" -> "INVALID"
                marked == correct -> "CORRECT"
                else -> "WRONG"
            }
            val note = when (status) {
                "CORRECT" -> "Matches official key (+${fmtMark(positiveMarks)})."
                "WRONG" -> "Marked $marked instead of $correct (−${fmtMark(negativeMarks)} deduction)."
                "INVALID" -> "Multiple/invalid bubbles marked (0 marks)."
                else -> "Question unattempted (0 marks)."
            }
            EvaluatedQuestionItem(
                questionNumber = qNum,
                questionText = "Question #$qNum (Offline Answer-Key Check)",
                markedAnswer = marked,
                correctAnswer = correct,
                status = status,
                explanation = note
            )
        }

        return PaperOmrEvaluationResult(
            mode = "CHECK_OMR",
            examTitle = examTitle.ifBlank { "Offline OMR Score Check" },
            summary = "Checked 100% offline against pasted Answer Key (${items.size} questions).",
            positivePerQuestion = positiveMarks,
            negativePerQuestion = negativeMarks,
            items = items
        )
    }

    private fun tokenize(text: String): List<String> =
        text.lowercase(Locale.US)
            .split(Regex("[^a-z0-9]+"))
            .filter { it.length >= 2 && it !in stopWords }
            .distinct()

    private fun scoreMatch(tokens: List<String>, haystack: String): Int {
        if (tokens.isEmpty()) return 0
        val lower = haystack.lowercase(Locale.US)
        var score = 0
        tokens.forEach { tok ->
            if (lower.contains(tok)) score += if (tok.length >= 5) 2 else 1
        }
        return score
    }

    private fun fmt(v: Double): String =
        if (abs(v - v.toLong()) < 1e-6) v.toLong().toString()
        else String.format(Locale.US, "%.2f", v)

    private fun fmtMark(v: Float): String = String.format(Locale.US, "%.2f", v)

    // Safe recursive-descent arithmetic evaluator (no eval/JS engine)
    private fun evalArithmetic(expr: String): Double = ArithmeticParser(expr.replace("\\s+".toRegex(), "")).parse()

    private class ArithmeticParser(private val s: String) {
        private var pos = 0

        fun parse(): Double = parseExpression()

        private fun parseExpression(): Double {
            var x = parseTerm()
            while (pos < s.length) {
                when (s[pos]) {
                    '+' -> { pos++; x += parseTerm() }
                    '-' -> { pos++; x -= parseTerm() }
                    else -> return x
                }
            }
            return x
        }

        private fun parseTerm(): Double {
            var x = parsePower()
            while (pos < s.length) {
                when (s[pos]) {
                    '*' -> { pos++; x *= parsePower() }
                    '/' -> { pos++; x /= parsePower() }
                    else -> return x
                }
            }
            return x
        }

        private fun parsePower(): Double {
            val x = parseFactor()
            return if (pos < s.length && s[pos] == '^') {
                pos++
                Math.pow(x, parsePower())
            } else x
        }

        private fun parseFactor(): Double {
            if (pos < s.length && s[pos] == '+') { pos++; return parseFactor() }
            if (pos < s.length && s[pos] == '-') { pos++; return -parseFactor() }
            if (pos < s.length && s[pos] == '(') {
                pos++
                val v = parseExpression()
                if (pos < s.length && s[pos] == ')') pos++
                return v
            }
            val start = pos
            while (pos < s.length && (s[pos].isDigit() || s[pos] == '.')) pos++
            return s.substring(start, pos).toDouble()
        }
    }
}
