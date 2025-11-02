package com.lifestyle.commposewithnav.data

import com.lifestyle.commposewithnav.network.RetrofitClient

class MovieRepository {
    suspend fun fetchMovies(s: String,type: String,apiK:String): List<MovieItemModel>? {
        val response = RetrofitClient.apiService.getMovies(s=s, type = type, apikey = apiK)
        return if (response.isSuccessful) {
            response.body()?.Search
        } else {
            null
        }
    }
}