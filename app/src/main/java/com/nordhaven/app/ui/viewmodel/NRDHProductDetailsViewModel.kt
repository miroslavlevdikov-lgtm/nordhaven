package com.nordhaven.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nordhaven.app.data.model.Product
import com.nordhaven.app.data.repository.NRDHCartRepository
import com.nordhaven.app.data.repository.NRDHProductRepository
import com.nordhaven.app.ui.state.NRDHDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NRDHProductDetailsViewModel(
    private val productRepository: NRDHProductRepository,
    private val cartRepository: NRDHCartRepository,
) : ViewModel() {
    private val _productDetailState =
        MutableStateFlow<NRDHDataUiState<Product>>(NRDHDataUiState.Initial)
    val productDetailsState: StateFlow<NRDHDataUiState<Product>>
        get() = _productDetailState.asStateFlow()

    fun observeProductDetails(productId: Int) {
        viewModelScope.launch {
            productRepository.observeById(productId).collect { product ->
                _productDetailState.update {
                    NRDHDataUiState.from(product)
                }
            }
        }
    }

    fun addProductToCart() {
        viewModelScope.launch {
            val state = _productDetailState.value
            if (state is NRDHDataUiState.Populated) {
                cartRepository.incrementProductQuantityOrAdd(state.data)
            }
        }
    }
}