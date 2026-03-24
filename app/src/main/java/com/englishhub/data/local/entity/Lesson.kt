package com.englishhub.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lessons")
data class Lesson(
    @PrimaryKey val id: String,
    val nivel: String, // A1, A2, etc.
    val numero: Int,
    val titulo: String,
    val contenidoHtml: String,
    val duracionMinutos: Int
)
