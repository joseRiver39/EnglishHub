package com.englishhub.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vocabulary")
data class Vocabulary(
    @PrimaryKey val id: String,
    val palabraEn: String,
    val palabraEs: String,
    val pronunciacionUrl: String,
    val categoria: String,
    val nivel: String,
    val aprendida: Boolean = false,
    val nivelRepeticion: Int = 0 // Para SRS (Spaced Repetition System)
)
