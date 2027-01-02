package com.example.core

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.URLEncoder
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class JobAlertCategory(val labelEn: String, val labelHi: String, val url: String, val searchQuery: String) {
    ALL("All Alerts", "सभी अलर्ट", "https://www.freejobalert.com/", "RSSB OR RPSC OR SSC OR RRB OR IBPS recruitment notification result admit card 2026 2027"),
    LATEST("Latest Jobs", "नई भर्तियाँ", "https://www.freejobalert.com/latest-notifications/", "India govt job vacancy recruitment notification apply online 2026 2027"),
    RAJASTHAN("Rajasthan Jobs", "राजस्थान भर्ती", "https://www.freejobalert.com/rajasthan-government-jobs/", "Rajasthan RSSB RPSC CET recruitment vacancy notification 2026 2027"),
    ADMIT_CARD("Admit Card", "प्रवेश पत्र", "https://www.freejobalert.com/admit-card/", "admit card hall ticket RSSB RPSC SSC RRB IBPS exam 2026 2027"),
    RESULTS("Results", "परिणाम", "https://www.freejobalert.com/results/", "exam result merit list cut off RSSB RPSC SSC RRB IBPS 2026 2027"),
    ANSWER_KEY("Answer Keys", "उत्तर कुंजी", "https://www.freejobalert.com/answer-keys/", "answer key objection RSSB RPSC SSC RRB NTPC exam 2026 2027"),
    EXAM_DATES("Exam Dates", "परीक्षा तिथि", "https://www.freejobalert.com/exam-dates/", "exam date calendar schedule RSSB RPSC SSC RRB NTPC 2026 2027"),
    BANK_RAIL("Bank / Railway", "बैंक / रेलवे", "https://www.freejobalert.com/railway-jobs/", "RRB railway IBPS SBI bank recruitment notification 2026 2027")
}

data class OfficialJobPortal(
    val id: String,
    val name: String,
    val nameHi: String,
    val tag: String,
    val url: String
)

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

data class DirectWebSearchDigest(
    val summaryText: String,
    val sourceLabel: String,
    val items: List<JobNotificationItem>
)

object FreeJobAlertFetcher {
    private const val FEED_TIMEOUT_MS = 7_500

    /**
     * Verified official Indian & Rajasthan recruitment portals — always accessible
     * directly in the browser without depending on third-party scrapers or Firebase.
     */
    val officialPortals: List<OfficialJobPortal> = listOf(
        OfficialJobPortal("rssb", "RSSB Rajasthan", "राजस्थान कर्मचारी चयन बोर्ड", "CET / LDC", "https://rssb.rajasthan.gov.in/advertisements"),
        OfficialJobPortal("rpsc", "RPSC Ajmer", "राजस्थान लोक सेवा आयोग", "RAS / SI / 1st–2nd Gr", "https://rpsc.rajasthan.gov.in/advertisements"),
        OfficialJobPortal("ssc", "SSC Official", "कर्मचारी चयन आयोग", "CGL / CHSL / GD", "https://ssc.gov.in/"),
        OfficialJobPortal("rrb", "RRB Railways", "रेलवे भर्ती बोर्ड", "NTPC / Group D", "https://www.rrbcdg.gov.in/"),
        OfficialJobPortal("ibps", "IBPS Banking", "बैंकिंग कार्मिक चयन", "PO / Clerk / RRB", "https://www.ibps.in/"),
        OfficialJobPortal("sbi", "SBI Careers", "भारतीय स्टेट बैंक", "PO / Clerk", "https://sbi.co.in/web/careers"),
        OfficialJobPortal("upsc", "UPSC Official", "संघ लोक सेवा आयोग", "CSE / CDS / NDA", "https://upsc.gov.in/"),
        OfficialJobPortal("emp", "Employment News", "रोज़गार समाचार (सरकारी)", "All India", "https://employmentnews.gov.in/"),
        OfficialJobPortal("sarkari", "SarkariResult", "सरकारी रिज़ल्ट पोर्टल", "Jobs / Admit / Key", "https://www.sarkariresult.com/"),
        OfficialJobPortal("fja", "FreeJobAlert", "फ्री जॉब अलर्ट पोर्टल", "All States", "https://www.freejobalert.com/")
    )

    suspend fun fetchNotifications(category: JobAlertCategory = JobAlertCategory.ALL): JobAlertFetchResult =
        withContext(Dispatchers.IO) {
            val nowLabel = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.US).format(Date())
            val all = mutableListOf<JobNotificationItem>()
            val sourcesUsed = mutableListOf<String>()
            val errors = mutableListOf<String>()

            // 1. Primary (fast, reliable, no Cloudflare block): Google News India RSS
            val queries = if (category == JobAlertCategory.ALL) {
                listOf(
                    JobAlertCategory.LATEST to JobAlertCategory.LATEST.searchQuery,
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
                    val xml = ReliableFeedHttp.downloadText(rssUrl, timeoutMs = FEED_TIMEOUT_MS)
                    parseFeedNotifications(xml, cat, "Google News Jobs")
                }.onSuccess { list ->
                    val take = list.take(if (category == JobAlertCategory.ALL) 7 else 20)
                    if (take.isNotEmpty()) {
                        all.addAll(take)
                        gNewsCount += take.size
                    }
                }.onFailure { errors += "Google News RSS: ${it.localizedMessage}" }
            }
            if (gNewsCount > 0) sourcesUsed += "Google News RSS"

