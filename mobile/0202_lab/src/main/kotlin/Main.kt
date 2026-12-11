import kotlinx.coroutines.runBlocking
import tasks.BasicSyntax
import tasks.Collections
import tasks.Coroutines
import tasks.NullSafety
import tasks.Person

/** Проверяет обязательные и дополнительные задачи и печатает результаты примеров. */
fun main() {
    val greeting = BasicSyntax.greetUser("Анна", 25)
    check(greeting == "Привет, Анна! Через 10 лет тебе будет 35 лет.")
    println(greeting)

    val seasons = listOf("Зима", "Зима", "Весна", "Весна", "Весна", "Лето",
        "Лето", "Лето", "Осень", "Осень", "Осень", "Зима")
    check((1..12).map(BasicSyntax::getSeason) == seasons)
    check(BasicSyntax.getSeason(0) == "Некорректный месяц")
    check(BasicSyntax.getSeason(13) == "Некорректный месяц")
    println("Март: ${BasicSyntax.getSeason(3)}")

    check(BasicSyntax.factorial(0) == 1L)
    check(BasicSyntax.factorial(5) == 120L)
    check(BasicSyntax.factorial(-3) == -1L)
    check(BasicSyntax.factorial(20) == 2_432_902_008_176_640_000L)
    check(runCatching { BasicSyntax.factorial(21) }.exceptionOrNull() is ArithmeticException)
    println("5! = ${BasicSyntax.factorial(5)}")

    check(NullSafety.parseIntSafe("123") == 123)
    check(NullSafety.parseIntSafe("abc") == null)
    check(NullSafety.parseIntSafe(null) == null)
    check(NullSafety.parseIntSafe("2147483648") == null)
    val doubled = NullSafety.filterNonNullAndDouble(listOf(1, null, 3, null, 5))
    check(doubled == listOf(2, 6, 10))
    println("После фильтрации и удвоения: $doubled")

    val people = listOf(Person("Анна", 25), Person("Иван", 30), Person("Мария", 35))
    check(Collections.averageAge(people) == 30.0)
    check(Collections.averageAge(emptyList()) == 0.0)
    println("Средний возраст: ${Collections.averageAge(people)}")

    val grouped = Collections.groupByFirstLetter(listOf("арбуз", "", "Абрикос", "банан"))
    check(grouped == mapOf('А' to listOf("арбуз", "Абрикос"), 'Б' to listOf("банан")))
    check(Collections.findLongestWord(listOf("яблоко", "банан", "мандарин")) == "мандарин")
    check(Collections.findLongestWord(emptyList()) == null)
    println("Группы: $grouped")

    val numeric = Coroutines.processUserInput("3, -1, 2")
    check(numeric == mapOf("sum" to 4L, "average" to 4.0 / 3, "count" to 3, "sorted" to listOf(-1, 2, 3)))
    val textual = Coroutines.processUserInput("Мобильная разработка")
    check(textual == mapOf("wordCount" to 2, "longestWord" to "разработка", "charCount" to 19))
    check(Coroutines.processUserInput(null) == mapOf("error" to "Пустой ввод"))
    println("Статистика чисел: $numeric")
    println("Статистика текста: $textual")

    runBlocking {
        Coroutines.delayedPrint("Начинаем…", 250L)
        check(Coroutines.runParallelTasks() == listOf("Результат 1", "Результат 2", "Результат 3"))
    }
    println("Все проверки пройдены.")
}
