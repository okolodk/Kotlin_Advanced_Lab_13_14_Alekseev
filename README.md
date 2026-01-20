# Лабораторная работа №13-14
Коллекции, обобщения и функциональный стиль в Kotlin
## Описание
Данная лабораторная работа посвящена изучению продвинутых возможностей языкаKotlin,которые активно используются при разработке Android-приложений.
В рамках работы рассматриваются:
- обобщённые типы (Generics);
- коллекции Kotlin;
- функции высшего порядка;
- extension-функции;
  Все примеры ориентированы на практическое применение и подготовку к разработкемобильных приложений.
## Как запустить проект
1. Клонируйте репозиторий:
```bash
git clone <URL_репозитория>
```
## Автор
Алексеев.Г.С
## Лицензия
Проект создан в учебных целях.

## Изученные темы

В рамках лабораторной работы №13–14 были освоены следующие ключевые концепции языка Kotlin, активно применяемые в современной разработке, особенно при создании Android-приложений:

## 1. Обобщённые типы (Generics)
- Создание универсального класса `Question<T>`, позволяющего работать с разными типами ответов (`String`, `Boolean`, `Int` и др.) без дублирования кода.
- Использование placeholder'ов типа (`T`, `E`, `K/V`) для повышения типобезопасности и читаемости.
```kotlin
class Pair<T, U>(val first: T, val second: U)

fun main() {
    val nameAge = Pair("Alice", 25)
    val planetMoons = Pair("Earth", 1)
    println("${nameAge.first} is ${nameAge.second} years old.")
    println("${planetMoons.first} has ${planetMoons.second} moon(s).")
}
```
## 2. Перечисления (`enum class`)
- Замена строковых констант (`"easy"`, `"medium"`, `"hard"`) на строго типизированные значения через `enum class Difficulty`.
- Преимущества: защита от опечаток, компиляторный контроль допустимых значений, упрощение рефакторинга.
```kotlin
data class Book(val title: String, val author: String, val year: Int)

fun main() {
    val book = Book("1984", "George Orwell", 1949)
    val (title, author, year) = book
    println("Read '$title' by $author ($year)")
}
```
## 3. Классы данных (`data class`)
- Преобразование класса `Question` в `data class` для автоматической генерации методов `toString()`, `equals()`, `hashCode()`, `copy()` и деструктуризации.
```kotlin
enum class Planet(val radius: Double, val hasRings: Boolean) {
    MERCURY(2439.7, false),
    VENUS(6051.8, false),
    EARTH(6371.0, false),
    SATURN(58232.0, true);

    fun description() = "$name has radius $radius km and ${if (hasRings) "has" else "has no"} rings."
}

fun main() {
    println(Planet.EARTH.description())
    println(Planet.SATURN.description())
}
```
## 4. Одиночки (`object`) и объекты-компаньоны (`companion object`)
- Реализация singleton-паттерна через `object StudentProgress` для хранения прогресса пользователя.
- Использование `companion object` внутри класса `Quiz` для доступа к общему состоянию без создания экземпляра.
```kotlin
class User private constructor(val id: Int, val name: String) {
    companion object {
        fun createGuest(): User = User(-1, "Guest")
        fun create(id: Int, name: String): User = User(id, name)
    }
}

fun main() {
    val guest = User.createGuest()
    val user = User.create(101, "Ivan")
    println("${guest.name} | ${user.name}")
}
```
## 5. Расширения (`extension properties` и `extension functions`)
- Добавление новых возможностей к существующим классам без наследования:
    - `progressText` — свойство для отображения прогресса;
    - `printProgressBar()` — функция для визуализации прогресса с помощью символов `▓` и `▒`.
```kotlin
fun String.isValidEmail(): Boolean {
    return this.contains("@") && this.contains(".")
}

fun main() {
    println("ivan@example.com".isValidEmail()) // true
    println("not-an-email".isValidEmail())     // false
}
```
## 6. Интерфейсы (`interface`)
- Замена расширений на интерфейс `ProgressPrintable` для обеспечения контракта между классами.
- Реализация методов `progressText` и `printProgressBar()` непосредственно в классе `Quiz`.
```kotlin
data class Config(var host: String = "", var port: Int = 0)

fun main() {
    val config = Config().apply {
        host = "localhost"
        port = 8080
    }.also {
        println("Created config: $it")
    }

    config.let { cfg ->
        println("Connecting to ${cfg.host}:${cfg.port}")
    }

    with(config) {
        println("Host: $host, Port: $port")
    }
}
```
## 7. Scope-функции
- Применение `let` для устранения повторного обращения к переменной (`it` вместо имени).
- Использование `apply` для инициализации объекта и вызова его методов в цепочке.
```kotlin
data class Product(val name: String, val price: Double, val category: String)

fun main() {
    val products = listOf(
        Product("Laptop", 1200.0, "Electronics"),
        Product("Notebook", 3.5, "Stationery"),
        Product("Phone", 800.0, "Electronics"),
        Product("Pen", 1.2, "Stationery")
    )

    val expensiveElectronics = products
        .filter { it.category == "Electronics" }
        .filter { it.price > 500 }
        .sortedByDescending { it.price }
        .map { "${it.name}: \$${it.price}" }

    expensiveElectronics.forEach(::println)
}
```
## 8. Коллекции Kotlin
- **Массивы (`Array`)** — фиксированный размер, быстрый доступ по индексу.
- **Списки (`List` / `MutableList`)** — упорядоченная коллекция с динамическим размером.
- **Множества (`Set` / `MutableSet`)** — уникальные элементы без гарантированного порядка.
- **Ассоциативные массивы (`Map` / `MutableMap`)** — хранение пар «ключ → значение» с быстрым доступом по ключу.
```kotlin
fun <T> List<T>.customMap(transform: (T) -> String): List<String> {
    val result = mutableListOf<String>()
    for (item in this) {
        result.add(transform(item))
    }
    return result
}

fun main() {
    val numbers = listOf(1, 2, 3)
    val strings = numbers.customMap { "Number: $it" }
    println(strings) // [Number: 1, Number: 2, Number: 3]
}
```
## 9. Функции высшего порядка и лямбда-выражения
- Передача функций как параметров (`action(n1, n2, ::sum)`).
- Возврат функций из других функций (`selectAction(key)`).
- Работа с коллекциями с помощью функций:
    - `forEach()` — перебор элементов;
    - `map()` — трансформация;
    - `filter()` — выбор по условию;
    - `groupBy()` — группировка по свойству;
    - `fold()` — свёртка в одно значение (например, сумма цен);
    - `sortedBy()` — сортировка по полю.
```kotlin
fun main() {
    val inventory = mutableMapOf<String, Int>(
        "apples" to 10,
        "bananas" to 5
    )

    // Безопасное получение значения
    val oranges = inventory.getOrElse("oranges") { 0 }
    println("Oranges in stock: $oranges") // 0

    // Обновление с логикой
    inventory["apples"] = inventory.getOrDefault("apples", 0) + 2
    println("Apples now: ${inventory["apples"]}") // 12
}
```