            // 2. Secondary independent live source: Bing News RSS (works even if Google News is throttled)
            if (all.size < 12) {
                runCatching {
                    val bq = category.searchQuery
                    val bingUrl = "https://www.bing.com/news/search?q=${URLEncoder.encode(bq, "UTF-8")}&format=rss"
                    val xml = ReliableFeedHttp.downloadText(bingUrl, timeoutMs = FEED_TIMEOUT_MS)
                    parseFeedNotifications(xml, category, "Bing News Jobs")
                }.onSuccess { list ->
                    if (list.isNotEmpty()) {
                        all.addAll(list.take(15))
                        sourcesUsed += "Bing News RSS"
                    }
                }.onFailure { errors += "Bing News RSS: ${it.localizedMessage}" }
            }

            // 3. Tertiary official education/exam feeds (Jagran Josh + FreeJobAlert RSS)
            if (all.size < 16) {
                listOf(
                    "Jagran Josh Jobs" to "https://www.jagranjosh.com/rss/josh/government-jobs.xml",
                    "FreeJobAlert RSS" to "https://www.freejobalert.com/feed/"
                ).forEach { (label, feedUrl) ->
                    runCatching {
                        val xml = ReliableFeedHttp.downloadText(feedUrl, timeoutMs = FEED_TIMEOUT_MS)
                        parseFeedNotifications(xml, category, label)
                    }.onSuccess { list ->
                        if (list.isNotEmpty()) {
                            all.addAll(list.take(10))
                            sourcesUsed += label
                        }
                    }.onFailure { errors += "$label: ${it.localizedMessage}" }
                }
            }

            // 4. Last fallback: Direct Employment News / Official board Google News query
            if (all.isEmpty()) {
                runCatching {
                    val fallbackQ = "site:gov.in OR site:nic.in OR site:jagranjosh.com OR site:indianexpress.com govt job result admit card 2026 2027"
                    val rssUrl = "https://news.google.com/rss/search?q=${URLEncoder.encode(fallbackQ, "UTF-8")}&hl=en-IN&gl=IN&ceid=IN:en"
                    val xml = ReliableFeedHttp.downloadText(rssUrl, timeoutMs = FEED_TIMEOUT_MS)
                    parseFeedNotifications(xml, category, "Official Exam Feed")
                }.onSuccess { list ->
                    if (list.isNotEmpty()) {
                        all.addAll(list.take(15))
                        sourcesUsed += "Official Exam Feed"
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
                    reason = "Live job feeds unreachable right now. Use the verified official portal buttons below or check internet connection.",
                    timestampLabel = nowLabel
                )
            }
        }

    /**
     * Direct HTTP live search across Google News RSS + Bing News RSS — completely independent
     * of Firebase AI Logic / App Check so Job Alerts search ALWAYS works reliably!
     */
    suspend fun fetchLiveSearchDigest(
        category: JobAlertCategory,
        customQuery: String
    ): DirectWebSearchDigest? = withContext(Dispatchers.IO) {
        val q = customQuery.trim().ifBlank { category.searchQuery }
        val collected = mutableListOf<JobNotificationItem>()
        val used = mutableListOf<String>()

        // Google News RSS search
        runCatching {
            val rssUrl = "https://news.google.com/rss/search?q=${URLEncoder.encode("$q India exam", "UTF-8")}&hl=en-IN&gl=IN&ceid=IN:en"
            val xml = ReliableFeedHttp.downloadText(rssUrl, timeoutMs = FEED_TIMEOUT_MS)
            parseFeedNotifications(xml, category, "Google News")
        }.onSuccess { list ->
            if (list.isNotEmpty()) {
                collected.addAll(list.take(10))
                used += "Google News RSS"
            }
        }

        // Bing News RSS search
        runCatching {
            val bingUrl = "https://www.bing.com/news/search?q=${URLEncoder.encode("$q exam india", "UTF-8")}&format=rss"
            val xml = ReliableFeedHttp.downloadText(bingUrl, timeoutMs = FEED_TIMEOUT_MS)
            parseFeedNotifications(xml, category, "Bing News")
        }.onSuccess { list ->
            if (list.isNotEmpty()) {
                collected.addAll(list.take(8))
                used += "Bing News RSS"
            }
        }

        val seen = mutableSetOf<String>()
        val deduped = collected.filter { seen.add(it.title.trim().lowercase(Locale.US).take(55)) }.take(12)
        if (deduped.isEmpty()) return@withContext null

        val summary = buildString {
            append("Live verified exam updates (${used.joinToString(" + ")}):\n")
            deduped.take(8).forEach { item ->
                append("• [${item.board}] ${item.title} (${item.lastDate})\n")
            }
        }.trim()

        DirectWebSearchDigest(
            summaryText = summary,
            sourceLabel = used.joinToString(" + "),
            items = deduped
        )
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
