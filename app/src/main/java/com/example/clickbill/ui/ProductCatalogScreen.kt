package com.example.clickbill.ui

import androidx.compose.animation.core.animateFloat
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.clickbill.R
import com.example.clickbill.data.model.Product
import com.example.clickbill.ui.theme.ClickBillTheme
import com.example.clickbill.viewmodel.ProductViewModel
import java.util.Locale

@Composable
fun ProductCatalogScreen(
    viewModel: ProductViewModel,
    onBack: () -> Unit = {},
    onNavigateToDashboard: () -> Unit = {},
    onNavigateToClients: () -> Unit = {},
    onNavigateToHistory: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {},
    onNavigateToAddProduct: () -> Unit = {},
    onProductSelected: ((Product) -> Unit)? = null,
    isDarkTheme: Boolean = true
) {
    val products by viewModel.products.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    
    ProductCatalogContent(
        products = products,
        isLoading = isLoading,
        onBack = onBack,
        onNavigateToDashboard = onNavigateToDashboard,
        onNavigateToClients = onNavigateToClients,
        onNavigateToHistory = onNavigateToHistory,
        onNavigateToSettings = onNavigateToSettings,
        onNavigateToAddProduct = onNavigateToAddProduct,
        onDeleteProduct = { viewModel.deleteProduct(it) },
        onProductSelected = onProductSelected,
        isDarkTheme = isDarkTheme
    )
}

@Composable
fun ProductCatalogContent(
    products: List<Product>,
    isLoading: Boolean = false,
    onBack: () -> Unit,
    onNavigateToDashboard: () -> Unit,
    onNavigateToClients: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToAddProduct: () -> Unit,
    onDeleteProduct: (Product) -> Unit,
    onProductSelected: ((Product) -> Unit)? = null,
    isDarkTheme: Boolean = true
) {
    var searchQuery by remember { mutableStateOf("") }
    
    val auroraDeep = Color(0xFF003178)
    val auroraDark = Color(0xFF1A1C1C)
    val cianTech = Color(0xFF4DD0E1)

    val auroraBrush = if (isDarkTheme) {
        Brush.radialGradient(
            0.0f to auroraDeep,
            1.0f to auroraDark,
            center = Offset(1000f, 0f), 
            radius = 1200f
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(Color(0xFFB2EBF2), Color(0xFFF5F5F5))
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(if (isDarkTheme) auroraDark else Color.White)
    ) {
        // Aurora Gradient Layer
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(auroraBrush)
        )
        
        // Hero Pattern (dots)
        if (isDarkTheme) {
            androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
                val step = 32.dp.toPx()
                for (x in 0..size.width.toInt() step step.toInt()) {
                    for (y in 0..size.height.toInt() step step.toInt()) {
                        drawCircle(cianTech.copy(alpha = 0.05f), radius = 1f, center = Offset(x.toFloat(), y.toFloat()))
                    }
                }
            }
        }

        Column(modifier = Modifier.fillMaxSize()) {
            // Header Vault.K Style
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(96.dp),
                color = if (isDarkTheme) auroraDark.copy(alpha = 0.85f) else Color.White.copy(alpha = 0.9f),
                border = androidx.compose.foundation.BorderStroke(0.5.dp, if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color.Black.copy(alpha = 0.05f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp)
                        .padding(top = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier.size(40.dp)
                        ) {
                            Icon(
                                Icons.Default.Menu,
                                null,
                                tint = if (isDarkTheme) cianTech else Color(0xFF00838F)
                            )
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            "PRODUCTS",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 2.sp
                            ),
                            color = if (isDarkTheme) cianTech else Color.Black
                        )
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Search, null, tint = if (isDarkTheme) cianTech else Color(0xFF00838F))
                    }
                }
            }

            Box(modifier = Modifier.weight(1f)) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item { Spacer(modifier = Modifier.height(24.dp)) }
                    
                    // Search Input
                    item {
                        TextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(
                                    1.dp, 
                                    if (isDarkTheme) Color.White.copy(alpha = 0.1f) else Color.Black.copy(alpha = 0.05f), 
                                    RoundedCornerShape(16.dp)
                                ),
                            placeholder = { 
                                Text(
                                    "Buscar productos...", 
                                    color = if (isDarkTheme) Color.White.copy(alpha = 0.3f) else Color.Black.copy(alpha = 0.3f), 
                                    fontSize = 14.sp
                                ) 
                            },
                            leadingIcon = { Icon(Icons.Default.Search, null, tint = if (isDarkTheme) cianTech.copy(alpha = 0.6f) else Color(0xFF00838F)) },
                            shape = RoundedCornerShape(16.dp),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color.White,
                                unfocusedContainerColor = if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color.White,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                                focusedTextColor = if (isDarkTheme) Color.White else Color.Black,
                                unfocusedTextColor = if (isDarkTheme) Color.White else Color.Black
                            )
                        )
                    }

                    if (isLoading) {
                        item { LoadingStateIndicator(isDarkTheme = isDarkTheme) }
                        items(5) { ShimmerProductCard(isDarkTheme = isDarkTheme) }
                    } else {
                        val filteredProducts = products.filter {
                            it.name.contains(searchQuery, ignoreCase = true) || 
                            (it.sku?.contains(searchQuery, ignoreCase = true) ?: false)
                        }

                        if (filteredProducts.isEmpty()) {
                            item {
                                Box(modifier = Modifier.fillMaxWidth().padding(top = 40.dp), contentAlignment = Alignment.Center) {
                                    Text("No se encontraron productos", color = if (isDarkTheme) Color.White.copy(alpha = 0.5f) else Color.Gray)
                                }
                            }
                        } else {
                            items(filteredProducts, key = { it.id }) { product ->
                                ProductItemCard(
                                    product = product, 
                                    onDelete = { onDeleteProduct(product) }, 
                                    onSelect = { onProductSelected?.invoke(product) },
                                    isDarkTheme = isDarkTheme
                                )
                            }
                        }
                    }
                    
                    item { Spacer(modifier = Modifier.height(140.dp)) }
                }

                // Add Button
                FloatingActionButton(
                    onClick = onNavigateToAddProduct,
                    containerColor = Color(0xFF0D47A1),
                    contentColor = Color.White,
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(bottom = 32.dp, end = 24.dp)
                        .size(64.dp)
                        .shadow(20.dp, RoundedCornerShape(24.dp), spotColor = Color(0xFF0D47A1))
                ) {
                    Icon(Icons.Default.Add, null, modifier = Modifier.size(32.dp))
                }
            }

            // Bottom Nav Bar
            BottomNavigationBar(
                currentScreen = "Products", 
                onHomeClick = onNavigateToDashboard,
                onClientsClick = onNavigateToClients,
                onProductsClick = {},
                onHistoryClick = onNavigateToHistory,
                onSettingsClick = onNavigateToSettings
            )
        }
    }
}

