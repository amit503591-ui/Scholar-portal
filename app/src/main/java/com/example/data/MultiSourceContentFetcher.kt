package com.example.data

import android.text.Html
import android.util.Xml
import com.example.data.model.CurrentAffairsItem
import com.example.data.model.ExamFactTopic
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import org.xmlpull.v1.XmlPullParser
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.InputStream
import java.security.MessageDigest
import java.util.Calendar
import java.util.Locale
import java.util.concurrent.TimeUnit

data class SourceFetchStatus(
    val sourceName: String,
    val succeeded: Boolean,
    val fetchedCount: Int,
    val addedUnique: Int,
    val duplicatesSkipped: Int,
    val detail: String = ""
)

data class DuplicateAuditReport(
    val totalTopicsChecked: Int,
    val duplicateTopicsFound: Int,
    val totalQuestionsChecked: Int,
    val duplicateQuestionsFound: Int,
    val duplicateTitles: List<String> = emptyList()
)

data class MultiSourceSyncResult(
    val topics: List<ExamFactTopic>,
    val triviaPaper: PastQuestionPaper?,
    val affairsItems: List<CurrentAffairsItem>,
    val statuses: List<SourceFetchStatus>,
    val totalDuplicatesRemoved: Int
)

object ContentDeduplicator {
    private val STOP_WORDS = setOf(
        "the", "a", "an", "of", "in", "on", "to", "for", "and", "or", "is", "are",
        "was", "were", "with", "by", "from", "at", "as", "that", "this", "which", "who"
    )
    private val HTML_TAG_REGEX = Regex("<[^>]+>")
    private val NON_WORD_REGEX = Regex("[^a-z0-9\\u0900-\\u097F\\s]")
    private val SPACE_REGEX = Regex("\\s+")

    fun normalize(text: String): String = text
        .lowercase(Locale.US)
        .replace(HTML_TAG_REGEX, " ")
        .replace(NON_WORD_REGEX, " ")
        .split(SPACE_REGEX)
        .filter { it.length > 1 && it !in STOP_WORDS }
        .joinToString(" ")
        .trim()

    fun fingerprint(text: String): String = fingerprintNormalized(normalize(text))

