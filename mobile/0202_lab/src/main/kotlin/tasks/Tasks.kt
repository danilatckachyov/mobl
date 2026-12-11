package tasks

import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay

/**
 * Участник выборки для расчёта среднего возраста.
 *
 * @property name Имя участника.
 * @property age Возраст участника.
 */
data class Person(val name: String, val age: Int)

/** Задачи по базовому синтаксису Kotlin. */
object BasicSyntax {
    /** Формирует приветствие для [name] и сообщает возраст [age] через десять лет. */
    fun greetUser(name: String, age: Int): String =
        "Привет, $name! Через 10 лет тебе будет ${age.toLong() + 10} лет."

    /** Возвращает сезон для месяца [month] или сообщение об ошибке. */
    fun getSeason(month: Int): String = when (month) {
        12, 1, 2 -> "Зима"
        in 3..5 -> "Весна"
        in 6..8 -> "Лето"
        in 9..11 -> "Осень"
        else -> "Некорректный месяц"
    }

    /**
     * Вычисляет факториал [n] хвостовой рекурсией.
     * Возвращает -1 для отрицательного числа. При переполнении Long выбрасывает ArithmeticException.
     */
    fun factorial(n: Int): Long {
        if (n < 0) return -1
        tailrec fun multiply(factor: Int, result: Long): Long {
            if (factor < 2) return result
            return multiply(factor - 1, Math.multiplyExact(result, factor.toLong()))
        }
        return multiply(n, 1L)
    }
}

/** Задачи по nullable-типам. */
object NullSafety {
    /** Преобразует [str] в Int, возвращая null при отсутствии корректного числа. */
    fun parseIntSafe(str: String?): Int? = str?.toIntOrNull()

    /** Исключает null из [list] и удваивает оставшиеся числа. */
    fun filterNonNullAndDouble(list: List<Int?>): List<Int> =
        list.filterNotNull().map { it * 2 }
}

/** Задачи по коллекциям и функциям высшего порядка. */
object Collections {
    /** Считает средний возраст [people], по умолчанию возвращает 0.0. */
    fun averageAge(people: List<Person>): Double =
        if (people.isEmpty()) 0.0 else people.map { it.age }.average()

    /** Группирует непустые [words] по первой букве в верхнем регистре. */
    fun groupByFirstLetter(words: List<String>): Map<Char, List<String>> =
        words.filter { it.isNotBlank() }.groupBy { it.first().uppercaseChar() }

    /** Возвращает первое из самых длинных [words] или null для пустого списка. */
    fun findLongestWord(words: List<String>): String? = words.maxByOrNull { it.length }
}

/** Задачи по корутинам и анализ пользовательского ввода. */
object Coroutines {
    /** Печатает [message], приостанавливается на [delayMs] миллисекунд и печатает «Готово!». */
    suspend fun delayedPrint(message: String, delayMs: Long) {
        println(message)
        delay(delayMs)
        println("Готово!")
    }

    /** Запускает три корутины и печатает результаты в порядке поступления в канал. */
    suspend fun runParallelTasks(): List<String> = coroutineScope {
        val delays = listOf(1_000L, 2_000L, 3_000L)
        val completed = Channel<String>(capacity = delays.size)
        val tasks = delays.mapIndexed { index, delayMs ->
            async {
                delay(delayMs)
                val result = "Результат ${index + 1}"
                completed.send(result)
                result
            }
        }
        try {
            val results = List(tasks.size) { completed.receive().also(::println) }
            tasks.awaitAll()
            results
        } finally {
            completed.close()
        }
    }

    /** Возвращает статистику по числам или по словам из [input]. */
    fun processUserInput(input: String?): Map<String, Any> {
        val value = input?.trim().orEmpty()
        if (value.isEmpty()) return mapOf("error" to "Пустой ввод")

        val tokens = value.split(',')
        val numbers = tokens.mapNotNull { it.trim().toIntOrNull() }
        if (numbers.size == tokens.size) {
            return mapOf(
                "sum" to numbers.sumOf { it.toLong() },
                "average" to numbers.average(),
                "count" to numbers.size,
                "sorted" to numbers.sorted()
            )
        }

        val words = value.split(Regex("\\s+"))
        return mapOf(
            "wordCount" to words.size,
            "longestWord" to Collections.findLongestWord(words).orEmpty(),
            "charCount" to value.count { !it.isWhitespace() }
        )
    }
}
