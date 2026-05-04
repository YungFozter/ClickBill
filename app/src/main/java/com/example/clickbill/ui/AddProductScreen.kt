package com.example.clickbill.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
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
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.clickbill.R
import com.example.clickbill.ui.theme.ClickBillTheme
import com.example.clickbill.viewmodel.ProductViewModel

@Composable
fun AddProductScreen(
    viewModel: ProductViewModel,
    onBack: () -> Unit,
    isDarkTheme: Boolean = true
) {
    AddProductContent(
        viewModel = viewModel,
        onBack = onBack,
        isDarkTheme = isDarkTheme,
        onSave = { name, sku, category, price, cost, taxRate, stock, minStock, description, unitOfMeasure ->
            viewModel.addProduct(
                name = name,
                sku = sku,
                category = category,
                price = price,
                cost = cost,
                taxRate = taxRate,
                stock = stock,
                minStock = minStock,
                description = description,
                unitOfMeasure = unitOfMeasure
            )
            onBack()
        }
    )
}

@Composable
fun AddProductContent(
    viewModel: ProductViewModel,
    onBack: () -> Unit,
    isDarkTheme: Boolean = true,
    onSave: (name: String, sku: String?, category: String, price: Double, cost: Double, taxRate: Double, stock: Int, minStock: Int, description: String, unitOfMeasure: String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var sku by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("General") }
    var price by remember { mutableStateOf("") }
    var cost by remember { mutableStateOf("") }
    var tax by remember { mutableStateOf("16") }
    var stock by remember { mutableStateOf("") }
    var minStock by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var uom by remember { mutableStateOf("Unidad") }
    
    // Estados de error de validación
    var nameError by remember { mutableStateOf<String?>(null) }
    var priceError by remember { mutableStateOf<String?>(null) }
    var costError by remember { mutableStateOf<String?>(null) }
    var stockError by remember { mutableStateOf<String?>(null) }
    var minStockError by remember { mutableStateOf<String?>(null) }
    var skuError by remember { mutableStateOf<String?>(null) }
    var taxError by remember { mutableStateOf<String?>(null) }

    var isInventoryExpanded by remember { mutableStateOf(false) }

    // Función de validación completa
    fun validateForm(): Boolean {
        // Validar nombre
        nameError = when {
            name.isBlank() -> "El nombre es obligatorio"
            name.length < 3 -> "El nombre debe tener al menos 3 caracteres"
            else -> null
        }

        // Validar precio
        priceError = when {
            price.isBlank() -> "El precio es obligatorio"
            price.toDoubleOrNull() == null -> "Precio inválido"
            price.toDoubleOrNull()?.let { it <= 0 } == true -> "El precio debe ser mayor a 0"
            price.toDoubleOrNull()?.let { it > 999999 } == true -> "Precio demasiado alto"
            else -> null
        }

        // Validar costo
        costError = when {
            cost.isNotBlank() && cost.toDoubleOrNull() == null -> "Costo inválido"
            cost.toDoubleOrNull()?.let { it < 0 } == true -> "El costo no puede ser negativo"
            else -> null
        }

        // Validar stock
        stockError = when {
            stock.isNotBlank() && stock.toIntOrNull() == null -> "Stock inválido"
            stock.toIntOrNull()?.let { it < 0 } == true -> "El stock no puede ser negativo"
            else -> null
        }

        // Validar stock mínimo
        minStockError = when {
            minStock.isNotBlank() && minStock.toIntOrNull() == null -> "Stock mínimo inválido"
            minStock.toIntOrNull()?.let { it < 0 } == true -> "El stock mínimo no puede ser negativo"
            else -> null
        }

        // Validar SKU (debe ser único si se ingresa)
        skuError = if (sku.isNotBlank() && !viewModel.isSKUUnique(sku)) {
            "Este SKU ya existe en el catálogo"
        } else {
            null
        }

        // Validar impuesto
        taxError = when {
            tax.toDoubleOrNull() == null -> "Impuesto inválido"
            tax.toDoubleOrNull()?.let { it < 0 || it > 100 } == true -> "El impuesto debe estar entre 0 y 100%"
            else -> null
        }

        return nameError == null && priceError == null && costError == null &&
                stockError == null && minStockError == null && skuError == null && taxError == null
    }

    val auroraDeep = Color(0xFF003178)
    val auroraDark = Color(0xFF1A1C1C)
    val cianTech = Color(0xFF4DD0E1)

    val auroraBrush = if (isDarkTheme) {
        Brush.radialGradient(
            0.0f to auroraDeep,
            1.0f to auroraDark,
            center = Offset(0f, 0f), 
            radius = 1500f
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(Color(0xFFB2EBF2), Color(0xFFF5F5F5))
        )
    }

    val textColor = if (isDarkTheme) Color.White else Color.Black
    val cardColor = if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color.White
    val borderColor = if (isDarkTheme) Color.White.copy(alpha = 0.1f) else Color.Black.copy(alpha = 0.05f)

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
            Canvas(modifier = Modifier.fillMaxSize()) {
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
                border = BorderStroke(0.5.dp, if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color.Black.copy(alpha = 0.05f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp)
                        .padding(top = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            null,
                            tint = if (isDarkTheme) cianTech else Color(0xFF00838F)
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            "ADD PRODUCT",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 2.sp
                            ),
                            color = if (isDarkTheme) cianTech else Color.Black
                        )
                        Box(
                            modifier = Modifier
                                .width(40.dp)
                                .height(2.dp)
                                .background(cianTech)
                                .padding(top = 4.dp)
                        )
                    }
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                item { Spacer(modifier = Modifier.height(24.dp)) }

                // Image Selection (Placeholder)
                item {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(160.dp),
                        shape = RoundedCornerShape(24.dp),
                        color = cardColor,
                        border = BorderStroke(1.dp, borderColor)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(
                                    Icons.Default.AddAPhoto, 
                                    null, 
                                    tint = cianTech.copy(alpha = 0.5f),
                                    modifier = Modifier.size(48.dp)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    "ADD PRODUCT IMAGE",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isDarkTheme) Color.White.copy(alpha = 0.4f) else Color.Gray,
                                    letterSpacing = 1.sp
                                )
                            }
                        }
                    }
                }

                // Name Field
                item {
                    VaultTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = "PRODUCT NAME",
                        placeholder = "e.g. Wireless Mouse G502",
                        isDarkTheme = isDarkTheme,
                        error = nameError
                    )
                }

                // SKU Field
                item {
                    VaultTextField(
                        value = sku,
                        onValueChange = { sku = it },
                        label = "SKU / BARCODE",
                        placeholder = "Scan or type SKU",
                        isDarkTheme = isDarkTheme,
                        trailingIcon = {
                            Icon(Icons.Default.QrCodeScanner, null, tint = cianTech)
                        },
                        error = skuError
                    )
                }

                // Price and Cost Row
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        VaultTextField(
                            value = price,
                            onValueChange = { price = it },
                            label = "UNIT PRICE",
                            placeholder = "$ 0.00",
                            modifier = Modifier.weight(1f),
                            keyboardType = KeyboardType.Decimal,
                            isDarkTheme = isDarkTheme,
                            error = priceError
                        )
                        VaultTextField(
                            value = cost,
                            onValueChange = { cost = it },
                            label = "UNIT COST",
                            placeholder = "$ 0.00",
                            modifier = Modifier.weight(1f),
                            keyboardType = KeyboardType.Decimal,
                            isDarkTheme = isDarkTheme,
                            error = costError
                        )
                    }
                }

                // Warning: Cost > Price
                item {
                    if (cost.isNotEmpty() && price.isNotEmpty()) {
                        val costVal = cost.toDoubleOrNull() ?: 0.0
                        val priceVal = price.toDoubleOrNull() ?: 0.0
                        if (costVal > priceVal) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0xFFFFCDD2), // rojo claro
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(Icons.Default.WarningAmber, null, tint = Color(0xFFD32F2F))
                                    Text(
                                        "⚠ Costo > Precio: Pérdida garantizada",
                                        color = Color(0xFFD32F2F),
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                }
                            }
                        }
                    }
                }

                // Inventory Toggle
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        color = cardColor,
                        border = BorderStroke(1.dp, borderColor),
                        onClick = { isInventoryExpanded = !isInventoryExpanded }
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Inventory, null, tint = cianTech)
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        "INVENTORY SETTINGS",
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = textColor
                                    )
                                }
                                Icon(
                                    if (isInventoryExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    null,
                                    tint = Color.Gray
                                )
                            }
                            
                            AnimatedVisibility(visible = isInventoryExpanded) {
                                Column(modifier = Modifier.padding(top = 16.dp)) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                        VaultTextField(
                                            value = stock,
                                            onValueChange = { stock = it },
                                            label = "STOCK",
                                            placeholder = "0",
                                            modifier = Modifier.weight(1f),
                                            keyboardType = KeyboardType.Number,
                                            isDarkTheme = isDarkTheme,
                                            error = stockError
                                        )
                                        VaultTextField(
                                            value = minStock,
                                            onValueChange = { minStock = it },
                                            label = "MIN STOCK",
                                            placeholder = "0",
                                            modifier = Modifier.weight(1f),
                                            keyboardType = KeyboardType.Number,
                                            isDarkTheme = isDarkTheme,
                                            error = minStockError
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Category and UOM Row
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        VaultTextField(
                            value = category,
                            onValueChange = { category = it },
                            label = "CATEGORY",
                            placeholder = "General",
                            modifier = Modifier.weight(1f),
                            isDarkTheme = isDarkTheme
                        )
                        VaultTextField(
                            value = tax,
                            onValueChange = { if (it.isEmpty() || it.toDoubleOrNull() != null) tax = it },
                            label = "TAX RATE (%)",
                            placeholder = "16",
                            modifier = Modifier.weight(1f),
                            keyboardType = KeyboardType.Decimal,
                            isDarkTheme = isDarkTheme,
                            error = taxError
                        )
                    }
                }

                // UOM separated
                item {
                    VaultTextField(
                        value = uom,
                        onValueChange = { uom = it },
                        label = "UNIT OF MEASURE",
                        placeholder = "Unidad",
                        isDarkTheme = isDarkTheme
                    )
                }

                // Description
                item {
                    VaultTextField(
                        value = desc,
                        onValueChange = { desc = it },
                        label = "DESCRIPTION",
                        placeholder = "Add product details...",
                        isDarkTheme = isDarkTheme,
                        singleLine = false,
                        modifier = Modifier.height(120.dp)
                    )
                }

                item { Spacer(modifier = Modifier.height(120.dp)) }
            }
        }

        // Save Button (Fixed at bottom)
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            Button(
                onClick = {
                    if (validateForm()) {
                        onSave(
                            name,
                            sku.ifEmpty { null },
                            category,
                            price.toDoubleOrNull() ?: 0.0,
                            cost.toDoubleOrNull() ?: 0.0,
                            (tax.toDoubleOrNull() ?: 16.0) / 100.0,
                            stock.toIntOrNull() ?: 0,
                            minStock.toIntOrNull() ?: 0,
                            desc,
                            uom
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .shadow(24.dp, RoundedCornerShape(24.dp), spotColor = cianTech),
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF0D47A1),
                    contentColor = Color.White
                )
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "SAVE PRODUCT",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Icon(Icons.AutoMirrored.Filled.Send, null, modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}

@Composable
fun VaultTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text,
    isDarkTheme: Boolean = true,
    singleLine: Boolean = true,
    trailingIcon: @Composable (() -> Unit)? = null,
    error: String? = null
) {
    val textColor = if (isDarkTheme) Color.White else Color.Black
    val cianTech = Color(0xFF4DD0E1)
    
    Column(modifier = modifier) {
        Text(
            label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            ),
            color = if (error != null) Color(0xFFFF5252) else if (isDarkTheme) cianTech.copy(alpha = 0.8f) else Color.DarkGray
        )
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(placeholder, color = if (isDarkTheme) Color.White.copy(alpha = 0.3f) else Color.Gray) },
            shape = RoundedCornerShape(16.dp),
            singleLine = singleLine,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            trailingIcon = trailingIcon,
            isError = error != null,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color(0xFFF5F5F5),
                unfocusedContainerColor = if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color(0xFFF5F5F5),
                focusedIndicatorColor = if (error != null) Color(0xFFFF5252) else cianTech,
                unfocusedIndicatorColor = if (error != null) Color(0xFFFF5252) else Color.Transparent,
                focusedTextColor = textColor,
                unfocusedTextColor = textColor,
                errorIndicatorColor = Color(0xFFFF5252)
            )
        )

        // Mostrar error debajo del campo
        if (error != null) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                error,
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFFFF5252),
                fontSize = 11.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddProductPreview() {
    ClickBillTheme {
        // Nota: En preview no se puede instanciar ViewM, esto es solo para referencia visual
        // AddProductContent(
        //     viewModel = TODO(),
        //     onBack = {},
        //     onSave = { _, _, _, _, _, _, _, _, _, _ -> }
        // )
    }
}
