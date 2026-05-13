package com.hastakala.shop.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.hastakala.shop.data.local.entity.InventoryStock
import com.hastakala.shop.data.local.entity.SalesTransaction
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSale(sale: SalesTransaction)

    @Query("SELECT * FROM sales_transactions ORDER BY timestamp DESC")
    fun getAllSales(): Flow<List<SalesTransaction>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStock(stock: InventoryStock)

    @Update
    suspend fun updateStock(stock: InventoryStock)

    @Query("SELECT * FROM inventory_stock")
    fun getAllStock(): Flow<List<InventoryStock>>

    @Query("SELECT * FROM inventory_stock WHERE product_name = :productName AND color_design = :colorDesign LIMIT 1")
    suspend fun getStockByVariant(productName: String, colorDesign: String): InventoryStock?
}
