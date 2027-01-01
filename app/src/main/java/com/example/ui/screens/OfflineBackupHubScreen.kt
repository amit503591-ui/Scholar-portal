package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Upload
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.ScholarFeatureStore
import com.example.core.ScholarPlusStore
import com.example.core.StudyPackBackupManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OfflineBackupHubScreen(
    featureStore: ScholarFeatureStore,
    plusStore: ScholarPlusStore,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val highlights by featureStore.highlights.collectAsStateWithLifecycle()
    val wrongs by featureStore.wrongAnswers.collectAsStateWithLifecycle()
    val savedNews by plusStore.savedNewsIds.collectAsStateWithLifecycle()
    val watchlist by plusStore.watchlist.collectAsStateWithLifecycle()

    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        if (uri != null) {
            runCatching {
                val json = StudyPackBackupManager.exportAllToJson(context, featureStore, plusStore)
                context.contentResolver.openOutputStream(uri)?.use { it.write(json.toByteArray(Charsets.UTF_8)) }
                    ?: error("Cannot write file")
            }.onSuccess { onShowMessage("Backup exported! / बैकअप सुरक्षित!") }
                .onFailure { onShowMessage("Export failed: ${it.localizedMessage}") }
        }
    }
    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            runCatching {
                val raw = context.contentResolver.openInputStream(uri)?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }
                    ?: error("Cannot read file")
                StudyPackBackupManager.importFromJson(context, raw, featureStore, plusStore).getOrThrow()
            }.onSuccess { msg -> onShowMessage(msg) }
                .onFailure { onShowMessage("Import failed: ${it.localizedMessage}") }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Offline Study Backup", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("ऑफलाइन बैकअप व पुनर्स्थापन • JSON", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("backup_hub_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Current Saved Data / सहेजा गया डेटा", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text("• Highlights / नोट्स: ${highlights.size}", style = MaterialTheme.typography.bodySmall)
                    Text("• Wrong Answers / गलत प्रश्न: ${wrongs.size}", style = MaterialTheme.typography.bodySmall)
                    Text("• Saved News / सहेजे समाचार: ${savedNews.size}", style = MaterialTheme.typography.bodySmall)
                    Text("• Exam Watchlist / परीक्षा सूची: ${watchlist.size}", style = MaterialTheme.typography.bodySmall)
                }
            }
            Button(
                onClick = { exportLauncher.launch("ScholarDesk_StudyPack_Backup.json") },
                modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 52.dp).testTag("export_study_backup_btn")
            ) {
                Icon(Icons.Rounded.Upload, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Export Backup (.json) / बैकअप निर्यात करें")
            }
            OutlinedButton(
                onClick = { importLauncher.launch(arrayOf("application/json", "text/plain")) },
                modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 52.dp).testTag("import_study_backup_btn")
            ) {
                Icon(Icons.Rounded.Download, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Restore Backup (.json) / बैकअप पुनर्स्थापित करें")
            }
        }
    }
}
