package com.example.lab0402.data

/**
 * Профиль пользователя каталога.
 *
 * @property id Стабильный числовой идентификатор.
 * @property name Имя для отображения.
 * @property age Возраст в годах.
 * @property city Город.
 * @property email Электронная почта.
 */
data class User(val id: Int, val name: String, val age: Int, val city: String, val email: String)

/** Локальные демонстрационные профили с вымышленными контактами. */
val sampleUsers = listOf(
    User(1, "Анна Белова", 24, "Казань", "anna@example.com"),
    User(2, "Максим Орлов", 27, "Пермь", "maxim@example.com"),
    User(3, "Елена Морозова", 22, "Томск", "elena@example.com"),
    User(4, "Илья Соколов", 31, "Тула", "ilya@example.com"),
    User(5, "Мария Волкова", 26, "Уфа", "maria@example.com"),
    User(6, "Олег Новиков", 29, "Омск", "oleg@example.com")
)
