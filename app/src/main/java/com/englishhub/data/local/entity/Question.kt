package com.englishhub.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "questions")
data class Question(
    @PrimaryKey val id: String,
    val quizId: String,
    val tipo: String, // multiple_choice, fill_blank
    val contenidoEs: String,
    val opciones: String, // JSON o separadas por comas
    val respuestaCorrecta: String
)
