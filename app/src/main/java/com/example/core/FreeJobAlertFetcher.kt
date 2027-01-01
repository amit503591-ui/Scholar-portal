package com.example.core

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.URLEncoder
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class JobAlertCategory(val labelEn: String, val labelHi: String, val url: String, val searchQuery: String) {
    ALL("All Alerts", "सभी अलर्ट", "https://www.freejobalert.com/", "FreeJobAlert OR SarkariResult OR RSSB OR RPSC OR SSC OR RRB recruitment 2026 2027"),
    LATEST("Latest Jobs", "नई भर्तियाँ", "https://www.freejobalert.com/latest-notifications/", "India government job notification recruitment apply online 2026 2027"),
    RAJASTHAN("Rajasthan Jobs", "राजस्थान भर्ती", "https://www.freejobalert.com/rajasthan-government-jobs/", "Rajasthan government job RSSB RPSC CET vacancy 2026 2027"),
    ADMIT_CARD("Admit Card", "प्रवेश पत्र", "https://www.freejobalert.com/admit-card/", "admit card hall ticket RSSB SSC RRB IBPS exam 2026 2027"),
    RESULTS("Results", "परिणाम", "https://www.freejobalert.com/results/", "exam result merit list cut off RSSB RPSC SSC RRB IBPS 2026 2027"),
    ANSWER_KEY("Answer Keys", "उत्तर कुंजी", "https://www.freejobalert.com/answer-keys/", "answer key objection cut off RSSB RPSC SSC RRB exam 2026 2027"),
    EXAM_DATES("Exam Dates", "परीक्षा तिथि", "https://www.freejobalert.com/exam-dates/", "exam date calendar syllabus notification RSSB RPSC SSC RRB NTPC 2026 2027"),
    BANK_RAIL("Bank / Railway", "बैंक / रेलवे", "https://www.freejobalert.com/railway-jobs/", "RRB railway OR IBPS OR SBI bank recruitment notification 2026 2027")
}

data class JobNotificationItem(
    val id: String,
    val title: String,
    val board: String,
    val qualification: String,
    val lastDate: String,
    val category: JobAlertCategory,
    val url: String,
    val isLiveFetched: Boolean = true
)

sealed class JobAlertFetchResult {
    data class Success(
        val items: List<JobNotificationItem>,
        val sourceLabel: String,
        val timestampLabel: String
    ) : JobAlertFetchResult()

    data class Failed(
        val reason: String,
        val timestampLabel: String
    ) : JobAlertFetchResult()
}

object FreeJobAlertFetcher {
    private const val FREEJOBALERT_RSS = "https://www.freejobalert.com/feed/"
    private const val SARKARIRESULT_FEED = "https://www.sarkariresult.com/feed/"
    private const val EMPLOYMENT_NEWS_SEARCH = "site:employmentnews.gov.in OR site:freejobalert.com OR site:sarkariresult.com recruitment 2026 2027"

    suspend fun fetchNotifications(category: JobAlertCategory = JobAlertCategory.ALL): JobAlertFetchResult =
        withContext(Dispatchers.IO) {
            val nowLabel = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.US).format(Date())
            val all = mutableListOf<JobNotificationItem>()
            val sourcesUsed = mutableListOf<String>()
            val errors = mutableListOf<String>()

            // 1. Primary: FreeJobAlert HTML pages
            val htmlTargets = if (category == JobAlertCategory.ALL) {
                listOf(
                    JobAlertCategory.LATEST to JobAlertCategory.LATEST.url,
                    JobAlertCategory.RAJASTHAN to JobAlertCategory.RAJASTHAN.url,
                    JobAlertCategory.ADMIT_CARD to JobAlertCategory.ADMIT_CARD.url,
                    JobAlertCategory.RESULTS to JobAlertCategory.RESULTS.url
                )
            } else {
                listOf(category to category.url)
            }

            var fjaCount = 0
            for ((cat, targetUrl) in htmlTargets) {
                runCatching {
                    val html = ReliableFeedHttp.downloadText(targetUrl)
                    parseHtmlNotifications(html, cat)
                }.onSuccess { list ->
                    val take = list.take(if (category == JobAlertCategory.ALL) 8 else 20)
                    if (take.isNotEmpty()) {
                        all.addAll(take)
                        fjaCount += take.size
                    }
                }.onFailure { errors += "FreeJobAlert: ${it.localizedMessage}" }
            }
            if (fjaCount > 0) sourcesUsed += "FreeJobAlert"

            // 2. FreeJobAlert RSS feed
            if (fjaCount == 0) {
                runCatching {
                    val xml = ReliableFeedHttp.downloadText(FREEJOBALERT_RSS)
                    parseFeedNotifications(xml, category, "FreeJobAlert RSS")
                }.onSuccess { list ->
                    if (list.isNotEmpty()) {
                        all.addAll(list)
                        sourcesUsed += "FreeJobAlert RSS"
                    }
                }.onFailure { errors += "FJA RSS: ${it.localizedMessage}" }
            }

