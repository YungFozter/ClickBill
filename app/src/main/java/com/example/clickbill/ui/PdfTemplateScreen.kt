package com.example.clickbill.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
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

import com.example.clickbill.viewmodel.TemplateViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PdfTemplateScreen(
    onBack: () -> Unit, 
    templateViewModel: TemplateViewModel,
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

    var selectedTemplate by remember { mutableStateOf(templateViewModel.selectedTemplate) }
    var bankingInfo by remember { mutableStateOf(templateViewModel.bankingInfo) }
    var termsConditions by remember { mutableStateOf(templateViewModel.termsConditions) }
    var footerNote by remember { mutableStateOf(templateViewModel.footerNote) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        stringResource(R.string.drawer_templates), 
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

                // Sección de Selección de Plantilla
                item {
                    Text(
                        "Estilo de Documento",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    val templates = listOf("Classic", "Modern", "Minimal", "Pro")
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        contentPadding = PaddingValues(bottom = 8.dp)
                    ) {
                        items(templates) { template ->
                            TemplateCard(
                                name = template,
                                isSelected = selectedTemplate == template,
                                onClick = { selectedTemplate = template }
                            )
                        }
                    }
                }

                // Sección de Configuración de Pie de Página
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
                            "Pie de Página y Notas",
                            color = Color(0xFF4DD0E1),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(20.dp))

                        TemplateTextField(
                            value = bankingInfo,
                            onValueChange = { bankingInfo = it },
                            label = "Información Bancaria / Contacto",
                            placeholder = "Ej: Cuenta Corriente 123-456-789"
                        )
                        
                        Spacer(modifier = Modifier.height(16.dp))

                        TemplateTextField(
                            value = termsConditions,
                            onValueChange = { termsConditions = it },
                            label = "Términos y Condiciones",
                            placeholder = "Ej: Validez de 15 días, no se aceptan devoluciones...",
                            singleLine = false,
                            minLines = 3
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        TemplateTextField(
                            value = footerNote,
                            onValueChange = { footerNote = it },
                            label = "Nota al pie (Opcional)",
                            placeholder = "Ej: ¡Gracias por su preferencia!"
                        )
                    }
                }

                item {
                    Button(
                        onClick = { 
                            templateViewModel.updateTemplateConfig(
                                selectedTemplate,
                                bankingInfo,
                                termsConditions,
                                footerNote
                            )
                            onBack()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4DD0E1))
                    ) {
                        Text("Guardar Configuración", color = Color(0xFF003178), fontWeight = FontWeight.Bold)
                    }
                }

                item { Spacer(modifier = Modifier.height(32.dp)) }
            }
        }
    }
}

@Composable
fun TemplateCard(name: String, isSelected: Boolean, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .width(130.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(if (isSelected) Color(0xFF4DD0E1).copy(alpha = 0.12f) else Color.White.copy(alpha = 0.04f))
            .border(
                1.dp,
                if (isSelected) Color(0xFF4DD0E1) else Color.White.copy(alpha = 0.08f),
                RoundedCornerShape(20.dp)
            )
            .padding(12.dp)
            .clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(90.dp, 120.dp)
                .background(Color.White.copy(alpha = 0.05f), RoundedCornerShape(12.dp))
                .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            // Miniatura visual según el tipo de plantilla
            when (name) {
                "Classic" -> {
                    Column(Modifier.padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(20.dp, 6.dp).background(Color.White.copy(alpha = 0.4f)))
                        Spacer(Modifier.height(8.dp))
                        repeat(4) {
                            Box(Modifier.fillMaxWidth().height(2.dp).background(Color.White.copy(alpha = 0.15f)))
                            Spacer(Modifier.height(4.dp))
                        }
                        Spacer(Modifier.weight(1f))
                        Box(Modifier.size(30.dp, 4.dp).background(Color.White.copy(alpha = 0.2f)))
                    }
                }
                "Modern" -> {
                    Column(Modifier.fillMaxSize()) {
                        Box(Modifier.fillMaxWidth().height(25.dp).background(Color(0xFF4DD0E1).copy(alpha = 0.3f)))
                        Column(Modifier.padding(8.dp)) {
                            Box(Modifier.size(30.dp, 4.dp).background(Color.White.copy(alpha = 0.4f)))
                            Spacer(Modifier.height(10.dp))
                            repeat(3) {
                                Box(Modifier.fillMaxWidth().height(2.dp).background(Color.White.copy(alpha = 0.1f)))
                                Spacer(Modifier.height(4.dp))
                            }
                        }
                    }
                }
                "Minimal" -> {
                    Column(Modifier.padding(12.dp).fillMaxSize(), horizontalAlignment = Alignment.Start) {
                        Box(Modifier.size(15.dp, 15.dp).background(Color.White.copy(alpha = 0.2f)))
                        Spacer(Modifier.height(15.dp))
                        repeat(5) { i ->
                            Box(Modifier.fillMaxWidth(if(i%2==0) 1f else 0.7f).height(1.dp).background(Color.White.copy(alpha = 0.1f)))
                            Spacer(Modifier.height(6.dp))
                        }
                    }
                }
                "Pro" -> {
                    Row(Modifier.fillMaxSize()) {
                        Box(Modifier.fillMaxHeight().width(25.dp).background(Color.White.copy(alpha = 0.1f)))
                        Column(Modifier.padding(6.dp)) {
                            Box(Modifier.fillMaxWidth().height(5.dp).background(Color(0xFF4DD0E1).copy(alpha = 0.4f)))
                            Spacer(Modifier.height(8.dp))
                            repeat(6) {
                                Box(Modifier.fillMaxWidth().height(2.dp).background(Color.White.copy(alpha = 0.1f)))
                                Spacer(Modifier.height(3.dp))
                            }
                        }
                    }
                }
            }
            
            if (isSelected) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(4.dp)
                        .size(18.dp)
                        .background(Color(0xFF4DD0E1), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Check,
                        null,
                        tint = Color(0xFF003178),
                        modifier = Modifier.size(12.dp)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            name, 
            color = if (isSelected) Color(0xFF4DD0E1) else Color.White, 
            fontSize = 14.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
fun TemplateTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    singleLine: Boolean = true,
    minLines: Int = 1
) {
    Column {
        Text(label, color = Color.Gray, fontSize = 12.sp, modifier = Modifier.padding(start = 4.dp, bottom = 4.dp))
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, color = Color.White.copy(alpha = 0.3f), fontSize = 14.sp) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = singleLine,
            minLines = minLines,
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
