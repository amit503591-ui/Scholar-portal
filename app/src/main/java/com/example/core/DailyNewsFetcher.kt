package com.example.core

import com.example.data.DailyNewsItem
import com.example.data.NewsCategory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.URLEncoder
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
    private val RSS_SOURCES = listOf(
        "PIB India" to "https://www.pib.gov.in/RssMain.aspx?ModId=6&Lang=1&Regid=3",
        "BankersAdda CA" to "https://www.bankersadda.com/current-affairs/feed/",
        "The Hindu" to "https://www.thehindu.com/news/national/feeder/default.rss",
        "Indian Express" to "https://indianexpress.com/section/india/feed/",
        "Times of India" to "https://timesofindia.indiatimes.com/rssfeedstopstories.cms",
        "NDTV India" to "https://feeds.feedburner.com/ndtvnews-india-news",
        "PIB Hindi" to "https://www.pib.gov.in/RssMain.aspx?ModId=6&Lang=2&Regid=3",
        "Current Affairs Live" to "https://news.google.com/rss/search?q=${URLEncoder.encode("India government scheme OR award OR appointment OR sports OR Rajasthan GK", "UTF-8")}&hl=en-IN&gl=IN&ceid=IN:en",
        "Banking & Economy" to "https://news.google.com/rss/search?q=${URLEncoder.encode("RBI OR India economy OR banking news OR budget", "UTF-8")}&hl=en-IN&gl=IN&ceid=IN:en"
    )

    suspend fun fetchLatestNews(): DailyNewsFetchResult = withContext(Dispatchers.IO) {
        val nowLabel = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.US).format(Date())
        val collected = mutableListOf<DailyNewsItem>()
        val activeSources = mutableListOf<String>()
        val errors = mutableListOf<String>()

        for ((sourceName, url) in RSS_SOURCES) {
            runCatching {
                val xml = ReliableFeedHttp.downloadText(url)
                parseRssNews(xml, sourceName)
            }.onSuccess { list ->
                if (list.isNotEmpty()) {
                    collected.addAll(list.take(12))
                    activeSources.add(sourceName)
                }
            }.onFailure {
                errors.add("$sourceName: ${it.localizedMessage}")
            }
        }

        // Also try BankersAdda web scraper as bonus source
        if (collected.none { it.sourceName.contains("BankersAdda", ignoreCase = true) }) {
            runCatching {
                when (val htmlRes = BankersAddaLiveFetcher.fetchLatest()) {
                    is LiveCaFetchResult.Success -> {
                        val nowMs = System.currentTimeMillis()
                        val mapped = htmlRes.articles.take(12).mapIndexed { idx, art ->
                            DailyNewsItem(
                                id = "dn_ba_${art.id}",
                                titleEn = art.title,
                                titleHi = "ताज़ा समसामयिकी (${art.category}) — मुख्य बिंदु पढ़ें",
                                summaryEn = art.summary,
                                summaryHi = "पूरा विवरण पढ़ने के लिए 'Open Source' पर टैप करें या अनुवादक (EN⇄हि) खोलें।",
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
                    is LiveCaFetchResult.Failed -> Unit
                }
            }
        }

        val seen = mutableSetOf<String>()
        val deduped = collected
            .filter { item ->
                val key = item.titleEn.trim().lowercase(Locale.US).take(60)
                key.isNotBlank() && seen.add(key)
            }
            .sortedByDescending { it.timestampMs }
            .take(80)

        if (deduped.isNotEmpty()) {
            DailyNewsFetchResult.Success(
                items = deduped,
                sourcesUsed = activeSources.distinct().joinToString(" + "),
                timestampLabel = nowLabel
            )
        } else {
            DailyNewsFetchResult.Failed(
                reason = errors.firstOrNull() ?: "Offline or live feeds temporarily unreachable",
                timestampLabel = nowLabel
            )
        }
    }

    internal fun parseRssNews(xml: String, sourceName: String): List<DailyNewsItem> {
        val entries = ReliableFeedHttp.parseRssOrAtom(xml, maxItems = 25)
        val nowMs = System.currentTimeMillis()
        val list = mutableListOf<DailyNewsItem>()

        entries.forEachIndexed { idx, entry ->
            val title = entry.title.substringBeforeLast(" - ").trim()
            val lower = title.lowercase(Locale.US)
            val isPromo = lower.contains("mahapack") || lower.contains("test prime") ||
                lower.contains("app download") || lower.contains("login now")
            if (title.length < 12 || isPromo) return@forEachIndexed

            val parsedMs = parseRssDateMs(entry.pubDate) ?: (nowMs - TimeUnit.HOURS.toMillis((idx * 5).toLong()))
            val ageDays = TimeUnit.MILLISECONDS.toDays((nowMs - parsedMs).coerceAtLeast(0L)).toInt()
            val displayDate = SimpleDateFormat("dd MMM yyyy", Locale.US).format(Date(parsedMs))
            val cat = classifyNewsCategory("$title ${entry.description}")
            val hasHindi = Regex("[\\u0900-\\u097F]").containsMatchIn(title)

            list += DailyNewsItem(
                id = "dn_${sourceName.hashCode()}_${(entry.link.ifBlank { title }).hashCode()}",
                titleEn = title,
                titleHi = if (hasHindi) title else "${cat.labelHi} — $sourceName लाइव अपडेट",
                summaryEn = entry.description.take(260).ifBlank { "Tap 'Open Source' to read full details from $sourceName." },
                summaryHi = if (hasHindi) entry.description.take(260) else "पूर्ण हिंदी अनुवाद के लिए 'EN⇄हि' अनुवादक या 'Summarize' पर टैप करें।",
                category = cat,
                dateLabel = displayDate,
                ageDaysHint = ageDays.coerceIn(0, 35),
                timestampMs = parsedMs,
                sourceName = sourceName,
                url = entry.link,
                keyFact = cat.labelEn,
                isLiveFetched = true
            )
        }
        return list
    }

    internal fun classifyNewsCategory(text: String): NewsCategory {
        val t = text.lowercase(Locale.US)
        return when {
            listOf("award", "prize", "honour", "honor", "padma", "nobel", "bharat ratna", "khel ratna", "arjuna award", "dronacharya", "trophy", "puraskar", "felicitate", "laureate", "akademi", "पुरस्कार", "सम्मान").any { t.contains(it) } ->
                NewsCategory.AWARDS
            listOf("sport", "cricket", "hockey", "football", "chess", "badminton", "tennis", "olympic", "commonwealth", "asian games", "championship", "tournament", "match", "grand slam", "gold medal", "silver medal", "bronze medal", "medal", "world cup", "athlete", "खेल", "पदक").any { t.contains(it) } ->
                NewsCategory.SPORTS
            listOf("appoint", "posting", "takes charge", "sworn in", "ceo", "director", "governor", "ambassador", "chairman", "chief justice", "resign", "secretary", "president elected", "md &", "cmd", "नियुक्त", "पदभार").any { t.contains(it) } ->
                NewsCategory.POSTINGS
            listOf("scheme", "yojana", "mission", "portal", "cabinet approves", "launched", "subsidy", "crore", "dbt", "welfare", "abhiyan", "initiative", "policy", "bill", "act", "fund", "योजना", "अभियान", "मंजूरी").any { t.contains(it) } ->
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
}
