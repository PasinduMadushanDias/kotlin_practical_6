package com.example.practical_5.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "colors")
data class ColorEntity(
    @PrimaryKey
    val name: String,
    val hexValue: String
)
