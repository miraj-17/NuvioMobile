package com.nuvio.app.core.ui

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape

/**
 * Platform-aware Liquid Glass surface.
 * Android uses the native shader; platforms without the renderer keep their normal surface.
 */
internal expect fun Modifier.cineVerseGlass(shape: Shape): Modifier
