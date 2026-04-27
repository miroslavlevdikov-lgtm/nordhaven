package com.nordhaven.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nordhaven.app.data.entity.NRDHOrderEntity
import com.nordhaven.app.data.repository.NRDHOrderRepository
import com.nordhaven.app.ui.state.NRDHDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NRDHOrderViewModel(
    private val orderRepository: NRDHOrderRepository,
) : ViewModel() {
    private val _ordersState =
        MutableStateFlow<NRDHDataUiState<List<NRDHOrderEntity>>>(NRDHDataUiState.Initial)
    val ordersState: StateFlow<NRDHDataUiState<List<NRDHOrderEntity>>>
        get() = _ordersState.asStateFlow()

    init {
        observeOrders()
    }

    private fun observeOrders() {
        viewModelScope.launch {
            orderRepository.observeAll().collect { orders ->
                _ordersState.update { NRDHDataUiState.from(orders) }
            }
        }
    }

    fun deleteOrder(orderNumber: String) {
        viewModelScope.launch {
            orderRepository.deleteByNumber(orderNumber)
        }
    }
}