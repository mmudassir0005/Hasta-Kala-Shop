package com.hastakala.shop.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.hastakala.shop.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(id = R.string.title_home)) },
                actions = {
                    IconButton(onClick = { navController.navigate("settings") }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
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
            Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                DashboardCard(
                    modifier = Modifier.weight(1f).fillMaxHeight(),
                    title = stringResource(id = R.string.title_bill),
                    icon = Icons.Default.AddShoppingCart,
                    onClick = { navController.navigate("bill") }
                )
                DashboardCard(
                    modifier = Modifier.weight(1f).fillMaxHeight(),
                    title = stringResource(id = R.string.title_chart),
                    icon = Icons.Default.BarChart,
                    onClick = { navController.navigate("chart") }
                )
            }
            Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                DashboardCard(
                    modifier = Modifier.weight(1f).fillMaxHeight(),
                    title = stringResource(id = R.string.title_stock),
                    icon = Icons.Default.Inventory,
                    onClick = { navController.navigate("stock") }
                )
                DashboardCard(
                    modifier = Modifier.weight(1f).fillMaxHeight(),
                    title = stringResource(id = R.string.title_income),
                    icon = Icons.Default.MonetizationOn,
                    onClick = { navController.navigate("income") }
                )
            }
        }
    }
}

@Composable
fun DashboardCard(modifier: Modifier = Modifier, title: String, icon: ImageVector, onClick: () -> Unit) {
    Card(
        modifier = modifier.clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = title, modifier = Modifier.size(64.dp), tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = title, style = MaterialTheme.typography.titleLarge)
        }
    }
}
