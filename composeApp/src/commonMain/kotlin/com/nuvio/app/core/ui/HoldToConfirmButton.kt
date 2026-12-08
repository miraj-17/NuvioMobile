package com.nuvio.app.core.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

/**
 * Destructive-action control inspired by press-and-hold micro-interactions.
 * A short hold is required; early release resets the progress.
 * Screen-reader activation remains available as an accessible alternative.
 */
@Composable
fun HoldToConfirmButton(
    text: String,
    onConfirmed: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    holdDurationMillis: Int = 900,
) {
    val progress = remember { Animatable(0f) }
    val shape = RoundedCornerShape(18.dp)
    val accent = MaterialTheme.colorScheme.error

    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .clip(shape)
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.48f))
            .border(1.dp, accent.copy(alpha = 0.55f), shape)
            .semantics {
                role = Role.Button
                onClick(label = text) {
                    if (enabled) onConfirmed()
                    true
                }
            }
            .pointerInput(enabled, holdDurationMillis) {
                if (enabled) {
                    detectTapGestures(
                        onPress = {
                            coroutineScope {
                                val animation = launch {
                                    progress.animateTo(
                                        targetValue = 1f,
                                        animationSpec = tween(durationMillis = holdDurationMillis),
                                    )
                                }
                                val released = tryAwaitRelease()
                                val completed = animation.isCompleted
                                animation.cancel()
                                if (released && completed) {
                                    onConfirmed()
                                }
                                progress.snapTo(0f)
                            }
                        },
                    )
                }
            },
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .fillMaxWidth(progress.value)
                .heightIn(min = 52.dp)
                .background(accent.copy(alpha = 0.20f)),
        )
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            color = if (enabled) accent else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f),
            style = MaterialTheme.typography.labelLarge,
        )
    }
}
