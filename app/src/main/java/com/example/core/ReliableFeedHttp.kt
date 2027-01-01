package com.example.core

import org.xmlpull.v1.XmlPullParser
import org.xmlpull.v1.XmlPullParserFactory
import java.io.InputStream
import java.io.StringReader
import java.net.HttpURLConnection
import java.net.URL
import java.util.Locale
import java.util.zip.GZIPInputStream

data class GenericFeedEntry(
    val title: String,
    val link: String,
    val description: String,
    val pubDate: String
)

/**
 * Robust HTTP + RSS/Atom fetcher supporting manual cross-protocol redirects,
 * gzip decompression, and browser-like headers for reliable live news & job feeds.
 */
object ReliableFeedHttp {
    private const val USER_AGENT =
        "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/128.0.0.0 Mobile Safari/537.36"

    fun downloadText(
        urlStr: String,
        accept: String = "application/rss+xml,application/atom+xml,application/xml,text/xml,text/html,*/*;q=0.8",
        timeoutMs: Int = 11_000,
        maxRedirects: Int = 4
    ): String {
        var currentUrl = urlStr
        var redirects = 0
        while (redirects <= maxRedirects) {
            val conn = (URL(currentUrl).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = timeoutMs
                readTimeout = timeoutMs
                instanceFollowRedirects = false
                setRequestProperty("User-Agent", USER_AGENT)
                setRequestProperty("Accept", accept)
                setRequestProperty("Accept-Language", "en-IN,en;q=0.9,hi;q=0.8")
                setRequestProperty("Accept-Encoding", "gzip")
                setRequestProperty("Cache-Control", "no-cache")
            }
            try {
                val code = conn.responseCode
                if (code in listOf(301, 302, 303, 307, 308)) {
                    val loc = conn.getHeaderField("Location")?.trim().orEmpty()
                    if (loc.isEmpty()) error("HTTP $code redirect without Location")
                    currentUrl = URL(URL(currentUrl), loc).toString()
                    redirects++
                    continue
                }
                if (code !in 200..299) error("HTTP $code")
                val rawStream: InputStream = conn.inputStream
                val decodedStream = if (conn.contentEncoding.equals("gzip", ignoreCase = true)) {
                    GZIPInputStream(rawStream)
                } else rawStream
                return decodedStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
            } finally {
                conn.disconnect()
            }
        }
        error("Too many redirects")
    }

    fun parseRssOrAtom(xml: String, maxItems: Int = 25): List<GenericFeedEntry> {
        val entries = mutableListOf<GenericFeedEntry>()
        val trimmed = xml.trimStart('\uFEFF', ' ', '\n', '\r', '\t')
        if (trimmed.isEmpty()) return emptyList()
        runCatching {
            val factory = XmlPullParserFactory.newInstance().apply { isNamespaceAware = false }
            val parser = factory.newPullParser().apply { setInput(StringReader(trimmed)) }
            var inEntry = false
            var title = ""
            var link = ""
            var desc = ""
            var pubDate = ""
            var event = parser.eventType
            while (event != XmlPullParser.END_DOCUMENT && entries.size < maxItems) {
                when (event) {
                    XmlPullParser.START_TAG -> {
                        val tag = parser.name.lowercase(Locale.US)
                        when (tag) {
                            "item", "entry" -> {
                                inEntry = true; title = ""; link = ""; desc = ""; pubDate = ""
                            }
                            "title" -> if (inEntry && title.isEmpty()) title = cleanText(runCatching { parser.nextText() }.getOrDefault(""))
                            "link" -> if (inEntry) {
                                val href = parser.getAttributeValue(null, "href")?.trim().orEmpty()
                                val textLink = if (href.isNotEmpty()) href else runCatching { parser.nextText() }.getOrDefault("").trim()
                                if (textLink.isNotEmpty() && link.isEmpty()) link = textLink
                            }
                            "description", "summary", "content:encoded", "content" ->
                                if (inEntry && desc.isEmpty()) desc = cleanText(runCatching { parser.nextText() }.getOrDefault(""))
                            "pubdate", "published", "updated", "dc:date" ->
                                if (inEntry && pubDate.isEmpty()) pubDate = runCatching { parser.nextText() }.getOrDefault("").trim()
                        }
                    }
                    XmlPullParser.END_TAG -> {
                        val tag = parser.name.lowercase(Locale.US)
                        if ((tag == "item" || tag == "entry") && inEntry) {
                            if (title.length >= 10) {
                                entries += GenericFeedEntry(title, link, desc, pubDate)
                            }
                            inEntry = false
                        }
                    }
                }
                event = parser.next()
            }
        }
        return entries
    }

    fun cleanText(raw: String): String =
        raw.replace(Regex("<!\\[CDATA\\[(.*?)\\]\\]>", RegexOption.DOT_MATCHES_ALL), "$1")
            .replace(Regex("<[^>]+>"), " ")
            .replace("&amp;", "&")
            .replace("&nbsp;", " ")
            .replace("&quot;", "\"")
            .replace("&#39;", "'")
            .replace("&#8217;", "’")
            .replace("&#8216;", "‘")
            .replace("&#8211;", "–")
            .replace("&#8212;", "—")
            .replace("&rsquo;", "’")
            .replace("&lsquo;", "‘")
            .replace("&ndash;", "–")
            .replace("&mdash;", "—")
            .replace(Regex("\\s+"), " ")
            .trim()
}
