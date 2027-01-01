package com.example.core

import com.example.data.DailyNewsItem
import com.example.data.NewsCategory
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
import java.util.concurrent.TimeUnit

sealed class DailyNewsFetchResult {
    data class Success(
        val items: List<DailyNewsItem>,
        val sourcesUsed: String,
        val timestampLabel: String
    ) : DailyNewsFetchResult()

    data class Failed(
        val reason: String,
        val timestampLabel: String
    ) : DailyNewsFetchResult()
}

object DailyNewsFetcher {
    private const val BANKERS_ADDA_RSS = "https://www.bankersadda.com/current-affairs/feed/"
    private const val PIB_INDIA_RSS = "https://www.pib.gov.in/RssMain.aspx?ModId=6&Lang=1&Regid=3"
    private const val USER_AGENT =
        "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0 Mobile Safari/537.36"

    suspend fun fetchLatestNews(): DailyNewsFetchResult = withContext(Dispatchers.IO) {
        val nowLabel = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.US).format(Date())
        val collected = mutableListOf<DailyNewsItem>()
        val activeSources = mutableListOf<String>()
        var lastError: String? = null

        // 1. Official Government of India PIB feed (schemes, postings, awards, national)
        runCatching {
            val xml = downloadText(PIB_INDIA_RSS)
            parseRssNews(xml, "PIB India")
        }.onSuccess { list ->
            if (list.isNotEmpty()) {
                collected.addAll(list)
                activeSources.add("PIB India")
            }
        }.onFailure { lastError = it.localizedMessage }

        // 2. BankersAdda Current Affairs RSS feed
        runCatching {
            val xml = downloadText(BANKERS_ADDA_RSS)
            parseRssNews(xml, "BankersAdda CA")
        }.onSuccess { list ->
            if (list.isNotEmpty()) {
                collected.addAll(list)
                activeSources.add("BankersAdda")
            }
        }.onFailure { if (lastError == null) lastError = it.localizedMessage }

        // 3. Fallback to BankersAdda HTML page parser if RSS yielded nothing
        if (collected.none { it.sourceName.contains("BankersAdda", ignoreCase = true) }) {
            runCatching {
                when (val htmlRes = BankersAddaLiveFetcher.fetchLatest()) {
                    is LiveCaFetchResult.Success -> {
                        val nowMs = System.currentTimeMillis()
                        val mapped = htmlRes.articles.mapIndexed { idx, art ->
                            DailyNewsItem(
                                id = "dn_ba_${art.id}",
                                titleEn = art.title,
                                titleHi = "ताज़ा समसामयिकी (${art.category}) — मुख्य बिंदु पढ़ें",
                                summaryEn = art.summary,
                                summaryHi = "पूरा विवरण पढ़ने के लिए 'Open Source' पर टैप करें।",
                                category = classifyNewsCategory("${art.title} ${art.summary} ${art.category}"),
                                dateLabel = art.dateLabel,
                                ageDaysHint = if (idx < 5) 0 else if (idx < 14) 3 else 12,
                                timestampMs = nowMs - TimeUnit.HOURS.toMillis((idx * 6).toLong()),
                                sourceName = "BankersAdda CA",
                                url = art.url,
                                keyFact = art.category,
                                isLiveFetched = true
                            )
                        }
                        if (mapped.isNotEmpty()) {
                            collected.addAll(mapped)
                            activeSources.add("BankersAdda Web")
                        }
                    }
                    is LiveCaFetchResult.Failed -> {
                        if (lastError == null) lastError = htmlRes.reason
                    }
                }
            }
        }

        // Deduplicate by normalized lowercase title
        val seen = mutableSetOf<String>()
        val deduped = collected
            .filter { item ->
                val key = item.titleEn.trim().lowercase(Locale.US).take(60)
                key.isNotBlank() && seen.add(key)
            }
            .sortedByDescending { it.timestampMs }
            .take(45)

