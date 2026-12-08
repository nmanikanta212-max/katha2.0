package com.example.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val KathaDarkColorScheme = darkColorScheme(
    primary = CrimsonPrimary,
    onPrimary = Color.White,
    primaryContainer = CrimsonSoft,
    onPrimaryContainer = Color(0xFFFFB3C1),
    secondary = RoyalGold,
    onSecondary = Color(0xFF1A1200),
    secondaryContainer = RoyalGoldSoft,
    onSecondaryContainer = RoyalGold,
    tertiary = EmeraldOffline,
    onTertiary = Color(0xFF041C0D),
    background = ObsidianBg,
    onBackground = TextPrimary,
    surface = MidnightSurface,
    onSurface = TextPrimary,
    surfaceVariant = ElevatedCard,
    onSurfaceVariant = TextSecondary,
    outline = DividerSubtle,
    outlineVariant = ElevatedCardHighlight,
    error = Color(0xFFFF5C77),
    onError = Color.White
)

@Composable
fun KathaFmTheme(
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
                WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = false
            }
        }
    }

    MaterialTheme(
        colorScheme = KathaDarkColorScheme,
        typography = Typography,
        content = content
    )
}
