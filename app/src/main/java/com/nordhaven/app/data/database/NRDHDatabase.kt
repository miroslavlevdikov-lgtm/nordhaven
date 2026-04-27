package com.nordhaven.app.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.nordhaven.app.data.dao.CartItemDao
import com.nordhaven.app.data.dao.OrderDao
import com.nordhaven.app.data.database.converter.Converters
import com.nordhaven.app.data.entity.NRDHCartItemEntity
import com.nordhaven.app.data.entity.NRDHOrderEntity

@Database(
    entities = [NRDHCartItemEntity::class, NRDHOrderEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class NRDHDatabase : RoomDatabase() {

    abstract fun cartItemDao(): CartItemDao

    abstract fun orderDao(): OrderDao
}