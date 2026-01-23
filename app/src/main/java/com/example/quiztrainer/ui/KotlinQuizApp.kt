package com.example.quiztrainer.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import com.example.quiztrainer.model.KotlinQuizProvider
import com.example.quiztrainer.ui.screens.QuestionScreen
import com.example.quiztrainer.ui.screens.ResultsScreen
import com.example.quiztrainer.ui.screens.WelcomeScreen
import com.example.quiztrainer.ui.state.QuizScreen
import com.example.quiztrainer.ui.viewmodel.QuizViewModel

@Composable
fun KotlinQuizApp(
    viewModel: QuizViewModel,
    modifier: Modifier = Modifier
) {
    val state = viewModel.uiState.collectAsState().value
    val quizData = KotlinQuizProvider.getQuizData()

    when (state.currentScreen) {
        is QuizScreen.Welcome -> {
            WelcomeScreen(
                title = quizData.title,
                description = quizData.description,
                onStartClick = { viewModel.startQuiz() },
                modifier = modifier
            )
        }

        is QuizScreen.Question -> {
            val currentQuestion = state.currentQuestion
            if (currentQuestion != null) {
                QuestionScreen(
                    questionNumber = state.currentQuestionIndex + 1,
                    totalQuestions = state.questions.size,
                    questionText = currentQuestion.text,
                    options = currentQuestion.options,
                    selectedAnswerIndex = state.selectedAnswerIndex,
                    onAnswerSelected = { index -> viewModel.selectAnswer(index) },
                    onNextClick = { viewModel.submitAnswer() },
                    isNextButtonEnabled = state.isAnswerSelected,
                    modifier = modifier
                )
            }
        }

        is QuizScreen.Results -> {
            val results = state.currentScreen as QuizScreen.Results
            ResultsScreen(
                correctAnswers = results.correctAnswers,
                totalQuestions = results.totalQuestions,
                feedbackMessage = state.getFeedbackMessage(),
                onRestartClick = { viewModel.restartQuiz() },
                modifier = modifier
            )
        }
    }
}
