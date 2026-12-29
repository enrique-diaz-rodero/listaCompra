package com.enriquediaz.listacompra.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Esquema Cozy Claro (Sylveon & Gardevoir inspired)
private val CozyLightColorScheme = lightColorScheme(
    primary = SylveonPinkPrimary,
    onPrimary = Color.White,
    primaryContainer = SylveonPinkContainer,
    onPrimaryContainer = SylveonOnPinkContainer,
    secondary = GardevoirMintSecondary,
    onSecondary = Color.White,
    secondaryContainer = GardevoirMintContainer,
    onSecondaryContainer = GardevoirOnMintContainer,
    tertiary = SylveonRibbonBlue,
    tertiaryContainer = SylveonRibbonBlueContainer,
    background = CozyBackground,
    surface = CozySurface,
    surfaceVariant = CozySurfaceVariant,
    onSurface = CozyOnSurface,
    onSurfaceVariant = CozyOnSurface,
    outline = CozyOutline
)

// Esquema Cozy Oscuro
private val CozyDarkColorScheme = darkColorScheme(
    primary = CozyDarkPrimary,
    onPrimary = Color.Black,
    primaryContainer = CozyDarkPrimaryContainer,
    onPrimaryContainer = Color.White,
    secondary = CozyDarkSecondary,
    onSecondary = Color.Black,
    secondaryContainer = CozyDarkSecondaryContainer,
    background = CozyDarkBackground,
    surface = CozyDarkSurface,
    onSurface = Color(0xFFF3E5F5)
)

// Esquema Normal / Moderno Claro
private val NormalLightColorScheme = lightColorScheme(
    primary = NormalPrimary,
    onPrimary = Color.White,
    primaryContainer = NormalPrimaryContainer,
    onPrimaryContainer = NormalOnPrimaryContainer,
    secondary = NormalSecondary,
    onSecondary = Color.White,
    secondaryContainer = NormalSecondaryContainer,
    onSecondaryContainer = NormalOnSecondaryContainer,
    background = NormalBackground,
    surface = NormalSurface,
    surfaceVariant = NormalSurfaceVariant,
    onSurface = NormalOnSurface,
    outline = NormalOutline
)

// Esquema Normal / Moderno Oscuro
private val NormalDarkColorScheme = darkColorScheme(
    primary = Color(0xFF93C5FD),
    primaryContainer = Color(0xFF1E40AF),
    secondary = Color(0xFF5EEAD4),
    background = Color(0xFF0F172A),
    surface = Color(0xFF1E293B),
    onSurface = Color(0xFFF8FAFC)
)

@Composable
fun ListaCompraTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    themeMode: String = "cozy",
    content: @Composable () -> Unit
) {
    val colorScheme = when (themeMode) {
        "normal" -> if (darkTheme) NormalDarkColorScheme else NormalLightColorScheme
        else -> if (darkTheme) CozyDarkColorScheme else CozyLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
