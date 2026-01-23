package com.example.quiztrainer.model

data class QuizQuestion(
    val id: Int,
    val text: String,
    val options: List<String>,
    val correctAnswerIndex: Int
)

data class QuizData(
    val title: String,
    val description: String,
    val questions: List<QuizQuestion>
)

object KotlinQuizProvider {
    fun getQuizData(): QuizData {
        return QuizData(
            title = "Основы Kotlin",
            description = "Проверьте свои знания основ языка программирования Kotlin",
            questions = listOf(
                QuizQuestion(
                    id = 1,
                    text = "Что такое Kotlin?",
                    options = listOf(
                        "Пустыня в Азии",
                        "Статически типизированный язык программирования для JVM",
                        "Город в Японии",
                        "Вид металла"
                    ),
                    correctAnswerIndex = 1
                ),
                QuizQuestion(
                    id = 2,
                    text = "Какой из них - nullable тип в Kotlin?",
                    options = listOf(
                        "String",
                        "String!",
                        "String?",
                        "!String"
                    ),
                    correctAnswerIndex = 2
                ),
                QuizQuestion(
                    id = 3,
                    text = "Что делает ключевое слово 'val'?",
                    options = listOf(
                        "Объявляет изменяемую переменную",
                        "Объявляет неизменяемую переменную",
                        "Объявляет функцию",
                        "Объявляет класс"
                    ),
                    correctAnswerIndex = 1
                ),
                QuizQuestion(
                    id = 4,
                    text = "Как написать лямбда-выражение?",
                    options = listOf(
                        "{ x -> x + 1 }",
                        "fun { x -> x + 1 }",
                        "lambda { x -> x + 1 }",
                        "-> x + 1"
                    ),
                    correctAnswerIndex = 0
                ),
                QuizQuestion(
                    id = 5,
                    text = "Какой синтаксис функции расширения?",
                    options = listOf(
                        "String.fun myFunc() {}",
                        "fun myFunc(String) {}",
                        "fun String.myFunc() {}",
                        "extend String { fun myFunc() {} }"
                    ),
                    correctAnswerIndex = 2
                ),
                QuizQuestion(
                    id = 6,
                    text = "Какой оператор управления НЕ в Kotlin?",
                    options = listOf(
                        "when",
                        "for",
                        "switch",
                        "while"
                    ),
                    correctAnswerIndex = 2
                ),
                QuizQuestion(
                    id = 7,
                    text = "Что предоставляет 'data class'?",
                    options = listOf(
                        "Только метод equals()",
                        "Auto-сгенерированные equals, hashCode, toString, copy",
                        "Только метод toString()",
                        "Ничего особенного"
                    ),
                    correctAnswerIndex = 1
                ),
                QuizQuestion(
                    id = 8,
                    text = "Какой модификатор видимости по умолчанию?",
                    options = listOf(
                        "private",
                        "public",
                        "protected",
                        "internal"
                    ),
                    correctAnswerIndex = 1
                ),
                QuizQuestion(
                    id = 9,
                    text = "Как объявить константу?",
                    options = listOf(
                        "const var PI = 3.14",
                        "const val PI = 3.14",
                        "static val PI = 3.14",
                        "final PI = 3.14"
                    ),
                    correctAnswerIndex = 1
                ),
                QuizQuestion(
                    id = 10,
                    text = "Какая функция scope используется для изменения состояния?",
                    options = listOf(
                        "let",
                        "also",
                        "apply",
                        "with"
                    ),
                    correctAnswerIndex = 2
                )
            )
        )
    }
}
