package com.example.core

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.xmlpull.v1.XmlPullParser
import org.xmlpull.v1.XmlPullParserFactory
import java.io.StringReader
import java.net.HttpURLConnection
import java.net.URL
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

sealed class LiveCaFetchResult {
    data class Success(
        val articles: List<LiveCaArticle>,
        val sourceLabel: String,
        val timestampLabel: String
    ) : LiveCaFetchResult()

    data class Failed(
        val reason: String,
        val timestampLabel: String
    ) : LiveCaFetchResult()
}

object BankersAddaLiveFetcher {
    const val SOURCE_PAGE_URL = "https://www.bankersadda.com/current-affairs/"
    private const val RSS_FEED_URL = "https://www.bankersadda.com/current-affairs/feed/"
    private const val USER_AGENT = "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0 Mobile Safari/537.36"

    suspend fun fetchLatest(): LiveCaFetchResult = withContext(Dispatchers.IO) {
        val nowLabel = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.US).format(Date())

        // 1. Primary: Fetch the requested BankersAdda Current Affairs HTML page
        val htmlResult = runCatching {
            val html = downloadText(SOURCE_PAGE_URL)
            parseHtmlArticles(html)
        }.getOrNull().orEmpty()

        if (htmlResult.isNotEmpty()) {
            return@withContext LiveCaFetchResult.Success(
                articles = htmlResult,
                sourceLabel = "Live • bankersadda.com/current-affairs",
                timestampLabel = nowLabel
            )
        }

        // 2. Fallback: Fetch BankersAdda Current Affairs structured RSS feed
        val rssResult = runCatching {
            val xml = downloadText(RSS_FEED_URL)
            parseRssArticles(xml)
        }
        val rssItems = rssResult.getOrNull().orEmpty()
        if (rssItems.isNotEmpty()) {
            return@withContext LiveCaFetchResult.Success(
                articles = rssItems,
                sourceLabel = "Live RSS • bankersadda.com/current-affairs",
                timestampLabel = nowLabel
            )
        }

