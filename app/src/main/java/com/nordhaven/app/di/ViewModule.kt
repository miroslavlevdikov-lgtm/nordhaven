package com.nordhaven.app.di

import com.nordhaven.app.ui.viewmodel.NRDHAppViewModel
import com.nordhaven.app.ui.viewmodel.NRDHCartViewModel
import com.nordhaven.app.ui.viewmodel.NRDHCheckoutViewModel
import com.nordhaven.app.ui.viewmodel.NRDHOnboardingVM
import com.nordhaven.app.ui.viewmodel.NRDHOrderViewModel
import com.nordhaven.app.ui.viewmodel.NRDHProductDetailsViewModel
import com.nordhaven.app.ui.viewmodel.NRDHProductViewModel
import com.nordhaven.app.ui.viewmodel.NRDHSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        NRDHAppViewModel(
            cartRepository = get()
        )
    }

    viewModel {
        NRDHSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        NRDHOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        NRDHProductViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        NRDHProductDetailsViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        NRDHCheckoutViewModel(
            cartRepository = get(),
            productRepository = get(),
            orderRepository = get(),
        )
    }

    viewModel {
        NRDHCartViewModel(
            cartRepository = get(),
            productRepository = get(),
        )
    }

    viewModel {
        NRDHOrderViewModel(
            orderRepository = get(),
        )
    }
}