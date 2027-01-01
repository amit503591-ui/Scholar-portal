package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ScholarAdvancedCatalogs

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RapidFireCardsScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    val deck = remember { ScholarAdvancedCatalogs.buildRapidFireDeck() }
    var idx by remember { mutableIntStateOf(0) }
    var flipped by remember { mutableStateOf(false) }
    var knownCount by remember { mutableIntStateOf(0) }
    var reviseCount by remember { mutableIntStateOf(0) }

    val done = idx >= deck.size
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Rapid-Fire One-Liners", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("तेज़ रिवीज़न कार्ड • ${idx.coerceAtMost(deck.size)}/${deck.size}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("rapid_fire_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                AssistChip(onClick = {}, label = { Text("Know / याद: $knownCount") })
                AssistChip(onClick = {}, label = { Text("Revise / दोहराएँ: $reviseCount") })
            }
            if (done) {
                Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Round Complete! / अभ्यास पूर्ण!", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Known / याद: $knownCount • Revise / पुनः देखें: $reviseCount", style = MaterialTheme.typography.bodyMedium)
                        Button(onClick = { idx = 0; knownCount = 0; reviseCount = 0; flipped = false }) { Text("Restart / पुनः शुरू करें") }
                    }
                }
            } else {
                val card = deck[idx]
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth().weight(1f).clickable { flipped = !flipped }
                ) {
                    Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                        AssistChip(onClick = {}, label = { Text("${card.subjectEn} / ${card.subjectHi}") })
                        Spacer(Modifier.height(14.dp))
                        if (!flipped) {
                            Text(card.frontEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(6.dp))
                            Text(card.frontHi, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(Modifier.height(16.dp))
                            Text("Tap card to reveal / उत्तर देखने के लिए टैप करें", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        } else {
                            Text(card.backEn, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                            Spacer(Modifier.height(8.dp))
                            Text(card.backHi, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(onClick = { reviseCount++; idx++; flipped = false }, modifier = Modifier.weight(1f).defaultMinSize(minHeight = 52.dp)) {
                        Text("Revise Later / बाद में")
                    }
                    Button(onClick = { knownCount++; idx++; flipped = false }, modifier = Modifier.weight(1f).defaultMinSize(minHeight = 52.dp)) {
                        Text("Know It / याद है")
                    }
                }
            }
        }
    }
}
