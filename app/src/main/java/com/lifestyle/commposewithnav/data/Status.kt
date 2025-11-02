package com.lifestyle.commposewithnav.data

sealed class Status{
    object Loading: Status()
    data class Success<T>(val data: T): Status()
    data class Error(val message: String): Status()
}