    private fun fingerprintNormalized(norm: String): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(norm.toByteArray(Charsets.UTF_8))
        return digest.joinToString("") { "%02x".format(it) }
    }

    private fun tokenSetFromNormalized(norm: String): Set<String> =
        if (norm.isBlank()) emptySet() else norm.split(" ").filter { it.isNotBlank() }.toSet()

    fun jaccardSimilarity(a: String, b: String): Double {
        val setA = tokenSetFromNormalized(normalize(a))
        val setB = tokenSetFromNormalized(normalize(b))
        return jaccardSets(setA, setB)
    }

    private fun jaccardSets(setA: Set<String>, setB: Set<String>): Double {
        if (setA.isEmpty() || setB.isEmpty()) return 0.0
        var intersection = 0
        val (small, large) = if (setA.size <= setB.size) setA to setB else setB to setA
        for (tok in small) if (tok in large) intersection++
        val union = setA.size + setB.size - intersection
        return if (union == 0) 0.0 else intersection.toDouble() / union.toDouble()
    }

    fun isDuplicateText(candidate: String, existingNorms: Set<String>, existingList: List<String>, threshold: Double = 0.78): Boolean {
        val norm = normalize(candidate)
        if (norm.isBlank()) return true
        if (norm in existingNorms) return true
        val fp = fingerprintNormalized(norm)
        if (fp in existingNorms) return true
        val candTokens = tokenSetFromNormalized(norm)
        return existingList.any { jaccardSets(candTokens, tokenSetFromNormalized(it)) >= threshold }
    }

    fun deduplicateTopics(
        incoming: List<ExamFactTopic>,
        existing: List<ExamFactTopic>
    ): Pair<List<ExamFactTopic>, Int> {
        val seenNorms = mutableSetOf<String>()
        val seenStrings = mutableListOf<String>()
        existing.forEach { t ->
            val key = normalize(t.topic)
            seenNorms.add(key)
            seenNorms.add(fingerprintNormalized(key))
            seenStrings.add(key)
        }
        val unique = mutableListOf<ExamFactTopic>()
        var dupes = 0
        incoming.forEach { topic ->
            val key = normalize(topic.topic)
            if (isDuplicateText(topic.topic, seenNorms, seenStrings, threshold = 0.75)) {
                dupes++
            } else {
                seenNorms.add(key)
                seenNorms.add(fingerprintNormalized(key))
                seenStrings.add(key)
                unique.add(topic)
            }
        }
        return unique to dupes
    }

    fun deduplicateQuestions(
        incoming: List<PastPaperQuestion>,
        existing: List<PastPaperQuestion>
    ): Pair<List<PastPaperQuestion>, Int> {
        val seenNorms = mutableSetOf<String>()
        val seenStrings = mutableListOf<String>()
        existing.forEach { q ->
            val key = normalize(q.question)
            seenNorms.add(key)
            seenNorms.add(fingerprintNormalized(key))
            seenStrings.add(key)
        }
        val unique = mutableListOf<PastPaperQuestion>()
        var dupes = 0
        incoming.forEach { q ->
            val key = normalize(q.question)
            if (isDuplicateText(q.question, seenNorms, seenStrings, threshold = 0.78)) {
                dupes++
            } else {
                seenNorms.add(key)
                seenNorms.add(fingerprintNormalized(key))
                seenStrings.add(key)
                unique.add(q.copy(number = unique.size + 1))
            }
        }
        return unique to dupes
    }

    fun deduplicateAffairs(
        incoming: List<CurrentAffairsItem>,
        existing: List<CurrentAffairsItem>
    ): Pair<List<CurrentAffairsItem>, Int> {
        val seenNorms = mutableSetOf<String>()
        val seenStrings = mutableListOf<String>()
        existing.forEach { item ->
            val key = normalize(item.headline)
            seenNorms.add(key)
            seenNorms.add(fingerprintNormalized(key))
            seenStrings.add(key)
        }
        val unique = mutableListOf<CurrentAffairsItem>()
        var dupes = 0
        incoming.forEach { item ->
            val key = normalize(item.headline)
            if (isDuplicateText(item.headline, seenNorms, seenStrings, threshold = 0.72)) {
                dupes++
            } else {
                seenNorms.add(key)
                seenNorms.add(fingerprintNormalized(key))
                seenStrings.add(key)
                unique.add(item)
            }
        }
        return unique to dupes
    }

    fun auditCatalogs(
        topics: List<ExamFactTopic>,
        papers: List<PastQuestionPaper>
    ): DuplicateAuditReport {
        val seenTopicNorms = mutableSetOf<String>()
        val seenTopicTokens = mutableListOf<Set<String>>()
        var dupTopics = 0
        val dupNames = mutableListOf<String>()
        topics.forEach { t ->
            val key = normalize(t.topic)
            val tokens = tokenSetFromNormalized(key)
            val isDup = key.isBlank() || key in seenTopicNorms || seenTopicTokens.any { jaccardSets(tokens, it) >= 0.80 }
            if (isDup) {
                dupTopics++
                dupNames.add("Topic: ${t.topic}")
            } else {
                seenTopicNorms.add(key)
                seenTopicTokens.add(tokens)
            }
        }
        val allQs = papers.flatMap { it.questions }
        val seenQNorms = mutableSetOf<String>()
        val seenQTokens = mutableListOf<Set<String>>()
        var dupQs = 0
        allQs.forEach { q ->
            val key = normalize(q.question)
            val tokens = tokenSetFromNormalized(key)
            val isDup = key.isBlank() || key in seenQNorms || seenQTokens.any { jaccardSets(tokens, it) >= 0.82 }
            if (isDup) {
                dupQs++
                dupNames.add("Q: ${q.question.take(56)}")
            } else {
                seenQNorms.add(key)
                seenQTokens.add(tokens)
            }
        }
        return DuplicateAuditReport(
            totalTopicsChecked = topics.size,
            duplicateTopicsFound = dupTopics,
            totalQuestionsChecked = allQs.size,
            duplicateQuestionsFound = dupQs,
            duplicateTitles = dupNames.take(10)
        )
    }
}

