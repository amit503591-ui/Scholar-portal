package com.example.core

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.content.FileProvider
import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL

data class AppReleaseInfo(
    val tagName: String,
    val title: String,
    val notes: String,
    val publishedAt: String,
    val apkUrl: String?,
    val apkName: String?,
    val apkSizeBytes: Long,
    val htmlUrl: String,
    val isNewer: Boolean
)

sealed interface UpdateCheckResult {
    data class Available(val release: AppReleaseInfo) : UpdateCheckResult
    data class UpToDate(val currentVersion: String, val latestTag: String, val releaseUrl: String) : UpdateCheckResult
    data class Error(val message: String) : UpdateCheckResult
}

object GitHubAppUpdater {
    const val REPO_OWNER = "amit503591-ui"
    const val REPO_NAME = "Scholar-portal"
    const val REPO_RELEASES_URL = "https://github.com/$REPO_OWNER/$REPO_NAME/releases"
    private const val LATEST_RELEASE_API = "https://api.github.com/repos/$REPO_OWNER/$REPO_NAME/releases/latest"

    fun currentVersionName(): String = BuildConfig.VERSION_NAME

    fun currentVersionCode(): Int = BuildConfig.VERSION_CODE

    fun installedVersionName(context: Context): String = runCatching {
        context.packageManager.getPackageInfo(context.packageName, 0).versionName
            ?.takeIf { it.isNotBlank() }
            ?: BuildConfig.VERSION_NAME
    }.getOrDefault(BuildConfig.VERSION_NAME)

