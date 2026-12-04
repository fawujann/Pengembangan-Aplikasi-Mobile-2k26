package com.itera.pam.myprofile.ui.theme

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private const val DURASI_TRANSISI = 500

@Composable
fun ProfileTheme(darkMode: Boolean, content: @Composable () -> Unit) {
    val target = if (darkMode) darkColorScheme() else lightColorScheme()
    MaterialTheme(colorScheme = animasiWarna(target), content = content)
}

@Composable
private fun animasiWarna(target: ColorScheme): ColorScheme {
    @Composable
    fun animasi(warna: Color): Color =
        animateColorAsState(warna, tween(DURASI_TRANSISI)).value

    return target.copy(
        primary = animasi(target.primary),
        onPrimary = animasi(target.onPrimary),
        primaryContainer = animasi(target.primaryContainer),
        onPrimaryContainer = animasi(target.onPrimaryContainer),
        background = animasi(target.background),
        onBackground = animasi(target.onBackground),
        surface = animasi(target.surface),
        onSurface = animasi(target.onSurface),
        surfaceVariant = animasi(target.surfaceVariant),
        onSurfaceVariant = animasi(target.onSurfaceVariant),
        surfaceContainerHighest = animasi(target.surfaceContainerHighest),
        outline = animasi(target.outline),
        error = animasi(target.error)
    )
}
