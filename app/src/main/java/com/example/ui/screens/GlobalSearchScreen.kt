package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.ScholarFeatureStore
import com.example.core.ScholarPlusStore
import com.example.data.BilingualVocabCatalog
import com.example.data.DailyNewsCatalog
import com.example.data.GeneralComputerCatalog
import com.example.data.GeneralScienceCatalog
import com.example.data.GrammarMasterCatalog
import com.example.data.IndiaStaticGkCatalog
import com.example.data.RajasthanDistrictsCatalog
import com.example.data.RajasthanGkMasterCatalog
import com.example.data.RssbCetGrad2026Catalog
import com.example.data.model.ActiveToolOverlay
import java.util.Locale

private data class GlobalSearchHit(
    val id: String,
    val badge: String,
    val title: String,
    val subtitle: String,
    val target: ActiveToolOverlay
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GlobalSearchScreen(
    featureStore: ScholarFeatureStore,
    plusStore: ScholarPlusStore,
    onNavigate: (ActiveToolOverlay) -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val liveDaily by featureStore.cachedDailyNews.collectAsStateWithLifecycle()
    val liveHindu by plusStore.hinduArticles.collectAsStateWithLifecycle()
    val liveJobs by plusStore.jobAlerts.collectAsStateWithLifecycle()
    val baselineNews = remember { DailyNewsCatalog.baselineItems() }

    var query by remember { mutableStateOf("") }

    val results = remember(query, liveDaily, liveHindu, liveJobs, baselineNews) {
        val q = query.trim().lowercase(Locale.US)
        if (q.length < 2) emptyList()
        else buildList {
            RssbCetGrad2026Catalog.units.forEach { u ->
                u.topics.forEach { t ->
                    if (t.topicEn.lowercase().contains(q) || t.topicHi.lowercase().contains(q) || t.notesEn.lowercase().contains(q) || t.notesHi.lowercase().contains(q)) {
                        add(GlobalSearchHit("cet_${t.id}", "CET Grad 2026", "${t.topicEn} • ${t.topicHi}", t.notesEn.take(120), ActiveToolOverlay.RSSB_CET_GRAD_2026))
                    }
                }
            }
            RajasthanGkMasterCatalog.units.forEach { u ->
                u.topics.forEach { t ->
                    if (t.titleEn.lowercase().contains(q) || t.titleHi.lowercase().contains(q) || t.pointsEn.any { it.lowercase().contains(q) } || t.pointsHi.any { it.lowercase().contains(q) }) {
                        add(GlobalSearchHit("rgk_${t.id}", "Rajasthan GK", "${t.titleEn} • ${t.titleHi}", t.pointsEn.firstOrNull().orEmpty().take(120), ActiveToolOverlay.RAJASTHAN_GK_HUB))
                    }
                }
            }
            IndiaStaticGkCatalog.units.forEach { u ->
                u.topics.forEach { t ->
                    if (t.titleEn.lowercase().contains(q) || t.titleHi.lowercase().contains(q) || t.pointsEn.any { it.lowercase().contains(q) } || t.pointsHi.any { it.lowercase().contains(q) }) {
                        add(GlobalSearchHit("isg_${t.id}", "India Static GK", "${t.titleEn} • ${t.titleHi}", t.pointsEn.firstOrNull().orEmpty().take(120), ActiveToolOverlay.INDIA_STATIC_GK))
                    }
                }
            }
            GeneralScienceCatalog.units.forEach { u ->
                u.topics.forEach { t ->
                    if (t.titleEn.lowercase().contains(q) || t.titleHi.lowercase().contains(q) || t.pointsEn.any { it.lowercase().contains(q) } || t.pointsHi.any { it.lowercase().contains(q) }) {
                        add(GlobalSearchHit("gs_${t.id}", "General Science • ${u.subject}", "${t.titleEn} • ${t.titleHi}", t.pointsEn.firstOrNull().orEmpty().take(120), ActiveToolOverlay.GENERAL_SCIENCE))
                    }
                }
            }
            GeneralComputerCatalog.units.forEach { u ->
                u.topics.forEach { t ->
                    if (t.titleEn.lowercase().contains(q) || t.titleHi.lowercase().contains(q) || t.pointsEn.any { it.lowercase().contains(q) } || t.pointsHi.any { it.lowercase().contains(q) }) {
                        add(GlobalSearchHit("gc_${t.id}", "Computer GK • ${u.category}", "${t.titleEn} • ${t.titleHi}", t.pointsEn.firstOrNull().orEmpty().take(120), ActiveToolOverlay.GENERAL_COMPUTER))
                    }
                }
            }
            RajasthanDistrictsCatalog.districts.forEach { d ->
                val hitText = listOf(d.nameEn, d.nameHi, d.fortOrHeritage, d.mineralOrGi, d.folkDance, d.folkSongs, d.history, d.geography, d.economics, d.politicsAndAdmin, d.traditionAndArt).any { it.lowercase().contains(q) }
                if (hitText) {
                    add(GlobalSearchHit("dist_${d.id}", "41 Districts", "${d.nameEn} (${d.nameHi})", "${d.region} • ${d.folkDance.take(60)}", ActiveToolOverlay.RAJASTHAN_DISTRICTS))
                }
            }
            BilingualVocabCatalog.cards.forEach { v ->
                if (v.frontEn.lowercase().contains(q) || v.frontHi.lowercase().contains(q) || v.meaningEn.lowercase().contains(q) || v.meaningHi.lowercase().contains(q)) {
                    add(GlobalSearchHit("voc_${v.id}", "Vocab EN+HI", "${v.frontEn} / ${v.frontHi}", "${v.meaningEn} • ${v.meaningHi}", ActiveToolOverlay.VOCAB_HUB))
                }
            }
            GrammarMasterCatalog.topics.forEach { g ->
                if (g.titleEn.lowercase().contains(q) || g.titleHi.lowercase().contains(q)) {
                    add(GlobalSearchHit("gr_${g.id}", "Grammar", "${g.titleEn} • ${g.titleHi}", g.language.name, ActiveToolOverlay.GRAMMAR_MASTER))
                }
            }
            (liveDaily + baselineNews).forEach { n ->
                if (n.titleEn.lowercase().contains(q) || n.titleHi.lowercase().contains(q) || n.summaryEn.lowercase().contains(q)) {
                    add(GlobalSearchHit("dn_${n.id}", "Daily News", n.titleEn, n.titleHi.ifBlank { n.summaryEn.take(100) }, ActiveToolOverlay.DAILY_NEWS_HUB))
                }
            }
            liveHindu.forEach { h ->
                if (h.title.lowercase().contains(q) || h.summary.lowercase().contains(q)) {
                    add(GlobalSearchHit("th_${h.id}", "The Hindu • ${h.section.labelEn}", h.title, h.summary.take(100), ActiveToolOverlay.THE_HINDU_NEWS))
                }
            }
            liveJobs.forEach { j ->
                if (j.title.lowercase().contains(q) || j.board.lowercase().contains(q)) {
                    add(GlobalSearchHit("fja_${j.id}", "FreeJobAlert", j.title, "${j.board} • ${j.lastDate}", ActiveToolOverlay.FREE_JOB_ALERT))
                }
            }
            com.example.data.AdvanceContentHub.allEntries.forEach { e ->
                if (
                    e.titleEn.lowercase().contains(q) ||
                    e.titleHi.lowercase().contains(q) ||
                    e.bodyEn.lowercase().contains(q) ||
                    e.bodyHi.lowercase().contains(q) ||
                    e.tag.lowercase().contains(q) ||
                    e.snippetOrFormula.lowercase().contains(q)
                ) {
                    val packName = com.example.data.AdvanceContentHub.packById(e.packId)?.titleEn ?: "Advance Vault"
                    add(
                        GlobalSearchHit(
                            id = "adv_${e.id}",
                            badge = "Advance • $packName",
                            title = "${e.titleEn} • ${e.titleHi}",
                            subtitle = e.bodyEn.take(120),
                            target = ActiveToolOverlay.ADVANCE_CONTENT_VAULT
                        )
                    )
                }
            }
        }.distinctBy { it.id }.take(60)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Bilingual Global Search", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("gsearch_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("Search मेवाड़, VB-G RAM G, Sandhi, जयपुर, Awards...") },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { query = "" }) { Icon(Icons.Rounded.Close, contentDescription = "Clear") }
                    }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().testTag("gsearch_input")
            )

            Text(
                if (query.length < 2) "Type 2+ characters to search across CET 2026, Rajasthan GK, India Static GK, General Science, Computer GK, 41 Districts, Vocab, Grammar, News & Jobs."
                else "${results.size} result(s) across all sections",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            LazyColumn(modifier = Modifier.fillMaxSize().testTag("gsearch_results"), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(results, key = { it.id }) { hit ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable { onNavigate(hit.target) }
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(hit.badge, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            Text(hit.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(hit.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}
