package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ibadah_trackers")
data class Tracker(
    @PrimaryKey val date: String, // format "yyyy-MM-dd"
    val sholatDhuha: Boolean = false,
    val tahajud: Boolean = false,
    val bacaQuran: Boolean = false,
    val sedekah: Boolean = false,
    val istighfar: Boolean = false
)
