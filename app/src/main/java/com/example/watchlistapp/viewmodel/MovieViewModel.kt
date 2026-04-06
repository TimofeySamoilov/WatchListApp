package com.example.watchlistapp.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.watchlistapp.data.Movie

class MovieViewModel : ViewModel() {
    val movies = mutableStateListOf<Movie>()

    fun addMovie(title: String) {
        if (title.isBlank()) return
        movies.add(Movie(title = title.trim()))
    }

    fun toggleWatched(movie: Movie) {
        val index = movies.indexOfFirst { it.id == movie.id }
        if (index != -1) {
            movies[index] = movies[index].copy(isWatched = !movies[index].isWatched)
        }
    }

    fun deleteMovie(movie: Movie) {
        movies.removeAll { it.id == movie.id }
    }
}