package com.hastakala.shop.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.hastakala.shop.R
import com.hastakala.shop.data.local.entity.SalesTransaction
import com.hastakala.shop.ui.viewmodel.ShopViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IncomeLogScreen(navController: NavController, viewModel: ShopViewModel) {
    val sales by viewModel.allSales.collectAsState()
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf(stringResource(id = R.string.this_week), stringResource(id = R.string.this_month))

    val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    val today = Calendar.getInstance()

    val filteredSales = sales.filter { sale ->
        val saleDate = dateFormat.parse(sale.saleDate) ?: Date(0)
        val saleCal = Calendar.getInstance().apply { time = saleDate }
        
        if (selectedTab == 0) {
            // This Week
            saleCal.get(Calendar.WEEK_OF_YEAR) == today.get(Calendar.WEEK_OF_YEAR) &&
            saleCal.get(Calendar.YEAR) == today.get(Calendar.YEAR)
        } else {
            // This Month
            saleCal.get(Calendar.MONTH) == today.get(Calendar.MONTH) &&
            saleCal.get(Calendar.YEAR) == today.get(Calendar.YEAR)
        }
    }

    val totalEarnings = filteredSales.sumOf { it.totalAmount }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(id = R.string.title_income)) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            TabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) }
                    )
                }
            }
            
            Card(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(stringResource(id = R.string.total_earnings), style = MaterialTheme.typography.titleMedium)
                    Text("₹ $totalEarnings", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filteredSales) { sale ->
                    SaleItemCard(sale)
                }
            }
        }
    }
}

@Composable
fun SaleItemCard(sale: SalesTransaction) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("${sale.productName} - ${sale.colorDesign}", fontWeight = FontWeight.Bold)
                Text("${sale.saleDate} | Qty: ${sale.quantity}", style = MaterialTheme.typography.bodySmall)
            }
            Text("₹ ${sale.totalAmount}", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        }
    }
}
