package com.nordhaven.app.data.repository

import com.nordhaven.app.data.datastore.NRDHOnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class NRDHOnboardingRepo(
    private val nrdhOnboardingStoreManager: NRDHOnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return nrdhOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            nrdhOnboardingStoreManager.setOnboardedState(state)
        }
    }
}