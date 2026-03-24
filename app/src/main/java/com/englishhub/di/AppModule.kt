package com.englishhub.di

import android.content.Context
import android.util.Log
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.englishhub.data.local.AppDatabase
import com.englishhub.data.local.dao.*
import com.englishhub.data.local.entity.Lesson
import com.englishhub.data.local.entity.User
import com.englishhub.data.local.entity.Vocabulary
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Provider
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context,
        provider: Provider<AppDatabase>
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "englishhub_db_v4"
        )
        .fallbackToDestructiveMigration()
        .addCallback(object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                Log.d("EnglishHubDB", "Creando base de datos por primera vez...")
                CoroutineScope(Dispatchers.IO).launch {
                    try {
                        val appDb = provider.get()
                        prepopulateDatabase(appDb)
                        Log.d("EnglishHubDB", "Pre-población completada con éxito")
                    } catch (e: Exception) {
                        Log.e("EnglishHubDB", "ERROR en pre-población: ${e.message}")
                    }
                }
            }
            
            override fun onOpen(db: SupportSQLiteDatabase) {
                super.onOpen(db)
                Log.d("EnglishHubDB", "Base de datos abierta")
            }
        })
        .build()
    }

    private suspend fun prepopulateDatabase(db: AppDatabase) {
        // Mock User
        val defaultUser = User("user1", "Estudiante", "estudiante@mail.com", "A1", 0, System.currentTimeMillis())
        db.userDao().insertUser(defaultUser)

        val lessons = listOf(
            Lesson("l1", "A1", 1, "Saludos y presentaciones", "Aprende a decir hola y presentarte en inglés.", 5),
            Lesson("l2", "A1", 2, "Alfabeto inglés", "Conoce y pronuncia las letras.", 4),
            Lesson("l3", "A1", 3, "Números 0-100", "Aprende a contar.", 5)
        )
        db.lessonDao().insertLessons(lessons)

        val vocabs = listOf(
            Vocabulary("v1", "Hello", "Hola", "", "Basicos", "A1"),
            Vocabulary("v2", "Goodbye", "Adiós", "", "Basicos", "A1"),
            Vocabulary("v3", "Please", "Por favor", "", "Basicos", "A1"),
            Vocabulary("v4", "Thank you", "Gracias", "", "Basicos", "A1")
        )
        db.vocabularyDao().insertVocabulary(vocabs)

        // Quizzes
        val quiz1 = com.englishhub.data.local.entity.Quiz("q1", "Prueba de Verbos", "A1", 3)
        db.quizDao().insertQuizzes(listOf(quiz1))

        val questions = listOf(
            com.englishhub.data.local.entity.Question("qn1", "q1", "multiple_choice", "¿Cómo se dice 'Yo soy'?", "I am,You are,He is", "I am"),
            com.englishhub.data.local.entity.Question("qn2", "q1", "multiple_choice", "¿Cómo se dice 'Ellos están'?", "We are,They are,It is", "They are"),
            com.englishhub.data.local.entity.Question("qn3", "q1", "multiple_choice", "¿Cómo se dice 'Ella es'?", "She is,He is,We are", "She is")
        )
        db.quizDao().insertQuestions(questions)
    }

    @Provides
    fun provideUserDao(db: AppDatabase): UserDao = db.userDao()

    @Provides
    fun provideLessonDao(db: AppDatabase): LessonDao = db.lessonDao()

    @Provides
    fun provideVocabularyDao(db: AppDatabase): VocabularyDao = db.vocabularyDao()

    @Provides
    fun provideQuizDao(db: AppDatabase): QuizDao = db.quizDao()
}
