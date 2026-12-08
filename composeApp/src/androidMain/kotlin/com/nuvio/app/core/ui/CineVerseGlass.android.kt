package com.nuvio.app.core.ui

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import com.wexpa.liquidglass.Glass
import com.wexpa.liquidglass.glassEffect

internal actual fun Modifier.cineVerseGlass(shape: Shape): Modifier =
    glassEffect(Glass.Regular.tint(androidx.compose.ui.graphics.Color(0xFF8B5CF6)), shape)
