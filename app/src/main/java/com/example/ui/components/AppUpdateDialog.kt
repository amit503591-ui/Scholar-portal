package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.InstallMobile
import androidx.compose.material.icons.rounded.OpenInBrowser
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.AppReleaseInfo
import com.example.core.GitHubAppUpdater
import com.example.core.UpdateCheckResult
import kotlinx.coroutines.launch
import java.io.File

@Composable
fun AppUpdateDialog(
    onDismiss: () -> Unit,
    onMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var checking by remember { mutableStateOf(false) }
    var checkResult by remember { mutableStateOf<UpdateCheckResult?>(null) }
    var downloading by remember { mutableStateOf(false) }
    var downloadProgress by remember { mutableFloatStateOf(0f) }
    var downloadedBytes by remember { mutableLongStateOf(0L) }
    var totalBytes by remember { mutableLongStateOf(0L) }
    var downloadedFile by remember { mutableStateOf<File?>(null) }
    var downloadError by remember { mutableStateOf<String?>(null) }

    fun runCheck() {
        checking = true
        downloadError = null
        downloadedFile = null
        scope.launch {
            checkResult = GitHubAppUpdater.checkForUpdate()
            checking = false
        }
    }

    LaunchedEffect(Unit) { runCheck() }

    AlertDialog(
        onDismissRequest = { if (!downloading) onDismiss() },
        icon = { Icon(Icons.Rounded.SystemUpdate, contentDescription = null) },
        title = {
            Text(
                "App Updates (GitHub)",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                val installedName = remember(context) { GitHubAppUpdater.installedVersionName(context) }
                val installedCode = remember(context) { GitHubAppUpdater.installedVersionCode(context) }
                Text(
                    "Repo: ${GitHubAppUpdater.REPO_OWNER}/${GitHubAppUpdater.REPO_NAME}\nInstalled APK version: v$installedName (Build $installedCode)",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                when {
                    checking -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.padding(vertical = 8.dp)
                        ) {
                            CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                            Text("Checking latest release on GitHub…", style = MaterialTheme.typography.bodyMedium)
                        }
                    }

                    checkResult is UpdateCheckResult.UpToDate -> {
                        val up = checkResult as UpdateCheckResult.UpToDate
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Column {
                                    Text("You're up to date!", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text("Latest tag: ${up.latestTag}", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }

                    checkResult is UpdateCheckResult.Error -> {
                        val err = checkResult as UpdateCheckResult.Error
                        Text(err.message, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                    }

                    checkResult is UpdateCheckResult.Available -> {
                        val rel: AppReleaseInfo = (checkResult as UpdateCheckResult.Available).release
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("New Version Available: ${rel.tagName}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(
                                    "${rel.publishedAt} • ${GitHubAppUpdater.formatBytes(rel.apkSizeBytes)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(rel.notes.take(700), style = MaterialTheme.typography.bodySmall)
                            }
                        }
                        if (downloading) {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                LinearProgressIndicator(
                                    progress = { downloadProgress },
                                    modifier = Modifier.fillMaxWidth()
                                )
                                Text(
                                    "Downloading APK… ${(downloadProgress * 100).toInt()}% (${GitHubAppUpdater.formatBytes(downloadedBytes)} / ${GitHubAppUpdater.formatBytes(totalBytes)})",
                                    style = MaterialTheme.typography.labelSmall
                                )
                            }
                        }
                        downloadedFile?.let { file ->
                            val hasPerm = GitHubAppUpdater.canInstallPackages(context)
                            Text(
                                if (hasPerm) "Download complete! Tap Install to update over your existing app without losing saved data."
                                else "Allow 'Install unknown apps' for ScholarDesk, then tap Install.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            if (!hasPerm) {
                                OutlinedButton(
                                    onClick = { GitHubAppUpdater.openInstallPermissionSettings(context) },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Allow Install Unknown Apps")
                                }
                            }
                            Button(
                                onClick = {
                                    if (!GitHubAppUpdater.canInstallPackages(context)) {
                                        GitHubAppUpdater.openInstallPermissionSettings(context)
                                    } else {
                                        GitHubAppUpdater.launchApkInstaller(context, file)
                                            .onFailure { onMessage("Installer error: ${it.localizedMessage}") }
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("update_install_apk_btn")
                            ) {
                                Icon(Icons.Rounded.InstallMobile, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Install Update Over Existing App")
                            }
                        }
                        downloadError?.let {
                            Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                        }
                        if (rel.apkUrl != null && downloadedFile == null && !downloading) {
                            Button(
                                onClick = {
                                    downloading = true
                                    downloadError = null
                                    downloadProgress = 0f
                                    scope.launch {
                                        GitHubAppUpdater.downloadApk(context, rel) { p, dl, tot ->
                                            downloadProgress = p
                                            downloadedBytes = dl
                                            totalBytes = tot
                                        }.onSuccess { file ->
                                            downloadedFile = file
                                            downloading = false
                                            if (GitHubAppUpdater.canInstallPackages(context)) {
                                                GitHubAppUpdater.launchApkInstaller(context, file)
                                            }
                                        }.onFailure { err ->
                                            downloadError = err.localizedMessage ?: "APK download failed."
                                            downloading = false
                                        }
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("update_download_apk_btn")
                            ) {
                                Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Download APK (${GitHubAppUpdater.formatBytes(rel.apkSizeBytes)})")
                            }
                        }
                    }

                    else -> Unit
                }

                Spacer(Modifier.height(2.dp))
                OutlinedButton(
                    onClick = { GitHubAppUpdater.openReleasesPage(context) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Rounded.OpenInBrowser, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Open GitHub Releases Page")
                }
            }
        },
        confirmButton = {
            if (!checking && !downloading) {
                TextButton(
                    onClick = { runCheck() },
                    modifier = Modifier.testTag("update_recheck_btn")
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Check Again")
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss, enabled = !downloading) {
                Text("Close")
            }
        }
    )
}
