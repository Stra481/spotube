/*
 * Copyright (C) 2026 Kingkor Roy Tirtho and Spotube Contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package org.spotube.spotube.core.ui.theming

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.sin

import org.spotube.spotube.modules.settings.Theme
import org.spotube.spotube.modules.settings.UserSettings
import org.spotube.millennium.composables.MillenniumButtonMotion
import org.spotube.millennium.composables.MillenniumButtonTheme
import org.spotube.millennium.composables.defaultMillenniumButtonTheme
import org.spotube.millennium.theme.MillenniumControlState
import org.spotube.millennium.composables.MillenniumModalBottomSheetTheme
import org.spotube.millennium.composables.MillenniumSidebarTheme
import org.spotube.millennium.composables.MillenniumTooltipHost
import org.spotube.millennium.composables.MillenniumTopAppBarTheme
import org.spotube.millennium.composables.MillenniumTopAppBarThemeProperties
import org.spotube.millennium.composables.defaultMillenniumModalBottomSheetTheme
import org.spotube.millennium.composables.defaultMillenniumSidebarTheme
import org.spotube.millennium.composables.defaultMillenniumTopAppBarTheme
import org.spotube.millennium.theme.MillenniumColors
import org.spotube.millennium.theme.MillenniumColorSchemes
import org.spotube.millennium.theme.MillenniumControlStateProperty
import org.spotube.millennium.theme.MillenniumDarkThemeComponents
import org.spotube.millennium.theme.MillenniumLightThemeComponents
import org.spotube.millennium.theme.MillenniumPalette
import org.spotube.millennium.theme.MillenniumTheme
import org.spotube.millennium.theme.MillenniumThemeConfig

/**
 * Semantic color roles used across the app, resolved from the active Millennium palette.
 *
 * This is not a second palette: every role is derived from [MillenniumColors], so the
 * whole app follows the selected Millennium accent family and light/dark appearance.
 */
@Immutable
data class AppColors(
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val onSecondary: Color,
    val secondaryContainer: Color,
    val onSecondaryContainer: Color,
    val tertiaryContainer: Color,
    val onTertiaryContainer: Color,
    val background: Color,
    val onBackground: Color,
    val surface: Color,
    val onSurface: Color,
    val surfaceVariant: Color,
    val onSurfaceVariant: Color,
    val surfaceContainer: Color,
    val surfaceContainerHigh: Color,
    val surfaceContainerHighest: Color,
    val inverseSurface: Color,
    val inverseOnSurface: Color,
    val outline: Color,
    val outlineVariant: Color,
    val error: Color,
    val onError: Color,
    val errorContainer: Color,
    val onErrorContainer: Color,
    val scrim: Color
)

/** Maps Millennium's semantic palette onto the app's role names. */
fun appColorsFrom(m: MillenniumColors): AppColors = AppColors(
    primary = m.accent,
    onPrimary = m.onAccent,
    primaryContainer = m.raised,
    onPrimaryContainer = m.text,
    secondary = m.accent,
    onSecondary = m.onAccent,
    secondaryContainer = m.raised,
    onSecondaryContainer = m.text,
    tertiaryContainer = m.raised,
    onTertiaryContainer = m.text,
    background = m.background,
    onBackground = m.text,
    surface = m.surface,
    onSurface = m.text,
    surfaceVariant = m.inset,
    onSurfaceVariant = m.muted,
    surfaceContainer = m.surface,
    surfaceContainerHigh = m.raised,
    surfaceContainerHighest = m.raised,
    inverseSurface = m.text,
    inverseOnSurface = m.background,
    outline = m.border,
    outlineVariant = m.border,
    error = m.danger,
    onError = m.background,
    errorContainer = m.danger.copy(alpha = 0.16f),
    onErrorContainer = m.danger,
    scrim = m.scrim
)

/** Named text styles used by the app, independent of Material typography. */
@Immutable
data class AppTypography(
    val displaySmall: TextStyle,
    val headlineLarge: TextStyle,
    val headlineMedium: TextStyle,
    val headlineSmall: TextStyle,
    val titleLarge: TextStyle,
    val titleMedium: TextStyle,
    val titleSmall: TextStyle,
    val bodyLarge: TextStyle,
    val bodyMedium: TextStyle,
    val bodySmall: TextStyle,
    val labelLarge: TextStyle,
    val labelMedium: TextStyle,
    val labelSmall: TextStyle
)

private fun style(
    size: Int,
    lineHeight: Int,
    weight: FontWeight = FontWeight.Normal
): TextStyle = TextStyle(
    fontFamily = FontFamily.SansSerif,
    fontSize = size.sp,
    lineHeight = lineHeight.sp,
    fontWeight = weight
)

