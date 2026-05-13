package com.hastakala.shop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.hastakala.shop.ui.screens.AddStockScreen
import com.hastakala.shop.ui.screens.BestSellerScreen
import com.hastakala.shop.ui.screens.HomeScreen
import com.hastakala.shop.ui.screens.IncomeLogScreen
import com.hastakala.shop.ui.screens.LoginScreen
import com.hastakala.shop.ui.screens.QuickBillScreen
import com.hastakala.shop.ui.screens.SettingsScreen
import com.hastakala.shop.ui.screens.SignupScreen
import com.hastakala.shop.ui.screens.StockAlertScreen
import com.hastakala.shop.ui.theme.HastaKalaShopTheme
import com.hastakala.shop.ui.viewmodel.AuthState
import com.hastakala.shop.ui.viewmodel.AuthViewModel
import com.hastakala.shop.ui.viewmodel.ShopViewModel
import com.hastakala.shop.ui.viewmodel.ShopViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val app = application as ShopApplication
        val factory = ShopViewModelFactory(app.repository, this)

        setContent {
            val viewModel: ShopViewModel = viewModel(factory = factory)
            val authViewModel: AuthViewModel = viewModel()
            val isDarkMode by viewModel.isDarkMode.collectAsState()
            val authState by authViewModel.authState.collectAsState()

            HastaKalaShopTheme(darkTheme = isDarkMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val startDestination = if (authState is AuthState.Authenticated) "home" else "login"

                    NavHost(navController = navController, startDestination = startDestination) {
                        composable("login") { LoginScreen(navController, authViewModel) }
                        composable("signup") { SignupScreen(navController, authViewModel) }
                        composable("home") { HomeScreen(navController) }
                        composable("bill") { QuickBillScreen(navController, viewModel) }
                        composable("chart") { BestSellerScreen(navController, viewModel) }
                        composable("stock") { StockAlertScreen(navController, viewModel) }
                        composable("income") { IncomeLogScreen(navController, viewModel) }
                        composable("settings") { SettingsScreen(navController, viewModel, authViewModel) }
                        composable(
                            "add_stock?productName={productName}",
                            arguments = listOf(navArgument("productName") { 
                                type = NavType.StringType
                                nullable = true
                                defaultValue = null
                            })
                        ) { backStackEntry ->
                            val productName = backStackEntry.arguments?.getString("productName")
                            AddStockScreen(navController, viewModel, productName)
                        }
                    }
                }
            }
        }
    }
}