object MultiSourceContentFetcher {
    private const val MAX_BYTES = 1_500_000

    private val client by lazy {
        OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(12, TimeUnit.SECONDS)
            .followRedirects(true)
            .build()
    }

    private fun decodeHtml(raw: String): String =
        Html.fromHtml(raw, Html.FROM_HTML_MODE_LEGACY).toString().replace(Regex("\\s+"), " ").trim()

    private fun InputStream.readUpTo(maxBytes: Int): ByteArray {
        val out = ByteArrayOutputStream()
        val buf = ByteArray(8192)
        var rem = maxBytes
        while (rem > 0) {
            val n = read(buf, 0, minOf(buf.size, rem))
            if (n <= 0) break
            out.write(buf, 0, n)
            rem -= n
        }
        return out.toByteArray()
    }

    private fun fetchString(url: String): String {
        require(url.startsWith("https://")) { "Only HTTPS sources are permitted." }
        val req = Request.Builder()
            .url(url)
            .header("User-Agent", "ScholarDesk/1.0 (https://scholardesk.app; educational reader)")
            .build()
        client.newCall(req).execute().use { resp ->
            if (!resp.isSuccessful) error("HTTP ${resp.code}")
            val stream = resp.body?.byteStream() ?: error("Empty body")
            return String(stream.readUpTo(MAX_BYTES), Charsets.UTF_8)
        }
    }

