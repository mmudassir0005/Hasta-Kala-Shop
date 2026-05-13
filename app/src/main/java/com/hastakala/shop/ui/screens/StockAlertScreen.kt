package com.hastakala.shop.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.hastakala.shop.R
import com.hastakala.shop.data.local.entity.InventoryStock
import com.hastakala.shop.ui.viewmodel.ShopViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun StockAlertScreen(navController: NavController, viewModel: ShopViewModel) {
    val stockList by viewModel.allStock.collectAsState()
    val allProducts = ShopViewModel.products

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(id = R.string.title_stock)) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("add_stock") }) {
                Icon(Icons.Default.Add, contentDescription = "Add New Item")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 1. Show Tracked Stock Alerts (Only items with actual data)
            if (stockList.isNotEmpty()) {
                item {
                    Text(
                        text = "Current Stock Levels",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                items(stockList) { stock ->
                    StockItemCard(stock) {
                        navController.navigate("add_stock?productName=${stock.productName}")
                    }
                }
                item { HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp)) }
            }

            // 2. Mention all products available in Quick Bill (Catalog Section)
            item {
                Text(
                    text = "Quick Bill Product Catalog",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = "Tap a product to add stock or use the + button for any other item.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            item {
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    allProducts.forEach { product ->
                        SuggestionChip(
                            onClick = { navController.navigate("add_stock?productName=$product") },
                            label = { Text(product) }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StockItemCard(stock: InventoryStock, onClick: () -> Unit) {
    val isLowStock = stock.currentStock <= stock.alertThreshold
    val isExhausted = stock.currentStock <= 0
    val bgColor = when {
        isExhausted -> Color(0xFFFFEBEE)
        isLowStock -> Color(0xFFFFF3E0)
        else -> Color(0xFFE8F5E9)
    }
    val textColor = when {
        isExhausted -> Color.Red
        isLowStock -> Color(0xFFE65100)
        else -> Color(0xFF2E7D32)
    }

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.background(bgColor).padding(16.dp).fillMaxWidth()) {
            Text("${stock.productName} - ${stock.colorDesign}", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (isExhausted) "OUT OF STOCK" else "Stock: ${stock.currentStock} ${stringResource(id = R.string.stock_left)}",
                color = textColor,
                style = MaterialTheme.typography.bodyLarge
            )
            if (isLowStock || isExhausted) {
                Text(
                    text = if (isExhausted) "Urgent Restock Needed!" else stringResource(id = R.string.restock_warning),
                    color = Color.Red,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}
