package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Logout
import androidx.compose.material.icons.rounded.SettingsSuggest
import androidx.compose.material.icons.rounded.WifiOff
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.data.model.CitationStyle
import com.example.data.model.STUDY_SUBJECTS

@Composable
fun ConnectivityPill(
    isOnline: Boolean,
    modifier: Modifier = Modifier
) {
    val bgColor = if (isOnline) {
        MaterialTheme.colorScheme.tertiaryContainer
    } else {
        MaterialTheme.colorScheme.secondaryContainer
    }
    val fgColor = if (isOnline) {
        MaterialTheme.colorScheme.onTertiaryContainer
    } else {
        MaterialTheme.colorScheme.onSecondaryContainer
    }

    Surface(
        modifier = modifier,
        color = bgColor,
        shape = CircleShape
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(
                        if (isOnline) MaterialTheme.colorScheme.tertiary
                        else MaterialTheme.colorScheme.secondary
                    )
            )
            Text(
                text = if (isOnline) "AI Ready" else "Offline Mode",
                style = MaterialTheme.typography.labelSmall,
                color = fgColor,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun OfflineNoticeBanner(
    visible: Boolean,
    message: String = "Offline mode active. Your flashcards, quizzes, notes, essays, and past AI replies stay ready.",
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(visible = visible, modifier = modifier) {
        Surface(
            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.CloudOff,
                    contentDescription = "Offline status",
                    tint = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }
    }
}

@Composable
fun SubjectChipRow(
    selectedSubject: String,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier,
    subjects: List<String> = STUDY_SUBJECTS
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        subjects.forEach { subject ->
            val selected = subject == selectedSubject
            FilterChip(
                selected = selected,
                onClick = { onSelect(subject) },
                label = {
                    Text(
                        text = subject,
                        style = MaterialTheme.typography.labelMedium
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    }
}

/**
 * Clean lightweight formatter for AI study replies & notes so headings, bullets,
 * and bold key terms look crisp and editorial without raw markdown symbols.
 */
@Composable
fun FormattedStudyText(
    text: String,
    textColor: Color = MaterialTheme.colorScheme.onSurface,
    modifier: Modifier = Modifier
) {
    val accentColor = MaterialTheme.colorScheme.primary
    val lines = remember(text) { text.split("\n") }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        lines.forEach { rawLine ->
            val trimmed = rawLine.trim()
            when {
                trimmed.isEmpty() -> Spacer(modifier = Modifier.height(3.dp))
                trimmed.startsWith("### ") -> Text(
                    text = parseInlineBold(trimmed.removePrefix("### "), accentColor),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = accentColor
                )
                trimmed.startsWith("## ") || trimmed.startsWith("# ") -> Text(
                    text = parseInlineBold(trimmed.trimStart('#', ' '), textColor),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = textColor
                )
                trimmed.startsWith("- ") || trimmed.startsWith("* ") -> {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(top = 8.dp)
                                .size(5.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.secondary)
                        )
                        Text(
                            text = parseInlineBold(trimmed.substring(2), textColor),
                            style = MaterialTheme.typography.bodyMedium,
                            color = textColor
                        )
                    }
                }
                else -> Text(
                    text = parseInlineBold(rawLine, textColor),
                    style = MaterialTheme.typography.bodyMedium,
                    color = textColor
                )
            }
        }
    }
}

private fun parseInlineBold(input: String, baseColor: Color): AnnotatedString = buildAnnotatedString {
    var cursor = 0
    val regex = Regex("\\*\\*(.+?)\\*\\*")
    for (match in regex.findAll(input)) {
        if (match.range.first > cursor) {
            withStyle(SpanStyle(color = baseColor)) {
                append(input.substring(cursor, match.range.first))
            }
        }
        withStyle(SpanStyle(fontWeight = FontWeight.SemiBold, color = baseColor)) {
            append(match.groupValues[1])
        }
        cursor = match.range.last + 1
    }
    if (cursor < input.length) {
        withStyle(SpanStyle(color = baseColor)) {
            append(input.substring(cursor))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsBottomSheet(
    studentName: String,
    darkModeOverride: Boolean?,
    preferredCitation: CitationStyle,
    isOnline: Boolean,
    contentLanguage: com.example.data.ContentLanguage = com.example.data.ContentLanguage.BOTH,
    contentZoomScale: Float = CONTENT_ZOOM_DEFAULT,
    signedInName: String? = null,
    signedInEmail: String? = null,
    onDismiss: () -> Unit,
    onSaveStudentName: (String) -> Unit,
    onThemeChange: (Boolean?) -> Unit,
    onCitationChange: (CitationStyle) -> Unit,
    onContentLanguageChange: ((com.example.data.ContentLanguage) -> Unit)? = null,
    onContentZoomChange: ((Float) -> Unit)? = null,
    onExportBackup: (() -> Unit)? = null,
    onRestoreBackup: (() -> Unit)? = null,
    onCheckUpdates: (() -> Unit)? = null,
    onDeleteAllLocalData: (() -> Unit)? = null,
    onSignIn: (() -> Unit)? = null,
    onSignOut: (() -> Unit)? = null
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var nameInput by remember(studentName) { mutableStateOf(studentName) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Text(
                text = "Study Preferences",
                style = MaterialTheme.typography.headlineSmall
            )

            OutlinedTextField(
                value = nameInput,
                onValueChange = { nameInput = it },
                label = { Text("Your name (for greeting)") },
                placeholder = { Text("e.g. Maya") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("settings_name_input")
            )

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Appearance",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                val selectedIdx = when (darkModeOverride) {
                    null -> 0
                    false -> 1
                    true -> 2
                }
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    val options = listOf(
                        Triple(0, "System", Icons.Rounded.SettingsSuggest),
                        Triple(1, "Light", Icons.Rounded.LightMode),
                        Triple(2, "Dark", Icons.Rounded.DarkMode)
                    )
                    options.forEachIndexed { index, (id, label, icon) ->
                        SegmentedButton(
                            selected = selectedIdx == id,
                            onClick = {
                                onThemeChange(
                                    when (id) {
                                        1 -> false
                                        2 -> true
                                        else -> null
                                    }
                                )
                            },
                            shape = SegmentedButtonDefaults.itemShape(index = index, count = options.size),
                            icon = { Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp)) }
                        ) {
                            Text(label, style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Study Content Language / अध्ययन भाषा",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    com.example.data.ContentLanguage.entries.forEachIndexed { index, lang ->
                        SegmentedButton(
                            selected = lang == contentLanguage,
                            onClick = { onContentLanguageChange?.invoke(lang) },
                            shape = SegmentedButtonDefaults.itemShape(
                                index = index,
                                count = com.example.data.ContentLanguage.entries.size
                            ),
                            modifier = Modifier.testTag("settings_lang_${lang.name.lowercase()}")
                        ) {
                            Text(lang.label, style = MaterialTheme.typography.labelMedium, maxLines = 1)
                        }
                    }
                }
            }

            if (onContentZoomChange != null) {
                val safeZoom = contentZoomScale.coerceIn(CONTENT_ZOOM_MIN, CONTENT_ZOOM_MAX)
                val zoomPct = (safeZoom * 100f).toInt()
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Content Zoom ($zoomPct%)",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "Slide two fingers outward anywhere to zoom",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                            )
                        }
                        TextButton(
                            onClick = { onContentZoomChange(CONTENT_ZOOM_DEFAULT) },
                            modifier = Modifier.testTag("settings_zoom_reset_btn")
                        ) {
                            Text("Reset")
                        }
                    }
                    Slider(
                        value = safeZoom,
                        onValueChange = { onContentZoomChange(it) },
                        valueRange = CONTENT_ZOOM_MIN..CONTENT_ZOOM_MAX,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("settings_zoom_slider")
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Default Citation Style",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    CitationStyle.entries.forEachIndexed { index, style ->
                        SegmentedButton(
                            selected = style == preferredCitation,
                            onClick = { onCitationChange(style) },
                            shape = SegmentedButtonDefaults.itemShape(index = index, count = CitationStyle.entries.size)
                        ) {
                            Text(style.label, style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            Surface(
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = if (isOnline) Icons.Rounded.AutoAwesome else Icons.Rounded.WifiOff,
                        contentDescription = null,
                        tint = if (isOnline) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(20.dp)
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(
                            text = if (isOnline) "Online • AI Tutor & Generators Ready" else "Offline • Local Study Mode",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = "All flashcards, quizzes, study notes, essays, and past AI explanations are stored locally on your device for uninterrupted offline study.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            if (onExportBackup != null && onRestoreBackup != null) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onExportBackup,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("settings_backup_export_btn")
                    ) {
                        Text("Backup JSON")
                    }
                    OutlinedButton(
                        onClick = onRestoreBackup,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("settings_backup_restore_btn")
                    ) {
                        Text("Restore JSON")
                    }
                }
            }

            run {
                val settingsContext = androidx.compose.ui.platform.LocalContext.current
                val apkVersion = remember(settingsContext) {
                    com.example.core.GitHubAppUpdater.installedVersionName(settingsContext)
                }
                val apkBuild = remember(settingsContext) {
                    com.example.core.GitHubAppUpdater.installedVersionCode(settingsContext)
                }
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("settings_app_version_card")
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "App Version",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            Text(
                                text = "v$apkVersion (Build $apkBuild)",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Text(
                            text = "Matches your installed ScholarDesk APK release.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                        )
                        if (onCheckUpdates != null) {
                            OutlinedButton(
                                onClick = {
                                    onDismiss()
                                    onCheckUpdates()
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("settings_check_updates_btn")
                            ) {
                                Text("Check for App Updates (GitHub)")
                            }
                        }
                    }
                }
            }

            if (onDeleteAllLocalData != null) {
                var confirmDelete by remember { mutableStateOf(false) }
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text("Privacy & Play Protect Safety", style = MaterialTheme.typography.titleSmall)
                        Text(
                            "HTTPS-only networking • Zero storage/location permissions • Uses Android Photo Picker & SAF • No dynamic code loading.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        OutlinedButton(
                            onClick = { confirmDelete = true },
                            modifier = Modifier.testTag("settings_delete_all_data_btn")
                        ) {
                            Text("Delete All Local Data", color = MaterialTheme.colorScheme.error)
                        }
                    }
                }
                if (confirmDelete) {
                    androidx.compose.material3.AlertDialog(
                        onDismissRequest = { confirmDelete = false },
                        title = { Text("Delete all local data?") },
                        text = { Text("This clears notes, flashcards, OMR history, mistakes, essays, syllabus items, and reminders from this device. Export a JSON backup first if needed.") },
                        confirmButton = {
                            Button(onClick = {
                                confirmDelete = false
                                onDeleteAllLocalData()
                                onDismiss()
                            }) { Text("Delete Everything") }
                        },
                        dismissButton = {
                            OutlinedButton(onClick = { confirmDelete = false }) { Text("Cancel") }
                        }
                    )
                }
            }

            if (signedInEmail != null || signedInName != null) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AccountCircle,
                            contentDescription = "Google account",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(28.dp)
                        )
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = signedInName?.takeIf { it.isNotBlank() } ?: "Google Account",
                                style = MaterialTheme.typography.titleSmall
                            )
                            if (!signedInEmail.isNullOrBlank()) {
                                Text(
                                    text = signedInEmail,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        if (onSignOut != null) {
                            OutlinedButton(
                                onClick = {
                                    onDismiss()
                                    onSignOut()
                                },
                                modifier = Modifier.testTag("settings_sign_out_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Logout,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Sign out")
                            }
                        }
                    }
                }
            } else if (onSignIn != null) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AccountCircle,
                            contentDescription = "Guest mode",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(28.dp)
                        )
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text("Guest Mode (Offline-First)", style = MaterialTheme.typography.titleSmall)
                            Text(
                                "Sign in optionally to sync bookmarks & join Study Groups.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Button(
                            onClick = {
                                onDismiss()
                                onSignIn()
                            },
                            modifier = Modifier.testTag("settings_sign_in_button")
                        ) {
                            Text("Sign in")
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = "Local offline library enabled",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Button(
                    onClick = {
                        onSaveStudentName(nameInput)
                        onDismiss()
                    },
                    modifier = Modifier.testTag("settings_save_button")
                ) {
                    Text("Done")
                }
            }
        }
    }
}
