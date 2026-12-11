package com.example.lab0302

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * Показывает имя, статус и число подписчиков.
 *
 * @param name Отображаемое имя.
 * @param followers Текущее число подписчиков.
 * @param modifier Модификатор колонки.
 */
@Composable
fun ProfileInfo(name: String, followers: Int, modifier: Modifier = Modifier) {
    Column(modifier, Arrangement.spacedBy(4.dp), Alignment.CenterHorizontally) {
        Text(name, style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center)
        Text("Изучаю мобильную разработку", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text("Подписчиков: $followers", color = MaterialTheme.colorScheme.primary)
    }
}

/** Показывает текстовый блок профиля в редакторе. */
@Preview(showBackground = true)
@Composable
private fun ProfileInfoPreview() {
    MaterialTheme { ProfileInfo("Данила Ткачев", 42) }
}