    fun installedVersionCode(context: Context): Long = runCatching {
        val info = context.packageManager.getPackageInfo(context.packageName, 0)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) info.longVersionCode
        else @Suppress("DEPRECATION") info.versionCode.toLong()
    }.getOrDefault(BuildConfig.VERSION_CODE.toLong())

    fun isRemoteVersionNewer(remoteTag: String, currentVersion: String = BuildConfig.VERSION_NAME): Boolean {
        val remoteParts = normalizeVersion(remoteTag)
        val localParts = normalizeVersion(currentVersion)
        val maxLen = maxOf(remoteParts.size, localParts.size)
        for (i in 0 until maxLen) {
            val r = remoteParts.getOrElse(i) { 0 }
            val l = localParts.getOrElse(i) { 0 }
            if (r > l) return true
            if (r < l) return false
        }
        return false
    }

    private fun normalizeVersion(raw: String): List<Int> {
        val cleaned = raw.trim().removePrefix("v").removePrefix("V")
        return Regex("\\d+").findAll(cleaned).mapNotNull { it.value.toIntOrNull() }.toList().ifEmpty { listOf(0) }
    }

    suspend fun checkForUpdate(): UpdateCheckResult = withContext(Dispatchers.IO) {
        try {
            val conn = (URL(LATEST_RELEASE_API).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = 10_000
                readTimeout = 12_000
                setRequestProperty("Accept", "application/vnd.github+json")
                setRequestProperty("User-Agent", "ScholarDesk-Android-Updater")
            }
            val code = conn.responseCode
            if (code == HttpURLConnection.HTTP_NOT_FOUND) {
                return@withContext UpdateCheckResult.UpToDate(
                    currentVersion = BuildConfig.VERSION_NAME,
                    latestTag = "No release published yet",
                    releaseUrl = REPO_RELEASES_URL
                )
            }
            if (code !in 200..299) {
                return@withContext UpdateCheckResult.Error("GitHub returned HTTP $code. Try again shortly.")
            }
            val body = conn.inputStream.bufferedReader().use { it.readText() }
            conn.disconnect()

            val json = JSONObject(body)
            val tag = json.optString("tag_name").ifBlank { BuildConfig.VERSION_NAME }
            val name = json.optString("name").ifBlank { tag }
            val notes = json.optString("body").ifBlank { "Bug fixes and study content updates." }
            val publishedAt = json.optString("published_at").take(10)
            val htmlUrl = json.optString("html_url").ifBlank { REPO_RELEASES_URL }

            val assets = json.optJSONArray("assets")
            var chosenUrl: String? = null
            var chosenName: String? = null
            var chosenSize = 0L
            if (assets != null) {
                for (i in 0 until assets.length()) {
                    val asset = assets.getJSONObject(i)
                    val assetName = asset.optString("name")
                    if (assetName.endsWith(".apk", ignoreCase = true)) {
                        val dlUrl = asset.optString("browser_download_url")
                        if (dlUrl.startsWith("https://")) {
                            chosenUrl = dlUrl
                            chosenName = assetName
                            chosenSize = asset.optLong("size", 0L)
                            if (assetName.contains("release", ignoreCase = true) ||
                                assetName.contains("universal", ignoreCase = true)
                            ) {
                                break
                            }
                        }
                    }
                }
            }

            val newer = isRemoteVersionNewer(tag, BuildConfig.VERSION_NAME)
            val info = AppReleaseInfo(
                tagName = tag,
                title = name,
                notes = notes,
                publishedAt = publishedAt,
                apkUrl = chosenUrl,
                apkName = chosenName,
                apkSizeBytes = chosenSize,
                htmlUrl = htmlUrl,
                isNewer = newer
            )
            if (newer) {
                UpdateCheckResult.Available(info)
            } else {
                UpdateCheckResult.UpToDate(BuildConfig.VERSION_NAME, tag, htmlUrl)
            }
        } catch (e: Exception) {
            UpdateCheckResult.Error(e.localizedMessage ?: "Unable to reach GitHub. Check your internet connection.")
        }
    }

    suspend fun downloadApk(
        context: Context,
        release: AppReleaseInfo,
        onProgress: (Float, Long, Long) -> Unit
    ): Result<File> = withContext(Dispatchers.IO) {
        runCatching {
            val url = release.apkUrl ?: error("No APK asset attached to ${release.tagName}.")
            require(url.startsWith("https://")) { "Refusing non-HTTPS APK download." }

            val dir = File(context.cacheDir, "updates").apply { mkdirs() }
            // Remove stale APKs before downloading
            dir.listFiles()?.forEach { old -> if (old.extension.equals("apk", true)) old.delete() }
            val safeFileName = (release.apkName ?: "ScholarDesk_${release.tagName}.apk")
                .replace(Regex("[^a-zA-Z0-9._-]"), "_")
            val target = File(dir, safeFileName)

            val conn = (URL(url).openConnection() as HttpURLConnection).apply {
                instanceFollowRedirects = true
                connectTimeout = 15_000
                readTimeout = 30_000
                setRequestProperty("User-Agent", "ScholarDesk-Android-Updater")
            }
            if (conn.responseCode !in 200..299) {
                error("Download failed (HTTP ${conn.responseCode}).")
            }
            val total = conn.contentLengthLong.takeIf { it > 0 } ?: release.apkSizeBytes
            var downloaded = 0L
            conn.inputStream.use { input ->
                FileOutputStream(target).use { output ->
                    val buffer = ByteArray(16 * 1024)
                    while (true) {
                        val read = input.read(buffer)
                        if (read == -1) break
                        output.write(buffer, 0, read)
                        downloaded += read
                        val progress = if (total > 0) (downloaded.toFloat() / total.toFloat()).coerceIn(0f, 1f) else 0f
                        onProgress(progress, downloaded, total)
                    }
                    output.flush()
                }
            }
            conn.disconnect()
            if (target.length() <= 0L) error("Downloaded APK file is empty.")
            target
        }
    }

    fun canInstallPackages(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.packageManager.canRequestPackageInstalls()
        } else true
    }

    fun openInstallPermissionSettings(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val intent = Intent(
                Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                Uri.parse("package:${context.packageName}")
            ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        }
    }

    fun launchApkInstaller(context: Context, apkFile: File): Result<Unit> = runCatching {
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            apkFile
        )
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/vnd.android.package-archive")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }

    fun openReleasesPage(context: Context, url: String = REPO_RELEASES_URL) {
        val safeUrl = if (url.startsWith("https://")) url else REPO_RELEASES_URL
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(safeUrl)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)
    }

    fun formatBytes(bytes: Long): String {
        if (bytes <= 0L) return "Unknown size"
        val mb = bytes / (1024.0 * 1024.0)
        return String.format(java.util.Locale.US, "%.1f MB", mb)
    }
}
