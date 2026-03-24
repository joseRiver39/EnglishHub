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
    suspend fun checkAndPrepopulate() {
        Log.d("EnglishHubRepo", "Verificando si la base de datos necesita datos iniciales...")
        val users = userDao.getAllUsersSync() // Asumimos que agregaremos este método o usaremos uno similar
        if (users.isEmpty()) {
            Log.d("EnglishHubRepo", "Base de datos vacía. Insertando datos de prueba...")
            val defaultUser = User("user1", "Antonio", "antonio@mail.com", "A1", 0, System.currentTimeMillis())
            userDao.insertUser(defaultUser)

            val lessons = listOf(
                Lesson("l1", "A1", 1, "Saludos y presentaciones", "En esta lección aprenderás los saludos básicos en inglés: Hello, Hi, Good morning.\n\nEjercicio: Intenta presentarte frente al espejo.", 5),
                Lesson("l2", "A1", 2, "Alfabeto inglés", "Aprende la pronunciación de cada letra para deletrear palabras correctamente.", 4),
                Lesson("l3", "A1", 3, "Números 0-10", "Cuenta del 0 al 10: Zero, One, Two, Three...", 5)
            )
            lessonDao.insertLessons(lessons)
            Log.d("EnglishHubRepo", "Datos insertados correctamente.")
        }
    }

    fun getLessonsForLevel(nivel: String): Flow<List<Lesson>> {
        return lessonDao.getLessonsByNivel(nivel)
    }

    suspend fun getLessonDetail(lessonId: String): Lesson? {
        checkAndPrepopulate() // Aseguramos datos antes de devolver el detalle
        return lessonDao.getLessonById(lessonId)
    }

    // Funciones adicionales de integracion con red o estado de progreso iran aqui.
}
