package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculateCentroid
import androidx.compose.foundation.gestures.calculateCentroidSize
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material.icons.rounded.ZoomOut
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.math.abs
import kotlin.math.roundToInt

const val CONTENT_ZOOM_MIN = 0.80f
const val CONTENT_ZOOM_MAX = 1.85f
const val CONTENT_ZOOM_DEFAULT = 1.0f

val LocalContentZoom = compositionLocalOf { CONTENT_ZOOM_DEFAULT }

/**
 * Wraps study screens so users can slide two fingers outward (spread) to zoom content in
 * and pinch inward to zoom back out.
 *
 * Uses a hybrid strategy for zero lag:
 * 1. During an active two-finger gesture, previews zoom via GPU graphicsLayer scale (60fps, zero relayout).
 * 2. When the gesture ends, commits the zoom to LocalDensity.fontScale so text reflows razor-sharply
 *    within screen width with zero horizontal clipping and normal vertical scrolling.
 *
 * One-finger taps, scrolls, drags, and horizontal swipes pass through completely untouched.
 */
@Composable
fun PinchToZoomContainer(
    committedZoom: Float,
    onZoomCommit: (Float) -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val safeCommitted = committedZoom.coerceIn(CONTENT_ZOOM_MIN, CONTENT_ZOOM_MAX)
    val latestCommitted by rememberUpdatedState(safeCommitted)
    val latestOnCommit by rememberUpdatedState(onZoomCommit)

    var isPinching by remember { mutableStateOf(false) }
    var liveZoom by remember { mutableFloatStateOf(safeCommitted) }
    var centroidPx by remember { mutableStateOf(Offset.Unspecified) }
    var containerSize by remember { mutableStateOf(IntSize.Zero) }
    var hudTriggerTick by remember { mutableLongStateOf(0L) }
    var showHud by remember { mutableStateOf(false) }

    LaunchedEffect(safeCommitted) {
        if (!isPinching) {
            liveZoom = safeCommitted
        }
    }

    LaunchedEffect(hudTriggerTick, isPinching) {
        if (hudTriggerTick == 0L) return@LaunchedEffect
        showHud = true
        if (!isPinching) {
            delay(2_200L)
            showHud = false
        }
    }

    val previewScale = if (isPinching && latestCommitted > 0.01f) {
        (liveZoom / latestCommitted).coerceIn(0.60f, 1.90f)
    } else {
        1f
    }
    val origin = remember(centroidPx, containerSize) {
        if (centroidPx != Offset.Unspecified && containerSize.width > 0 && containerSize.height > 0) {
            TransformOrigin(
                pivotFractionX = (centroidPx.x / containerSize.width.toFloat()).coerceIn(0f, 1f),
                pivotFractionY = (centroidPx.y / containerSize.height.toFloat()).coerceIn(0f, 1f)
            )
        } else {
            TransformOrigin.Center
        }
    }

    val baseDensity = LocalDensity.current
    val zoomedDensity = remember(baseDensity, safeCommitted) {
        Density(
            density = baseDensity.density,
            fontScale = (baseDensity.fontScale * safeCommitted).coerceIn(0.75f, 2.4f)
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .clipToBounds()
            .onSizeChanged { containerSize = it }
            .pointerInput(Unit) {
                awaitEachGesture {
                    awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
                    var gestureZoom = latestCommitted
                    var initialSpan = -1f
                    var pinchActive = false

                    do {
                        val event = awaitPointerEvent(PointerEventPass.Initial)
                        val pressedCount = event.changes.count { it.pressed }

                        if (pressedCount >= 2) {
                            val span = event.calculateCentroidSize(useCurrent = true)
                            if (initialSpan <= 0f && span.isFinite() && span > 0f) {
                                initialSpan = span
                                gestureZoom = latestCommitted
                                centroidPx = event.calculateCentroid(useCurrent = true)
                            } else if (initialSpan > 0f) {
                                val spanDelta = abs(span - initialSpan)
                                if (!pinchActive && spanDelta >= 10f) {
                                    pinchActive = true
                                    isPinching = true
                                    hudTriggerTick += 1L
                                }
                                if (pinchActive) {
                                    val zoomDelta = event.calculateZoom()
                                    if (zoomDelta.isFinite() && zoomDelta > 0f && abs(zoomDelta - 1f) > 0.001f) {
                                        gestureZoom = (gestureZoom * zoomDelta)
                                            .coerceIn(CONTENT_ZOOM_MIN, CONTENT_ZOOM_MAX)
                                        liveZoom = gestureZoom
                                        centroidPx = event.calculateCentroid(useCurrent = true)
                                    }
                                    event.changes.forEach { change ->
                                        if (change.pressed) change.consume()
                                    }
                                }
                            }
                        } else if (pinchActive) {
                            // Fingers lifted below 2 — commit smoothly right now
                            isPinching = false
                            pinchActive = false
                            val finalScale = gestureZoom.coerceIn(CONTENT_ZOOM_MIN, CONTENT_ZOOM_MAX)
                            if (abs(finalScale - latestCommitted) >= 0.02f) {
                                latestOnCommit(finalScale)
                            }
                            liveZoom = finalScale
                            centroidPx = Offset.Unspecified
                            hudTriggerTick += 1L
                            initialSpan = -1f
                        } else {
                            initialSpan = -1f
                        }
                    } while (event.changes.any { it.pressed })

                    if (pinchActive) {
                        isPinching = false
                        val finalScale = gestureZoom.coerceIn(CONTENT_ZOOM_MIN, CONTENT_ZOOM_MAX)
                        if (abs(finalScale - latestCommitted) >= 0.02f) {
                            latestOnCommit(finalScale)
                        }
                        liveZoom = finalScale
                        centroidPx = Offset.Unspecified
                        hudTriggerTick += 1L
                    }
                }
            }
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = previewScale
                    scaleY = previewScale
                    transformOrigin = origin
                }
        ) {
            CompositionLocalProvider(
                LocalDensity provides zoomedDensity,
                LocalContentZoom provides safeCommitted
            ) {
                content()
            }
        }

        val displayZoom = if (isPinching) liveZoom else safeCommitted
        val zoomPercent = (displayZoom * 100f).roundToInt()
        val canReset = abs(displayZoom - CONTENT_ZOOM_DEFAULT) >= 0.03f

        AnimatedVisibility(
            visible = showHud,
            enter = fadeIn() + scaleIn(initialScale = 0.90f),
            exit = fadeOut() + scaleOut(targetScale = 0.90f),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 12.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.inverseSurface.copy(alpha = 0.92f),
                contentColor = MaterialTheme.colorScheme.inverseOnSurface,
                shadowElevation = 6.dp,
                border = BorderStroke(
                    1.dp,
                    MaterialTheme.colorScheme.inverseOnSurface.copy(alpha = 0.14f)
                ),
                modifier = Modifier.testTag("content_zoom_pill")
            ) {
                Row(
                    modifier = Modifier.padding(
                        start = 14.dp,
                        end = if (canReset) 4.dp else 14.dp,
                        top = 2.dp,
                        bottom = 2.dp
                    ),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = if (displayZoom < 0.98f) Icons.Rounded.ZoomOut else Icons.Rounded.ZoomIn,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "$zoomPercent%",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                    if (canReset) {
                        Surface(
                            onClick = {
                                isPinching = false
                                liveZoom = CONTENT_ZOOM_DEFAULT
                                onZoomCommit(CONTENT_ZOOM_DEFAULT)
                                hudTriggerTick += 1L
                            },
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .semantics { contentDescription = "Reset zoom to 100%" }
                                .testTag("content_zoom_reset_btn")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Refresh,
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = "Reset",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
