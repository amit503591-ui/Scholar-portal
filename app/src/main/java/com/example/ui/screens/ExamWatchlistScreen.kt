package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.ScholarPlusStore
import com.example.core.WatchlistExamItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExamWatchlistScreen(
    plusStore: ScholarPlusStore,
    onOpenFreeJobAlert: () -> Unit,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val items by plusStore.watchlist.collectAsStateWithLifecycle()
    var showAdd by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Exam & Admit-Card Watchlist", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("${items.size} tracked exams & alerts", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("watchlist_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    TextButton(onClick = onOpenFreeJobAlert, modifier = Modifier.defaultMinSize(minHeight = 48.dp)) {
                        Text("Browse Jobs")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAdd = true },
                modifier = Modifier.testTag("watchlist_add_fab")
            ) {
                Icon(Icons.Rounded.Add, contentDescription = "Add exam")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).testTag("watchlist_list"),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(items, key = { it.id }) { exam ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(exam.board, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                Text(exam.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text("Deadline: ${exam.lastDate}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Row {
                                if (exam.url.isNotBlank()) {
                                    IconButton(onClick = {
                                        runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(exam.url))) }
                                    }) { Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = "Open portal", modifier = Modifier.size(20.dp)) }
                                }
                                IconButton(onClick = {
                                    plusStore.removeWatchlist(exam.id)
                                    onShowMessage("Removed from watchlist")
                                }) { Icon(Icons.Rounded.DeleteOutline, contentDescription = "Remove", modifier = Modifier.size(20.dp)) }
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            val nextFee = when (exam.feeStatus) {
                                "Pending" -> "Paid"
                                "Paid" -> "Exempt"
                                else -> "Pending"
                            }
                            val nextAdmit = when (exam.admitCardStatus) {
                                "Awaited" -> "Released"
                                "Released" -> "Appeared"
                                else -> "Awaited"
                            }
                            AssistChip(
                                onClick = { plusStore.updateWatchlistStatus(exam.id, nextFee, exam.admitCardStatus) },
                                label = { Text("Fee: ${exam.feeStatus}") },
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                            )
                            AssistChip(
                                onClick = { plusStore.updateWatchlistStatus(exam.id, exam.feeStatus, nextAdmit) },
                                label = { Text("Admit: ${exam.admitCardStatus}") },
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                            )
                        }
                    }
                }
            }
        }
    }

    if (showAdd) {
        var title by remember { mutableStateOf("") }
        var board by remember { mutableStateOf("RSSB Rajasthan") }
        var lastDate by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showAdd = false },
            title = { Text("Track New Exam") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Exam Name") }, singleLine = true)
                    OutlinedTextField(value = board, onValueChange = { board = it }, label = { Text("Board / University") }, singleLine = true)
                    OutlinedTextField(value = lastDate, onValueChange = { lastDate = it }, label = { Text("Last Date / Exam Date") }, singleLine = true)
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (title.isNotBlank()) {
                        plusStore.addToWatchlist(
                            WatchlistExamItem("wl_${System.currentTimeMillis()}", title.trim(), board.trim(), lastDate.ifBlank { "TBA" })
                        )
                        showAdd = false
                        onShowMessage("Exam added to watchlist")
                    }
                }) { Text("Add") }
            },
            dismissButton = { TextButton(onClick = { showAdd = false }) { Text("Cancel") } }
        )
    }
}
