package com.example.clickbill.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.sp
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.clickbill.data.model.Client
import com.example.clickbill.data.model.Product
import com.example.clickbill.viewmodel.ClientViewModel
import com.example.clickbill.viewmodel.ProductViewModel
import java.text.NumberFormat
import java.util.Locale

import com.example.clickbill.viewmodel.FolioViewModel
import com.example.clickbill.viewmodel.CurrencyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewQuoteScreen(
    onBack: () -> Unit = {},
    isInvoice: Boolean = false,
    clientViewModel: ClientViewModel,
    productViewModel: ProductViewModel,
    folioViewModel: FolioViewModel,
    currencyViewModel: CurrencyViewModel,
    selectedClient: Client? = null,
    onSelectClientClick: () -> Unit = {},
    selectedProducts: SnapshotStateList<Pair<Product, Int>>,
    onAddProductClick: () -> Unit = {},
    onRemoveProduct: (Product) -> Unit = {},
    onDocEmitted: () -> Unit = {},
    isDarkTheme: Boolean = true
) {
    val subtotal = selectedProducts.sumOf { (product, qty) -> product.unitPriceCents * qty }
    val taxRate = currencyViewModel.defaultTax / 100.0
    val taxAmount = (subtotal * taxRate).toLong()
    val total = subtotal + taxAmount

    val currencySymbol = currencyViewModel.currencySymbol
    val separator = currencyViewModel.thousandsSeparator

    fun formatCurrency(cents: Long): String {
        val amount = cents / 100.0
        val parts = String.format(Locale.US, "%.2f", amount).split(".")
        val integerPart = parts[0].reversed().chunked(3).joinToString(separator).reversed()
        val decimalPart = parts[1]
        val decimalSeparator = if (separator == ",") "." else ","
        
        return "$currencySymbol$integerPart$decimalSeparator$decimalPart"
    }

    val title = if (isInvoice) "Nueva factura" else "Nueva cotización"
    val primaryAction = if (isInvoice) "Emitir factura" else "Enviar cotización"
    val currentFolio = folioViewModel.getFormattedFolio(isInvoice)
    val hasRangeAlert = if (isInvoice) folioViewModel.invRangeAlert else folioViewModel.quoRangeAlert

    // Color definitions
    val auroraDeep = Color(0xFF003178)
    val auroraDark = Color(0xFF1A1C1C)
    val cianTech = Color(0xFF4DD0E1)

    val mainGradient = if (isDarkTheme) {
        Brush.radialGradient(
            0.0f to auroraDeep,
            1.0f to auroraDark,
            center = Offset(200f, 300f),
            radius = 1000f
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(Color(0xFFE0F7FA), Color.White)
        )
    }

    val textColor = if (isDarkTheme) Color.White else Color(0xFF1A1C1C)
    val accentColor = if (isDarkTheme) cianTech else Color(0xFF00ACC1)
    val cardColor = if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color.White
    val borderColor = if (isDarkTheme) Color.White.copy(alpha = 0.1f) else Color(0xFFE0E0E0)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title, color = textColor, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atras", tint = accentColor)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        },
        containerColor = Color.Transparent
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(mainGradient)
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = cardColor,
                    border = androidx.compose.foundation.BorderStroke(1.dp, borderColor)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Cliente", style = MaterialTheme.typography.labelLarge, color = accentColor)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                if (hasRangeAlert) {
                                    Icon(
                                        Icons.Default.Warning,
                                        contentDescription = "Alerta de Rango",
                                        tint = Color(0xFFFFC107),
                                        modifier = Modifier.size(16.dp).padding(end = 4.dp)
                                    )
                                }
                                Text(
                                    "Folio: $currentFolio",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (hasRangeAlert) Color(0xFFFFC107) else accentColor,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Person, contentDescription = null, tint = textColor.copy(alpha = 0.6f))
                                Text(
                                    text = selectedClient?.name ?: "Sin cliente seleccionado",
                                    modifier = Modifier.padding(start = 8.dp),
                                    fontWeight = FontWeight.Medium,
                                    color = textColor
                                )
                            }
                            Button(
                                onClick = onSelectClientClick,
                                colors = ButtonDefaults.buttonColors(containerColor = accentColor.copy(alpha = 0.1f)),
                                border = androidx.compose.foundation.BorderStroke(1.dp, accentColor.copy(alpha = 0.3f))
                            ) {
                                Text("Seleccionar", color = accentColor)
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Productos", style = MaterialTheme.typography.titleMedium, color = textColor)
                    Button(
                        onClick = onAddProductClick,
                        colors = ButtonDefaults.buttonColors(containerColor = accentColor)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null, tint = Color.White)
                        Text("Agregar", modifier = Modifier.padding(start = 6.dp), color = Color.White)
                    }
                }

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (selectedProducts.isEmpty()) {
                        item {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(20.dp),
                                color = cardColor,
                                border = androidx.compose.foundation.BorderStroke(1.dp, borderColor)
                            ) {
                                Text(
                                    text = "Aun no hay productos seleccionados.",
                                    modifier = Modifier.padding(16.dp),
                                    color = textColor.copy(alpha = 0.6f)
                                )
                            }
                        }
                    } else {
                        items(selectedProducts, key = { (product, _) -> product.id }) { (product, qty) ->
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(20.dp),
                                color = cardColor,
                                border = androidx.compose.foundation.BorderStroke(1.dp, borderColor)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(product.name, fontWeight = FontWeight.SemiBold, color = textColor)
                                        Text("Cantidad: $qty", color = textColor.copy(alpha = 0.6f), style = MaterialTheme.typography.bodySmall)
                                        Text("Precio: ${formatCurrency(product.unitPriceCents)}", color = accentColor, style = MaterialTheme.typography.bodySmall)
                                    }
                                    IconButton(onClick = { onRemoveProduct(product) }) {
                                        Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = Color.Red.copy(alpha = 0.6f))
                                    }
                                }
                            }
                        }
                    }
                }

                HorizontalDivider(color = borderColor)

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Subtotal", style = MaterialTheme.typography.bodyMedium, color = textColor.copy(alpha = 0.7f))
                        Text(formatCurrency(subtotal), style = MaterialTheme.typography.bodyMedium, color = textColor)
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Impuesto (${currencyViewModel.defaultTax}%)", style = MaterialTheme.typography.bodyMedium, color = textColor.copy(alpha = 0.7f))
                        Text(formatCurrency(taxAmount), style = MaterialTheme.typography.bodyMedium, color = textColor)
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Total", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = textColor)
                        Text(
                            text = formatCurrency(total),
                            style = MaterialTheme.typography.titleLarge,
                            color = accentColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Button(
                    onClick = {
                        folioViewModel.incrementFolio(isInvoice)
                        onDocEmitted()
                    },
                    modifier = Modifier.fillMaxWidth()
                        .height(56.dp),
                    enabled = selectedClient != null && selectedProducts.isNotEmpty(),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = accentColor)
                ) {
                    Text(primaryAction, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }
        }
    }
}
