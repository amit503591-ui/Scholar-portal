package com.example.core

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.URLEncoder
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
    private val SECTION_FALLBACK_QUERIES = mapOf(
        HinduSection.NATIONAL to "site:thehindu.com/news/national",
        HinduSection.STATES to "site:thehindu.com Rajasthan OR states",
        HinduSection.INTERNATIONAL to "site:thehindu.com/news/international",
        HinduSection.BUSINESS to "site:thehindu.com/business",
        HinduSection.SPORT to "site:thehindu.com/sport",
        HinduSection.SCITECH to "site:thehindu.com/sci-tech",
        HinduSection.EDITORIAL to "site:thehindu.com/opinion/editorial"
    )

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
                var sectionList = runCatching {
                    val xml = ReliableFeedHttp.downloadText(sec.rssUrl)
                    parseSectionRss(xml, sec)
                }.onFailure { lastErr = it.localizedMessage }.getOrDefault(emptyList())

                // Fallback to Google News site:thehindu.com RSS if direct RSS blocked/empty
                if (sectionList.isEmpty()) {
                    val q = SECTION_FALLBACK_QUERIES[sec] ?: "site:thehindu.com ${sec.labelEn}"
                    sectionList = runCatching {
                        val rssUrl = "https://news.google.com/rss/search?q=${URLEncoder.encode(q, "UTF-8")}&hl=en-IN&gl=IN&ceid=IN:en"
                        val xml = ReliableFeedHttp.downloadText(rssUrl)
                        parseSectionRss(xml, sec)
                    }.onFailure { if (lastErr == null) lastErr = it.localizedMessage }.getOrDefault(emptyList())
                }

                if (sectionList.isNotEmpty()) {
                    collected.addAll(sectionList.take(if (section == HinduSection.ALL) 8 else 20))
                    loadedSections++
                }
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
                    reason = lastErr ?: "Unable to reach The Hindu feeds (offline or blocked).",
                    timestampLabel = nowLabel
                )
            }
        }

    internal fun parseSectionRss(xml: String, section: HinduSection): List<TheHinduArticle> {
        val entries = ReliableFeedHttp.parseRssOrAtom(xml, maxItems = 25)
        return entries.mapNotNull { entry ->
            val title = entry.title.substringBeforeLast(" - ").trim()
            if (title.length < 12) return@mapNotNull null
            TheHinduArticle(
                id = "th_${section.name}_${(entry.link.ifBlank { title }).hashCode()}",
                title = title,
                summary = entry.description.take(260).ifBlank { "Tap 'Open Article' to read full story on The Hindu." },
                section = section,
                dateLabel = entry.pubDate.take(16).ifBlank { "Latest" },
                url = entry.link.ifBlank { "https://www.thehindu.com/" }
            )
        }
    }
}