@Composable
fun ProductItemCard(
    product: Product, 
    onDelete: () -> Unit, 
    onSelect: () -> Unit,
    isDarkTheme: Boolean = true
) {
    val formattedPrice = remember<String>(product.unitPriceCents) {
        "$%.2f".format(java.util.Locale.US, product.unitPriceCents / 100.0)
    }
    
    val textColor = if (isDarkTheme) Color.White else Color.Black
    val accentColor = if (isDarkTheme) Color(0xFF4DD0E1) else Color(0xFF00ACC1)
    val cardColor = if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color.White
    val borderColor = if (isDarkTheme) Color.White.copy(alpha = 0.1f) else Color.Black.copy(alpha = 0.05f)

    Surface(
        onClick = onSelect,
        shape = RoundedCornerShape(24.dp),
        color = cardColor,
        border = androidx.compose.foundation.BorderStroke(1.dp, borderColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(56.dp),
                shape = RoundedCornerShape(16.dp),
                color = accentColor.copy(alpha = 0.1f),
                border = androidx.compose.foundation.BorderStroke(1.dp, accentColor.copy(alpha = 0.2f))
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Inventory2, null, tint = accentColor, modifier = Modifier.size(28.dp))
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(product.name, color = textColor, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 4.dp)) {
                    Text(
                        product.category.uppercase(),
                        color = accentColor,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.sp
                    )
                    if (!product.sku.isNullOrEmpty()) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "• ${product.sku}", 
                            color = if (isDarkTheme) Color.White.copy(alpha = 0.4f) else Color.Gray, 
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
                Text(
                    "Stock: ${product.stock} ${product.unitOfMeasure}", 
                    color = if (product.stock <= product.minStock) Color.Red.copy(alpha = 0.7f) else if (isDarkTheme) Color.White.copy(alpha = 0.5f) else Color.Gray,
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(formattedPrice, color = textColor, fontWeight = FontWeight.Black, fontSize = 18.sp)
                IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Default.DeleteOutline, null, tint = Color.Red.copy(alpha = 0.6f), modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}

@Composable
fun ShimmerProductCard(isDarkTheme: Boolean) {
    val transition = androidx.compose.animation.core.rememberInfiniteTransition(label = "shimmer")
    val shimmerAlpha by transition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.8f,
        animationSpec = androidx.compose.animation.core.infiniteRepeatable(
            animation = androidx.compose.animation.core.tween(1500, easing = androidx.compose.animation.core.LinearEasing),
            repeatMode = androidx.compose.animation.core.RepeatMode.Reverse
        ),
        label = "shimmerAlpha"
    )

    val shimmerColor = if (isDarkTheme) Color.White.copy(alpha = shimmerAlpha * 0.15f) else Color.Black.copy(alpha = shimmerAlpha * 0.08f)

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        shape = RoundedCornerShape(24.dp),
        color = if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, if (isDarkTheme) Color.White.copy(alpha = 0.1f) else Color.Black.copy(alpha = 0.05f))
    ) {
        Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(56.dp).background(shimmerColor, RoundedCornerShape(16.dp)))
            Spacer(modifier = Modifier.width(16.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.weight(1f)) {
                Box(modifier = Modifier.width(140.dp).height(16.dp).background(shimmerColor, RoundedCornerShape(8.dp)))
                Box(modifier = Modifier.width(80.dp).height(12.dp).background(shimmerColor, RoundedCornerShape(6.dp)))
            }
            Box(modifier = Modifier.width(60.dp).height(20.dp).background(shimmerColor, RoundedCornerShape(10.dp)))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductCatalogPreview() {
    ClickBillTheme {
        ProductCatalogContent(
            products = listOf(
                Product(1, "Laptop Gamer", "LP-001", "Hardware", 150000L, 120000L, 0.16, 10, 2, "Alta potencia", "Unidad"),
                Product(2, "Mouse Pro", "MS-042", "Accesorios", 2500L, 1000L, 0.16, 50, 5, "Ergonómico", "Unidad"),
                Product(3, "Monitor 4K", "MN-101", "Hardware", 45000L, 350000L, 0.16, 1, 3, "32 pulgadas", "Unidad")
            ),
            onBack = {},
            onNavigateToDashboard = {},
            onNavigateToClients = {},
            onNavigateToHistory = {},
            onNavigateToSettings = {},
            onNavigateToAddProduct = {},
            onDeleteProduct = {}
        )
    }
}
