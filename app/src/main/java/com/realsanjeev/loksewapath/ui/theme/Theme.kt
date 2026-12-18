package com.realsanjeev.loksewapath.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = Brand,
    onPrimary = Surface,
    primaryContainer = BrandSoft,
    onPrimaryContainer = BrandInk,
    secondary = Gold,
    onSecondary = Surface,
    secondaryContainer = GoldSoft,
    onSecondaryContainer = GoldInk,
    tertiary = Blue,
    onTertiary = Surface,
    background = Paper,
    onBackground = Ink,
    surface = Surface,
    onSurface = Ink,
    surfaceVariant = Paper2,
    onSurfaceVariant = Ink2,
    outline = Line,
    outlineVariant = LineSoft,
    error = Red,
    onError = Surface,
    errorContainer = RedSoft,
    onErrorContainer = Red,
)

private val DarkColorScheme = darkColorScheme(
    primary = NightBrand,
    onPrimary = NightPaper,
    primaryContainer = NightBrandSoft,
    onPrimaryContainer = NightBrandInk,
    secondary = NightGold,
    onSecondary = NightPaper,
    secondaryContainer = NightGoldSoft,
    onSecondaryContainer = NightGoldInk,
    tertiary = NightBlue,
    onTertiary = NightPaper,
    background = NightPaper,
    onBackground = NightInk,
    surface = NightSurface,
    onSurface = NightInk,
    surfaceVariant = NightPaper2,
    onSurfaceVariant = NightInk2,
    outline = NightLine,
    outlineVariant = NightLineSoft,
    error = NightRed,
    onError = NightPaper,
    errorContainer = NightRedSoft,
    onErrorContainer = NightRed,
)

private val LokSewaShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

object LokSewaTheme {
    val colors: LokSewaColors
        @Composable
        @ReadOnlyComposable
        get() = LocalLokSewaColors.current

    @Composable
    operator fun invoke(
        darkTheme: Boolean = isSystemInDarkTheme(),
        content: @Composable () -> Unit,
    ) {
        val colors = if (darkTheme) DarkLokSewaColors else LightLokSewaColors
        CompositionLocalProvider(LocalLokSewaColors provides colors) {
            MaterialTheme(
                colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
                typography = LokSewaTypography,
                shapes = LokSewaShapes,
                content = content,
            )
        }
    }
}
