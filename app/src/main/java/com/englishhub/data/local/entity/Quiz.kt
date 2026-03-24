package com.englishhub.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quizzes")
data class Quiz(
    @PrimaryKey val id: String,
    val titulo: String,
    val nivel: String,
    val numPreguntas: Int
)
