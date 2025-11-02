package com.lifestyle.commposewithnav.data

data class MovieItemModel(val imdbID: String, val Title: String, val Year: String, val Poster: String, val Type: String)

data class MovieResponse(val Search: List<MovieItemModel>, val totalResults: String, val Response: String)
