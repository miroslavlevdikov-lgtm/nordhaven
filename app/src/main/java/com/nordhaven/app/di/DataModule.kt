package com.nordhaven.app.di

import com.nordhaven.app.data.repository.NRDHCartRepository
import com.nordhaven.app.data.repository.NRDHOnboardingRepo
import com.nordhaven.app.data.repository.NRDHOrderRepository
import com.nordhaven.app.data.repository.NRDHProductRepository

import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        NRDHOnboardingRepo(
            nrdhOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { NRDHProductRepository() }

    single {
        NRDHCartRepository(
            cartItemDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single {
        NRDHOrderRepository(
            orderDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}