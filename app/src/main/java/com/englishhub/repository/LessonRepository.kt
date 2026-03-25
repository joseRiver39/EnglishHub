package com.englishhub.repository

import com.englishhub.data.local.dao.LessonDao
import com.englishhub.data.local.dao.UserDao
import com.englishhub.data.local.entity.Lesson
import com.englishhub.data.local.entity.User
import kotlinx.coroutines.flow.Flow
import android.util.Log
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LessonRepository @Inject constructor(
    private val lessonDao: LessonDao,
    private val userDao: UserDao
) {
    fun getLessonsForLevel(nivel: String): Flow<List<Lesson>> {
        return lessonDao.getLessonsByNivel(nivel)
    }

    suspend fun getLessonDetail(lessonId: String): Lesson? {
        return lessonDao.getLessonById(lessonId)
    }

    // Funciones adicionales de integracion con red o estado de progreso iran aqui.
}
