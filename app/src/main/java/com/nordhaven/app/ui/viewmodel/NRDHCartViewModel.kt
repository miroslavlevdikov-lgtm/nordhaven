package com.nordhaven.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nordhaven.app.data.repository.NRDHCartRepository
import com.nordhaven.app.data.repository.NRDHProductRepository
import com.nordhaven.app.ui.state.NRDHCartItemUiState
import com.nordhaven.app.ui.state.NRDHDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class NRDHCartViewModel(
    private val cartRepository: NRDHCartRepository,
    private val productRepository: NRDHProductRepository,
) : ViewModel() {
    private val _cartItemsState =
        MutableStateFlow<NRDHDataUiState<List<NRDHCartItemUiState>>>(NRDHDataUiState.Initial)
    val cartItemsState: StateFlow<NRDHDataUiState<List<NRDHCartItemUiState>>>
        get() = _cartItemsState.asStateFlow()

    private val _totalPrice = MutableStateFlow<Double>(0.0)
    val totalPrice: StateFlow<Double>
        get() = _totalPrice.asStateFlow()

    init {
        observeCartItems()
    }

    private fun observeCartItems() {
        viewModelScope.launch {
            combine(
                cartRepository.observeAll(),
                productRepository.observeAll()
            ) { cartItems, products ->

                val productsMap = products.associateBy { it.id }

                val uiItems = cartItems.mapNotNull { cartItem ->
                    productsMap[cartItem.id]?.let { product ->
                        NRDHCartItemUiState(
                            productId = product.id,
                            productTitle = product.title,
                            productPrice = product.price,
                            quantity = cartItem.quantity,
                            productImageUrl = product.imageUrl,
                        )
                    }
                }

                if (uiItems.isEmpty()) NRDHDataUiState.Empty
                else {
                    _totalPrice.value = calculateTotalPrice(uiItems)
                    NRDHDataUiState.Populated(uiItems)
                }
            }.collect { state ->
                _cartItemsState.value = state
            }
        }
    }

    fun incrementProductInCart(productId: Int) {
        viewModelScope.launch {
            cartRepository.incrementQuantity(productId)
        }
    }

    fun deleteFromCart(productId: Int) {
        viewModelScope.launch {
            cartRepository.deleteById(productId)
        }
    }

    fun decrementItemInCart(productId: Int) {
        viewModelScope.launch {
            productRepository.getById(productId)?.let { product ->
                cartRepository.decrementProductQuantityOrRemove(product)
            }
        }
    }

    private fun calculateTotalPrice(items: List<NRDHCartItemUiState>): Double = items.sumOf { item ->
        item.productPrice * item.quantity
    }
}