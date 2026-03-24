package com.englishhub.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey val id: String,
    val nombre: String,
    val email: String,
    val nivelActual: String,
    val puntosTotales: Int,
    val fechaRegistro: Long
)
