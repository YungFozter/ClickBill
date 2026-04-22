package com.example.clickbill.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.clickbill.R
import com.example.clickbill.viewmodel.CurrencyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurrencySettingsScreen(
    onBack: () -> Unit, 
    currencyViewModel: CurrencyViewModel,
    isDarkTheme: Boolean = true
) {
    val auroraDeep = Color(0xFF003178)
    val auroraDark = Color(0xFF1A1C1C)
    val cianTech = Color(0xFF4DD0E1)

    val auroraBrush = if (isDarkTheme) {
        Brush.radialGradient(
            0.0f to auroraDeep,
            1.0f to auroraDark,
            center = Offset(200f, 300f),
            radius = 1000f
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(Color(0xFFB2EBF2), Color(0xFFF5F5F5))
        )
    }

    var currencySymbol by remember { mutableStateOf(currencyViewModel.currencySymbol) }
    var currencyCode by remember { mutableStateOf(currencyViewModel.currencyCode) }
    var thousandsSeparator by remember { mutableStateOf(currencyViewModel.thousandsSeparator) }
    var defaultTax by remember { mutableStateOf(currencyViewModel.defaultTax.toString()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        "Moneda y Formato", 
                        color = if (isDarkTheme) Color.White else Color.Black, 
                        fontWeight = FontWeight.Bold 
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack, 
                            contentDescription = "Regresar", 
                            tint = if (isDarkTheme) cianTech else Color(0xFF00838F)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        },
        containerColor = if (isDarkTheme) Color.Transparent else Color.White
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(auroraBrush)
                .padding(padding)
        ) {
            // Efecto de brillo aurora
            if (isDarkTheme) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.radialGradient(
                                listOf(cianTech.copy(alpha = 0.05f), Color.Transparent),
                                radius = 1500f
                            )
                        )
                        .blur(80.dp)
                )
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                item { Spacer(modifier = Modifier.height(8.dp)) }

                // Sección: Configuración Regional
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(24.dp))
                            .background(Color.White.copy(alpha = 0.05f))
                            .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(24.dp))
                            .padding(20.dp)
                    ) {
                        Text(
                            "Símbolo y Código",
                            color = Color(0xFF4DD0E1),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            Box(modifier = Modifier.weight(1f)) {
                                CurrencyTextField(
                                    value = currencySymbol,
                                    onValueChange = { currencySymbol = it },
                                    label = "Símbolo",
                                    placeholder = "$"
                                )
                            }
                            Box(modifier = Modifier.weight(1.5f)) {
                                CurrencyTextField(
                                    value = currencyCode,
                                    onValueChange = { currencyCode = it },
                                    label = "Código ISO",
                                    placeholder = "USD / MXN / COP"
                                )
                            }
                        }
                    }
                }

                // Sección: Formato Numérico
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(24.dp))
                            .background(Color.White.copy(alpha = 0.05f))
                            .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(24.dp))
                            .padding(20.dp)
                    ) {
                        Text(
                            "Formato Numérico",
                            color = Color(0xFF4DD0E1),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(20.dp))

                        Text("Separador de Miles", color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            SeparatorChip(label = "Coma (,)", isSelected = thousandsSeparator == ",", onClick = { thousandsSeparator = "," })
                            SeparatorChip(label = "Punto (.)", isSelected = thousandsSeparator == ".", onClick = { thousandsSeparator = "." })
                        }
                    }
                }

                // Sección: Impuestos por Defecto
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(24.dp))
                            .background(Color.White.copy(alpha = 0.05f))
                            .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(24.dp))
                            .padding(20.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "Impuesto Predeterminado",
                                color = Color(0xFF4DD0E1),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.weight(1f))
                            Icon(Icons.Default.Info, null, tint = Color.White.copy(alpha = 0.3f), modifier = Modifier.size(16.dp))
                        }
                        Spacer(modifier = Modifier.height(16.dp))

                        CurrencyTextField(
                            value = defaultTax,
                            onValueChange = { if (it.all { char -> char.isDigit() || char == '.' }) defaultTax = it },
                            label = "Porcentaje (%)",
                            placeholder = "19.0"
                        )
                        Text(
                            "Este valor se aplicará automáticamente a nuevos productos y documentos.",
                            color = Color.White.copy(alpha = 0.4f),
                            fontSize = 11.sp,
                            lineHeight = 14.sp,
                            modifier = Modifier.padding(top = 8.dp, start = 4.dp)
                        )
                    }
                }

                item {
                    Button(
                        onClick = {
                            val taxValue = defaultTax.toFloatOrNull() ?: 0f
                            currencyViewModel.updateCurrencyConfig(
                                currencySymbol,
                                currencyCode,
                                thousandsSeparator,
                                taxValue
                            )
                            onBack()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4DD0E1))
                    ) {
                        Text("Guardar Preferencias", color = Color(0xFF003178), fontWeight = FontWeight.Bold)
                    }
                }

                item { Spacer(modifier = Modifier.height(32.dp)) }
            }
        }
    }
}

@Composable
fun SeparatorChip(label: String, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) Color(0xFF4DD0E1).copy(alpha = 0.2f) else Color.White.copy(alpha = 0.05f))
            .border(
                1.dp,
                if (isSelected) Color(0xFF4DD0E1) else Color.White.copy(alpha = 0.1f),
                RoundedCornerShape(12.dp)
            )
            .clickable { onClick() }
            .padding(vertical = 10.dp, horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(label, color = if (isSelected) Color(0xFF4DD0E1) else Color.White, fontSize = 14.sp)
    }
}

@Composable
fun CurrencyTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String
) {
    Column {
        Text(label, color = Color.Gray, fontSize = 12.sp, modifier = Modifier.padding(start = 4.dp, bottom = 4.dp))
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, color = Color.White.copy(alpha = 0.3f), fontSize = 14.sp) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White.copy(alpha = 0.05f),
                unfocusedContainerColor = Color.White.copy(alpha = 0.05f),
                focusedIndicatorColor = Color(0xFF4DD0E1),
                unfocusedIndicatorColor = Color.Transparent,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            shape = RoundedCornerShape(12.dp)
        )
    }
}
