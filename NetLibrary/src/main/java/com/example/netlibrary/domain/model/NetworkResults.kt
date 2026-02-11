package com.example.netlibrary.domain.model

sealed class NetworkResults<out T> {
    data class Success<T>(val data: T): NetworkResults<T>()
    data class Error(val error400: Error400): NetworkResults<Nothing>()
    object NoInternet:NetworkResults<Nothing>()
}