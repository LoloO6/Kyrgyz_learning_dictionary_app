package kg.reader.demo.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val BrandBlue = Color(0xFF1C349E)
val LightBlue = Color(0xFFE9ECF8)
val CardGray = Color(0xFFF3F4FA)
val TextGray = Color(0xFF5F6476)
val Cream = Color(0xFFFAF6F3)
val HighlightYellow = Color(0xFFFFE49A)

private val colors = lightColorScheme(
    primary = BrandBlue,
    onPrimary = Color.White,
    background = Color.White,
    surface = Color.White,
    onBackground = Color(0xFF1B1D28),
    onSurface = Color(0xFF1B1D28),
)

@Composable
fun KyrgyzReaderTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = colors, content = content)
}
