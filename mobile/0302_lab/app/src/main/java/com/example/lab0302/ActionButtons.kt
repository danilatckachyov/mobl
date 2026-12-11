package com.example.lab0302

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * Отображает подписку с анимацией и независимый счётчик нажатий.
 *
 * @param subscribed Признак активной подписки.
 * @param count Количество нажатий на плюс.
 * @param onToggleSubscription Обработчик изменения подписки.
 * @param onIncrement Обработчик нажатия на плюс.
 * @param modifier Модификатор блока кнопок.
 */
@Composable
fun ActionButtons(
    subscribed: Boolean,
    count: Int,
    onToggleSubscription: () -> Unit,
    onIncrement: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scale by animateFloatAsState(if (subscribed) 0.94f else 1f, label = "Размер кнопки")
    Column(modifier, Arrangement.spacedBy(8.dp), Alignment.CenterHorizontally) {
        Button(onClick = onToggleSubscription, modifier = Modifier.scale(scale)) {
            Text(if (subscribed) "Отписаться" else "Подписаться")
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("Нажатий: $count")
            OutlinedButton(onClick = onIncrement) { Text("+") }
        }
    }
}

/** Показывает кнопки с активной подпиской. */
@Preview(showBackground = true)
@Composable
private fun ActionButtonsPreview() {
    ActionButtons(subscribed = true, count = 2, onToggleSubscription = {}, onIncrement = {})
}
