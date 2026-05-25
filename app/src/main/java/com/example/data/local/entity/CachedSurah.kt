package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cached_surahs")
data class CachedSurah(
    @PrimaryKey val number: Int,
    val name: String,
    val latinName: String,
    val translation: String,
    val numberOfVerses: Int,
    val revelationType: String,
    val description: String
)
