package com.hastakala.shop.ui.screens

import android.content.Intent
import android.provider.Settings
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.hastakala.shop.R
import com.hastakala.shop.ui.viewmodel.AuthViewModel
import com.hastakala.shop.ui.viewmodel.ShopViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(navController: NavController, viewModel: ShopViewModel, authViewModel: AuthViewModel) {
    val context = LocalContext.current
    val isDarkMode by viewModel.isDarkMode.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(id = R.string.title_settings)) },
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
            Text("Appearance", style = MaterialTheme.typography.titleMedium)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Dark Mode", style = MaterialTheme.typography.bodyLarge)
                Switch(
                    checked = isDarkMode,
                    onCheckedChange = { viewModel.toggleDarkMode(it) }
                )
            }

            HorizontalDivider()

            Text("Language Settings", style = MaterialTheme.typography.titleMedium)
            Text("To change the language to Kannada or Hindi, please change your system language in the Android Settings. We support English, Kannada (ಕನ್ನಡ), and Hindi (हिंदी).", style = MaterialTheme.typography.bodyMedium)
            
            Button(onClick = {
                val intent = Intent(Settings.ACTION_LOCALE_SETTINGS)
                context.startActivity(intent)
            }) {
                Text("Open System Settings")
            }

            HorizontalDivider()

            Text("Account", style = MaterialTheme.typography.titleMedium)
            Button(
                onClick = {
                    authViewModel.logout()
                    navController.navigate("login") {
                        popUpTo("home") { inclusive = true }
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) {
                Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Logout")
            }

            Spacer(modifier = Modifier.weight(1f))

            Text("About App", style = MaterialTheme.typography.titleMedium)
            Text("Hasta-Kala Shop v1.0", style = MaterialTheme.typography.bodyMedium)
            Text("A micro-sales analytics tool for craft artisans.", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
