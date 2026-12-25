package com.example.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.util.concurrent.TimeUnit

data class DownloadableSubjectPack(
    val id: String,
    val title: String,
    val subject: String,
    val description: String,
    val wikiSlugs: List<String>
)

data class DownloadedPackContent(
    val pack: DownloadableSubjectPack,
    val noteBody: String,
    val flashcards: List<Pair<String, String>>
)

object SubjectPackStore {

    private val client = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .build()

    val catalog: List<DownloadableSubjectPack> = listOf(
        DownloadableSubjectPack(
            id = "indian_polity_core",
            title = "Indian Constitution & Rights",
            subject = "Polity",
            description = "Constitutional framework, Fundamental Rights, DPSP, Parliament & Supreme Court.",
            wikiSlugs = listOf(
                "Constitution_of_India",
                "Fundamental_rights_in_India",
                "Directive_Principles_in_India",
                "Parliament_of_India",
                "Supreme_Court_of_India"
            )
        ),
        DownloadableSubjectPack(
            id = "modern_history_pack",
            title = "Indian Freedom Movement",
            subject = "History",
            description = "1857 Rebellion, INC, Non-Cooperation, Dandi March & Quit India summaries.",
            wikiSlugs = listOf(
                "Indian_Rebellion_of_1857",
                "Indian_National_Congress",
                "Non-cooperation_movement",
                "Salt_March",
                "Quit_India_Movement"
            )
        ),
        DownloadableSubjectPack(
            id = "geography_india_pack",
            title = "Indian Rivers, Parks & Monsoon",
            subject = "Geography",
            description = "Himalayan & Peninsular rivers, monsoon winds, Western Ghats & biosphere sites.",
            wikiSlugs = listOf(
                "Ganges",
                "Indus_River",
                "Godavari_River",
                "Monsoon_of_South_Asia",
                "Western_Ghats"
            )
        ),
        DownloadableSubjectPack(
            id = "economy_rbi_pack",
            title = "RBI, GST & Indian Economy",
            subject = "Economy",
            description = "Monetary policy, Five-Year Plans, GST, SEBI & Finance Commission.",
            wikiSlugs = listOf(
                "Reserve_Bank_of_India",
                "Goods_and_Services_Tax_(India)",
                "Securities_and_Exchange_Board_of_India",
                "Finance_Commission",
                "Five-Year_Plans_of_India"
            )
        ),
        DownloadableSubjectPack(
            id = "space_defence_pack",
            title = "ISRO, DRDO & Space Missions",
            subject = "Science",
            description = "Chandrayaan-3, Aditya-L1, Mangalyaan, PSLV & DRDO highlights.",
            wikiSlugs = listOf(
                "ISRO",
                "Chandrayaan-3",
                "Aditya-L1",
                "Mars_Orbiter_Mission",
                "Defence_Research_and_Development_Organisation"
            )
        ),
        DownloadableSubjectPack(
            id = "environment_pack",
            title = "Environment, Ramsar & Climate",
            subject = "Environment",
            description = "Ramsar wetlands, Paris Agreement, Biodiversity, Project Tiger & IUCN.",
            wikiSlugs = listOf(
                "Ramsar_Convention",
                "Paris_Agreement",
                "Project_Tiger",
                "Biodiversity",
                "International_Union_for_Conservation_of_Nature"
            )
        ),
        DownloadableSubjectPack(
            id = "science_fundamentals_pack",
            title = "Core Physics, Bio & Chemistry",
            subject = "Science",
            description = "Photosynthesis, Periodic Table, Newton's Laws, DNA & Solar System.",
            wikiSlugs = listOf(
                "Photosynthesis",
                "Periodic_table",
                "Newton's_laws_of_motion",
                "DNA",
                "Solar_System"
            )
        ),
        DownloadableSubjectPack(
            id = "world_orgs_pack",
            title = "International Organizations",
            subject = "Static GK",
            description = "UN, WHO, IMF, World Bank, UNESCO & WTO quick reference.",
            wikiSlugs = listOf(
                "United_Nations",
                "World_Health_Organization",
                "International_Monetary_Fund",
                "World_Bank",
                "UNESCO"
            )
        )
    )

    suspend fun downloadPack(pack: DownloadableSubjectPack): Result<DownloadedPackContent> =
        withContext(Dispatchers.IO) {
            runCatching {
                val sb = StringBuilder()
                sb.appendLine("${pack.title} — Offline Knowledge Pack")
                sb.appendLine("Subject: ${pack.subject}")
                sb.appendLine()

                val cards = mutableListOf<Pair<String, String>>()

                for (slug in pack.wikiSlugs) {
                    val url = "https://en.wikipedia.org/api/rest_v1/page/summary/$slug"
                    val req = Request.Builder()
                        .url(url)
                        .header("User-Agent", "ScholarDeskAndroid/1.0 (Educational study pack downloader)")
                        .build()
                    runCatching {
                        client.newCall(req).execute().use { resp ->
                            if (!resp.isSuccessful) return@use
                            val body = resp.body?.string().orEmpty()
                            val json = JSONObject(body)
                            val title = json.optString("title", slug.replace('_', ' '))
                            val extract = json.optString("extract").trim()
                            if (extract.isNotBlank()) {
                                sb.appendLine("■ $title")
                                sb.appendLine(extract)
                                sb.appendLine()
                                cards.add(title to extract.take(420))
                            }
                        }
                    }
                }

                if (cards.isEmpty()) {
                    throw IllegalStateException("Could not download pack articles. Please check internet access and retry.")
                }

                DownloadedPackContent(
                    pack = pack,
                    noteBody = sb.toString().trim(),
                    flashcards = cards
                )
            }
        }
}
