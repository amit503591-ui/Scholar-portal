package com.example.core

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class JobAlertCategory(val labelEn: String, val labelHi: String, val url: String) {
    ALL("All Alerts", "सभी अलर्ट", "https://www.freejobalert.com/"),
    LATEST("Latest Jobs", "नई भर्तियाँ", "https://www.freejobalert.com/latest-notifications/"),
    RAJASTHAN("Rajasthan Jobs", "राजस्थान भर्ती", "https://www.freejobalert.com/rajasthan-government-jobs/"),
    ADMIT_CARD("Admit Card", "प्रवेश पत्र", "https://www.freejobalert.com/admit-card/"),
    RESULTS("Results", "परिणाम", "https://www.freejobalert.com/results/"),
    BANK_RAIL("Bank / Railway", "बैंक / रेलवे", "https://www.freejobalert.com/railway-jobs/")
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
    private const val USER_AGENT =
        "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0 Mobile Safari/537.36"

    suspend fun fetchNotifications(category: JobAlertCategory = JobAlertCategory.ALL): JobAlertFetchResult =
        withContext(Dispatchers.IO) {
            val nowLabel = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.US).format(Date())
            val urls = if (category == JobAlertCategory.ALL) {
                listOf(
                    JobAlertCategory.LATEST to JobAlertCategory.LATEST.url,
                    JobAlertCategory.RAJASTHAN to JobAlertCategory.RAJASTHAN.url,
                    JobAlertCategory.ADMIT_CARD to JobAlertCategory.ADMIT_CARD.url,
                    JobAlertCategory.RESULTS to JobAlertCategory.RESULTS.url
                )
            } else {
                listOf(category to category.url)
            }

            val all = mutableListOf<JobNotificationItem>()
            var lastErr: String? = null

            for ((cat, targetUrl) in urls) {
                runCatching {
                    val html = downloadText(targetUrl)
                    parseHtmlNotifications(html, cat)
                }.onSuccess { list ->
                    all.addAll(list.take(if (category == JobAlertCategory.ALL) 10 else 25))
                }.onFailure { lastErr = it.localizedMessage }
            }

            val seen = mutableSetOf<String>()
            val deduped = all.filter { item ->
                seen.add(item.title.trim().lowercase(Locale.US).take(55))
            }

            if (deduped.isNotEmpty()) {
                JobAlertFetchResult.Success(
                    items = deduped,
                    sourceLabel = "freejobalert.com",
                    timestampLabel = nowLabel
                )
            } else {
                JobAlertFetchResult.Failed(
                    reason = lastErr ?: "Could not reach freejobalert.com right now.",
                    timestampLabel = nowLabel
                )
            }
        }

    private fun downloadText(urlStr: String): String {
        val conn = (URL(urlStr).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 10_000
            readTimeout = 10_000
            instanceFollowRedirects = true
            setRequestProperty("User-Agent", USER_AGENT)
            setRequestProperty("Accept", "text/html,application/xhtml+xml,*/*;q=0.8")
        }
        return try {
            val code = conn.responseCode
            if (code !in 200..299) error("HTTP $code")
            conn.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
        } finally {
            conn.disconnect()
        }
    }

    internal fun parseHtmlNotifications(html: String, defaultCategory: JobAlertCategory): List<JobNotificationItem> {
        val found = mutableListOf<JobNotificationItem>()
        val seen = mutableSetOf<String>()
        val anchorRegex = Regex(
            pattern = "<a[^>]*href=\"(https?://(?:www\\.)?freejobalert\\.com/[^\"]+)\"[^>]*>(.*?)</a>",
            options = setOf(RegexOption.IGNORE_CASE, RegexOption.DOT_MATCHES_ALL)
        )
        val dateRegex = Regex("(\\d{1,2}[-/]\\d{1,2}[-/]20\\d{2}|\\d{1,2}\\s+[A-Za-z]{3,9}\\s+20\\d{2})")

        anchorRegex.findAll(html).forEach { m ->
            if (found.size >= 30) return@forEach
            val url = m.groupValues[1].trim()
            val text = cleanText(m.groupValues[2])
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
            val inferredCat = inferCategory(lower, defaultCategory)
            val board = inferBoard(text)

            found += JobNotificationItem(
                id = "fja_${url.hashCode()}",
                title = text,
                board = board,
                qualification = if (lower.contains("graduate") || lower.contains("degree")) "Graduate"
                    else if (lower.contains("12th") || lower.contains("10+2")) "10+2"
                    else if (lower.contains("10th")) "10th Pass"
                    else "See notice",
                lastDate = dateMatch,
                category = inferredCat,
                url = url,
                isLiveFetched = true
            )
        }
        return found
    }

    private fun inferCategory(lower: String, fallback: JobAlertCategory): JobAlertCategory = when {
        lower.contains("admit card") || lower.contains("hall ticket") || lower.contains("call letter") -> JobAlertCategory.ADMIT_CARD
        lower.contains("result") || lower.contains("merit list") || lower.contains("cut off") -> JobAlertCategory.RESULTS
        lower.contains("rajasthan") || lower.contains("rssb") || lower.contains("rpsc") || lower.contains("rsmssb") -> JobAlertCategory.RAJASTHAN
        lower.contains("rrb") || lower.contains("railway") || lower.contains("ibps") || lower.contains("sbi") || lower.contains("bank") -> JobAlertCategory.BANK_RAIL
        else -> if (fallback == JobAlertCategory.ALL) JobAlertCategory.LATEST else fallback
    }

    private fun inferBoard(title: String): String = when {
        title.contains("RSSB", true) || title.contains("RSMSSB", true) -> "RSSB Rajasthan"
        title.contains("RPSC", true) -> "RPSC"
        title.contains("RRB", true) -> "Railway (RRB)"
        title.contains("SSC", true) -> "SSC"
        title.contains("IBPS", true) -> "IBPS"
        title.contains("SBI", true) -> "SBI"
        title.contains("UPSC", true) -> "UPSC"
        title.contains("VMOU", true) -> "VMOU Kota"
        title.contains("Police", true) -> "Police Recruitment"
        else -> "Govt Notification"
    }

    private fun cleanText(raw: String): String =
        raw.replace(Regex("<[^>]+>"), " ")
            .replace("&amp;", "&")
            .replace("&nbsp;", " ")
            .replace("&#39;", "'")
            .replace("&quot;", "\"")
            .replace(Regex("\\s+"), " ")
            .trim()
}
