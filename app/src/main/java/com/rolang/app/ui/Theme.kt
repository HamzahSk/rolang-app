package com.rolang.app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Tea leaves and warm porcelain by day; a quiet blue palette after dark.
private val Light =
    lightColorScheme(
        primary = Color(0xFF506B35),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFE0EBCF),
        onPrimaryContainer = Color(0xFF283D17),
        secondary = Color(0xFF59664B),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFE1E8D7),
        onSecondaryContainer = Color(0xFF293421),
        tertiary = Color(0xFF43685F),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFD6EBE3),
        onTertiaryContainer = Color(0xFF22483E),
        background = Color(0xFFF8F9F2),
        onBackground = Color(0xFF252C20),
        surface = Color(0xFFF8F9F2),
        surfaceDim = Color(0xFFDADDD1),
        surfaceBright = Color(0xFFF8F9F2),
        surfaceContainerLowest = Color.White,
        surfaceContainerLow = Color(0xFFF1F4E9),
        surfaceContainer = Color(0xFFEBEFE1),
        surfaceContainerHigh = Color(0xFFE5E9DB),
        surfaceContainerHighest = Color(0xFFDFE4D5),
        surfaceVariant = Color(0xFFE1E6D7),
        onSurface = Color(0xFF252C20),
        onSurfaceVariant = Color(0xFF59624F),
        outline = Color(0xFF747E69),
        outlineVariant = Color(0xFFC7CEBA),
        inverseSurface = Color(0xFF30382A),
        inverseOnSurface = Color(0xFFF0F3E7),
        inversePrimary = Color(0xFFB6D397),
        surfaceTint = Color(0xFF506B35),
    )
private val Dark =
    darkColorScheme(
        primary = Color(0xFFACCDF5),
        onPrimary = Color(0xFF153653),
        primaryContainer = Color(0xFF284663),
        onPrimaryContainer = Color(0xFFD7E8FF),
        secondary = Color(0xFFB6C7DD),
        onSecondary = Color(0xFF233448),
        secondaryContainer = Color(0xFF32465D),
        onSecondaryContainer = Color(0xFFDAE7F9),
        tertiary = Color(0xFFA7D4DD),
        onTertiary = Color(0xFF133A42),
        tertiaryContainer = Color(0xFF274D55),
        onTertiaryContainer = Color(0xFFC9EDF3),
        background = Color(0xFF101923),
        onBackground = Color(0xFFE1E8F0),
        surface = Color(0xFF101923),
        surfaceDim = Color(0xFF101923),
        surfaceBright = Color(0xFF33404F),
        surfaceContainerLowest = Color(0xFF0B141D),
        surfaceContainerLow = Color(0xFF172330),
        surfaceContainer = Color(0xFF1E2B3A),
        surfaceContainerHigh = Color(0xFF283646),
        surfaceContainerHighest = Color(0xFF334152),
        surfaceVariant = Color(0xFF3D4A5A),
        onSurface = Color(0xFFE1E8F0),
        onSurfaceVariant = Color(0xFFB8C6D7),
        outline = Color(0xFF8B9BAE),
        outlineVariant = Color(0xFF3D4E61),
        inverseSurface = Color(0xFFE1E8F0),
        inverseOnSurface = Color(0xFF263342),
        inversePrimary = Color(0xFF365E87),
        surfaceTint = Color(0xFFACCDF5),
    )
private val Type =
    Typography(
        headlineLarge =
            TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontSize = 30.sp,
                lineHeight = 38.sp,
                fontWeight = FontWeight.SemiBold,
            ),
        headlineMedium =
            TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontSize = 26.sp,
                lineHeight = 34.sp,
                fontWeight = FontWeight.SemiBold,
            ),
        titleLarge =
            TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontSize = 22.sp,
                lineHeight = 28.sp,
                fontWeight = FontWeight.SemiBold,
            ),
        titleMedium =
            TextStyle(fontSize = 17.sp, lineHeight = 24.sp, fontWeight = FontWeight.SemiBold),
        bodyLarge = TextStyle(fontSize = 17.sp, lineHeight = 27.sp),
        bodyMedium = TextStyle(fontSize = 15.sp, lineHeight = 23.sp),
        labelLarge = TextStyle(fontSize = 14.sp, lineHeight = 20.sp, fontWeight = FontWeight.Medium),
    )

@Composable
fun RoLangTheme(dark: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (dark) Dark else Light,
        typography = Type,
        shapes = Shapes(medium = RoundedCornerShape(18.dp), large = RoundedCornerShape(24.dp)),
        content = content,
    )
}

@Composable
fun SectionTitle(title: String, subtitle: String? = null) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(title, style = MaterialTheme.typography.titleLarge)
        if (subtitle != null) Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun InfoCard(title: String, text: String, action: String? = null, onClick: () -> Unit = {}) {
    Card(
        colors =
            CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
    ) {
        Column(
            Modifier.fillMaxWidth().padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(title, style = MaterialTheme.typography.titleLarge)
            Text(text, color = MaterialTheme.colorScheme.onSurfaceVariant)
            if (action != null) Button(onClick = onClick) { Text(action) }
        }
    }
}