    suspend fun fetchAllSources(
        existingTopics: List<ExamFactTopic>,
        existingPapers: List<PastQuestionPaper>,
        existingAffairs: List<CurrentAffairsItem> = emptyList()
    ): MultiSourceSyncResult = withContext(Dispatchers.IO) {
        val statuses = mutableListOf<SourceFetchStatus>()
        val collectedTopics = mutableListOf<ExamFactTopic>()
        val collectedQuestions = mutableListOf<PastPaperQuestion>()
        val collectedAffairs = mutableListOf<CurrentAffairsItem>()
        var totalDupes = 0

        // Source 1: Wikipedia On This Day (Historical GK)
        runCatching {
            val cal = Calendar.getInstance()
            val mm = String.format(Locale.US, "%02d", cal.get(Calendar.MONTH) + 1)
            val dd = String.format(Locale.US, "%02d", cal.get(Calendar.DAY_OF_MONTH))
            val body = fetchString("https://en.wikipedia.org/api/rest_v1/feed/onthisday/events/$mm/$dd")
            val events = JSONObject(body).optJSONArray("events") ?: return@runCatching emptyList<ExamFactTopic>()
            val facts = mutableListOf<String>()
            for (i in 0 until minOf(events.length(), 8)) {
                val ev = events.optJSONObject(i) ?: continue
                val yr = ev.optInt("year", 0)
                val txt = ev.optString("text").trim()
                if (txt.isNotBlank()) facts.add(if (yr > 0) "$yr: $txt" else txt)
            }
            if (facts.isEmpty()) emptyList()
            else listOf(
                ExamFactTopic(
                    id = "wiki_otd_${mm}_$dd",
                    subject = "History",
                    topic = "Wikipedia On This Day ($mm/$dd)",
                    level = "Both",
                    examTags = listOf("Static GK", "Wikipedia", "UPSC", "SSC"),
                    facts = facts
                )
            )
        }.onSuccess { fetched ->
            val (uniq, dup) = ContentDeduplicator.deduplicateTopics(fetched, existingTopics + collectedTopics)
            collectedTopics.addAll(uniq)
            totalDupes += dup
            statuses.add(SourceFetchStatus("Wikipedia On This Day", true, fetched.size, uniq.size, dup))
        }.onFailure { err ->
            statuses.add(SourceFetchStatus("Wikipedia On This Day", false, 0, 0, 0, err.localizedMessage ?: "Offline"))
        }

        // Source 2: Wikipedia Random Academic Summary (2 quick items)
        runCatching {
            val items = mutableListOf<ExamFactTopic>()
            repeat(2) { idx ->
                val raw = fetchString("https://en.wikipedia.org/api/rest_v1/page/random/summary")
                val obj = JSONObject(raw)
                val title = obj.optString("title").trim()
                val extract = obj.optString("extract").trim()
                val desc = obj.optString("description").trim()
                if (title.isNotBlank() && extract.length >= 30) {
                    items.add(
                        ExamFactTopic(
                            id = "wiki_rand_${System.currentTimeMillis()}_$idx",
                            subject = "Static GK",
                            topic = title,
                            level = "Both",
                            examTags = listOf("Wikipedia", "Quick Fact"),
                            facts = buildList {
                                if (desc.isNotBlank()) add("Category: $desc")
                                add(extract.take(320))
                            }
                        )
                    )
                }
            }
            items
        }.onSuccess { fetched ->
            val (uniq, dup) = ContentDeduplicator.deduplicateTopics(fetched, existingTopics + collectedTopics)
            collectedTopics.addAll(uniq)
            totalDupes += dup
            statuses.add(SourceFetchStatus("Wikipedia Summaries", true, fetched.size, uniq.size, dup))
        }.onFailure { err ->
            statuses.add(SourceFetchStatus("Wikipedia Summaries", false, 0, 0, 0, err.localizedMessage ?: "Offline"))
        }

        // Source 3: Open Trivia DB (MCQ Practice Questions & Answer Keys)
        val existingAllQs = existingPapers.flatMap { it.questions }
        runCatching {
            val raw = fetchString("https://opentdb.com/api.php?amount=8&type=multiple")
            val results = JSONObject(raw).optJSONArray("results") ?: return@runCatching emptyList<PastPaperQuestion>()
            val parsed = mutableListOf<PastPaperQuestion>()
            for (i in 0 until results.length()) {
                val obj = results.optJSONObject(i) ?: continue
                val qText = decodeHtml(obj.optString("question"))
                val correct = decodeHtml(obj.optString("correct_answer"))
                val wrongArr = obj.optJSONArray("incorrect_answers") ?: continue
                val options = mutableListOf(correct)
                for (j in 0 until wrongArr.length()) options.add(decodeHtml(wrongArr.optString(j)))
                if (options.size != 4 || qText.isBlank()) continue
                options.shuffle()
                val correctIdx = options.indexOf(correct).coerceAtLeast(0)
                val cat = decodeHtml(obj.optString("category", "General Knowledge"))
                parsed.add(
                    PastPaperQuestion(
                        number = i + 1,
                        question = qText,
                        options = options,
                        correctIndex = correctIdx,
                        explanation = "Verified answer from OpenTDB ($cat): $correct."
                    )
                )
            }
            parsed
        }.onSuccess { fetched ->
            val (uniq, dup) = ContentDeduplicator.deduplicateQuestions(fetched, existingAllQs + collectedQuestions)
            collectedQuestions.addAll(uniq)
            totalDupes += dup
            statuses.add(SourceFetchStatus("Open Trivia DB", true, fetched.size, uniq.size, dup))
        }.onFailure { err ->
            statuses.add(SourceFetchStatus("Open Trivia DB", false, 0, 0, 0, err.localizedMessage ?: "Offline"))
        }

        // Source 4: BBC India RSS (Current Affairs)
        runCatching {
            val xml = fetchString("https://feeds.bbci.co.uk/news/world/asia/india/rss.xml")
            parseRssItems(xml, "BBC India", 6)
        }.onSuccess { fetched ->
            val (uniq, dup) = ContentDeduplicator.deduplicateAffairs(fetched, existingAffairs + collectedAffairs)
            collectedAffairs.addAll(uniq)
            totalDupes += dup
            statuses.add(SourceFetchStatus("BBC India RSS", true, fetched.size, uniq.size, dup))
        }.onFailure { err ->
            statuses.add(SourceFetchStatus("BBC India RSS", false, 0, 0, 0, err.localizedMessage ?: "Offline"))
        }

        // Source 5: The Hindu National RSS (cross-checked against BBC to deduplicate overlapping headlines)
        runCatching {
            val xml = fetchString("https://www.thehindu.com/news/national/feeder/default.rss")
            parseRssItems(xml, "The Hindu", 6)
        }.onSuccess { fetched ->
            val (uniq, dup) = ContentDeduplicator.deduplicateAffairs(fetched, existingAffairs + collectedAffairs)
            collectedAffairs.addAll(uniq)
            totalDupes += dup
            statuses.add(SourceFetchStatus("The Hindu RSS", true, fetched.size, uniq.size, dup))
        }.onFailure { err ->
            statuses.add(SourceFetchStatus("The Hindu RSS", false, 0, 0, 0, err.localizedMessage ?: "Offline"))
        }

        // Source 6: Hindi Wikipedia Random Summary (genuine Devanagari study notes)
        runCatching {
            val items = mutableListOf<ExamFactTopic>()
            repeat(2) { idx ->
                val raw = fetchString("https://hi.wikipedia.org/api/rest_v1/page/random/summary")
                val obj = JSONObject(raw)
                val title = obj.optString("title").trim()
                val extract = obj.optString("extract").trim()
                if (title.isNotBlank() && extract.length >= 25) {
                    items.add(
                        ExamFactTopic(
                            id = "wiki_hi_${System.currentTimeMillis()}_$idx",
                            subject = "Static GK",
                            topic = "$title (हिंदी)",
                            level = "Both",
                            examTags = listOf("Hindi Wikipedia", "Bilingual", "CET"),
                            facts = listOf(extract.take(360))
                        )
                    )
                }
            }
            items
        }.onSuccess { fetched ->
            val (uniq, dup) = ContentDeduplicator.deduplicateTopics(fetched, existingTopics + collectedTopics)
            collectedTopics.addAll(uniq)
            totalDupes += dup
            statuses.add(SourceFetchStatus("Wikipedia (हिंदी)", true, fetched.size, uniq.size, dup))
        }.onFailure { err ->
            statuses.add(SourceFetchStatus("Wikipedia (हिंदी)", false, 0, 0, 0, err.localizedMessage ?: "Offline"))
        }

        // Source 7: The Trivia API v2 (verified GK/Science/History/Geo MCQs, cross-deduplicated vs OpenTDB)
        runCatching {
            val raw = fetchString("https://the-trivia-api.com/v2/questions?limit=8&categories=history,geography,science,general_knowledge")
            val arr = org.json.JSONArray(raw)
            val parsed = mutableListOf<PastPaperQuestion>()
            for (i in 0 until arr.length()) {
                val obj = arr.optJSONObject(i) ?: continue
                val qText = obj.optJSONObject("question")?.optString("text").orEmpty().trim()
                val correct = obj.optString("correctAnswer").trim()
                val wrongArr = obj.optJSONArray("incorrectAnswers") ?: continue
                val options = mutableListOf(correct)
                for (j in 0 until wrongArr.length()) options.add(wrongArr.optString(j).trim())
                if (options.size != 4 || qText.isBlank() || correct.isBlank()) continue
                options.shuffle()
                val correctIdx = options.indexOf(correct).coerceAtLeast(0)
                val cat = obj.optString("category", "General Knowledge").replace("_", " ")
                parsed.add(
                    PastPaperQuestion(
                        number = i + 1,
                        question = qText,
                        options = options,
                        correctIndex = correctIdx,
                        explanation = "Verified answer from The Trivia API ($cat): $correct."
                    )
                )
            }
            parsed
        }.onSuccess { fetched ->
            val (uniq, dup) = ContentDeduplicator.deduplicateQuestions(fetched, existingAllQs + collectedQuestions)
            collectedQuestions.addAll(uniq)
            totalDupes += dup
            statuses.add(SourceFetchStatus("The Trivia API v2", true, fetched.size, uniq.size, dup))
        }.onFailure { err ->
            statuses.add(SourceFetchStatus("The Trivia API v2", false, 0, 0, 0, err.localizedMessage ?: "Offline"))
        }

        // Source 8: BBC Hindi RSS (bilingual Current Affairs)
        runCatching {
            val xml = fetchString("https://feeds.bbci.co.uk/hindi/rss.xml")
            parseRssItems(xml, "BBC हिंदी", 6)
        }.onSuccess { fetched ->
            val (uniq, dup) = ContentDeduplicator.deduplicateAffairs(fetched, existingAffairs + collectedAffairs)
            collectedAffairs.addAll(uniq)
            totalDupes += dup
            statuses.add(SourceFetchStatus("BBC हिंदी RSS", true, fetched.size, uniq.size, dup))
        }.onFailure { err ->
            statuses.add(SourceFetchStatus("BBC हिंदी RSS", false, 0, 0, 0, err.localizedMessage ?: "Offline"))
        }

        // Source 9: Indian Express India RSS (cross-checked against BBC & The Hindu)
        runCatching {
            val xml = fetchString("https://indianexpress.com/section/india/feed/")
            parseRssItems(xml, "Indian Express", 6)
        }.onSuccess { fetched ->
            val (uniq, dup) = ContentDeduplicator.deduplicateAffairs(fetched, existingAffairs + collectedAffairs)
            collectedAffairs.addAll(uniq)
            totalDupes += dup
            statuses.add(SourceFetchStatus("Indian Express RSS", true, fetched.size, uniq.size, dup))
        }.onFailure { err ->
            statuses.add(SourceFetchStatus("Indian Express RSS", false, 0, 0, 0, err.localizedMessage ?: "Offline"))
        }

        val triviaPaper = if (collectedQuestions.isNotEmpty()) {
            PastQuestionPaper(
                id = "live_multisource_${System.currentTimeMillis()}",
                examName = "Live Multi-Source Practice Set (OpenTDB + Trivia API)",
                year = "Refreshed",
                scope = "National",
                subject = "GK, History, Science & Geo",
                positiveMarks = 1f,
                negativeMarks = 0.25f,
                questions = collectedQuestions
            )
        } else null

        MultiSourceSyncResult(
            topics = collectedTopics,
            triviaPaper = triviaPaper,
            affairsItems = collectedAffairs,
            statuses = statuses,
            totalDuplicatesRemoved = totalDupes
        )
    }

