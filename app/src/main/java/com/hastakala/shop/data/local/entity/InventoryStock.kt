package com.hastakala.shop.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "inventory_stock")
data class InventoryStock(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "product_name") val productName: String,
    @ColumnInfo(name = "color_design") val colorDesign: String,
    @ColumnInfo(name = "current_stock") val currentStock: Int,
    @ColumnInfo(name = "alert_threshold") val alertThreshold: Int = 3
)
