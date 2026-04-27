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

class NRDHProductViewModel(
    private val productRepository: NRDHProductRepository,
    private val cartRepository: NRDHCartRepository,
) : ViewModel() {
    private val _productsState = MutableStateFlow<NRDHDataUiState<List<Product>>>(NRDHDataUiState.Initial)
    val productsState: StateFlow<NRDHDataUiState<List<Product>>>
        get() = _productsState.asStateFlow()

    init {
        observeProducts()
    }

    private fun observeProducts() {
        viewModelScope.launch {
            productRepository.observeAll().collect { products ->
                _productsState.update { NRDHDataUiState.from(products) }
            }
        }
    }

    fun addToCart(productId: Int) {
        viewModelScope.launch {
            val products = _productsState.value
            if (products is NRDHDataUiState.Populated) {
                val product = products.data.find { it.id == productId } ?: return@launch
                cartRepository.incrementProductQuantityOrAdd(product)
            }
        }
    }
}