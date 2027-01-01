package com.example.core

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.xmlpull.v1.XmlPullParser
import org.xmlpull.v1.XmlPullParserFactory
import java.io.StringReader
import java.net.URLEncoder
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

    suspend fun fetchLatest(): LiveCaFetchResult = withContext(Dispatchers.IO) {
        val nowLabel = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.US).format(Date())
        val collected = mutableListOf<LiveCaArticle>()
        val activeSources = mutableListOf<String>()
        var lastErr: String? = null

        // 1. Primary: Fetch BankersAdda Current Affairs HTML page
        runCatching {
            val html = ReliableFeedHttp.downloadText(SOURCE_PAGE_URL)
            parseHtmlArticles(html)
        }.onSuccess { list ->
            if (list.isNotEmpty()) {
                collected.addAll(list)
                activeSources += "BankersAdda Web"
            }
        }.onFailure { lastErr = it.localizedMessage }

        // 2. Fallback: BankersAdda RSS feed
        if (collected.isEmpty()) {
            runCatching {
                val xml = ReliableFeedHttp.downloadText(RSS_FEED_URL)
                parseRssArticles(xml)
            }.onSuccess { list ->
                if (list.isNotEmpty()) {
                    collected.addAll(list)
                    activeSources += "BankersAdda RSS"
                }
            }.onFailure { if (lastErr == null) lastErr = it.localizedMessage }
        }

        // 3. Multi-source live fallback: PIB India + Indian Express + Google News Current Affairs RSS
        val fallbacks = listOf(
            "PIB India" to "https://www.pib.gov.in/RssMain.aspx?ModId=6&Lang=1&Regid=3",
            "The Hindu" to "https://www.thehindu.com/news/national/feeder/default.rss",
            "Current Affairs RSS" to "https://news.google.com/rss/search?q=${URLEncoder.encode("site:bankersadda.com OR current affairs India UPSC SSC banking", "UTF-8")}&hl=en-IN&gl=IN&ceid=IN:en"
        )
        for ((label, url) in fallbacks) {
            if (collected.size >= 30) break
            runCatching {
                val xml = ReliableFeedHttp.downloadText(url)
                ReliableFeedHttp.parseRssOrAtom(xml, maxItems = 12).map { entry ->
                    LiveCaArticle(
                        id = "live_${label.hashCode()}_${(entry.link.ifBlank { entry.title }).hashCode()}",
                        title = entry.title.substringBeforeLast(" - ").trim(),
                        summary = entry.description.take(220).ifBlank { "Tap 'Open Source' to read full update from $label." },
                        dateLabel = entry.pubDate.take(16).ifBlank { "Latest" },
                        url = entry.link.ifBlank { SOURCE_PAGE_URL },
                        category = label
                    )
                }
            }.onSuccess { list ->
                if (list.isNotEmpty()) {
                    collected.addAll(list)
                    activeSources += label
                }
            }.onFailure { if (lastErr == null) lastErr = it.localizedMessage }
        }

        val seen = mutableSetOf<String>()
        val deduped = collected.filter { seen.add(it.title.trim().lowercase(Locale.US).take(55)) }.take(40)

        if (deduped.isNotEmpty()) {
            LiveCaFetchResult.Success(
                articles = deduped,
                sourceLabel = "Live • ${activeSources.distinct().joinToString(" + ")}",
                timestampLabel = nowLabel
            )
        } else {
            LiveCaFetchResult.Failed(
                reason = lastErr ?: "No articles parsed (offline or sources temporarily unreachable)",
                timestampLabel = nowLabel
            )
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
