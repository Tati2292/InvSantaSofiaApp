package com.santasofia.inv.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val SsColorScheme = lightColorScheme(
    primary = SsPrimary,
    onPrimary = SsOnPrimary,

    background = SsBackground,
    onBackground = SsOnSurface,

    surface = SsSurface,
    onSurface = SsOnSurface,

    outline = SsOutline
)

@Composable
fun InvSantaSofiaAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SsColorScheme,
        typography = MaterialTheme.typography, // puedes dejar las por defecto
        content = content
    )
}
