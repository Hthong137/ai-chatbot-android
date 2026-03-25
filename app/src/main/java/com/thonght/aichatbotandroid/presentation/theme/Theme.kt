package com.thonght.aichatbotandroid.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DemoColorScheme = lightColorScheme(
    primary = Color(0xFF284B63),
    background = DemoBackgroundTop,
    surface = Color.White,
    onBackground = DemoPrimaryText,
    onSurface = DemoPrimaryText
)

@Composable
fun AiChatbotAndroidTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DemoColorScheme,
        typography = Typography(),
        content = content
    )
}