            // 3. SarkariResult RSS feed
            runCatching {
                val xml = ReliableFeedHttp.downloadText(SARKARIRESULT_FEED)
                parseFeedNotifications(xml, category, "SarkariResult")
            }.onSuccess { list ->
                if (list.isNotEmpty()) {
                    all.addAll(list.take(15))
                    sourcesUsed += "SarkariResult"
                }
            }.onFailure { errors += "SarkariResult: ${it.localizedMessage}" }

            // 4. Reliable Google Search / News India Govt Jobs RSS (always reachable, bypasses Cloudflare)
            val queries = if (category == JobAlertCategory.ALL) {
                listOf(
                    JobAlertCategory.LATEST to category.searchQuery,
                    JobAlertCategory.RAJASTHAN to JobAlertCategory.RAJASTHAN.searchQuery,
                    JobAlertCategory.ADMIT_CARD to JobAlertCategory.ADMIT_CARD.searchQuery,
                    JobAlertCategory.RESULTS to JobAlertCategory.RESULTS.searchQuery,
                    JobAlertCategory.ANSWER_KEY to JobAlertCategory.ANSWER_KEY.searchQuery,
                    JobAlertCategory.EXAM_DATES to JobAlertCategory.EXAM_DATES.searchQuery
                )
            } else {
                listOf(category to category.searchQuery)
            }

            var gNewsCount = 0
            for ((cat, q) in queries) {
                runCatching {
                    val rssUrl = "https://news.google.com/rss/search?q=${URLEncoder.encode(q, "UTF-8")}&hl=en-IN&gl=IN&ceid=IN:en"
                    val xml = ReliableFeedHttp.downloadText(rssUrl)
                    parseFeedNotifications(xml, cat, "Job Portal Feed")
                }.onSuccess { list ->
                    val take = list.take(if (category == JobAlertCategory.ALL) 8 else 20)
                    if (take.isNotEmpty()) {
                        all.addAll(take)
                        gNewsCount += take.size
                    }
                }.onFailure { errors += "Jobs RSS: ${it.localizedMessage}" }
            }
            if (gNewsCount > 0) sourcesUsed += "Live Jobs RSS"

            // 5. Extra fallback query for Employment News / FreeJobAlert / SarkariResult
            if (all.size < 8) {
                runCatching {
                    val rssUrl = "https://news.google.com/rss/search?q=${URLEncoder.encode(EMPLOYMENT_NEWS_SEARCH, "UTF-8")}&hl=en-IN&gl=IN&ceid=IN:en"
                    val xml = ReliableFeedHttp.downloadText(rssUrl)
                    parseFeedNotifications(xml, category, "Employment News")
                }.onSuccess { list ->
                    if (list.isNotEmpty()) {
                        all.addAll(list.take(15))
                        sourcesUsed += "Employment News"
                    }
                }
            }

            val seen = mutableSetOf<String>()
            val deduped = all.filter { item ->
                seen.add(item.title.trim().lowercase(Locale.US).take(55))
            }

