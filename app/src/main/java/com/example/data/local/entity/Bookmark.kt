package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookmarks")
data class Bookmark(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val surahNumber: Int,
    val surahName: String,
    val verseNumber: Int,
    val arabicText: String,
    val translation: String,
    val timestamp: Long = System.currentTimeMillis()
)
