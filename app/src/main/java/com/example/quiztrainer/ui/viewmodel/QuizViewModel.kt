package com.example.quiztrainer.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quiztrainer.model.KotlinQuizProvider
import com.example.quiztrainer.ui.state.QuizScreen
import com.example.quiztrainer.ui.state.QuizUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class QuizViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    init {
        initializeQuiz()
    }

    private fun initializeQuiz() {
        val quizData = KotlinQuizProvider.getQuizData()
        _uiState.update {
            it.copy(questions = quizData.questions)
        }
    }

    fun startQuiz() {
        _uiState.update {
            it.copy(
                currentScreen = QuizScreen.Question(questionIndex = 0),
                selectedAnswerIndex = null
            )
        }
    }

    fun selectAnswer(answerIndex: Int) {
        _uiState.update {
            it.copy(selectedAnswerIndex = answerIndex)
        }
    }

    fun submitAnswer() {
        viewModelScope.launch {
            val state = _uiState.value
            val currentQuestion = state.currentQuestion ?: return@launch

            val isCorrect = state.selectedAnswerIndex == currentQuestion.correctAnswerIndex

            val nextIndex = state.currentQuestionIndex + 1
            val newCorrectCount = if (isCorrect) state.correctCount + 1 else state.correctCount

            if (nextIndex < state.questions.size) {
                _uiState.update {
                    it.copy(
                        currentScreen = QuizScreen.Question(questionIndex = nextIndex),
                        selectedAnswerIndex = null,
                        correctCount = newCorrectCount,
                        answeredQuestionsCount = nextIndex
                    )
                }
            } else {
                _uiState.update {
                    it.copy(
                        currentScreen = QuizScreen.Results(
                            totalQuestions = state.questions.size,
                            correctAnswers = newCorrectCount
                        ),
                        correctCount = newCorrectCount,
                        answeredQuestionsCount = state.questions.size
                    )
                }
            }
        }
    }

    fun restartQuiz() {
        _uiState.update {
            QuizUiState(questions = it.questions)
        }
    }
}
