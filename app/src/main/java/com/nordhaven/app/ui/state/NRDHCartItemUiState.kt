package com.nordhaven.app.ui.state

data class NRDHCartItemUiState(
    val productId: Int,
    val productTitle: String,
    val productPrice: Double,
    val quantity: Int,
    val productImageUrl: String,
)