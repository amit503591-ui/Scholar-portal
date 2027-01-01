package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ScholarDeepContentCatalog
import kotlin.math.hypot

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapQuizAtlasScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    var region by remember { mutableStateOf("Rajasthan") }
    val pins = remember(region) { ScholarDeepContentCatalog.mapPins.filter { it.region == region } }
    var targetIdx by remember(region) { mutableIntStateOf(0) }
    var score by remember(region) { mutableIntStateOf(0) }
    var lastStatus by remember(region) { mutableStateOf<Pair<Boolean, String>?>(null) }
    var tappedId by remember(region) { mutableStateOf<String?>(null) }

    val primaryColor = MaterialTheme.colorScheme.primary
    val secondaryColor = MaterialTheme.colorScheme.secondary
    val tertiaryColor = MaterialTheme.colorScheme.tertiary
    val errorColor = MaterialTheme.colorScheme.error
    val surfaceColor = MaterialTheme.colorScheme.surfaceContainerLow

    val target = pins.getOrNull(targetIdx)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Interactive Map Quiz", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("मानचित्र अभ्यास • $region • Score: $score/${pins.size}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("map_quiz_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(selected = region == "Rajasthan", onClick = { region = "Rajasthan" }, label = { Text("Rajasthan / राजस्थान") }, modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("map_chip_raj"))
                FilterChip(selected = region == "India", onClick = { region = "India" }, label = { Text("India / भारत") }, modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("map_chip_ind"))
            }

            if (target != null) {
                Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text("Tap on map / मानचित्र पर चुनें: ${target.nameEn} (${target.nameHi})", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text("Clue: ${target.clueEn}", style = MaterialTheme.typography.bodySmall)
                        Text(target.clueHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = surfaceColor,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth().weight(1f).testTag("map_quiz_canvas")
            ) {
                Canvas(
                    modifier = Modifier.fillMaxSize().pointerInput(pins, targetIdx) {
                        detectTapGestures { offset ->
                            val w = size.width.toFloat()
                            val h = size.height.toFloat()
                            val nearest = pins.minByOrNull { p ->
                                hypot(offset.x - p.xFrac * w, offset.y - p.yFrac * h)
                            } ?: return@detectTapGestures
                            val dist = hypot(offset.x - nearest.xFrac * w, offset.y - nearest.yFrac * h)
                            if (dist < w * 0.16f && target != null) {
                                tappedId = nearest.id
                                val correct = nearest.id == target.id
                                if (correct) score++
                                lastStatus = correct to "${nearest.nameEn} (${nearest.nameHi}) — ${nearest.categoryEn}"
                            }
                        }
                    }
                ) {
                    val w = size.width
                    val h = size.height
                    // Stylized schematic region boundary polygon
                    val path = Path().apply {
                        if (region == "Rajasthan") {
                            moveTo(w * 0.36f, h * 0.12f)
                            lineTo(w * 0.65f, h * 0.24f)
                            lineTo(w * 0.92f, h * 0.44f)
                            lineTo(w * 0.72f, h * 0.78f)
                            lineTo(w * 0.45f, h * 0.92f)
                            lineTo(w * 0.24f, h * 0.70f)
                            lineTo(w * 0.08f, h * 0.44f)
                            lineTo(w * 0.24f, h * 0.26f)
                            close()
                        } else {
                            moveTo(w * 0.36f, h * 0.08f)
                            lineTo(w * 0.56f, h * 0.24f)
                            lineTo(w * 0.88f, h * 0.30f)
                            lineTo(w * 0.74f, h * 0.46f)
                            lineTo(w * 0.62f, h * 0.62f)
                            lineTo(w * 0.48f, h * 0.92f)
                            lineTo(w * 0.33f, h * 0.72f)
                            lineTo(w * 0.14f, h * 0.48f)
                            lineTo(w * 0.28f, h * 0.25f)
                            close()
                        }
                    }
                    drawPath(path, color = primaryColor.copy(alpha = 0.09f))
                    drawPath(path, color = primaryColor.copy(alpha = 0.55f), style = Stroke(width = 4f))

                    pins.forEach { p ->
                        val center = Offset(p.xFrac * w, p.yFrac * h)
                        val pinColor = when {
                            tappedId == p.id && target?.id == p.id -> tertiaryColor
                            tappedId == p.id && target?.id != p.id -> errorColor
                            else -> secondaryColor
                        }
                        drawCircle(Color.White, radius = 20f, center = center)
                        drawCircle(pinColor, radius = 14f, center = center)
                    }
                }
            }

            lastStatus?.let { (ok, msg) ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (ok) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.errorContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        if (ok) "✓ Correct / सही! $msg" else "✗ You tapped / आपने चुना: $msg",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(
                    onClick = { targetIdx = 0; score = 0; lastStatus = null; tappedId = null },
                    modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                ) { Text("Reset / रीसेट") }
                Button(
                    onClick = {
                        targetIdx = (targetIdx + 1) % pins.size
                        lastStatus = null
                        tappedId = null
                    },
                    modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("map_next_btn")
                ) { Text("Next Pin / अगला") }
            }
        }
    }
}
