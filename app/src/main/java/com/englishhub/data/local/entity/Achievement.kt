package com.englishhub.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "achievements")
data class Achievement(
    @PrimaryKey val id: String,
    val titulo: String,
    val descripcion: String,
    val iconoUrl: String
)
