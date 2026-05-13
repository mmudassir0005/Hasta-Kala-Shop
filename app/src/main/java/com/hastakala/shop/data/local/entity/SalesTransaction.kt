package com.hastakala.shop.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sales_transactions")
data class SalesTransaction(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "product_name") val productName: String,
    @ColumnInfo(name = "color_design") val colorDesign: String,
    val quantity: Int,
    @ColumnInfo(name = "price_per_unit") val pricePerUnit: Double,
    @ColumnInfo(name = "total_amount") val totalAmount: Double,
    @ColumnInfo(name = "sale_date") val saleDate: String,
    val timestamp: Long
)
