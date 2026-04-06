package com.example.watchlistapp.data

import java.util.UUID

data class Movie(
    val guid: String = UUID.randomUUID().toString(),
    val title: String,
    val isCompleted: Boolean = false
)