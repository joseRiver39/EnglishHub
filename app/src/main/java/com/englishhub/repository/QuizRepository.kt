package com.englishhub.repository

import com.englishhub.data.local.dao.QuizDao
import com.englishhub.data.local.entity.Question
import com.englishhub.data.local.entity.Quiz
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QuizRepository @Inject constructor(
    private val quizDao: QuizDao
) {
    fun getQuizzesForLevel(nivel: String): Flow<List<Quiz>> = quizDao.getQuizzesByNivel(nivel)

    suspend fun getQuestionsForQuiz(quizId: String): List<Question> = quizDao.getQuestionsForQuiz(quizId)
}
