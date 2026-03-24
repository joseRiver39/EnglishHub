package com.englishhub.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishhub.data.local.entity.Question
import com.englishhub.data.local.entity.Quiz
import com.englishhub.repository.QuizRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuizViewModel @Inject constructor(
    private val quizRepository: QuizRepository
) : ViewModel() {

    private val _quizzes = MutableStateFlow<List<Quiz>>(emptyList())
    val quizzes: StateFlow<List<Quiz>> = _quizzes

    private val _currentQuestions = MutableStateFlow<List<Question>>(emptyList())
    val currentQuestions: StateFlow<List<Question>> = _currentQuestions

    fun loadQuizzesForLevel(nivel: String) {
        viewModelScope.launch {
            quizRepository.getQuizzesForLevel(nivel).collect { list ->
                _quizzes.value = list
            }
        }
    }

    fun loadQuestionsForQuiz(quizId: String) {
        viewModelScope.launch {
            _currentQuestions.value = quizRepository.getQuestionsForQuiz(quizId)
        }
    }
}
