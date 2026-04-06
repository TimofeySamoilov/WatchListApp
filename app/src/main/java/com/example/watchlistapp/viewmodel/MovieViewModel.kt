package com.example.watchlistapp.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.watchlistapp.data.Movie
import com.example.watchlistapp.data.local.PreferencesManager
import kotlinx.coroutines.launch

class MovieViewModel(
    private val preferencesManager: PreferencesManager
) : ViewModel() {
    val movies = mutableStateListOf<Movie>()

    init {
        loadMovies()
    }

    private fun loadMovies() {
        viewModelScope.launch {
            preferencesManager.getMovies().collect { loadedMovies ->
                if (movies.isEmpty() && loadedMovies.isNotEmpty()) {
                    movies.clear()
                    movies.addAll(loadedMovies)
                }
            }
        }
    }

    private fun saveMovies() {
        viewModelScope.launch {
            preferencesManager.saveMovies(movies.toList())
        }
    }

    fun addMovie(title: String) {
        if (title.isBlank()) return
        movies.add(Movie(title = title.trim()))
        saveMovies()
    }

    fun toggleCompleted(movie: Movie) {
        val index = movies.indexOfFirst { it.guid == movie.guid }
        if (index != -1) {
            movies[index] = movies[index].copy(isCompleted = !movies[index].isCompleted)
            saveMovies()
        }
    }

    fun deleteMovie(movie: Movie) {
        movies.removeAll { it.guid == movie.guid }
        saveMovies()
    }

    fun updateMovieTitle(movie: Movie, newTitle: String) {
        if (newTitle.isBlank()) return
        val index = movies.indexOfFirst { it.guid == movie.guid }
        if (index != -1) {
            movies[index] = movies[index].copy(title = newTitle.trim())
            saveMovies()
        }
    }
}