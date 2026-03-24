package com.englishhub.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_progress")
data class UserProgress(
    @PrimaryKey val id: String,
    val usuarioId: String,
    val leccionId: String,
    val completada: Boolean,
    val fechaCompletada: Long?
)
