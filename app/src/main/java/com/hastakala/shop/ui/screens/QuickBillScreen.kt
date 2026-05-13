package com.hastakala.shop.ui.screens

import android.widget.Toast
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.hastakala.shop.R
import com.hastakala.shop.ui.viewmodel.ShopViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuickBillScreen(navController: NavController, viewModel: ShopViewModel) {
    val context = LocalContext.current
    var selectedProduct by remember { mutableStateOf(ShopViewModel.products[0]) }
    var selectedColor by remember { mutableStateOf(ShopViewModel.colors[0]) }
    var quantity by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }

    val products = ShopViewModel.products
    val colors = ShopViewModel.colors
    
    val stockList by viewModel.allStock.collectAsState()
    val currentStockItem = stockList.find { it.productName == selectedProduct && it.colorDesign == selectedColor }
    val isLowStock = currentStockItem != null && currentStockItem.currentStock <= currentStockItem.alertThreshold
    val isExhausted = currentStockItem != null && currentStockItem.currentStock <= 0

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(id = R.string.title_bill)) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Low Stock/Exhausted Alert Prompt
            if (isLowStock || isExhausted) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = if (isExhausted) Color(0xFFFFEBEE) else Color(0xFFFFF3E0)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            Icons.Default.Warning,
                            contentDescription = "Warning",
                            tint = if (isExhausted) Color.Red else Color(0xFFE65100)
                        )
                        Column {
                            Text(
                                text = if (isExhausted) "ITEM EXHAUSTED!" else "Low Stock Reminder",
                                fontWeight = FontWeight.Bold,
                                color = if (isExhausted) Color.Red else Color(0xFFE65100)
                            )
                            Text(
                                text = if (isExhausted) "This item is out of stock. Please restock soon."
                                       else "Only ${currentStockItem?.currentStock} left. Time to make more!",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }

            Text(stringResource(id = R.string.select_product))
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                products.forEach { product ->
                    FilterChip(
                        selected = selectedProduct == product,
                        onClick = { selectedProduct = product },
                        label = { Text(product) }
                    )
                }
            }

            Text(stringResource(id = R.string.select_color))
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                colors.forEach { color ->
                    FilterChip(
                        selected = selectedColor == color,
                        onClick = { selectedColor = color },
                        label = { Text(color) }
                    )
                }
            }

            OutlinedTextField(
                value = quantity,
                onValueChange = { quantity = it },
                label = { Text(stringResource(id = R.string.quantity)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = price,
                onValueChange = { price = it },
                label = { Text(stringResource(id = R.string.price)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    val q = quantity.toIntOrNull()
                    val p = price.toDoubleOrNull()
                    if (q != null && p != null) {
                        if (currentStockItem != null && q > currentStockItem.currentStock) {
                            Toast.makeText(context, "Warning: Selling more than available stock!", Toast.LENGTH_LONG).show()
                        }

                        val date = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
                        viewModel.addSale(selectedProduct, selectedColor, q, p, date)
                        Toast.makeText(context, "Sale Saved", Toast.LENGTH_SHORT).show()
                        navController.popBackStack()
                    } else {
                        Toast.makeText(context, "Invalid input", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) {
                Text(stringResource(id = R.string.save_sale))
            }
        }
    }
}
