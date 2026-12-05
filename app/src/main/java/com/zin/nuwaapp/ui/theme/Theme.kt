package com.zin.nuwaapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

val HolderBackground = Color(0xFF0E0E1A)
val HolderCard = Color(0xFF1D1D2E)
val HolderCardAlt = Color(0xFF262640)
val HolderPurple = Color(0xFF7B61FF)
val HolderBlue = Color(0xFF3D8BFF)
val HolderText = Color(0xFFF2F2F8)
val HolderTextMuted = Color(0xFF9A9AB0)
val HolderGreen = Color(0xFF3DDC84)
val HolderGold = Color(0xFFFFC107)
val HolderPink = Color(0xFFF06292)
val HolderGray = Color(0xFF8A8A9E)
val HolderDanger = Color(0xFF5A2326)
val HolderDangerText = Color(0xFFFF7A7A)

val HolderGradient: Brush
    get() = Brush.horizontalGradient(listOf(HolderPurple, HolderBlue))

val AvatarColors = listOf(
    Color(0xFFB388FF),
    Color(0xFF4DB6AC),
    Color(0xFF81C784),
    Color(0xFF64B5F6),
    Color(0xFFFFB74D),
    Color(0xFFF06292),
    Color(0xFFAED581),
    Color(0xFF4DD0E1)
)

fun avatarColorFor(seed: Int): Color = AvatarColors[((seed % AvatarColors.size) + AvatarColors.size) % AvatarColors.size]

private val HolderColorScheme = darkColorScheme(
    primary = HolderPurple,
    secondary = HolderBlue,
    tertiary = Color(0xFF4DB6AC),
    background = HolderBackground,
    surface = HolderCard,
    surfaceVariant = HolderCardAlt,
    onBackground = HolderText,
    onSurface = HolderText,
    onPrimary = Color.White,
    onSecondary = Color.White,
    error = HolderDangerText
)

@Composable
fun NuwaJetpackAppTheme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(colorScheme = HolderColorScheme, typography = Typography, content = content)
}
