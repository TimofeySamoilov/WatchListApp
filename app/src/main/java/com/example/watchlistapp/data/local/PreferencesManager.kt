package com.example.watchlistapp.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.watchlistapp.data.Movie
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "movies_prefs")

class PreferencesManager(private val context: Context) {
    private val gson = Gson()

    private val moviesKey = stringPreferencesKey("movies_list")

    suspend fun saveMovies(movies: List<Movie>) {
        val json = gson.toJson(movies)
        context.dataStore.edit { preferences ->
            preferences[moviesKey] = json
        }
    }

    fun getMovies():
            Flow<List<Movie>> = context.dataStore.data.map { preferences ->
        val json = preferences[moviesKey] ?: return@map emptyList()
        val type = object : TypeToken<List<Movie>>() {}.type
        gson.fromJson(json, type)
    }
}