val AppDefaultTypography = AppTypography(
    displaySmall = style(36, 44, FontWeight.Bold),
    headlineLarge = style(32, 40, FontWeight.Bold),
    headlineMedium = style(28, 36, FontWeight.Bold),
    headlineSmall = style(24, 32, FontWeight.SemiBold),
    titleLarge = style(22, 28, FontWeight.SemiBold),
    titleMedium = style(16, 24, FontWeight.SemiBold),
    titleSmall = style(14, 20, FontWeight.SemiBold),
    bodyLarge = style(16, 24),
    bodyMedium = style(14, 20),
    bodySmall = style(12, 16),
    labelLarge = style(14, 20, FontWeight.SemiBold),
    labelMedium = style(12, 16, FontWeight.Medium),
    labelSmall = style(11, 16, FontWeight.Medium)
)

/** Corner shapes used by the app. */
@Immutable
data class AppShapes(
    val small: Shape,
    val medium: Shape,
    val large: Shape
)

val AppDefaultShapes = AppShapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(28.dp)
)

/**
 * Palette sombre plate inspirée de Silicon (bleu nuit + bleu électrique).
 *
 * accentTop et accentBottom sont identiques : le dégradé brillant des boutons
 * devient donc un aplat. highlight est transparent : plus de liseré brillant.
 * background est transparent et surface/raised/inset sont semi-transparents :
 * le fond en dégradé dessiné dans SpotubeTheme se voit derrière les panneaux.
 */
private val SiliconDarkColors = MillenniumColors(
    background = Color.Transparent,
    surface = Color(0xFF121212),
    raised = Color(0xFF1F1F1F),
    inset = Color(0xFF0A0A0A),
    text = Color(0xFFFFFFFF),
    muted = Color(0xFFB3B3B3),
    border = Color(0xFF2A2A2A),
    highlight = Color.Transparent,
    accent = Color(0xFF5B6BFF),
    accentTop = Color(0xFF3340F0),
    accentBottom = Color(0xFF3340F0),
    onAccent = Color.White,
    success = Color(0xFF5EE6A8),
    danger = Color(0xFFFF6B81),
    scrim = Color(0xCC000000),
)

private val SiliconColorSchemes = MillenniumColorSchemes(dark = SiliconDarkColors)

val LocalAppColors =
    staticCompositionLocalOf { appColorsFrom(org.spotube.millennium.theme.MillenniumLightColors) }
val LocalAppTypography = staticCompositionLocalOf { AppDefaultTypography }
val LocalAppShapes = staticCompositionLocalOf { AppDefaultShapes }

/** Reads the active app theme tokens, all backed by Millennium. */
object AppTheme {
    val colors: AppColors @Composable get() = LocalAppColors.current
    val typography: AppTypography @Composable get() = LocalAppTypography.current
    val shapes: AppShapes @Composable get() = LocalAppShapes.current
}

/**
 * The app's single source of truth for colour.
 *
 * Installs [MillenniumTheme] with the user's selected [UserSettings.palette] and light/dark
 * [UserSettings.theme], then derives the app's semantic [AppColors], [AppTypography] and
 * [AppShapes] tokens from the active Millennium theme.
 */
@Composable
fun SpotubeTheme(
    settings: UserSettings,
    content: @Composable () -> Unit
) {
    val isDarkTheme = when (settings.theme) {
        Theme.LIGHT -> false
        Theme.DARK -> true
        Theme.SYSTEM -> isSystemDarkTheme()
    }
    val palette: MillenniumPalette = settings.palette

    val darkTheme = MillenniumDarkThemeComponents
    val lightTheme = MillenniumLightThemeComponents

    val accent = Color(settings.accentColor)
    val colorSchemes = remember(settings.accentColor) {
        MillenniumColorSchemes(
            dark = SiliconDarkColors.copy(
                accent = lerp(accent, Color.White, 0.25f),
                accentTop = accent,
                accentBottom = accent,
                onAccent = if (accent.luminance() > 0.5f) Color(0xFF0A0C1F) else Color.White
            )
        )
    }

    MillenniumTheme(
        dark = isDarkTheme,
        config = MillenniumThemeConfig(
            colorSchemes = colorSchemes,
            palette = palette,
            dark = darkTheme.copy(
                topAppBarTheme = MillenniumTopAppBarTheme(
                    properties = darkTheme.topAppBarTheme.properties.copy(
                        separatorColor = Color.Transparent
                    )
                ),
                modalBottomSheetTheme = compactModalBottomSheetTheme(),
                sidebarTheme = flatSidebarTheme(),
                buttonTheme = modernButtonTheme(
                    accent = accent,
                    onAccent = if (accent.luminance() > 0.5f) Color(0xFF0A0C1F) else Color.White,
                    danger = SiliconDarkColors.danger
                )
            ),
            light = lightTheme.copy(
                topAppBarTheme = MillenniumTopAppBarTheme(
                    properties = lightTheme.topAppBarTheme.properties.copy(
                        separatorColor = Color.Transparent
                    )
                ),
                modalBottomSheetTheme = compactModalBottomSheetTheme()
            )
        )
    ) {
        val colors = appColorsFrom(MillenniumTheme.colors)
        MillenniumTooltipHost {
            CompositionLocalProvider(
                LocalAppColors provides colors,
                LocalAppTypography provides AppDefaultTypography,
                LocalAppShapes provides AppDefaultShapes
            ) {
                val c1 = Color(settings.bgColor1)
                val c2 = lerp(c1, Color(settings.bgColor2), settings.bgIntensity / 100f)
                val rad = settings.bgDirection * PI / 180.0
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .drawBehind {
                            val dx = cos(rad).toFloat()
                            val dy = sin(rad).toFloat()
                            val half = max(size.width, size.height) / 2f
                            drawRect(
                                SolidColor(Color.Black)
                            )
                        }
                ) {
                    content()
                }
            }
        }
    }
}

