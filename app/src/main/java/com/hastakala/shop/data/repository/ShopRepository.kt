package com.hastakala.shop.data.repository

import com.hastakala.shop.data.local.dao.AppDao
import com.hastakala.shop.data.local.entity.InventoryStock
import com.hastakala.shop.data.local.entity.SalesTransaction
import kotlinx.coroutines.flow.Flow

class ShopRepository(private val appDao: AppDao) {
    val allSales: Flow<List<SalesTransaction>> = appDao.getAllSales()
    val allStock: Flow<List<InventoryStock>> = appDao.getAllStock()

    suspend fun insertSale(sale: SalesTransaction) {
        appDao.insertSale(sale)
    }

    suspend fun insertStock(stock: InventoryStock) {
        appDao.insertStock(stock)
    }

    suspend fun updateStock(stock: InventoryStock) {
        appDao.updateStock(stock)
    }

    suspend fun getStockByVariant(productName: String, colorDesign: String): InventoryStock? {
        return appDao.getStockByVariant(productName, colorDesign)
    }
}
