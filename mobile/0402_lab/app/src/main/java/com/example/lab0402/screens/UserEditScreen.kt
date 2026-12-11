package com.example.lab0402.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab0402.data.User
import com.example.lab0402.data.sampleUsers

private val EmailPattern = Regex("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")

/**
 * Редактирует имя, город и почту, возвращая обновлённый профиль при сохранении.
 *
 * @param user Исходные данные профиля или null для неизвестного идентификатора.
 * @param onBack Возврат без применения черновика.
 * @param onSave Передача обновлённого пользователя графу навигации.
 */
@Composable
fun UserEditScreen(user: User?, onBack: () -> Unit, onSave: (User) -> Unit) {
    ProfileScaffold("Редактирование", onBack) { insets ->
        Column(
            modifier = Modifier.fillMaxSize().padding(insets).imePadding()
                .verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (user == null) {
                Text("Пользователь не найден")
            } else {
                var name by rememberSaveable(user.id) { mutableStateOf(user.name) }
                var city by rememberSaveable(user.id) { mutableStateOf(user.city) }
                var email by rememberSaveable(user.id) { mutableStateOf(user.email) }
                val validEmail = EmailPattern.matches(email.trim())
                OutlinedTextField(
                    value = name, onValueChange = { name = it }, label = { Text("Имя") },
                    singleLine = true, modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = city, onValueChange = { city = it }, label = { Text("Город") },
                    singleLine = true, modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = email, onValueChange = { email = it }, label = { Text("Email") },
                    singleLine = true, modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    isError = email.isNotBlank() && !validEmail
                )
                Button(
                    enabled = name.isNotBlank() && city.isNotBlank() && validEmail,
                    onClick = { onSave(user.copy(name = name.trim(), city = city.trim(), email = email.trim())) }
                ) { Text("Сохранить") }
            }
        }
    }
}

/** Показывает заполненную форму в предпросмотре. */
@Preview(showBackground = true)
@Composable
private fun UserEditPreview() {
    MaterialTheme { UserEditScreen(sampleUsers.first(), onBack = {}, onSave = {}) }
}
