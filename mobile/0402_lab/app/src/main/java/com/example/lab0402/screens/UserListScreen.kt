package com.example.lab0402.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab0402.data.User
import com.example.lab0402.data.sampleUsers

/**
 * Показывает список каталога и сохраняет позицию прокрутки.
 *
 * @param users Пользователи каталога.
 * @param onUserClick Действие при выборе карточки.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserListScreen(users: List<User>, onUserClick: (User) -> Unit) {
    val listState = rememberLazyListState()
    Scaffold(topBar = { TopAppBar(title = { Text("Пользователи") }) }) { insets ->
        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize().padding(insets),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(users, key = { it.id }) { user ->
                UserCard(user, onClick = { onUserClick(user) })
            }
        }
    }
}

/**
 * Показывает краткие сведения и реагирует на нажатие по всей карточке.
 *
 * @param user Пользователь карточки.
 * @param onClick Действие при нажатии.
 */
@Composable
private fun UserCard(user: User, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(user.name, style = MaterialTheme.typography.titleMedium)
            Text("Возраст: ${user.age} · Город: ${user.city}", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

/** Показывает каталог в предпросмотре. */
@Preview(showBackground = true)
@Composable
private fun UserListPreview() {
    MaterialTheme { UserListScreen(sampleUsers, onUserClick = {}) }
}
