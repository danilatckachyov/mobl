package com.example.lab0302

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private const val INITIAL_NAME = "Данила Ткачев"
private const val INITIAL_FOLLOWERS = 42

/** Собирает экран и хранит редактируемое имя, подписку, счётчик и выбранную тему. */
@Composable
fun ProfileScreen() {
    var name by rememberSaveable { mutableStateOf(INITIAL_NAME) }
    var subscribed by rememberSaveable { mutableStateOf(false) }
    var count by rememberSaveable { mutableStateOf(0) }
    var darkTheme by rememberSaveable { mutableStateOf(false) }
    val displayName = name.trim().ifEmpty { "Без имени" }
    val followers = INITIAL_FOLLOWERS + if (subscribed) 1 else 0

    MaterialTheme(colorScheme = if (darkTheme) darkColorScheme() else lightColorScheme()) {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.safeDrawingPadding().imePadding()
                    .verticalScroll(rememberScrollState()).padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.widthIn(max = 440.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Тёмная тема")
                    Switch(
                        checked = darkTheme,
                        onCheckedChange = { darkTheme = it },
                        modifier = Modifier.semantics { contentDescription = "Тёмная тема" }
                    )
                }
                Avatar(displayName)
                ProfileInfo(displayName, followers)
                HorizontalDivider(Modifier.widthIn(max = 440.dp))
                ActionButtons(
                    subscribed = subscribed,
                    count = count,
                    onToggleSubscription = { subscribed = !subscribed },
                    onIncrement = { count++ }
                )
                TextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Имя профиля") },
                    singleLine = true,
                    modifier = Modifier.widthIn(max = 440.dp).fillMaxWidth()
                )
                OutlinedButton(onClick = { name = INITIAL_NAME }) { Text("Сброс") }
            }
        }
    }
}

/** Показывает начальное состояние экрана. */
@Preview(showBackground = true, widthDp = 360, heightDp = 720)
@Composable
private fun ProfileScreenPreview() {
    ProfileScreen()
}
