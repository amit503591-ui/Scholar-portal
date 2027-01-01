package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import com.example.core.ScholarFeatureStore
import com.example.core.StudyCardImageSharer
import com.example.core.StudyHighlight
import com.example.core.rememberStudyAudioPlayer
import com.example.data.ScholarAdvancedCatalogs

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MnemonicVaultScreen(
    featureStore: ScholarFeatureStore,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val player = rememberStudyAudioPlayer()
    val all = ScholarAdvancedCatalogs.mnemonics
    val subjects = remember { listOf("All") + all.map { it.subjectEn }.distinct() }
    var selectedSubject by remember { mutableStateOf("All") }
    var search by remember { mutableStateOf("") }

    val filtered = remember(selectedSubject, search) {
        val q = search.trim().lowercase()
        all.filter { m ->
            val subOk = selectedSubject == "All" || m.subjectEn == selectedSubject
            val qOk = q.isEmpty() || listOf(m.titleEn, m.titleHi, m.trickEn, m.trickHi, m.expansionEn, m.expansionHi).any { it.lowercase().contains(q) }
            subOk && qOk
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Mnemonic Vault", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("याद करने की ट्रिक्स • ${filtered.size} Bilingual", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("mnemonic_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    subjects.forEach { s ->
                        FilterChip(selected = selectedSubject == s, onClick = { selectedSubject = s }, label = { Text(s) }, modifier = Modifier.defaultMinSize(minHeight = 48.dp))
                    }
                }
            }
            item {
                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    placeholder = { Text("Search / खोजें: vitamin, tropic, mughal, lake...") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            items(filtered, key = { it.id }) { m ->
                Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(6.dp)) {
                                Text("${m.subjectEn} / ${m.subjectHi}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                            }
                            Row {
                                IconButton(onClick = { player.toggle(m.id, "${m.titleEn}. Trick: ${m.trickEn}. ${m.expansionEn}") }) {
                                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Listen", modifier = Modifier.size(18.dp))
                                }
                                IconButton(onClick = {
                                    featureStore.addHighlight(StudyHighlight("hl_${m.id}", "Mnemonic • ${m.subjectEn}", m.titleEn, "${m.trickEn}: ${m.expansionEn}", "${m.trickHi}: ${m.expansionHi}"))
                                    onShowMessage("Saved to Highlights / सहेजा गया")
                                }) { Icon(Icons.Rounded.BookmarkAdd, contentDescription = "Save", modifier = Modifier.size(18.dp)) }
                                IconButton(onClick = {
                                    StudyCardImageSharer.shareStudyCard(context, m.subjectEn, m.titleEn, m.titleHi, "${m.trickEn}\n${m.expansionEn}", "${m.trickHi}\n${m.expansionHi}", "ScholarDesk Mnemonic")
                                }) { Icon(Icons.Rounded.Image, contentDescription = "Share PNG", modifier = Modifier.size(18.dp)) }
                            }
                        }
                        Text("${m.titleEn} / ${m.titleHi}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Surface(color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f), shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                            Text("EN: ${m.trickEn}\nहि: ${m.trickHi}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(8.dp))
                        }
                        Text(m.expansionEn, style = MaterialTheme.typography.bodySmall)
                        Text(m.expansionHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}
