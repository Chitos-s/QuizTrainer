package com.example.quiztrainer.ui.state

import com.example.quiztrainer.model.QuizQuestion

sealed class QuizScreen {
    data object Welcome : QuizScreen()
    data class Question(val questionIndex: Int) : QuizScreen()
    data class Results(
        val totalQuestions: Int,
        val correctAnswers: Int
    ) : QuizScreen()
}

data class QuizUiState(
    val currentScreen: QuizScreen = QuizScreen.Welcome,
    val questions: List<QuizQuestion> = emptyList(),
    val selectedAnswerIndex: Int? = null,
    val correctCount: Int = 0,
    val answeredQuestionsCount: Int = 0
) {
    val currentQuestionIndex: Int
        get() = (currentScreen as? QuizScreen.Question)?.questionIndex ?: 0

    val currentQuestion: QuizQuestion?
        get() = questions.getOrNull(currentQuestionIndex)

    val isAnswerSelected: Boolean
        get() = selectedAnswerIndex != null

    val progressPercentage: Int
        get() = if (questions.isNotEmpty()) {
            (answeredQuestionsCount * 100) / questions.size
        } else 0

    fun getFeedbackMessage(): String {
        val percentage = if (questions.isNotEmpty()) {
            (correctCount * 100) / questions.size
        } else 0
        return when {
            percentage < 50 -> "Продолжайте практиковаться! Вы только начинаете."
            percentage <= 80 -> "Хорошая попытка! Вы знаете основы."
            else -> "Отлично! Вы эксперт Kotlin!"
        }
    }
}
