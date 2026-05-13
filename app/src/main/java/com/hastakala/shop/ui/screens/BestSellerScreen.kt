package com.hastakala.shop.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.utils.ColorTemplate
import com.hastakala.shop.R
import com.hastakala.shop.ui.viewmodel.ShopViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BestSellerScreen(navController: NavController, viewModel: ShopViewModel) {
    val sales by viewModel.allSales.collectAsState()

    val pieEntries = sales.groupBy { it.colorDesign }
        .map { PieEntry(it.value.sumOf { sale -> sale.quantity }.toFloat(), it.key) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(id = R.string.title_chart)) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            if (pieEntries.isEmpty()) {
                Text("No sales data available yet.")
            } else {
                AndroidView(
                    modifier = Modifier.fillMaxSize(),
                    factory = { context ->
                        PieChart(context).apply {
                            description.isEnabled = false
                            isDrawHoleEnabled = true
                            setEntryLabelColor(android.graphics.Color.BLACK)
                        }
                    },
                    update = { chart ->
                        val dataSet = PieDataSet(pieEntries, "Colors/Designs").apply {
                            colors = ColorTemplate.MATERIAL_COLORS.toList()
                            valueTextSize = 16f
                        }
                        chart.data = PieData(dataSet)
                        chart.invalidate()
                    }
                )
            }
        }
    }
}
