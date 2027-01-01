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
import com.example.core.LastReadTracker
import com.example.core.PrintableSheetExporter
import com.example.core.StudyCardImageSharer
import com.example.core.rememberStudyAudioPlayer
import com.example.data.DistrictFactItem
import com.example.data.RajasthanDistrictFactsEngine
import com.example.data.RajasthanDistrictsCatalog
import com.example.data.model.ActiveToolOverlay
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
    val initialEntry = remember {
        LastReadTracker.state.value?.takeIf { it.overlay == ActiveToolOverlay.RAJASTHAN_DISTRICTS }
    }
    var activeTab by remember { mutableIntStateOf(initialEntry?.itemIndex?.coerceIn(0, 1) ?: 0) } // 0 = Districts, 1 = Bilingual Fact Bank
    var selectedRegion by remember { mutableStateOf("All") }
    var selectedView by remember { mutableStateOf("All Facts") }
    var selectedFactCategory by remember { mutableStateOf("All") }
    var search by remember { mutableStateOf("") }
    var expandedId by remember { mutableStateOf<String?>(RajasthanDistrictsCatalog.districts.first().id) }

    LaunchedEffect(activeTab, selectedRegion) {
        val label = if (activeTab == 0) "Districts / जिले • $selectedRegion" else "Fact Bank / तथ्य कोष • $selectedRegion"
        LastReadTracker.record(
            context = context,
            overlay = ActiveToolOverlay.RAJASTHAN_DISTRICTS,
            detailLabel = label,
            itemIndex = activeTab
        )
    }

    val allFacts = remember { RajasthanDistrictFactsEngine.buildAllFacts() }
    val factCategories = remember(allFacts) {
        listOf("All") + allFacts.map { it.categoryEn }.distinct()
    }

    val filteredDistricts = remember(selectedRegion, search) {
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

    val filteredFacts = remember(allFacts, selectedRegion, selectedFactCategory, search) {
        val q = search.trim().lowercase(Locale.US)
        allFacts.filter { f ->
            val inReg = selectedRegion == "All" || f.region.equals(selectedRegion, ignoreCase = true)
            val inCat = selectedFactCategory == "All" || f.categoryEn == selectedFactCategory
            val inQuery = q.isEmpty() ||
                f.districtNameEn.lowercase(Locale.US).contains(q) ||
                f.districtNameHi.lowercase(Locale.US).contains(q) ||
                f.categoryEn.lowercase(Locale.US).contains(q) ||
                f.categoryHi.lowercase(Locale.US).contains(q) ||
                f.factEn.lowercase(Locale.US).contains(q) ||
                f.factHi.lowercase(Locale.US).contains(q)
            inReg && inCat && inQuery
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Rajasthan 41 Districts / 41 जिले", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(
                            "${allFacts.size}+ verified bilingual facts • EN + हिंदी",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("raj_dist_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back / वापस")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            val entries = if (activeTab == 0) {
                                filteredDistricts.map { d ->
                                    "${d.nameEn} (${d.nameHi}) • ${d.region}" to
                                        "Heritage / विरासत: ${d.fortOrHeritage}\nFolk Dance / लोकनृत्य: ${d.folkDance}\nFolk Songs / लोकगीत: ${d.folkSongs}\nHistory / इतिहास: ${d.history}\nGeography / भूगोल: ${d.geography}\nEconomics / अर्थव्यवस्था: ${d.economics}\nPolitics & Admin / राजनीति व प्रशासन: ${d.politicsAndAdmin}\nTradition & Art / परंपरा व कला: ${d.traditionAndArt}\nRivers / नदियाँ: ${d.riverOrLake}\nFairs / मेले: ${d.fairOrFestival}\nMinerals & GI / खनिज: ${d.mineralOrGi}"
                                }
                            } else {
                                filteredFacts.take(150).map { f ->
                                    "${f.districtNameEn} (${f.districtNameHi}) • ${f.categoryEn}" to "${f.factEn}\n${f.factHi}"
                                }
                            }
                            PrintableSheetExporter.exportTwoColumnCheatSheet(
                                context,
                                "ScholarDesk_Rajasthan_Districts_Facts",
                                "41 Districts • ${allFacts.size} Bilingual Facts / द्विभाषी तथ्य",
                                entries
                            ).onFailure { onShowMessage("PDF export failed / PDF त्रुटि") }
                        },
                        modifier = Modifier.testTag("raj_dist_pdf")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Export PDF")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryTabRow(selectedTabIndex = activeTab) {
                Tab(
                    selected = activeTab == 0,
                    onClick = { activeTab = 0 },
                    text = { Text("Districts / जिले (${filteredDistricts.size})", maxLines = 1) },
                    modifier = Modifier.testTag("raj_tab_districts")
                )
                Tab(
                    selected = activeTab == 1,
                    onClick = { activeTab = 1 },
                    text = { Text("Fact Bank / तथ्य (${filteredFacts.size})", maxLines = 1) },
                    modifier = Modifier.testTag("raj_tab_facts")
                )
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize().testTag("raj_dist_list"),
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

                if (activeTab == 0) {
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
                } else {
                    item(key = "fact_cat_chips") {
                        Row(
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            factCategories.forEach { cat ->
                                FilterChip(
                                    selected = selectedFactCategory == cat,
                                    onClick = { selectedFactCategory = cat },
                                    label = { Text(cat) },
                                    modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                                )
                            }
                        }
                    }
                }

                item(key = "dist_search") {
                    OutlinedTextField(
                        value = search,
                        onValueChange = { search = it },
                        placeholder = { Text("Search / खोजें: जिला, नृत्य, लोकगीत, इतिहास, भूगोल, राजनीति...") },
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

                if (activeTab == 0) {
                    items(filteredDistricts, key = { it.id }) { d ->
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
                                            DistrictFactRow("Folk Dance / लोकनृत्य", d.folkDance)
                                            DistrictFactRow("Folk Songs / लोकगीत", d.folkSongs)
                                            DistrictFactRow("Fairs & Festivals / मेले व त्योहार", d.fairOrFestival)
                                        }
                                        if (selectedView == "All Facts" || selectedView == "History") {
                                            DistrictFactRow("History / इतिहास", d.history)
                                            DistrictFactRow("Forts & Heritage / किले व विरासत", d.fortOrHeritage)
                                        }
                                        if (selectedView == "All Facts" || selectedView == "Geography") {
                                            DistrictFactRow("Geography / भूगोल", d.geography)
                                            DistrictFactRow("Rivers & Lakes / नदियाँ व झीलें", d.riverOrLake)
                                        }
                                        if (selectedView == "All Facts" || selectedView == "Economy") {
                                            DistrictFactRow("Economics & Industry / अर्थव्यवस्था", d.economics)
                                            DistrictFactRow("Minerals & GI Tags / खनिज व GI", d.mineralOrGi)
                                        }
                                        if (selectedView == "All Facts" || selectedView == "Polity & Admin") {
                                            DistrictFactRow("Politics & Public Admin / राजनीति व प्रशासन", d.politicsAndAdmin)
                                        }
                                        if (selectedView == "All Facts" || selectedView == "Tradition & Art") {
                                            DistrictFactRow("Tradition, Dialect & Art / परंपरा व कला", d.traditionAndArt)
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    items(filteredFacts, key = { it.id }) { fact ->
                        FactBankCard(
                            fact = fact,
                            onSpeak = { player.toggle(fact.id, "${fact.districtNameEn}. ${fact.categoryEn}. ${fact.factEn}") },
                            onShareCard = {
                                StudyCardImageSharer.shareStudyCard(
                                    context,
                                    "${fact.region} • ${fact.categoryEn}",
                                    fact.districtNameEn,
                                    fact.districtNameHi,
                                    fact.factEn,
                                    fact.factHi,
                                    fact.categoryHi
                                ).onFailure { onShowMessage("Share card failed") }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FactBankCard(
    fact: DistrictFactItem,
    onSpeak: () -> Unit,
    onShareCard: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(6.dp)) {
                        Text(
                            "${fact.districtNameEn} / ${fact.districtNameHi}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(6.dp)) {
                        Text(
                            "${fact.categoryEn} / ${fact.categoryHi}",
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
                Row {
                    IconButton(onClick = onSpeak) {
                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Listen", modifier = Modifier.size(18.dp))
                    }
                    IconButton(onClick = onShareCard) {
                        Icon(Icons.Rounded.Image, contentDescription = "Share fact card", modifier = Modifier.size(18.dp))
                    }
                }
            }
            Text(fact.factEn, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
            Text(fact.factHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