    private fun parseRssItems(xml: String, sourceTag: String, limit: Int): List<CurrentAffairsItem> {
        val out = mutableListOf<CurrentAffairsItem>()
        val parser = Xml.newPullParser()
        parser.setInput(ByteArrayInputStream(xml.toByteArray(Charsets.UTF_8)), "UTF-8")
        var inItem = false
        var title = ""
        var desc = ""
        var event = parser.eventType
        while (event != XmlPullParser.END_DOCUMENT && out.size < limit) {
            when (event) {
                XmlPullParser.START_TAG -> when (parser.name.lowercase(Locale.US)) {
                    "item" -> { inItem = true; title = ""; desc = "" }
                    "title" -> if (inItem) title = decodeHtml(parser.nextText())
                    "description" -> if (inItem) desc = decodeHtml(parser.nextText())
                }
                XmlPullParser.END_TAG -> if (parser.name.equals("item", ignoreCase = true) && inItem) {
                    inItem = false
                    if (title.isNotBlank()) {
                        out.add(
                            CurrentAffairsItem(
                                category = sourceTag,
                                headline = title.take(160),
                                keyPoints = desc.ifBlank { "Fetched live from $sourceTag feed." }.take(280),
                                examTakeaway = "Current Affairs • Verified unique across sources"
                            )
                        )
                    }
                }
            }
            event = parser.next()
        }
        return out
    }
}
