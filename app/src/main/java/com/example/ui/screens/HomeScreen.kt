package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Bookmarks
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.FilePresent
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Keyboard
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.Newspaper
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.PhotoSizeSelectLarge
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Print
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Radar
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.local.EssayEntity
import com.example.data.local.FlashcardDeckEntity
import com.example.data.model.HomeStats
import com.example.data.model.countWords
import com.example.data.model.formatRelativeTime
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material.icons.rounded.Analytics
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.DocumentScanner
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Computer
import androidx.compose.material.icons.rounded.EventNote
import androidx.compose.material.icons.rounded.FactCheck
import androidx.compose.material.icons.rounded.Functions
import androidx.compose.material.icons.rounded.GridOn
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Keyboard
import androidx.compose.material.icons.rounded.LibraryBooks
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Newspaper
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Timer
import com.example.core.LastReadEntry
import com.example.data.model.ActiveToolOverlay
import com.example.ui.components.ConnectivityPill
import com.example.ui.components.OfflineNoticeBanner
import java.util.Calendar

@Composable
fun HomeScreen(
    studentName: String,
    isOnline: Boolean,
    stats: HomeStats,
    recentDecks: List<FlashcardDeckEntity>,
    recentEssays: List<EssayEntity>,
    onOpenTutor: () -> Unit,
    onOpenFlashcards: () -> Unit,
    onOpenQuizzes: () -> Unit,
    onOpenEssays: () -> Unit,
    onOpenGovtJobs: () -> Unit,
    onOpenCareerPath: () -> Unit,
    onOpenPaperAi: () -> Unit,
    onOpenDeck: (FlashcardDeckEntity) -> Unit,
    onOpenEssay: (EssayEntity) -> Unit,
    onOpenSettings: () -> Unit,
    streakDays: Int = 0,
    dueCardsCount: Int = 0,
    isSignedIn: Boolean = false,
    onOpenSignIn: () -> Unit = {},
    onOpenToolOverlay: (ActiveToolOverlay) -> Unit = {},
    targetExamName: String = "RSSB CET Grad / RRB NTPC",
    targetExamDateIso: String = "2027-02-15",
    lastReadEntry: LastReadEntry? = null,
    onOpenTranslator: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val greeting = remember(studentName) {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        val prefix = when {
            hour < 12 -> "Good morning"
            hour < 18 -> "Good afternoon"
            else -> "Good evening"
        }
        if (studentName.isBlank()) prefix else "$prefix, $studentName"
    }

    val masteryFraction = if (stats.totalCards > 0) {
        stats.masteredCards.toFloat() / stats.totalCards.toFloat()
    } else 0f

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Top bar header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = greeting,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "ScholarDesk",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        ConnectivityPill(isOnline = isOnline)
                        IconButton(
                            onClick = onOpenSettings,
                            modifier = Modifier.testTag("home_settings_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Settings,
                                contentDescription = "Study preferences",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Offline status banner
            if (!isOnline) {
                item { OfflineNoticeBanner(visible = true) }
            }

            // Daily Streak + SM-2 Due + Optional Guest Sync strip
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                        shape = CircleShape,
                        modifier = Modifier
                            .clip(CircleShape)
                            .clickable { onOpenToolOverlay(ActiveToolOverlay.ANALYTICS) }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                Icons.Rounded.LocalFireDepartment,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                "${streakDays}d streak",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                        shape = CircleShape,
                        modifier = Modifier
                            .clip(CircleShape)
                            .clickable { onOpenFlashcards() }
                    ) {
                        Text(
                            "$dueCardsCount due today",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    if (!isSignedIn) {
                        TextButton(
                            onClick = onOpenSignIn,
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                            modifier = Modifier.testTag("home_optional_signin_button")
                        ) {
                            Text("Sync (Optional)", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }

            // Resume Where You Left Off / जहाँ छोड़ा था वहाँ से पढ़ें
            val resumeTarget = lastReadEntry?.overlay
            if (lastReadEntry != null && resumeTarget != null) {
                item(key = "home_resume_last_read") {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onOpenToolOverlay(resumeTarget) }
                            .testTag("home_continue_reading_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(Icons.Rounded.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "Continue Reading / जहाँ छोड़ा था वहाँ से पढ़ें",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    "${lastReadEntry.titleEn} • ${lastReadEntry.titleHi}",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                if (lastReadEntry.detailLabel.isNotBlank()) {
                                    Text(
                                        lastReadEntry.detailLabel,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = "Resume", tint = MaterialTheme.colorScheme.secondary)
                        }
                    }
                }
            }

            // Front-page ONLY EN⇄हि Translator shortcut
            item(key = "home_translator_shortcut") {
                Surface(
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onOpenTranslator() }
                        .testTag("home_translator_card")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Rounded.Translate, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                        Column(modifier = Modifier.weight(1f)) {
                            Text("EN ⇄ हिंदी Translator • Synonyms & पर्यायवाची", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text("Home page only • Antonyms • विलोमशब्द • मुहावरे व लोकोक्तियाँ", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.85f))
                        }
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = "Open Translator", tint = MaterialTheme.colorScheme.tertiary)
                    }
                }
            }

            // Photo Resizer, Resume Maker, Img ⇄ PDF & Mobile Print Utility Suite
            item(key = "home_doc_photo_pdf_suite") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Forms, Resume, PDF & Print / फ़ोटो, रिज़्यूमे, PDF व प्रिंट",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickToolCard(
                            icon = Icons.Rounded.PhotoSizeSelectLarge,
                            title = "Photo Resizer",
                            subtitle = "px व KB आकार प्रीसेट",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.PHOTO_RESIZER) },
                            modifier = Modifier.weight(1f).testTag("tool_photo_resizer_tile")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Description,
                            title = "Resume Maker",
                            subtitle = "PDF/फ़ोटो/कैमरा से CV",
                            tint = MaterialTheme.colorScheme.secondary,
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.RESUME_MAKER) },
                            modifier = Modifier.weight(1f).testTag("tool_resume_maker_tile")
                        )
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickToolCard(
                            icon = Icons.Rounded.PictureAsPdf,
                            title = "Img ⇄ PDF",
                            subtitle = "KB/MB कन्वर्टर",
                            tint = MaterialTheme.colorScheme.tertiary,
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.IMAGE_PDF_CONVERTER) },
                            modifier = Modifier.weight(1f).testTag("tool_img_pdf_converter_tile")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Print,
                            title = "Mobile Print",
                            subtitle = "Wi-Fi/USB • A4/A3 • B&W",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.surfaceContainerHigh,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.MOBILE_PRINT) },
                            modifier = Modifier.weight(1f).testTag("tool_mobile_print_tile")
                        )
                    }
                }
            }

            // Exam Countdown & Power-Ups Strip (Updates moved strictly to Settings)
            item {
                val daysLeft = remember(targetExamDateIso) { computeDaysUntil(targetExamDateIso) }
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onOpenToolOverlay(ActiveToolOverlay.POWER_HUB) }
                        .testTag("home_power_hub_tile")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = if (daysLeft != null && daysLeft >= 0) "$daysLeft Days Left • $targetExamName" else "Exam Power-Ups & Countdown",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = "Drills, Map Quiz, Saved Notes & EN + हिंदी Prep",
                                style = MaterialTheme.typography.labelSmall,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                            )
                        }
                        Icon(
                            Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "Open Power-Ups",
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            // Hero Editorial Banner
            item {
                val previewPainter = if (LocalInspectionMode.current) {
                    painterResource(R.drawable.img_study_hero)
                } else null

                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                    ) {
                        AsyncImage(
                            model = R.drawable.img_study_hero,
                            contentDescription = "Sunlit student study desk illustration",
                            placeholder = previewPainter,
                            error = previewPainter,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        0f to Color(0xF2FAF7F2),
                                        0.52f to Color(0xD9FAF7F2),
                                        0.85f to Color(0x22FAF7F2),
                                        1f to Color.Transparent
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxWidth(0.68f)
                                .align(Alignment.CenterStart)
                                .padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Exam clarity,\nwrite with voice.",
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color(0xFF1B1C19)
                            )
                            Text(
                                text = if (isOnline) {
                                    "Ask the AI tutor, generate quizzes, or polish essays."
                                } else {
                                    "Offline desk ready. Review saved decks and essays anytime."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF3E3B35)
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Button(
                                onClick = onOpenTutor,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF1F4E5F),
                                    contentColor = Color.White
                                ),
                                shape = RoundedCornerShape(14.dp),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                                modifier = Modifier.testTag("hero_open_tutor_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Ask AI Tutor", style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }
            }

            // Progress & Offline Library Stats
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                        modifier = Modifier.weight(1.15f)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                CircularProgressIndicator(
                                    progress = { masteryFraction },
                                    modifier = Modifier.size(44.dp),
                                    strokeWidth = 4.5.dp,
                                    trackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                                    color = MaterialTheme.colorScheme.tertiary,
                                    strokeCap = StrokeCap.Round
                                )
                                Text(
                                    text = "${(masteryFraction * 100).toInt()}%",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Column {
                                Text(
                                    text = "${stats.masteredCards}/${stats.totalCards}",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = "Cards mastered",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                        modifier = Modifier.weight(0.85f)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = "${stats.totalWordsWritten}",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = "Essay words",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Quick Study Tools Grid
            item {
                Text(
                    text = "Study Studio",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickToolCard(
                            icon = Icons.Rounded.FactCheck,
                            title = "RRB NTPC Grad PDF",
                            subtitle = "27 topics • 405 ex",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.78f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.NTPC_GRAD_HUB) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("quick_ntpc_grad_pdf_card")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.MenuBook,
                            title = "Reading Mode",
                            subtitle = "Voice • 510K+ syllabus",
                            tint = MaterialTheme.colorScheme.secondary,
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.78f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.READING_MODE) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("quick_reading_mode_card")
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.72f),
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onOpenToolOverlay(ActiveToolOverlay.RSSB_CET12_HUB) }
                            .testTag("quick_rssb_cet12_pdf_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.size(40.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        Icons.Rounded.LibraryBooks,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.tertiary,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "RSSB CET Prep Hub (10+2 & Grad)",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                                Text(
                                    "12 Syllabus • 13 Exams • 150Q CAT Mock • Typing • 8M+ Bank",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.85f)
                                )
                            }
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.tertiary
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickToolCard(
                            icon = Icons.Rounded.LibraryBooks,
                            title = "VGU Online PGDCA",
                            subtitle = "10 Modules • SQLite • Viva",
                            tint = MaterialTheme.colorScheme.secondary,
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.VGU_PGDCA_HUB) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("quick_vgu_pgdca_card")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.LibraryBooks,
                            title = "VMOU Kota BLIS",
                            subtitle = "BLIS 01–08 • CC/DDC Cards",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.VMOU_BLIS_HUB) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("quick_vmou_blis_card")
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onOpenToolOverlay(ActiveToolOverlay.SYLLABUS_CAPSULES) }
                            .testTag("quick_syllabus_capsules_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.size(38.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        Icons.Rounded.Newspaper,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "Notes, Capsules & CA Digests",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "Revision sheets • Subject PDFs • Offline sync • Regional toggle",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.4f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onOpenToolOverlay(ActiveToolOverlay.MONTHLY_CAPSULE_PDF) }
                            .testTag("quick_monthly_capsule_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.size(38.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        Icons.Rounded.Description,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.tertiary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "Monthly Review Capsule (PDF Layout)",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "Aug + Nov 2026 • Infographics, Numbered Cards & Tables • EN + हिंदी",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.85f)
                                )
                            }
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.tertiary
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        QuickToolCard(
                            icon = Icons.Rounded.Newspaper,
                            title = "Daily GK",
                            subtitle = "Daily/Weekly CA",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.CURRENT_AFFAIRS) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("quick_daily_gk_card")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.MenuBook,
                            title = "eBooks",
                            subtitle = "CBSE • PDF/TXT",
                            tint = MaterialTheme.colorScheme.secondary,
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.SUBJECT_EBOOKS) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("quick_ebooks_card")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Quiz,
                            title = "Test Series",
                            subtitle = "12 CBT Subjects",
                            tint = MaterialTheme.colorScheme.tertiary,
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.TEST_SERIES) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("quick_test_series_card")
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onOpenToolOverlay(ActiveToolOverlay.DETAILED_STUDY_LIBRARY) }
                            .testTag("quick_detailed_study_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.size(38.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        Icons.Rounded.AutoStories,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.secondary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "Detailed Study Material (EN + हिंदी)",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "CET • RRB NTPC • PGDCA • BLIS • SSC/UPSC • Formulas & PDFs",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                                )
                            }
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.62f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onOpenToolOverlay(ActiveToolOverlay.GRAMMAR_MASTER) }
                            .testTag("quick_grammar_master_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.size(38.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        Icons.Rounded.MenuBook,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "Hindi & English Grammar (Full • 28 Topics)",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "संपूर्ण हिंदी व्याकरण (14) • Complete English Grammar (14) • Examples & MCQs",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                                )
                            }
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    // RSSB CET Graduation 2026 Full Syllabus (PDF-mapped)
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.42f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onOpenToolOverlay(ActiveToolOverlay.RSSB_CET_GRAD_2026) }
                            .testTag("quick_cet_grad_2026_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.size(38.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        Icons.Rounded.School,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.secondary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "RSSB CET Graduation 2026 (Full Syllabus)",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "All 14 Units • VB-G RAM G • Act 2022 • CPR • AI • राजभाषा • EN + हिंदी",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                                )
                            }
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                    // Daily News Section (Daily / Weekly / Monthly + Pull-to-Refresh + Fetch Button)
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.42f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onOpenToolOverlay(ActiveToolOverlay.DAILY_NEWS_HUB) }
                            .testTag("quick_daily_news_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.size(38.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        Icons.Rounded.Newspaper,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "Daily News (Awards, Schemes, Postings & Sports)",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "Daily / Weekly / Monthly • Pull to Refresh • Fetch New Button",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                                )
                            }
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    // Live Current Affairs (BankersAdda + Refresh)
                    // Global Bilingual Search Bar Shortcut
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { onOpenToolOverlay(ActiveToolOverlay.GLOBAL_SEARCH) }
                            .testTag("quick_global_search_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Rounded.Search, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                "Search EN + हिंदी: Notes, 41 Districts, Vocab, News, Jobs...",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                    // The Hindu Sections & FreeJobAlert.com Live Cards
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        QuickToolCard(
                            icon = Icons.Rounded.Newspaper,
                            title = "The Hindu",
                            subtitle = "Sections • Live",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.THE_HINDU_NEWS) },
                            modifier = Modifier.weight(1f).testTag("quick_the_hindu_card")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Work,
                            title = "Job Alerts",
                            subtitle = "FreeJobAlert",
                            tint = MaterialTheme.colorScheme.tertiary,
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.FREE_JOB_ALERT) },
                            modifier = Modifier.weight(1f).testTag("quick_freejobalert_card")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.NotificationsActive,
                            title = "Watchlist",
                            subtitle = "Forms • Admit",
                            tint = MaterialTheme.colorScheme.secondary,
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.EXAM_WATCHLIST) },
                            modifier = Modifier.weight(1f).testTag("quick_watchlist_card")
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        QuickToolCard(
                            icon = Icons.Rounded.Quiz,
                            title = "150-Q Mock",
                            subtitle = "3 Hr • 300 M",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.FULL_CET_MOCK) },
                            modifier = Modifier.weight(1f).testTag("quick_full_cet_mock_card")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Map,
                            title = "41 Districts",
                            subtitle = "Raj Explorer",
                            tint = MaterialTheme.colorScheme.secondary,
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.RAJASTHAN_DISTRICTS) },
                            modifier = Modifier.weight(1f).testTag("quick_41_districts_card")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.CompareArrows,
                            title = "Compare",
                            subtitle = "Old vs New",
                            tint = MaterialTheme.colorScheme.tertiary,
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.TIMELINE_COMPARE) },
                            modifier = Modifier.weight(1f).testTag("quick_timeline_compare_card")
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        QuickToolCard(
                            icon = Icons.Rounded.Radar,
                            title = "Radar",
                            subtitle = "Weak Topics",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.INSIGHTS_RADAR) },
                            modifier = Modifier.weight(1f).testTag("quick_radar_card")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Keyboard,
                            title = "Typing",
                            subtitle = "HI / EN Steno",
                            tint = MaterialTheme.colorScheme.secondary,
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.TYPING_STENO) },
                            modifier = Modifier.weight(1f).testTag("quick_typing_steno_card")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.NotificationsActive,
                            title = "Reminders",
                            subtitle = "7 AM • 9 PM",
                            tint = MaterialTheme.colorScheme.tertiary,
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.REVISION_REMINDERS) },
                            modifier = Modifier.weight(1f).testTag("quick_reminders_card")
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.4f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onOpenToolOverlay(ActiveToolOverlay.LIVE_BANKERSADDA_CA) }
                            .testTag("quick_live_ca_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.size(38.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        Icons.Rounded.Public,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.tertiary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "Live Current Affairs (BankersAdda Feed)",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "Refresh button • Offline cache • Highlights • PDF Export",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.85f)
                                )
                            }
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.tertiary
                            )
                        }
                    }
                    // Dedicated English & Hindi Vocab Section
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.58f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onOpenToolOverlay(ActiveToolOverlay.VOCAB_HUB) }
                            .testTag("quick_vocab_section_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.size(38.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        Icons.Rounded.Translate,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "Vocab Section (English + हिंदी • 56 Words)",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "Synonyms • Idioms • One-Word • Glossary • मुहावरे • विलोम • Quiz",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                                )
                            }
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    // Dedicated Rajasthan GK Master Section
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.62f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.38f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onOpenToolOverlay(ActiveToolOverlay.RAJASTHAN_GK_HUB) }
                            .testTag("quick_rajasthan_gk_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.size(38.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        Icons.Rounded.AccountBalance,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.secondary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "Rajasthan GK Master (Full Content)",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "All 10 Units • History, Forts, Art, Rivers, Census 2011 & Quiz • EN + हिंदी",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                                )
                            }
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                    // Dedicated India Static GK Master Section
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.56f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.34f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onOpenToolOverlay(ActiveToolOverlay.INDIA_STATIC_GK) }
                            .testTag("quick_india_static_gk_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.size(38.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        Icons.Rounded.Public,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "India Static GK (Full Content)",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "10 Units • Rivers, Parks, Polity, Dances, ISRO, HQ, Census & Quiz • EN + हिंदी",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                                )
                            }
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    // Dedicated General Science Master Section
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.36f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onOpenToolOverlay(ActiveToolOverlay.GENERAL_SCIENCE) }
                            .testTag("quick_general_science_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.size(38.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        Icons.Rounded.Science,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.tertiary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "General Science (Full Content)",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "12 Units • Physics, Chem, Biology, Vitamins, Tech & 15-Q Quiz • EN + हिंदी",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.85f)
                                )
                            }
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.tertiary
                            )
                        }
                    }
                    // Dedicated General Computer Knowledge Master Section
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.56f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.34f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onOpenToolOverlay(ActiveToolOverlay.GENERAL_COMPUTER) }
                            .testTag("quick_general_computer_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.14f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.size(38.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        Icons.Rounded.Computer,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.secondary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "General Computer GK (Full Content)",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "10 Units • Hardware, Office, DBMS, OSI, Cyber, Shortcuts & Quiz • EN + हिंदी",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                                )
                            }
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        QuickToolCard(
                            icon = Icons.Rounded.GridView,
                            title = "OMR & Drills",
                            subtitle = "Opt E • Re-Test",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.PRACTICE_ARCADE) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("quick_practice_arcade_card")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Bookmarks,
                            title = "Revision Hub",
                            subtitle = "Highlights • GK",
                            tint = MaterialTheme.colorScheme.tertiary,
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.SMART_REVISION) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("quick_smart_revision_card")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Timer,
                            title = "Focus & Labs",
                            subtitle = "Map • Target • Lab",
                            tint = MaterialTheme.colorScheme.secondary,
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.STUDY_MASTERY) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("quick_study_mastery_card")
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        QuickToolCard(
                            icon = Icons.Rounded.EventNote,
                            title = "Toolkit",
                            subtitle = "SRS • Plan • PDF",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.STUDENT_TOOLKIT) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("quick_student_toolkit_card")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Headphones,
                            title = "Audio Quiz",
                            subtitle = "Split • Peer Code",
                            tint = MaterialTheme.colorScheme.tertiary,
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.AUDIO_AND_CHALLENGE) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("quick_audio_challenge_card")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Analytics,
                            title = "Tracker",
                            subtitle = "Trends • Doubts",
                            tint = MaterialTheme.colorScheme.secondary,
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.TRACKER_AND_DOUBTS) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("quick_tracker_doubts_card")
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickToolCard(
                            icon = Icons.Rounded.AutoAwesome,
                            title = "AI Tutor",
                            subtitle = "Explain & Socratic",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                            onClick = onOpenTutor,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("quick_tutor_card")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Style,
                            title = "Flashcards",
                            subtitle = "${stats.deckCount} offline decks",
                            tint = MaterialTheme.colorScheme.tertiary,
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                            onClick = onOpenFlashcards,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("quick_flashcards_card")
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickToolCard(
                            icon = Icons.Rounded.Quiz,
                            title = "Practice Quiz",
                            subtitle = "${stats.quizCount} saved quizzes",
                            tint = MaterialTheme.colorScheme.secondary,
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            onClick = onOpenQuizzes,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("quick_quiz_card")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.EditNote,
                            title = "Essay Studio",
                            subtitle = "${stats.essayCount} active drafts",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.surfaceContainerHigh,
                            onClick = onOpenEssays,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("quick_essays_card")
                        )
                    }
                }
            }

            // Career, Govt Jobs & Paper AI Shortcuts
            item {
                Text(
                    text = "Career & Competitive Exams",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CompactHubTile(
                        icon = Icons.Rounded.AccountBalance,
                        title = "Govt Jobs",
                        subtitle = "20+ exam guides",
                        container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                        tint = MaterialTheme.colorScheme.primary,
                        onClick = onOpenGovtJobs,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_govt_jobs_tile")
                    )
                    CompactHubTile(
                        icon = Icons.Rounded.Explore,
                        title = "Career Path",
                        subtitle = "Multi-qual AI",
                        container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f),
                        tint = MaterialTheme.colorScheme.tertiary,
                        onClick = onOpenCareerPath,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_career_path_tile")
                    )
                    CompactHubTile(
                        icon = Icons.Rounded.FilePresent,
                        title = "Paper AI",
                        subtitle = "Compare docs",
                        container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                        tint = MaterialTheme.colorScheme.secondary,
                        onClick = onOpenPaperAi,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_paper_ai_tile")
                    )
                }
            }

            // More Study Tools (all 7 newly integrated capabilities)
            item {
                Text(
                    text = "More Study Tools",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickToolCard(
                            icon = Icons.Rounded.FactCheck,
                            title = "OMR & Paper Check",
                            subtitle = "Scan answers & −ve marks",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.OMR_EVALUATOR) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("tool_omr_evaluator_tile")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.MenuBook,
                            title = "Exam Facts Vault",
                            subtitle = "National & State topics",
                            tint = MaterialTheme.colorScheme.tertiary,
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.SUBJECT_FACTS) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("tool_subject_facts_tile")
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickToolCard(
                            icon = Icons.Rounded.GridOn,
                            title = "Bubble Simulator",
                            subtitle = "Digital OMR + blank PDF",
                            tint = MaterialTheme.colorScheme.secondary,
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.OMR_SIMULATOR) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("tool_omr_simulator_tile")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Functions,
                            title = "Formulas & Packs",
                            subtitle = "Shortcuts, हिंदी & offline",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.FORMULA_VAULT) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("tool_formula_vault_tile")
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickToolCard(
                            icon = Icons.Rounded.Bookmark,
                            title = "Mistakes & History",
                            subtitle = "Error tags & score trend",
                            tint = MaterialTheme.colorScheme.error,
                            container = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.MISTAKE_NOTEBOOK) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("tool_mistakes_tile")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Timer,
                            title = "Focus Timer",
                            subtitle = "Pomodoro & study streak",
                            tint = MaterialTheme.colorScheme.tertiary,
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.FOCUS_TIMER) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("tool_focus_timer_tile")
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickToolCard(
                            icon = Icons.Rounded.LibraryBooks,
                            title = "Old Papers & Keys",
                            subtitle = "PYQs with explanations",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.PAST_PAPERS) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("tool_past_papers_tile")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Computer,
                            title = "CBT Full Mock",
                            subtitle = "Section timer & palette",
                            tint = MaterialTheme.colorScheme.secondary,
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.CBT_MOCK) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("tool_cbt_mock_tile")
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickToolCard(
                            icon = Icons.Rounded.EventNote,
                            title = "Revision Planner",
                            subtitle = "Spaced exam schedule",
                            tint = MaterialTheme.colorScheme.tertiary,
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.REVISION_PLANNER) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("tool_revision_planner_tile")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Speed,
                            title = "Cutoff Estimator",
                            subtitle = "Target safe-score bands",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.surfaceContainerHigh,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.CUTOFF_ESTIMATOR) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("tool_cutoff_estimator_tile")
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickToolCard(
                            icon = Icons.Rounded.Headphones,
                            title = "Audio Revision",
                            subtitle = "0.75×–2× + sleep timer",
                            tint = MaterialTheme.colorScheme.secondary,
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.AUDIO_REVISION) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("tool_audio_revision_tile")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Keyboard,
                            title = "Typing & Précis",
                            subtitle = "WPM speed + word count",
                            tint = MaterialTheme.colorScheme.tertiary,
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.TYPING_TRAINER) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("tool_typing_trainer_tile")
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        CompactHubTile(
                            icon = Icons.Rounded.Newspaper,
                            title = "Daily GK",
                            subtitle = "Audio briefing",
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f),
                            tint = MaterialTheme.colorScheme.tertiary,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.CURRENT_AFFAIRS) },
                            modifier = Modifier.weight(1f).testTag("tool_current_affairs_tile")
                        )
                        CompactHubTile(
                            icon = Icons.Rounded.Checklist,
                            title = "Syllabus",
                            subtitle = "Track topics",
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                            tint = MaterialTheme.colorScheme.primary,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.SYLLABUS) },
                            modifier = Modifier.weight(1f).testTag("tool_syllabus_tile")
                        )
                        CompactHubTile(
                            icon = Icons.Rounded.CalendarMonth,
                            title = "Calendar",
                            subtitle = "Reminders",
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                            tint = MaterialTheme.colorScheme.secondary,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.EXAM_CALENDAR) },
                            modifier = Modifier.weight(1f).testTag("tool_calendar_tile")
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        CompactHubTile(
                            icon = Icons.Rounded.DocumentScanner,
                            title = "Scan Notes",
                            subtitle = "OCR & grade",
                            container = MaterialTheme.colorScheme.surfaceContainerHigh,
                            tint = MaterialTheme.colorScheme.primary,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.HANDWRITING_SCAN) },
                            modifier = Modifier.weight(1f).testTag("tool_handwriting_tile")
                        )
                        CompactHubTile(
                            icon = Icons.Rounded.Mic,
                            title = "Viva Coach",
                            subtitle = "Voice mock",
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                            tint = MaterialTheme.colorScheme.secondary,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.VOICE_COACH) },
                            modifier = Modifier.weight(1f).testTag("tool_voice_coach_tile")
                        )
                        CompactHubTile(
                            icon = Icons.Rounded.Groups,
                            title = "Groups",
                            subtitle = "Share decks",
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                            tint = MaterialTheme.colorScheme.primary,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.STUDY_GROUPS) },
                            modifier = Modifier.weight(1f).testTag("tool_groups_tile")
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onOpenToolOverlay(ActiveToolOverlay.ANALYTICS) }
                            .testTag("tool_analytics_row")
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(Icons.Rounded.Analytics, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Streak & Weak-Topic Heatmap", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    "14-day activity log & subject accuracy breakdown",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            // Advanced Bilingual Practice & Utility Hub (11 New Features)
            item(key = "home_advanced_bilingual_hub") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Advanced Practice & Tools / उन्नत अध्ययन उपकरण",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    QuickToolCard(
                        icon = Icons.Rounded.MenuBook,
                        title = "Advance Content Vault — 51 Packs • 1000 Capsules",
                        subtitle = "1000 कोष • CBSE PYQ/Lab • RJ बजट • VMOU/VGU वाइवा • 1–3–7d SRS PDF बाइंडर",
                        tint = MaterialTheme.colorScheme.primary,
                        container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
                        onClick = { onOpenToolOverlay(ActiveToolOverlay.ADVANCE_CONTENT_VAULT) },
                        modifier = Modifier.fillMaxWidth().testTag("tool_advance_vault_tile")
                    )
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickToolCard(
                            icon = Icons.Rounded.Quiz,
                            title = "Custom Mock / मॉक",
                            subtitle = "Easy • Med • Hard + E",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.62f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.CUSTOM_MOCK_BUILDER) },
                            modifier = Modifier.weight(1f).testTag("tool_custom_mock_tile")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Checklist,
                            title = "Statement Drill",
                            subtitle = "कथन-कारण • कठिनाई स्तर",
                            tint = MaterialTheme.colorScheme.secondary,
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.62f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.STATEMENT_DRILL) },
                            modifier = Modifier.weight(1f).testTag("tool_statement_drill_tile")
                        )
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickToolCard(
                            icon = Icons.Rounded.Analytics,
                            title = "Trend Analyzer",
                            subtitle = "परीक्षा विषय भार विश्लेषण",
                            tint = MaterialTheme.colorScheme.tertiary,
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.TREND_ANALYZER) },
                            modifier = Modifier.weight(1f).testTag("tool_trend_tile")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Style,
                            title = "Smart SRS Deck",
                            subtitle = "दोहराव कार्ड • Daily Due",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.surfaceContainerHigh,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.SMART_SRS_DECK) },
                            modifier = Modifier.weight(1f).testTag("tool_srs_deck_tile")
                        )
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        CompactHubTile(
                            icon = Icons.Rounded.AutoAwesome,
                            title = "Mnemonics",
                            subtitle = "ट्रिक्स कोष",
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            tint = MaterialTheme.colorScheme.secondary,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.MNEMONIC_VAULT) },
                            modifier = Modifier.weight(1f).testTag("tool_mnemonic_tile")
                        )
                        CompactHubTile(
                            icon = Icons.Rounded.Speed,
                            title = "Rapid-Fire",
                            subtitle = "वन-लाइनर",
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                            tint = MaterialTheme.colorScheme.primary,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.RAPID_FIRE_CARDS) },
                            modifier = Modifier.weight(1f).testTag("tool_rapid_fire_tile")
                        )
                        CompactHubTile(
                            icon = Icons.Rounded.Description,
                            title = "Letter Lab",
                            subtitle = "पत्र लेखन",
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                            tint = MaterialTheme.colorScheme.tertiary,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.OFFICIAL_LETTER_LAB) },
                            modifier = Modifier.weight(1f).testTag("tool_letter_lab_tile")
                        )
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        CompactHubTile(
                            icon = Icons.Rounded.Functions,
                            title = "Math Solver",
                            subtitle = "सूत्र व हल",
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                            tint = MaterialTheme.colorScheme.primary,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.MATH_FORMULA_SOLVER) },
                            modifier = Modifier.weight(1f).testTag("tool_math_solver_tile")
                        )
                        CompactHubTile(
                            icon = Icons.Rounded.CalendarMonth,
                            title = "Planner",
                            subtitle = "समय-सारणी",
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                            tint = MaterialTheme.colorScheme.secondary,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.STUDY_COUNTDOWN_PLANNER) },
                            modifier = Modifier.weight(1f).testTag("tool_countdown_planner_tile")
                        )
                        CompactHubTile(
                            icon = Icons.Rounded.Mic,
                            title = "Voice Notes",
                            subtitle = "बोलकर लिखें",
                            container = MaterialTheme.colorScheme.surfaceContainerHigh,
                            tint = MaterialTheme.colorScheme.tertiary,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.VOICE_NOTES_CAPTURE) },
                            modifier = Modifier.weight(1f).testTag("tool_voice_notes_tile")
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { onOpenToolOverlay(ActiveToolOverlay.OFFLINE_BACKUP_HUB) }
                            .testTag("tool_offline_backup_tile")
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Rounded.Bookmarks, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Offline Study Pack Backup / ऑफलाइन बैकअप (JSON)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text("Export or restore notes, mistakes, news & watchlist", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                        }
                    }
                }
            }

            // Deep Reference & Interactive Labs (12 New Bilingual Features & Content Packs)
            item(key = "home_deep_labs_hub") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Deep Reference & Interactive Labs / विशेष अध्ययन व अभ्यास लैब",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickToolCard(
                            icon = Icons.Rounded.Map,
                            title = "Map Quiz Atlas",
                            subtitle = "मानचित्र • Raj & India",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.62f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.MAP_QUIZ_ATLAS) },
                            modifier = Modifier.weight(1f).testTag("tool_map_quiz_tile")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.Radar,
                            title = "Adaptive Mock",
                            subtitle = "कमज़ोर-विषय अभ्यास",
                            tint = MaterialTheme.colorScheme.secondary,
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.62f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.ADAPTIVE_MOCK_ENGINE) },
                            modifier = Modifier.weight(1f).testTag("tool_adaptive_mock_tile")
                        )
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickToolCard(
                            icon = Icons.Rounded.CompareArrows,
                            title = "Comparison Tables",
                            subtitle = "तुलनात्मक सारणियाँ (10)",
                            tint = MaterialTheme.colorScheme.tertiary,
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.COMPARISON_MATRICES) },
                            modifier = Modifier.weight(1f).testTag("tool_comparison_tile")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.FactCheck,
                            title = "Elimination Coach",
                            subtitle = "विकल्प विलोपन ट्रिक्स",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.surfaceContainerHigh,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.ELIMINATION_COACH) },
                            modifier = Modifier.weight(1f).testTag("tool_elimination_coach_tile")
                        )
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        CompactHubTile(
                            icon = Icons.Rounded.Headphones,
                            title = "Podcasts",
                            subtitle = "ऑडियो पाठ",
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            tint = MaterialTheme.colorScheme.secondary,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.AUDIO_PODCAST_PLAYER) },
                            modifier = Modifier.weight(1f).testTag("tool_podcasts_tile")
                        )
                        CompactHubTile(
                            icon = Icons.Rounded.AccountBalance,
                            title = "Constitution",
                            subtitle = "पूर्ण संविधान तथ्य",
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                            tint = MaterialTheme.colorScheme.primary,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.CONSTITUTION_DIGEST) },
                            modifier = Modifier.weight(1f).testTag("tool_constitution_tile")
                        )
                        CompactHubTile(
                            icon = Icons.Rounded.Work,
                            title = "Raj Economy",
                            subtitle = "प्रशासन व योजना",
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                            tint = MaterialTheme.colorScheme.tertiary,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.RAJ_ADMIN_ECONOMY) },
                            modifier = Modifier.weight(1f).testTag("tool_raj_admin_tile")
                        )
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        CompactHubTile(
                            icon = Icons.Rounded.Analytics,
                            title = "DI & Logic",
                            subtitle = "ग्राफ व तर्क",
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                            tint = MaterialTheme.colorScheme.primary,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.REASONING_DI_LAB) },
                            modifier = Modifier.weight(1f).testTag("tool_di_lab_tile")
                        )
                        CompactHubTile(
                            icon = Icons.Rounded.Science,
                            title = "Sci & CS Lab",
                            subtitle = "आरेख व SQL",
                            container = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                            tint = MaterialTheme.colorScheme.secondary,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.SCIENCE_DIAGRAMS_LAB) },
                            modifier = Modifier.weight(1f).testTag("tool_science_lab_tile")
                        )
                        CompactHubTile(
                            icon = Icons.Rounded.Translate,
                            title = "Word Pairs",
                            subtitle = "शब्द-युग्म",
                            container = MaterialTheme.colorScheme.surfaceContainerHigh,
                            tint = MaterialTheme.colorScheme.tertiary,
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.CONFUSABLE_HINDI_ENG) },
                            modifier = Modifier.weight(1f).testTag("tool_confusable_tile")
                        )
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickToolCard(
                            icon = Icons.Rounded.Public,
                            title = "Environment Hub",
                            subtitle = "पर्यावरण • Ramsar • AQI",
                            tint = MaterialTheme.colorScheme.tertiary,
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.52f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.ENVIRONMENT_ECOLOGY_HUB) },
                            modifier = Modifier.weight(1f).testTag("tool_env_hub_tile")
                        )
                        QuickToolCard(
                            icon = Icons.Rounded.EditNote,
                            title = "Descriptive Eval",
                            subtitle = "निबंध/पत्र मूल्यांकन",
                            tint = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.52f),
                            onClick = { onOpenToolOverlay(ActiveToolOverlay.DESCRIPTIVE_EVALUATOR) },
                            modifier = Modifier.weight(1f).testTag("tool_desc_eval_tile")
                        )
                    }
                }
            }

            // Recent Flashcard Decks
            if (recentDecks.isNotEmpty()) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Offline Flashcard Decks",
                            style = MaterialTheme.typography.titleMedium
                        )
                        TextButton(onClick = onOpenFlashcards) {
                            Text("View all")
                        }
                    }
                }
                items(recentDecks.take(2), key = { "deck_${it.id}" }) { deck ->
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onOpenDeck(deck) }
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.tertiaryContainer,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.size(44.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Rounded.Style,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onTertiaryContainer,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = deck.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${deck.subject} • ${deck.difficulty}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = "Open deck",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            // Recent Essays
            if (recentEssays.isNotEmpty()) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Recent Essays",
                            style = MaterialTheme.typography.titleMedium
                        )
                        TextButton(onClick = onOpenEssays) {
                            Text("View all")
                        }
                    }
                }
                items(recentEssays.take(2), key = { "essay_${it.id}" }) { essay ->
                    val words = countWords(essay.content)
                    val progress = (words.toFloat() / essay.targetWords.coerceAtLeast(1)).coerceIn(0f, 1f)
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onOpenEssay(essay) }
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Description,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = essay.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(5.dp)
                                    .clip(CircleShape),
                                color = MaterialTheme.colorScheme.primary,
                                trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "${essay.essayType} • $words / ${essay.targetWords} words",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = formatRelativeTime(essay.updatedAt),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun QuickToolCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    tint: Color,
    container: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = container,
        shape = RoundedCornerShape(20.dp),
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                color = MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.85f),
                shape = CircleShape,
                modifier = Modifier.size(38.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = tint,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun CompactHubTile(
    icon: ImageVector,
    title: String,
    subtitle: String,
    container: Color,
    tint: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = container,
        shape = RoundedCornerShape(18.dp),
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
