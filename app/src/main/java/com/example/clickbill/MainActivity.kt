package com.example.clickbill

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.clickbill.data.model.Client
import com.example.clickbill.data.model.Product
import com.example.clickbill.ui.*
import com.example.clickbill.ui.theme.ClickBillTheme
import com.example.clickbill.viewmodel.ClientViewModel
import com.example.clickbill.viewmodel.ProductViewModel

import com.example.clickbill.viewmodel.FolioViewModel
import com.example.clickbill.viewmodel.TemplateViewModel
import com.example.clickbill.viewmodel.CurrencyViewModel
import com.example.clickbill.viewmodel.BackupViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )

        setContent {
            var isDarkTheme by remember { mutableStateOf(true) }
            
            ClickBillTheme(darkTheme = isDarkTheme) {
                var currentScreen by remember { mutableStateOf<Screen>(Screen.Splash) }
                val productViewModel: ProductViewModel = viewModel()
                val clientViewModel: ClientViewModel = viewModel()
                val issuerViewModel: com.example.clickbill.viewmodel.IssuerViewModel = viewModel()
                val folioViewModel: FolioViewModel = viewModel()
                val templateViewModel: TemplateViewModel = viewModel()
                val currencyViewModel: CurrencyViewModel = viewModel()
                val backupViewModel: BackupViewModel = viewModel()

                var selectedClient by remember { mutableStateOf<Client?>(null) }
                val selectedProducts = remember { mutableStateListOf<Pair<Product, Int>>() }

                when (val screen = currentScreen) {
                    Screen.Splash -> {
                        SplashScreen(onAnimationFinish = {
                            currentScreen = Screen.Dashboard
                        })
                    }
                    Screen.Dashboard -> {
                        DashboardScreen2(
                            issuerViewModel = issuerViewModel,
                            isDarkTheme = isDarkTheme,
                            onThemeChange = { isDarkTheme = it },
                            onNavigateToClients = { currentScreen = Screen.Clients },
                            onNavigateToFolios = { currentScreen = Screen.Folios },
                            onNavigateToProducts = { currentScreen = Screen.Products },
                            onNavigateToTemplates = { currentScreen = Screen.PdfTemplates },
                            onNavigateToCurrency = { currentScreen = Screen.CurrencySettings },
                            onNavigateToBackup = { currentScreen = Screen.Backup },
                            onNavigateToNewQuote = {
                                selectedClient = null
                                selectedProducts.clear()
                                currentScreen = Screen.NewQuote
                            },
                            onNavigateToNewInvoice = {
                                selectedClient = null
                                selectedProducts.clear()
                                currentScreen = Screen.NewInvoice
                            }
                        )
                    }
                    Screen.PdfTemplates -> {
                        PdfTemplateScreen(
                            onBack = { currentScreen = Screen.Dashboard },
                            templateViewModel = templateViewModel,
                            isDarkTheme = isDarkTheme
                        )
                    }
                    Screen.CurrencySettings -> {
                        CurrencySettingsScreen(
                            onBack = { currentScreen = Screen.Dashboard },
                            currencyViewModel = currencyViewModel,
                            isDarkTheme = isDarkTheme
                        )
                    }
                    Screen.Backup -> {
                        BackupScreen(
                            onBack = { currentScreen = Screen.Dashboard },
                            backupViewModel = backupViewModel,
                            isDarkTheme = isDarkTheme
                        )
                    }
                    Screen.NewQuote, Screen.NewInvoice -> {
                        val isInvoice = screen == Screen.NewInvoice
                        NewQuoteScreen(
                            onBack = { currentScreen = Screen.Dashboard },
                            isInvoice = isInvoice,
                            clientViewModel = clientViewModel,
                            productViewModel = productViewModel,
                            folioViewModel = folioViewModel,
                            currencyViewModel = currencyViewModel,
                            selectedClient = selectedClient,
                            onSelectClientClick = { currentScreen = Screen.SelectClientForDoc },
                            selectedProducts = selectedProducts,
                            onAddProductClick = { currentScreen = Screen.SelectProductForDoc },
                            onRemoveProduct = { product ->
                                selectedProducts.removeAll { it.first.id == product.id }
                            },
                            onDocEmitted = {
                                // Aquí se podría navegar a una pantalla de éxito o al PDF
                                currentScreen = Screen.Dashboard
                            },
                            isDarkTheme = isDarkTheme
                        )
                    }
                    Screen.SelectClientForDoc -> {
                        ClientDirectoryScreen(
                            onBack = { currentScreen = Screen.NewQuote },
                            onNavigateToDashboard = { currentScreen = Screen.Dashboard },
                            onNavigateToProducts = { currentScreen = Screen.Products },
                            onNavigateToHistory = { /* Implementar cuando exista */ },
                            onNavigateToSettings = { currentScreen = Screen.Dashboard },
                            onClientSelected = { client ->
                                selectedClient = client
                                currentScreen = Screen.NewQuote
                            },
                            isDarkTheme = isDarkTheme
                        )
                    }
                    Screen.SelectProductForDoc -> {
                        ProductCatalogScreen(
                            viewModel = productViewModel,
                            onBack = { currentScreen = Screen.NewQuote },
                            onNavigateToDashboard = { currentScreen = Screen.Dashboard },
                            onNavigateToClients = { currentScreen = Screen.Clients },
                            onNavigateToHistory = { /* Implementar */ },
                            onNavigateToSettings = { currentScreen = Screen.Dashboard },
                            onNavigateToAddProduct = { currentScreen = Screen.AddProduct },
                            onProductSelected = { product ->
                                val existingIndex = selectedProducts.indexOfFirst { it.first.id == product.id }
                                if (existingIndex != -1) {
                                    val currentQty = selectedProducts[existingIndex].second
                                    selectedProducts[existingIndex] = product to (currentQty + 1)
                                } else {
                                    selectedProducts.add(product to 1)
                                }
                                currentScreen = Screen.NewQuote
                            },
                            isDarkTheme = isDarkTheme
                        )
                    }
                    Screen.Clients -> {
                        ClientDirectoryScreen(
                            onBack = { currentScreen = Screen.Dashboard },
                            onNavigateToDashboard = { currentScreen = Screen.Dashboard },
                            onNavigateToProducts = { currentScreen = Screen.Products },
                            onNavigateToHistory = { /* Implementar cuando exista */ },
                            onNavigateToSettings = { currentScreen = Screen.Dashboard },
                            isDarkTheme = isDarkTheme
                        )
                    }
                    Screen.Folios -> {
                        FoliosScreen(
                            onBack = { currentScreen = Screen.Dashboard },
                            folioViewModel = folioViewModel,
                            isDarkTheme = isDarkTheme
                        )
                    }
                    Screen.Products -> {
                        ProductCatalogScreen(
                            viewModel = productViewModel,
                            onBack = { currentScreen = Screen.Dashboard },
                            onNavigateToDashboard = { currentScreen = Screen.Dashboard },
                            onNavigateToClients = { currentScreen = Screen.Clients },
                            onNavigateToHistory = { /* Implementar */ },
                            onNavigateToSettings = { currentScreen = Screen.Dashboard },
                            onNavigateToAddProduct = { currentScreen = Screen.AddProduct },
                            isDarkTheme = isDarkTheme
                        )
                    }
                    Screen.AddProduct -> {
                        AddProductScreen(
                            viewModel = productViewModel,
                            onBack = { currentScreen = Screen.Products },
                            isDarkTheme = isDarkTheme
                        )
                    }
                }
            }
        }
    }
}

sealed class Screen {
    object Splash : Screen()
    object Dashboard : Screen()
    object Clients : Screen()
    object Folios : Screen()
    object PdfTemplates : Screen()
    object CurrencySettings : Screen()
    object Backup : Screen()
    object Products : Screen()
    object AddProduct : Screen()
    object NewQuote : Screen()
    object NewInvoice : Screen()
    object SelectClientForDoc : Screen()
    object SelectProductForDoc : Screen()
}
