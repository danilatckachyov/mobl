package com.example.lab0402.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab0402.data.User
import com.example.lab0402.data.sampleUsers

/**
 * Показывает данные профиля, найденного по идентификатору маршрута.
 *
 * @param user Найденный пользователь или null для неизвестного идентификатора.
 * @param onBack Возврат к предыдущему экрану.
 * @param onEdit Переход к редактированию.
 */
@Composable
fun UserDetailScreen(user: User?, onBack: () -> Unit, onEdit: () -> Unit) {
    ProfileScaffold("Профиль пользователя", onBack) { insets ->
        Column(
            modifier = Modifier.fillMaxSize().padding(insets)
                .verticalScroll(rememberScrollState()).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (user == null) {
                Text("Пользователь не найден")
            } else {
                val initials = user.name.split(Regex("\\s+")).take(2)
                    .joinToString("") { it.take(1).uppercase() }
                Box(
                    modifier = Modifier.size(88.dp)
                        .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(initials, style = MaterialTheme.typography.headlineMedium)
                }
                Text(user.name, style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center)
                Text("Возраст: ${user.age}")
                Text("Город: ${user.city}")
                Text("Email: ${user.email}")
                Button(onClick = onEdit) { Text("Редактировать профиль") }
            }
        }
    }
}

/** Показывает детальный профиль в предпросмотре. */
@Preview(showBackground = true)
@Composable
private fun UserDetailPreview() {
    MaterialTheme { UserDetailScreen(sampleUsers.first(), onBack = {}, onEdit = {}) }
}
