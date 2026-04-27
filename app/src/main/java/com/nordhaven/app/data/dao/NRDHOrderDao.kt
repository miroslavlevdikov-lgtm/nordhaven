package com.nordhaven.app.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.nordhaven.app.data.entity.NRDHOrderEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {

    @Query("SELECT * FROM orders")
    fun observeAll(): Flow<List<NRDHOrderEntity>>

    @Query("SELECT * FROM orders")
    suspend fun getAll(): List<NRDHOrderEntity>

    @Query("SELECT * FROM orders WHERE order_number = :orderNumber")
    fun observeByNumber(orderNumber: String): Flow<NRDHOrderEntity?>

    @Query("SELECT * FROM orders WHERE order_number = :orderNumber")
    suspend fun getByNumber(orderNumber: String): NRDHOrderEntity?

    @Insert
    suspend fun save(orderEntity: NRDHOrderEntity): Long

    @Query("DELETE FROM orders WHERE order_number = :orderNumber")
    suspend fun deleteByNumber(orderNumber: String)
}