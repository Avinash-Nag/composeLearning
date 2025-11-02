package com.lifestyle.commposewithnav.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lifestyle.commposewithnav.data.MovieItemModel
import com.lifestyle.commposewithnav.data.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class MovieViewModel : ViewModel() {


    private val _moviesList = MutableStateFlow<List<MovieItemModel>>(emptyList())
    val moviesList: StateFlow<List<MovieItemModel>> = _moviesList

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading


    fun queryMovies(s: String, type: String) {
        _isLoading.value = true
        viewModelScope.launch {
            // Example: fetch movies from repository
            val movies = MovieRepository().fetchMovies(s, type,"51eca171")
            _moviesList.value = movies ?: emptyList()
            _isLoading.value = false
        }
    }

}