/** Boutons modernes façon Spotify : pilules plates, sans ombre ni reflet, hover discret. */
private fun modernButtonTheme(accent: Color, onAccent: Color, danger: Color): MillenniumButtonTheme {
    val base = defaultMillenniumButtonTheme()
    val pill = RoundedCornerShape(50)
    val motion = MillenniumButtonMotion(hoverScale = 1.04f, pressedScale = 0.97f)
    val clear = Color.Transparent

    fun filled(
        source: MillenniumControlStateProperty<org.spotube.millennium.composables.MillenniumButtonThemeProperties>,
        normal: Color,
        hover: Color,
        pressed: Color,
        foreground: Color
    ) = MillenniumControlStateProperty.resolveWith { state ->
        val bg = when (state) {
            MillenniumControlState.Hovered -> hover
            MillenniumControlState.Pressed -> pressed
            else -> normal
        }
        source.resolve(state).copy(
            background = SolidColor(bg),
            foreground = foreground,
            shape = pill,
            borderWidth = 0.dp,
            borderColor = clear,
            shadowElevation = 0.dp,
            innerGlowColor = clear,
            bottomRimColor = clear,
            motion = motion
        )
    }

    return base.copy(
        primary = filled(base.primary, accent, lerp(accent, Color.White, 0.15f), lerp(accent, Color.Black, 0.15f), onAccent),
        secondary = filled(
            base.secondary,
            Color.White.copy(alpha = 0.10f), Color.White.copy(alpha = 0.18f), Color.White.copy(alpha = 0.08f),
            Color.White
        ),
        quiet = filled(
            base.quiet,
            clear, Color.White.copy(alpha = 0.08f), Color.White.copy(alpha = 0.04f),
            Color.White
        ),
        danger = filled(base.danger, danger, lerp(danger, Color.White, 0.15f), lerp(danger, Color.Black, 0.15f), Color.White)
    )
}

/** Barre latérale à plat : sans fond, sans cadre, avec un liseré clair sur l'élément actif. */
private fun flatSidebarTheme(): MillenniumSidebarTheme {
    val base = defaultMillenniumSidebarTheme()
    val clear = SolidColor(Color.Transparent)
    return base.copy(
        root = MillenniumControlStateProperty.resolveWith { state ->
            base.root.resolve(state).copy(
                background = clear,
                borderWidth = 0.dp,
                shadowElevation = 0.dp,
                innerGlowColor = Color.Transparent
            )
        },
        header = MillenniumControlStateProperty.resolveWith { state ->
            base.header.resolve(state).copy(background = clear, dividerWidth = 0.dp)
        },
        footer = MillenniumControlStateProperty.resolveWith { state ->
            base.footer.resolve(state).copy(background = clear, dividerWidth = 0.dp)
        },
        item = base.item.copy(
            default = base.item.default.copy(
                borderColor = Color.Transparent,
                borderWidth = 0.dp,
                shadowElevation = 0.dp,
                innerGlowColor = Color.Transparent
            ),
            hovered = base.item.hovered.copy(
                background = SolidColor(Color.White.copy(alpha = 0.06f)),
                borderColor = Color.Transparent,
                borderWidth = 0.dp,
                shadowElevation = 0.dp,
                innerGlowColor = Color.Transparent
            ),
            selected = base.item.selected.copy(
                background = SolidColor(Color.White.copy(alpha = 0.12f)),
                foreground = Color.White,
                iconTint = Color.White,
                borderColor = Color.Transparent,
                borderWidth = 0.dp,
                shadowElevation = 0.dp,
                innerGlowColor = Color.Transparent,
                selectedIndicatorColor = Color.Transparent
            )
        )
    )
}

/** Library default is 24dp padding + 16dp spacing, which is far too roomy on phones. */
private fun compactModalBottomSheetTheme(): MillenniumModalBottomSheetTheme {
    val padding = PaddingValues(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 8.dp)
    fun org.spotube.millennium.composables.MillenniumModalBottomSheetThemeProperties.compact() =
        copy(contentPadding = padding, contentSpacing = 8.dp)
    val states = defaultMillenniumModalBottomSheetTheme().states
    return MillenniumModalBottomSheetTheme(
        states = org.spotube.millennium.theme.MillenniumControlStateProperty(
            default = states.default.compact(),
            hovered = states.hovered.compact(),
            focused = states.focused.compact(),
            pressed = states.pressed.compact(),
            disabled = states.disabled.compact(),
            selected = states.selected.compact(),
            error = states.error.compact()))
}

/** Whether the active Millennium appearance is light. */
@Composable
fun isLightAppearance(): Boolean = MillenniumTheme.colors.background.luminance() > 0.5f