        if (deduped.isNotEmpty()) {
            DailyNewsFetchResult.Success(
                items = deduped,
                sourcesUsed = activeSources.joinToString(" + "),
                timestampLabel = nowLabel
            )
        } else {
            DailyNewsFetchResult.Failed(
                reason = lastError ?: "Offline or live feeds temporarily unreachable",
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

    internal fun parseRssNews(xml: String, sourceName: String): List<DailyNewsItem> {
        val list = mutableListOf<DailyNewsItem>()
        val factory = XmlPullParserFactory.newInstance().apply { isNamespaceAware = false }
        val parser = factory.newPullParser().apply { setInput(StringReader(xml)) }

        var inItem = false
        var title = ""
        var link = ""
        var desc = ""
        var pubDate = ""
        var event = parser.eventType
        val nowMs = System.currentTimeMillis()

        while (event != XmlPullParser.END_DOCUMENT && list.size < 25) {
            when (event) {
                XmlPullParser.START_TAG -> when (parser.name.lowercase(Locale.US)) {
                    "item" -> {
                        inItem = true
                        title = ""
                        link = ""
                        desc = ""
                        pubDate = ""
                    }
                    "title" -> if (inItem) title = cleanText(runCatching { parser.nextText() }.getOrDefault(""))
                    "link" -> if (inItem) link = runCatching { parser.nextText() }.getOrDefault("").trim()
                    "description" -> if (inItem) desc = cleanText(runCatching { parser.nextText() }.getOrDefault(""))
                    "pubdate" -> if (inItem) pubDate = runCatching { parser.nextText() }.getOrDefault("").trim()
                }
                XmlPullParser.END_TAG -> if (parser.name.equals("item", ignoreCase = true) && inItem) {
                    val lower = title.lowercase(Locale.US)
                    val isPromo = lower.contains("mahapack") || lower.contains("test prime") ||
                        lower.contains("app download") || lower.contains("login now")
                    if (title.length >= 12 && !isPromo) {
                        val parsedMs = parseRssDateMs(pubDate) ?: (nowMs - TimeUnit.HOURS.toMillis((list.size * 5).toLong()))
                        val ageDays = TimeUnit.MILLISECONDS.toDays((nowMs - parsedMs).coerceAtLeast(0L)).toInt()
                        val displayDate = SimpleDateFormat("dd MMM yyyy", Locale.US).format(Date(parsedMs))
                        val cat = classifyNewsCategory("$title $desc")
                        list += DailyNewsItem(
                            id = "dn_${sourceName.hashCode()}_${(link.ifBlank { title }).hashCode()}",
                            titleEn = title,
                            titleHi = "${cat.labelHi} — $sourceName लाइव अपडेट",
                            summaryEn = desc.take(260).ifBlank { "Tap 'Open Source' to read full details from $sourceName." },
                            summaryHi = "पूर्ण विवरण देखने के लिए 'Open Source' पर टैप करें।",
                            category = cat,
                            dateLabel = displayDate,
                            ageDaysHint = ageDays.coerceIn(0, 35),
                            timestampMs = parsedMs,
                            sourceName = sourceName,
                            url = link,
                            keyFact = cat.labelEn,
                            isLiveFetched = true
                        )
                    }
                    inItem = false
                }
            }
            event = parser.next()
        }
        return list
    }

    internal fun classifyNewsCategory(text: String): NewsCategory {
        val t = text.lowercase(Locale.US)
        return when {
            listOf("award", "prize", "honour", "honor", "padma", "nobel", "bharat ratna", "khel ratna", "arjuna award", "dronacharya", "trophy", "puraskar", "felicitate", "laureate", "akademi").any { t.contains(it) } ->
                NewsCategory.AWARDS
            listOf("sport", "cricket", "hockey", "football", "chess", "badminton", "tennis", "olympic", "commonwealth", "asian games", "championship", "tournament", "match", "grand slam", "gold medal", "silver medal", "bronze medal", "medal", "world cup", "athlete").any { t.contains(it) } ->
                NewsCategory.SPORTS
            listOf("appoint", "posting", "takes charge", "sworn in", "ceo", "director", "governor", "ambassador", "chairman", "chief justice", "resign", "secretary", "president elected", "md &", "cmd").any { t.contains(it) } ->
                NewsCategory.POSTINGS
            listOf("scheme", "yojana", "mission", "portal", "cabinet approves", "launched", "subsidy", "crore", "dbt", "welfare", "abhiyan", "initiative", "policy", "bill", "act", "fund").any { t.contains(it) } ->
                NewsCategory.SCHEMES
            else -> NewsCategory.NATIONAL
        }
    }

    private fun parseRssDateMs(raw: String): Long? {
        if (raw.isBlank()) return null
        val patterns = listOf(
            "EEE, dd MMM yyyy HH:mm:ss Z",
            "EEE, dd MMM yyyy HH:mm:ss zzz",
            "dd MMM yyyy HH:mm:ss Z",
            "yyyy-MM-dd'T'HH:mm:ssZ",
            "yyyy-MM-dd HH:mm:ss",
            "dd MMM yyyy"
        )
        for (p in patterns) {
            val parsed = runCatching { SimpleDateFormat(p, Locale.US).parse(raw) }.getOrNull()
            if (parsed != null) return parsed.time
        }
        return null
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