            if (deduped.isNotEmpty()) {
                JobAlertFetchResult.Success(
                    items = deduped,
                    sourceLabel = sourcesUsed.distinct().joinToString(" + "),
                    timestampLabel = nowLabel
                )
            } else {
                JobAlertFetchResult.Failed(
                    reason = errors.firstOrNull() ?: "Could not reach job notification feeds right now.",
                    timestampLabel = nowLabel
                )
            }
        }

    internal fun parseFeedNotifications(
        xml: String,
        defaultCategory: JobAlertCategory,
        defaultBoard: String
    ): List<JobNotificationItem> {
        val entries = ReliableFeedHttp.parseRssOrAtom(xml, maxItems = 25)
        val dateRegex = Regex("(\\d{1,2}[-/]\\d{1,2}[-/]20\\d{2}|\\d{1,2}\\s+[A-Za-z]{3,9}\\s+20\\d{2})")
        return entries.mapNotNull { entry ->
            val cleanTitle = entry.title.substringBeforeLast(" - ").trim()
            val lower = cleanTitle.lowercase(Locale.US)
            if (cleanTitle.length < 14) return@mapNotNull null
            val isNoise = listOf("privacy policy", "contact us", "login", "subscribe").any { lower.contains(it) }
            if (isNoise) return@mapNotNull null
            val dateFound = dateRegex.find(entry.description)?.value
                ?: dateRegex.find(cleanTitle)?.value
                ?: entry.pubDate.take(16).ifBlank { "Check notice" }
            val board = inferBoard(cleanTitle).let { if (it == "Govt Notification") defaultBoard else it }
            JobNotificationItem(
                id = "feed_${(entry.link.ifBlank { cleanTitle }).hashCode()}",
                title = cleanTitle,
                board = board,
                qualification = inferQualification(lower),
                lastDate = dateFound,
                category = inferCategory(lower, defaultCategory),
                url = entry.link.ifBlank { defaultCategory.url },
                isLiveFetched = true
            )
        }
    }

    internal fun parseHtmlNotifications(html: String, defaultCategory: JobAlertCategory): List<JobNotificationItem> {
        val found = mutableListOf<JobNotificationItem>()
        val seen = mutableSetOf<String>()
        val anchorRegex = Regex(
            pattern = "<a[^>]*href=[\"'](https?://(?:www\\.)?freejobalert\\.com/[^\"']+)[\"'][^>]*>(.*?)</a>",
            options = setOf(RegexOption.IGNORE_CASE, RegexOption.DOT_MATCHES_ALL)
        )
        val dateRegex = Regex("(\\d{1,2}[-/]\\d{1,2}[-/]20\\d{2}|\\d{1,2}\\s+[A-Za-z]{3,9}\\s+20\\d{2})")

        anchorRegex.findAll(html).forEach { m ->
            if (found.size >= 30) return@forEach
            val url = m.groupValues[1].trim()
            val text = ReliableFeedHttp.cleanText(m.groupValues[2])
            if (text.length < 18 || text.length > 140) return@forEach
            val lower = text.lowercase(Locale.US)
            val isNoise = listOf(
                "privacy policy", "contact us", "about us", "telegram", "whatsapp",
                "android app", "home", "terms", "disclaimer", "download mobile"
            ).any { lower.contains(it) }
            val isRelevant = listOf(
                "recruitment", "apply", "vacancy", "posts", "admit card", "result",
                "exam", "notification", "cet", "rssb", "rpsc", "rrb", "ssc", "ibps", "sbi", "upsc", "police", "teacher", "clerk", "officer", "2026", "2027"
            ).any { lower.contains(it) }
            if (isNoise || !isRelevant) return@forEach
            if (!seen.add(lower.take(55))) return@forEach

            val tail = html.substring(
                m.range.last.coerceAtMost(html.length),
                (m.range.last + 260).coerceAtMost(html.length)
            )
            val dateMatch = dateRegex.find(tail)?.value ?: dateRegex.find(text)?.value ?: "Check notice"

            found += JobNotificationItem(
                id = "fja_${url.hashCode()}",
                title = text,
                board = inferBoard(text),
                qualification = inferQualification(lower),
                lastDate = dateMatch,
                category = inferCategory(lower, defaultCategory),
                url = url,
                isLiveFetched = true
            )
        }
        return found
    }

    private fun inferQualification(lower: String): String = when {
        lower.contains("graduate") || lower.contains("degree") || lower.contains("b.tech") -> "Graduate / स्नातक"
        lower.contains("12th") || lower.contains("10+2") || lower.contains("inter") -> "10+2 / 12वीं"
        lower.contains("10th") || lower.contains("matric") -> "10th Pass / 10वीं"
        lower.contains("iti") || lower.contains("diploma") -> "ITI / Diploma"
        else -> "See notice / अधिसूचना देखें"
    }

    private fun inferCategory(lower: String, fallback: JobAlertCategory): JobAlertCategory = when {
        lower.contains("answer key") || lower.contains("objection") || lower.contains("response sheet") -> JobAlertCategory.ANSWER_KEY
        lower.contains("admit card") || lower.contains("hall ticket") || lower.contains("call letter") -> JobAlertCategory.ADMIT_CARD
        lower.contains("result") || lower.contains("merit list") || lower.contains("cut off") -> JobAlertCategory.RESULTS
        lower.contains("exam date") || lower.contains("exam calendar") || lower.contains("syllabus") || lower.contains("schedule") -> JobAlertCategory.EXAM_DATES
        lower.contains("rajasthan") || lower.contains("rssb") || lower.contains("rpsc") || lower.contains("rsmssb") -> JobAlertCategory.RAJASTHAN
        lower.contains("rrb") || lower.contains("railway") || lower.contains("ibps") || lower.contains("sbi") || lower.contains("bank") -> JobAlertCategory.BANK_RAIL
        else -> if (fallback == JobAlertCategory.ALL) JobAlertCategory.LATEST else fallback
    }

    private fun inferBoard(title: String): String = when {
        title.contains("RSSB", true) || title.contains("RSMSSB", true) -> "RSSB Rajasthan"
        title.contains("RPSC", true) -> "RPSC Rajasthan"
        title.contains("RRB", true) || title.contains("Railway", true) -> "Railway (RRB)"
        title.contains("SSC", true) -> "SSC"
        title.contains("IBPS", true) -> "IBPS"
        title.contains("SBI", true) -> "SBI"
        title.contains("UPSC", true) -> "UPSC"
        title.contains("VMOU", true) -> "VMOU Kota"
        title.contains("Police", true) -> "Police Recruitment"
        title.contains("Navy", true) || title.contains("Army", true) || title.contains("Air Force", true) -> "Defence"
        else -> "Govt Notification"
    }
}