        val err = rssResult.exceptionOrNull()?.localizedMessage ?: "No articles parsed (site may be temporarily unreachable offline)"
        LiveCaFetchResult.Failed(reason = err, timestampLabel = nowLabel)
    }

    private fun downloadText(urlStr: String): String {
        val conn = (URL(urlStr).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 12_000
            readTimeout = 12_000
            instanceFollowRedirects = true
            setRequestProperty("User-Agent", USER_AGENT)
            setRequestProperty("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8")
        }
        return try {
            val code = conn.responseCode
            if (code !in 200..299) error("HTTP $code from source")
            conn.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
        } finally {
            conn.disconnect()
        }
    }

    internal fun parseHtmlArticles(html: String): List<LiveCaArticle> {
        val found = mutableListOf<LiveCaArticle>()
        val seenTitles = mutableSetOf<String>()

        // Extract article cards: headings containing anchor links to bankersadda.com articles
        val headingLinkRegex = Regex(
            pattern = "<h[2-4][^>]*>\\s*<a[^>]*href=\"(https?://www\\.bankersadda\\.com/[^\"]+)\"[^>]*>(.*?)</a>",
            options = setOf(RegexOption.IGNORE_CASE, RegexOption.DOT_MATCHES_ALL)
        )
        val dateNearRegex = Regex("(\\d{1,2}(?:st|nd|rd|th)?\\s+[A-Za-z]{3,9}\\s+20\\d{2}|[A-Za-z]{3,9}\\s+\\d{1,2},?\\s+20\\d{2})")
        val paraRegex = Regex("<p[^>]*>(.*?)</p>", setOf(RegexOption.IGNORE_CASE, RegexOption.DOT_MATCHES_ALL))

        headingLinkRegex.findAll(html).forEach { match ->
            if (found.size >= 30) return@forEach
            val url = match.groupValues[1].trim()
            val rawTitle = stripTags(match.groupValues[2]).trim()
            if (rawTitle.length < 18) return@forEach
            val lower = rawTitle.lowercase(Locale.US)
            if (lower.contains("mahapack") || lower.contains("test prime") || lower.contains("app download") ||
                lower.contains("login") || lower.contains("privacy policy")
            ) return@forEach
            if (!seenTitles.add(lower)) return@forEach

            val tailWindow = html.substring(
                match.range.last.coerceAtMost(html.length),
                (match.range.last + 700).coerceAtMost(html.length)
            )
            val snippet = paraRegex.find(tailWindow)?.groupValues?.get(1)?.let { stripTags(it) }
                ?.take(220)
                .orEmpty()
            val dateMatch = dateNearRegex.find(tailWindow)?.value ?: dateNearRegex.find(rawTitle)?.value ?: "Latest"

            found += LiveCaArticle(
                id = "ba_${url.hashCode()}",
                title = rawTitle,
                summary = snippet.ifBlank { "Tap 'Open Source' to read full update on BankersAdda Current Affairs." },
                dateLabel = dateMatch,
                url = url,
                category = inferCategory(rawTitle)
            )
        }
        return found
    }

    internal fun parseRssArticles(xml: String): List<LiveCaArticle> {
        val articles = mutableListOf<LiveCaArticle>()
        val factory = XmlPullParserFactory.newInstance().apply { isNamespaceAware = false }
        val parser = factory.newPullParser().apply { setInput(StringReader(xml)) }

        var inItem = false
        var title = ""
        var link = ""
        var desc = ""
        var pubDate = ""
        var category = ""

        var event = parser.eventType
        while (event != XmlPullParser.END_DOCUMENT && articles.size < 30) {
            when (event) {
                XmlPullParser.START_TAG -> {
                    when (parser.name.lowercase(Locale.US)) {
                        "item" -> {
                            inItem = true
                            title = ""
                            link = ""
                            desc = ""
                            pubDate = ""
                            category = ""
                        }
                        "title" -> if (inItem) title = stripTags(runCatching { parser.nextText() }.getOrDefault(""))
                        "link" -> if (inItem) link = runCatching { parser.nextText() }.getOrDefault("").trim()
                        "description" -> if (inItem) desc = stripTags(runCatching { parser.nextText() }.getOrDefault(""))
                        "pubdate" -> if (inItem) pubDate = runCatching { parser.nextText() }.getOrDefault("").take(16).trim()
                        "category" -> if (inItem && category.isBlank()) category = stripTags(runCatching { parser.nextText() }.getOrDefault(""))
                    }
                }
                XmlPullParser.END_TAG -> {
                    if (parser.name.equals("item", ignoreCase = true) && inItem) {
                        if (title.isNotBlank() && !title.lowercase(Locale.US).contains("mahapack")) {
                            articles += LiveCaArticle(
                                id = "ba_rss_${(link.ifBlank { title }).hashCode()}",
                                title = title.trim(),
                                summary = desc.take(240).ifBlank { "Current affairs digest update." },
                                dateLabel = pubDate.ifBlank { "Latest" },
                                url = link.ifBlank { SOURCE_PAGE_URL },
                                category = category.ifBlank { inferCategory(title) }
                            )
                        }
                        inItem = false
                    }
                }
            }
            event = parser.next()
        }
        return articles
    }

    private fun inferCategory(title: String): String {
        val t = title.lowercase(Locale.US)
        return when {
            t.contains("rbi") || t.contains("bank") || t.contains("gst") || t.contains("gdp") || t.contains("upi") -> "Banking & Economy"
            t.contains("award") || t.contains("prize") || t.contains("honour") -> "Awards"
            t.contains("appoint") || t.contains("ceo") || t.contains("chairman") || t.contains("elected") -> "Appointments"
            t.contains("missile") || t.contains("navy") || t.contains("army") || t.contains("exercise") || t.contains("drdo") -> "Defence"
            t.contains("isro") || t.contains("satellite") || t.contains("ai ") || t.contains("space") -> "Sci-Tech"
            t.contains("cup") || t.contains("chess") || t.contains("hockey") || t.contains("cricket") || t.contains("medal") -> "Sports"
            t.contains("day") || t.contains("theme") -> "Important Days"
            t.contains("quiz") || t.contains("mcq") -> "Daily Quiz"
            t.contains("summit") || t.contains("mou") || t.contains("index") || t.contains("rank") -> "Summits & Ranks"
            else -> "Current Affairs"
        }
    }

    private fun stripTags(raw: String): String = raw
        .replace(Regex("<[^>]+>"), " ")
        .replace("&amp;", "&")
        .replace("&nbsp;", " ")
        .replace("&#8211;", "–")
        .replace("&#8212;", "—")
        .replace("&#8217;", "'")
        .replace("&#8216;", "'")
        .replace("&#8220;", "\"")
        .replace("&#8221;", "\"")
        .replace("&quot;", "\"")
        .replace("&#038;", "&")
        .replace(Regex("\\s+"), " ")
        .trim()
}
