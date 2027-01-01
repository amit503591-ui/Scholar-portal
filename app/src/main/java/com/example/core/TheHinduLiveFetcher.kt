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

enum class HinduSection(val labelEn: String, val labelHi: String, val rssUrl: String) {
    ALL("All Sections", "सभी खंड", ""),
    NATIONAL("National", "राष्ट्रीय", "https://www.thehindu.com/news/national/feeder/default.rss"),
    STATES("States", "राज्य / राजस्थान", "https://www.thehindu.com/news/national/other-states/feeder/default.rss"),
    INTERNATIONAL("International", "अंतर्राष्ट्रीय", "https://www.thehindu.com/news/international/feeder/default.rss"),
    BUSINESS("Business", "अर्थव्यवस्था", "https://www.thehindu.com/business/feeder/default.rss"),
    SPORT("Sports", "खेल", "https://www.thehindu.com/sport/feeder/default.rss"),
    SCITECH("Sci-Tech", "विज्ञान-तकनीक", "https://www.thehindu.com/sci-tech/feeder/default.rss"),
    EDITORIAL("Editorial", "संपादकीय", "https://www.thehindu.com/opinion/editorial/feeder/default.rss")
}

data class TheHinduArticle(
    val id: String,
    val title: String,
    val summary: String,
    val section: HinduSection,
    val dateLabel: String,
    val url: String
)

sealed class TheHinduFetchResult {
    data class Success(
        val articles: List<TheHinduArticle>,
        val sectionsLoaded: Int,
        val timestampLabel: String
    ) : TheHinduFetchResult()

    data class Failed(
        val reason: String,
        val timestampLabel: String
    ) : TheHinduFetchResult()
}

object TheHinduLiveFetcher {
    private const val USER_AGENT =
        "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0 Mobile Safari/537.36"

    suspend fun fetchSectionOrAll(section: HinduSection = HinduSection.ALL): TheHinduFetchResult =
        withContext(Dispatchers.IO) {
            val nowLabel = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.US).format(Date())
            val targets = if (section == HinduSection.ALL) {
                HinduSection.entries.filter { it != HinduSection.ALL }
            } else {
                listOf(section)
            }

            val collected = mutableListOf<TheHinduArticle>()
            var loadedSections = 0
            var lastErr: String? = null

            for (sec in targets) {
                runCatching {
                    val xml = downloadText(sec.rssUrl)
                    parseSectionRss(xml, sec)
                }.onSuccess { list ->
                    if (list.isNotEmpty()) {
                        collected.addAll(list.take(if (section == HinduSection.ALL) 8 else 20))
                        loadedSections++
                    }
                }.onFailure { lastErr = it.localizedMessage }
            }

            val seen = mutableSetOf<String>()
            val deduped = collected.filter { art ->
                seen.add(art.title.trim().lowercase(Locale.US).take(60))
            }

            if (deduped.isNotEmpty()) {
                TheHinduFetchResult.Success(
                    articles = deduped,
                    sectionsLoaded = loadedSections,
                    timestampLabel = nowLabel
                )
            } else {
                TheHinduFetchResult.Failed(
                    reason = lastErr ?: "Unable to reach The Hindu RSS feeds (offline or blocked).",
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
            setRequestProperty("Accept", "application/rss+xml,application/xml,text/xml,*/*")
        }
        return try {
            val code = conn.responseCode
            if (code !in 200..299) error("HTTP $code")
            conn.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
        } finally {
            conn.disconnect()
        }
    }

    internal fun parseSectionRss(xml: String, section: HinduSection): List<TheHinduArticle> {
        val list = mutableListOf<TheHinduArticle>()
        val factory = XmlPullParserFactory.newInstance().apply { isNamespaceAware = false }
        val parser = factory.newPullParser().apply { setInput(StringReader(xml)) }

        var inItem = false
        var title = ""
        var link = ""
        var desc = ""
        var pubDate = ""
        var event = parser.eventType

        while (event != XmlPullParser.END_DOCUMENT && list.size < 25) {
            when (event) {
                XmlPullParser.START_TAG -> when (parser.name.lowercase(Locale.US)) {
                    "item" -> {
                        inItem = true; title = ""; link = ""; desc = ""; pubDate = ""
                    }
                    "title" -> if (inItem) title = cleanText(runCatching { parser.nextText() }.getOrDefault(""))
                    "link" -> if (inItem) link = runCatching { parser.nextText() }.getOrDefault("").trim()
                    "description" -> if (inItem) desc = cleanText(runCatching { parser.nextText() }.getOrDefault(""))
                    "pubdate" -> if (inItem) pubDate = runCatching { parser.nextText() }.getOrDefault("").take(16).trim()
                }
                XmlPullParser.END_TAG -> if (parser.name.equals("item", ignoreCase = true) && inItem) {
                    if (title.length >= 12) {
                        list += TheHinduArticle(
                            id = "th_${section.name}_${(link.ifBlank { title }).hashCode()}",
                            title = title,
                            summary = desc.take(260).ifBlank { "Tap 'Open Article' to read full story on The Hindu." },
                            section = section,
                            dateLabel = pubDate.ifBlank { "Latest" },
                            url = link.ifBlank { "https://www.thehindu.com/" }
                        )
                    }
                    inItem = false
                }
            }
            event = parser.next()
        }
        return list
    }

    private fun cleanText(raw: String): String =
        raw.replace(Regex("<[^>]+>"), " ")
            .replace("&amp;", "&")
            .replace("&nbsp;", " ")
            .replace("&quot;", "\"")
            .replace("&#39;", "'")
            .replace("&rsquo;", "’")
            .replace("&lsquo;", "‘")
            .replace("&ndash;", "–")
            .replace("&mdash;", "—")
            .replace(Regex("\\s+"), " ")
            .trim()
}
