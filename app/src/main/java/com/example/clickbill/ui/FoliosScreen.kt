package com.example.clickbill.ui

import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.clickbill.R

import com.example.clickbill.viewmodel.FolioViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoliosScreen(
    onBack: () -> Unit, 
    folioViewModel: FolioViewModel,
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

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        stringResource(R.string.folios_title), 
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
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item { Spacer(modifier = Modifier.height(8.dp)) }
                
                item {
                    FolioExpandableCard(
                        title = stringResource(R.string.invoices_card),
                        icon = Icons.Default.Description,
                        isInvoice = true,
                        folioViewModel = folioViewModel
                    )
                }

                item {
                    FolioExpandableCard(
                        title = stringResource(R.string.quotes_card),
                        icon = Icons.Default.RequestQuote,
                        isInvoice = false,
                        folioViewModel = folioViewModel
                    )
                }

                item { Spacer(modifier = Modifier.height(32.dp)) }
            }
        }
    }
}

@Composable
fun FolioExpandableCard(
    title: String,
    icon: ImageVector,
    isInvoice: Boolean,
    folioViewModel: FolioViewModel
) {
    var isExpanded by remember { mutableStateOf(false) }

    // Estados locales para edición fluida antes de guardar (o podemos usar directamente el VM)
    // Para simplificar y mantener la reactividad, usaremos los valores del VM
    val prefix = if (isInvoice) folioViewModel.invPrefix else folioViewModel.quoPrefix
    val currentNumber = if (isInvoice) folioViewModel.invNumber else folioViewModel.quoNumber
    val zeroFill = if (isInvoice) folioViewModel.invZeroFill else folioViewModel.quoZeroFill
    val isLegalActive = if (isInvoice) folioViewModel.invLegalActive else folioViewModel.quoLegalActive
    val hasAlert = if (isInvoice) folioViewModel.invRangeAlert else folioViewModel.quoRangeAlert
    
    val resNumber = if (isInvoice) folioViewModel.invResNumber else folioViewModel.quoResNumber
    val resDate = if (isInvoice) folioViewModel.invResDate else folioViewModel.quoResDate
    val rangeFrom = if (isInvoice) folioViewModel.invRangeFrom else folioViewModel.quoRangeFrom
    val rangeTo = if (isInvoice) folioViewModel.invRangeTo else folioViewModel.quoRangeTo
    val autoReset = if (isInvoice) folioViewModel.invAutoResetAnnual else folioViewModel.quoAutoResetAnnual

    var showResetConfirm by remember { mutableStateOf(false) }

    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            title = { Text(stringResource(R.string.confirm_reset_title)) },
            text = { Text(stringResource(R.string.confirm_reset_message)) },
            confirmButton = {
                TextButton(onClick = {
                    folioViewModel.resetFolio(isInvoice)
                    showResetConfirm = false
                }) {
                    Text(stringResource(R.string.save_button), color = Color(0xFF4DD0E1))
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) {
                    Text(stringResource(R.string.cancel_button), color = Color.Gray)
                }
            },
            containerColor = Color(0xFF1E1E1E),
            titleContentColor = Color.White,
            textContentColor = Color.White.copy(alpha = 0.7f)
        )
    }

    // Función para actualizar en el VM
    val updateVM = { p: String, n: String, z: Int, l: Boolean, rn: String, rd: String, rf: String, rt: String ->
        folioViewModel.updateFolioConfig(
            isInvoice = isInvoice,
            prefixValue = p,
            numberValue = n,
            zeroFillValue = z,
            legalActive = l,
            resNumber = rn,
            resDate = rd,
            rangeFrom = rf,
            rangeTo = rt
        )
    }

    // Generar vista previa
    val previewText = folioViewModel.getFormattedFolio(isInvoice)

    Surface(
        onClick = { isExpanded = !isExpanded },
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(),
        shape = RoundedCornerShape(24.dp),
        color = Color.White.copy(alpha = 0.05f),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(Color(0xFF4DD0E1).copy(alpha = 0.1f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, null, tint = Color(0xFF4DD0E1))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        if (hasAlert) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                Icons.Default.Warning,
                                contentDescription = "Alerta de Rango",
                                tint = Color(0xFFFFC107),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Text(
                        "${stringResource(R.string.preview_label)} $previewText",
                        color = Color(0xFF4DD0E1),
                        style = MaterialTheme.typography.labelSmall
                    )
                }
                Icon(
                    if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    null,
                    tint = Color.Gray
                )
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(modifier = Modifier.padding(top = 20.dp)) {
                    HorizontalDivider(color = Color.White.copy(alpha = 0.1f))
                    Spacer(modifier = Modifier.height(20.dp))

                    // Estilo del Folio
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        FolioTextField(
                            value = prefix,
                            label = stringResource(R.string.prefix_label),
                            onValueChange = { updateVM(it, currentNumber, zeroFill, isLegalActive, resNumber, resDate, rangeFrom, rangeTo) },
                            modifier = Modifier.weight(1f)
                        )
                        FolioTextField(
                            value = currentNumber,
                            label = stringResource(R.string.start_number_label),
                            onValueChange = { if (it.all { char -> char.isDigit() }) { updateVM(prefix, it, zeroFill, isLegalActive, resNumber, resDate, rangeFrom, rangeTo) } },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text(stringResource(R.string.zero_fill_label), color = Color.Gray, style = MaterialTheme.typography.labelMedium)
                    Slider(
                        value = zeroFill.toFloat(),
                        onValueChange = { updateVM(prefix, currentNumber, it.toInt(), isLegalActive, resNumber, resDate, rangeFrom, rangeTo) },
                        valueRange = 1f..10f,
                        steps = 8,
                        colors = SliderDefaults.colors(
                            thumbColor = Color(0xFF4DD0E1),
                            activeTrackColor = Color(0xFF4DD0E1),
                            inactiveTrackColor = Color.White.copy(alpha = 0.1f)
                        )
                    )
                    Text("$zeroFill dígitos", color = Color.White.copy(alpha = 0.6f), style = MaterialTheme.typography.labelSmall)

                    Spacer(modifier = Modifier.height(24.dp))

                    // Resolución Legal
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(stringResource(R.string.legal_resolution_switch), color = Color.White, modifier = Modifier.weight(1f))
                        Switch(
                            checked = isLegalActive,
                            onCheckedChange = { updateVM(prefix, currentNumber, zeroFill, it, resNumber, resDate, rangeFrom, rangeTo) },
                            colors = SwitchDefaults.colors(checkedThumbColor = Color(0xFF4DD0E1))
                        )
                    }

                    if (isLegalActive) {
                        Spacer(modifier = Modifier.height(16.dp))
                        if (hasAlert) {
                            Surface(
                                color = Color(0xFFFFC107).copy(alpha = 0.1f),
                                shape = RoundedCornerShape(12.dp),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFFC107).copy(alpha = 0.3f)),
                                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Default.Warning, null, tint = Color(0xFFFFC107), modifier = Modifier.size(20.dp))
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        stringResource(R.string.range_alert_90),
                                        color = Color(0xFFFFC107),
                                        fontSize = 12.sp,
                                        lineHeight = 16.sp
                                    )
                                }
                            }
                        }
                        FolioTextField(
                            value = resNumber,
                            label = stringResource(R.string.resolution_number_label),
                            onValueChange = { updateVM(prefix, currentNumber, zeroFill, isLegalActive, it, resDate, rangeFrom, rangeTo) }
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        FolioTextField(
                            value = resDate,
                            label = stringResource(R.string.resolution_date_label),
                            onValueChange = { updateVM(prefix, currentNumber, zeroFill, isLegalActive, resNumber, it, rangeFrom, rangeTo) }
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            FolioTextField(
                                value = rangeFrom,
                                label = stringResource(R.string.range_from_label),
                                onValueChange = { updateVM(prefix, currentNumber, zeroFill, isLegalActive, resNumber, resDate, it, rangeTo) },
                                modifier = Modifier.weight(1f)
                            )
                            FolioTextField(
                                value = rangeTo,
                                label = stringResource(R.string.range_to_label),
                                onValueChange = { updateVM(prefix, currentNumber, zeroFill, isLegalActive, resNumber, resDate, rangeFrom, it) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(24.dp))

                    // Reinicio y Opciones Extra
                    Text("Opciones de Reinicio", color = Color.Gray, style = MaterialTheme.typography.labelMedium)
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(stringResource(R.string.auto_reset_annual), color = Color.White, fontSize = 14.sp)
                            Text("Reiniciar a 1 el 1 de enero", color = Color.Gray, fontSize = 11.sp)
                        }
                        Switch(
                            checked = autoReset,
                            onCheckedChange = { folioViewModel.setAutoResetAnnual(isInvoice, it) },
                            colors = SwitchDefaults.colors(checkedThumbColor = Color(0xFF4DD0E1))
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedButton(
                        onClick = { showResetConfirm = true },
                        modifier = Modifier.fillMaxWidth(),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFF5252).copy(alpha = 0.5f)),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFFF5252))
                    ) {
                        Icon(Icons.Default.Refresh, null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(stringResource(R.string.reset_folio_button))
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun FolioTextField(
    value: String,
    label: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, color = Color.Gray, fontSize = 12.sp) },
        modifier = modifier.fillMaxWidth(),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = Color(0xFF4DD0E1),
            unfocusedIndicatorColor = Color.White.copy(alpha = 0.1f),
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
        )
    )
}
