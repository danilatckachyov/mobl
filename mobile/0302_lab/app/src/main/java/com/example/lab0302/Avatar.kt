package com.example.lab0302

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * Показывает инициалы в круглом аватаре.
 *
 * @param name Имя для вычисления инициалов.
 * @param modifier Модификатор аватара.
 */
@Composable
fun Avatar(name: String, modifier: Modifier = Modifier) {
    val initials = name.trim().split(Regex("\\s+"))
        .filter(String::isNotEmpty)
        .take(2)
        .joinToString("") { it.take(1).uppercase() }
        .ifEmpty { "?" }
    Box(
        modifier = modifier.size(96.dp).background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(initials, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
    }
}

/** Показывает аватар в редакторе. */
@Preview(showBackground = true)
@Composable
private fun AvatarPreview() {
    MaterialTheme { Avatar("Данила Ткачев") }
}
