package com.lifestyle.commposewithnav.model

data class MovieItemModel(val id: Int, val title: String, val overview: String, val posterPath: String)

data class MovieResponse(val results: List<MovieItemModel>)
