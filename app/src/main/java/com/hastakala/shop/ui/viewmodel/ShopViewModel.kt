package com.hastakala.shop.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.hastakala.shop.data.local.entity.InventoryStock
import com.hastakala.shop.data.local.entity.SalesTransaction
import com.hastakala.shop.data.repository.ShopRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ShopViewModel(private val repository: ShopRepository, context: Context) : ViewModel() {

    private val sharedPreferences = context.getSharedPreferences("settings", Context.MODE_PRIVATE)
    private val _isDarkMode = MutableStateFlow(sharedPreferences.getBoolean("dark_mode", false))
    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()

    fun toggleDarkMode(enabled: Boolean) {
        sharedPreferences.edit().putBoolean("dark_mode", enabled).apply()
        _isDarkMode.value = enabled
    }

    companion object {
        val products = listOf(
            "Bag", "Keychain", "Pouch", "Wallet", "Statue", "Vase", "Painting", "Lamp",
            "Scarf", "Necklace", "Bracelet", "Earrings", "Ring", "Shawl", "Cushion Cover",
            "Bedspread", "Table Runner", "Wall Hanging", "Coasters", "Bowl", "Plate",
            "Cup", "Spoon", "Fork", "Knife", "Napkin Ring", "Basket", "Box", "Tray",
            "Mirror", "Photo Frame", "Clock", "Bell", "Candle Holder", "Incense Burner",
            "Pen Stand", "Paper Weight", "Bookmark", "Diary", "Folder", "Card Holder",
            "Mobile Cover", "Laptop Sleeve", "Tote Bag", "Backpack", "Sling Bag",
            "Clutch", "Belt", "Hat", "Gloves", "Wooden Elephant", "Brass Idol", "Clay Pot",
            "Bamboo Mat", "Silk Saree", "Cotton Kurti", "Leather Jacket", "Jute Rug",
            "Beaded Curtain", "Terracotta Toy", "Marble Inlay Box", "Pashmina Stole",
            "Zari Border", "Embroidery Hoop", "Macrame Plant Hanger", "Wind Chime",
            "Dream Catcher", "Hand-painted Fan", "Ceramic Kettle", "Copper Bottle"
        )
        val colors = listOf("Red", "Blue", "Natural", "Green", "Yellow", "White", "Black", "Gold", "Silver", "Copper")
    }

    val allSales: StateFlow<List<SalesTransaction>> = repository.allSales.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val allStock: StateFlow<List<InventoryStock>> = repository.allStock.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addSale(productName: String, colorDesign: String, quantity: Int, pricePerUnit: Double, date: String) {
        viewModelScope.launch {
            val totalAmount = quantity * pricePerUnit
            val sale = SalesTransaction(
                productName = productName,
                colorDesign = colorDesign,
                quantity = quantity,
                pricePerUnit = pricePerUnit,
                totalAmount = totalAmount,
                saleDate = date,
                timestamp = System.currentTimeMillis()
            )
            repository.insertSale(sale)

            val stock = repository.getStockByVariant(productName, colorDesign)
            if (stock != null) {
                repository.updateStock(stock.copy(currentStock = stock.currentStock - quantity))
            }
        }
    }

    fun addOrUpdateStock(productName: String, colorDesign: String, quantityAdded: Int, threshold: Int) {
        viewModelScope.launch {
            val existing = repository.getStockByVariant(productName, colorDesign)
            if (existing != null) {
                repository.updateStock(existing.copy(
                    currentStock = existing.currentStock + quantityAdded,
                    alertThreshold = threshold
                ))
            } else {
                repository.insertStock(InventoryStock(
                    productName = productName,
                    colorDesign = colorDesign,
                    currentStock = quantityAdded,
                    alertThreshold = threshold
                ))
            }
        }
    }
}

class ShopViewModelFactory(private val repository: ShopRepository, private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ShopViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ShopViewModel(repository, context) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
