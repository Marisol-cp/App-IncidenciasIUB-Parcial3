package co.edu.iub.incidencias.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ColorWhite = Color(0xFFFFFFFF)

private val LightColors = lightColorScheme(
    primary = Navy,
    onPrimary = ColorWhite,
    primaryContainer = Color(0xFFEEF0F4),
    onPrimaryContainer = Navy,
    secondary = Muted,
    onSecondary = ColorWhite,
    background = Background,
    onBackground = TextPrimary,
    surface = Surface,
    onSurface = TextPrimary,
    outline = Line,
    error = Danger,
    onError = ColorWhite
)

@Composable
fun IncidenciasIUBTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography,
        content = content
    )
}
