package com.nordhaven.app

import android.app.Application
import com.nordhaven.app.di.dataModule
import com.nordhaven.app.di.dispatcherModule
import com.nordhaven.app.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class NRDHApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@NRDHApplication)
            modules(appModules)
        }
    }
}