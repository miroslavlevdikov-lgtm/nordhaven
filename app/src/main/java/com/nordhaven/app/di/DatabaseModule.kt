package com.nordhaven.app.di

import androidx.room.Room
import com.nordhaven.app.data.database.NRDHDatabase
import org.koin.dsl.module

private const val DB_NAME = "nrdh_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = NRDHDatabase::class.java,
            name = DB_NAME
        ).build()
    }

    single { get<NRDHDatabase>().cartItemDao() }

    single { get<NRDHDatabase>().orderDao() }
}