package com.nordhaven.app.ui.state

sealed class NRDHDataUiState<out T> {

    object Initial : NRDHDataUiState<Nothing>()
    object Empty : NRDHDataUiState<Nothing>()

    data class Populated<T : Any>(val data: T) : NRDHDataUiState<T>()

    companion object {

        fun <T> from(list: List<T>) = if (list.isEmpty()) Empty else Populated(list)

        fun <T : Any> from(data: T?): NRDHDataUiState<T> = if (data == null) Empty else Populated(data)
    }
}