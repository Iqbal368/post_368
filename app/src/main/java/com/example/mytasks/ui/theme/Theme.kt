package com.example.mytasks.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = PrimaryPurple,
    background = BackgroundGray,
    surface = CardWhite,
    error = DeleteRed
)

/**
* Theme utama aplikasi
*/
@Composable
fun MyTasksTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}