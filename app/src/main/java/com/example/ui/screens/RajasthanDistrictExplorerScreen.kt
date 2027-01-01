package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.PrintableSheetExporter
import com.example.core.StudyCardImageSharer
import com.example.core.rememberStudyAudioPlayer
import com.example.data.RajasthanDistrictsCatalog
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RajasthanDistrictExplorerScreen(
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val player = rememberStudyAudioPlayer()
    var selectedRegion by remember { mutableStateOf("All") }
    var selectedView by remember { mutableStateOf("All Facts") }
    var search by remember { mutableStateOf("") }
    var expandedId by remember { mutableStateOf<String?>(RajasthanDistrictsCatalog.districts.first().id) }

    val filtered = remember(selectedRegion, search) {
        val q = search.trim().lowercase(Locale.US)
        RajasthanDistrictsCatalog.districts.filter { d ->
            val inRegion = selectedRegion == "All" || d.region.equals(selectedRegion, ignoreCase = true)
            val inSearch = q.isEmpty() || listOf(
                d.nameEn, d.nameHi, d.region, d.fortOrHeritage, d.riverOrLake, d.fairOrFestival,
                d.mineralOrGi, d.famousFor, d.folkDance, d.folkSongs, d.history,
                d.geography, d.economics, d.politicsAndAdmin, d.traditionAndArt
            ).any { it.lowercase(Locale.US).contains(q) }
            inRegion && inSearch
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Rajasthan 41 Districts", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("${filtered.size} districts • Folk, History, Geo, Econ, Polity, Admin & Art", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("raj_dist_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            val entries = RajasthanDistrictsCatalog.districts.map { d ->
                                "${d.nameEn} (${d.nameHi}) • ${d.region}" to
                                    "Heritage: ${d.fortOrHeritage}\nFolk Dance: ${d.folkDance}\nFolk Songs: ${d.folkSongs}\nHistory: ${d.history}\nGeography: ${d.geography}\nEconomics: ${d.economics}\nPolitics & Admin: ${d.politicsAndAdmin}\nTradition & Art: ${d.traditionAndArt}\nRivers/Lakes: ${d.riverOrLake}\nFairs: ${d.fairOrFestival}\nMinerals/GI: ${d.mineralOrGi}"
                            }
                            PrintableSheetExporter.exportTwoColumnCheatSheet(
                                context, "ScholarDesk_Rajasthan_41_Districts", "Complete 41-District Encyclopedia", entries
                            ).onFailure { onShowMessage("PDF export failed") }
                        },
                        modifier = Modifier.testTag("raj_dist_pdf")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Export PDF")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).testTag("raj_dist_list"),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item(key = "dist_regions") {
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    RajasthanDistrictsCatalog.regions.forEach { reg ->
                        FilterChip(
                            selected = selectedRegion == reg,
                            onClick = { selectedRegion = reg },
                            label = { Text(reg) },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("dist_reg_${reg.lowercase(Locale.US)}")
                        )
                    }
                }
            }
            item(key = "dist_fact_views") {
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    RajasthanDistrictsCatalog.factViews.forEach { view ->
                        FilterChip(
                            selected = selectedView == view,
                            onClick = { selectedView = view },
                            label = { Text(view) },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("dist_view_${view.lowercase(Locale.US).replace(" ", "_").replace("&", "and")}")
                        )
                    }
                }
            }
            item(key = "dist_search") {
                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    placeholder = { Text("Search जिला, नृत्य, लोकगीत, इतिहास, भूगोल, राजनीति, प्रशासन...") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    trailingIcon = {
                        if (search.isNotEmpty()) {
                            IconButton(onClick = { search = "" }) { Icon(Icons.Rounded.Close, contentDescription = "Clear") }
                        }
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("raj_dist_search")
                )
            }
            items(filtered, key = { it.id }) { d ->
                val expanded = expandedId == d.id || search.isNotBlank() || selectedView != "All Facts"
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.72f))
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { expandedId = if (expandedId == d.id) null else d.id }
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("${d.nameEn} • ${d.nameHi}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text("${d.region} • ${d.famousFor}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconButton(onClick = {
                                    player.toggle(
                                        d.id,
                                        "${d.nameEn}. ${d.famousFor}. Folk dance: ${d.folkDance}. History: ${d.history}. Geography: ${d.geography}. Economy: ${d.economics}. Politics and administration: ${d.politicsAndAdmin}."
                                    )
                                }) {
                                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Listen", modifier = Modifier.size(18.dp))
                                }
                                IconButton(onClick = {
                                    StudyCardImageSharer.shareStudyCard(
                                        context,
                                        "Rajasthan • ${d.region}",
                                        d.nameEn,
                                        d.nameHi,
                                        "Dance: ${d.folkDance}\nSongs: ${d.folkSongs}\nHistory: ${d.history}\nEconomy: ${d.economics}",
                                        "Polity/Admin: ${d.politicsAndAdmin}",
                                        d.famousFor
                                    ).onFailure { onShowMessage("Share card failed") }
                                }) {
                                    Icon(Icons.Rounded.Image, contentDescription = "Share District Card", modifier = Modifier.size(18.dp))
                                }
                                Icon(if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore, contentDescription = null)
                            }
                        }

                        if (expanded) {
                            Column(
                                modifier = Modifier.padding(start = 12.dp, end = 12.dp, bottom = 12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                if (selectedView == "All Facts" || selectedView == "Culture & Folk") {
                                    DistrictFactRow("Folk Dance (लोकनृत्य)", d.folkDance)
                                    DistrictFactRow("Folk Songs (लोकगीत)", d.folkSongs)
                                    DistrictFactRow("Fairs & Festivals (मेले/त्योहार)", d.fairOrFestival)
                                }
                                if (selectedView == "All Facts" || selectedView == "History") {
                                    DistrictFactRow("History (इतिहास)", d.history)
                                    DistrictFactRow("Forts & Heritage (किले/विरासत)", d.fortOrHeritage)
                                }
                                if (selectedView == "All Facts" || selectedView == "Geography") {
                                    DistrictFactRow("Geography (भूगोल)", d.geography)
                                    DistrictFactRow("Rivers & Lakes (नदियाँ/झीलें)", d.riverOrLake)
                                }
                                if (selectedView == "All Facts" || selectedView == "Economy") {
                                    DistrictFactRow("Economics & Industry (अर्थव्यवस्था)", d.economics)
                                    DistrictFactRow("Minerals & GI Tags (खनिज/GI)", d.mineralOrGi)
                                }
                                if (selectedView == "All Facts" || selectedView == "Polity & Admin") {
                                    DistrictFactRow("Politics & Public Admin (राजनीति/प्रशासन)", d.politicsAndAdmin)
                                }
                                if (selectedView == "All Facts" || selectedView == "Tradition & Art") {
                                    DistrictFactRow("Tradition, Dialect & Art (परंपरा/कला)", d.traditionAndArt)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DistrictFactRow(label: String, value: String) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(9.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)) {
            Text(label, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(value, style = MaterialTheme.typography.bodySmall)
        }
    }
}
