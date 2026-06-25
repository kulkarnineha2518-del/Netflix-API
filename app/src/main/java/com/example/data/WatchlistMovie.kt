package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "watchlist")
data class WatchlistMovie(
    @PrimaryKey val id: String,
    val title: String,
    val genre: String,
    val description: String,
    val posterResId: Int,
    val videoUrl: String,
    val duration: String,
    val releaseYear: Int,
    val rating: String,
    val addedAt: Long = System.currentTimeMillis()
)
