package com.example.lab0102

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private const val AUTHOR_NAME = "Данила Ткачев"

private val GreetingColors = lightColorScheme(
    background = Color(0xFFEAF5F2),
    onBackground = Color(0xFF173B35),
    primary = Color(0xFF246758)
)

/**
 * Запускает экран первого приложения на Jetpack Compose.
 *
 * @author Данила Ткачев
 * @version 1.0
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { Greeting(AUTHOR_NAME) }
    }
}

/**
 * Показывает заголовок приложения и имя автора.
 *
 * @param name Имя автора на экране.
 * @param modifier Модификатор корневого контейнера.
 */
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    MaterialTheme(colorScheme = GreetingColors) {
        Column(
            modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)
                .safeDrawingPadding().padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Моё первое приложение",
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = name,
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center
            )
        }
    }
}

/** Показывает приветственный экран в предпросмотре Android Studio. */
@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
private fun GreetingPreview() {
    Greeting(AUTHOR_NAME)
}
