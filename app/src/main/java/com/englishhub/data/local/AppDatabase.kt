package com.englishhub.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.englishhub.data.local.dao.*
import com.englishhub.data.local.entity.*

@Database(
    entities = [
        User::class,
        Lesson::class,
        Vocabulary::class,
        Quiz::class,
        Question::class,
        UserProgress::class,
        Achievement::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun lessonDao(): LessonDao
    abstract fun vocabularyDao(): VocabularyDao
    abstract fun quizDao(): QuizDao
}
