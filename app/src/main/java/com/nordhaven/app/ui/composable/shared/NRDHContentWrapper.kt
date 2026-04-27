package com.nordhaven.app.ui.composable.shared

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.nordhaven.app.ui.state.NRDHDataUiState

@Composable
fun <T> NRDHContentWrapper(
    modifier: Modifier = Modifier,
    dataState: NRDHDataUiState<T>,
    dataPopulated: @Composable (() -> Unit),
    dataEmpty: @Composable (() -> Unit),
    dataInitial: @Composable (() -> Unit) = {},
) {
    Box(modifier = modifier) {
        when (dataState) {
            is NRDHDataUiState.Populated -> {
                dataPopulated()
            }

            NRDHDataUiState.Empty -> {
                dataEmpty()
            }

            NRDHDataUiState.Initial -> {
                dataInitial()
            }
        }
    }
}