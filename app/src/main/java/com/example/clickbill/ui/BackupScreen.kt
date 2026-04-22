package com.example.clickbill.ui

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.clickbill.R
import com.example.clickbill.viewmodel.BackupViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BackupScreen(
    onBack: () -> Unit, 
    backupViewModel: BackupViewModel,
    isDarkTheme: Boolean = true
) {
    val context = LocalContext.current
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument(),
        onResult = { uri ->
            uri?.let { backupViewModel.performImport(context, it) }
        }
    )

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
                        stringResource(R.string.drawer_backup), 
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
                verticalArrangement = Arrangement.spacedBy(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item { Spacer(modifier = Modifier.height(20.dp)) }

                // Indicador de Estado Central
                item {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.size(200.dp)) {
                        // Círculos decorativos animados
                        val infiniteTransition = rememberInfiniteTransition(label = "backup_pulse")
                        val scale by infiniteTransition.animateFloat(
                            initialValue = 0.8f,
                            targetValue = 1.2f,
                            animationSpec = infiniteRepeatable(tween(2000), RepeatMode.Reverse),
                            label = "pulse"
                        )
                        
                        Box(
                            modifier = Modifier
                                .size(160.dp * scale)
                                .alpha(0.1f)
                                .background(if (isDarkTheme) cianTech else Color(0xFF00838F), CircleShape)
                        )
                        
                        Surface(
                            shape = CircleShape,
                            color = if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color.White,
                            modifier = Modifier.size(120.dp),
                            border = androidx.compose.foundation.BorderStroke(2.dp, if (isDarkTheme) cianTech else Color(0xFF00838F)),
                            shadowElevation = if (isDarkTheme) 0.dp else 8.dp
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                if (backupViewModel.isBackupInProgress) {
                                    val rotate by infiniteTransition.animateFloat(
                                        initialValue = 0f,
                                        targetValue = 360f,
                                        animationSpec = infiniteRepeatable(tween(1000, easing = LinearEasing)),
                                        label = "rotate"
                                    )
                                    Icon(
                                        Icons.Default.Sync, 
                                        null, 
                                        tint = if (isDarkTheme) cianTech else Color(0xFF00838F), 
                                        modifier = Modifier.size(48.dp).rotate(rotate)
                                    )
                                } else {
                                    Icon(
                                        Icons.Default.CloudDone, 
                                        null, 
                                        tint = if (isDarkTheme) cianTech else Color(0xFF00838F), 
                                        modifier = Modifier.size(48.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Info de Último Respaldo
                item {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "Último respaldo realizado:",
                            color = if (isDarkTheme) Color.White.copy(alpha = 0.6f) else Color.Black.copy(alpha = 0.6f),
                            fontSize = 14.sp
                        )
                        Text(
                            backupViewModel.lastBackupDate,
                            color = if (isDarkTheme) Color.White else Color.Black,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Panel de Acciones
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(24.dp))
                            .background(if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color.White)
                            .border(1.dp, if (isDarkTheme) Color.White.copy(alpha = 0.1f) else Color.Black.copy(alpha = 0.05f), RoundedCornerShape(24.dp))
                            .shadow(if (isDarkTheme) 0.dp else 4.dp, RoundedCornerShape(24.dp))
                            .padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        BackupActionItem(
                            title = "Exportar Base de Datos",
                            description = "Crea un archivo .db con toda tu información en la carpeta de Descargas.",
                            icon = Icons.Default.CloudUpload,
                            isLoading = backupViewModel.isBackupInProgress,
                            isDarkTheme = isDarkTheme,
                            onClick = { backupViewModel.performExport(context) }
                        )
                        
                        HorizontalDivider(color = if (isDarkTheme) Color.White.copy(alpha = 0.1f) else Color.Black.copy(alpha = 0.05f))

                        BackupActionItem(
                            title = "Importar Respaldo",
                            description = "Restaura tus datos desde un archivo .db previamente exportado.",
                            icon = Icons.Default.CloudDownload,
                            isDarkTheme = isDarkTheme,
                            onClick = { launcher.launch(arrayOf("application/x-sqlite3", "application/octet-stream", "*/*")) }
                        )
                    }
                }

                // Mensajes de Estado
                if (backupViewModel.backupStatusMessage.isNotEmpty()) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (backupViewModel.backupStatusMessage.contains("Error")) 
                                Color(0xFFFF5252).copy(alpha = 0.1f) 
                            else 
                                (if (isDarkTheme) cianTech else Color(0xFF00838F)).copy(alpha = 0.1f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    if (backupViewModel.backupStatusMessage.contains("Error")) Icons.Default.Error else Icons.Default.Info,
                                    null,
                                    tint = if (backupViewModel.backupStatusMessage.contains("Error")) Color(0xFFFF5252) else (if (isDarkTheme) cianTech else Color(0xFF00838F)),
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    backupViewModel.backupStatusMessage,
                                    color = if (isDarkTheme) Color.White else Color.Black,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                }

                item {
                    Text(
                        "Nota: Los respaldos se guardan localmente en tu dispositivo. Asegúrate de mover el archivo a la nube (Google Drive, etc.) para mayor seguridad.",
                        color = if (isDarkTheme) Color.White.copy(alpha = 0.4f) else Color.Black.copy(alpha = 0.4f),
                        fontSize = 11.sp,
                        textAlign = TextAlign.Center,
                        lineHeight = 16.sp,
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )
                }

                item { Spacer(modifier = Modifier.height(32.dp)) }
            }
        }
    }
}

@Composable
fun BackupActionItem(
    title: String,
    description: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isLoading: Boolean = false,
    isDarkTheme: Boolean = true,
    onClick: () -> Unit
) {
    val cianTech = Color(0xFF4DD0E1)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = !isLoading) { onClick() },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = (if (isDarkTheme) cianTech else Color(0xFF00838F)).copy(alpha = 0.1f),
            modifier = Modifier.size(48.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    icon, 
                    null, 
                    tint = if (isDarkTheme) cianTech else Color(0xFF00838F), 
                    modifier = Modifier.size(24.dp)
                )
            }
        }
        
        Column(modifier = Modifier.weight(1f)) {
            Text(
                title, 
                color = if (isDarkTheme) Color.White else Color.Black, 
                fontWeight = FontWeight.Bold, 
                fontSize = 16.sp
            )
            Text(
                description, 
                color = if (isDarkTheme) Color.White.copy(alpha = 0.6f) else Color.Black.copy(alpha = 0.6f), 
                fontSize = 12.sp, 
                lineHeight = 16.sp
            )
        }
        
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(24.dp),
                color = if (isDarkTheme) cianTech else Color(0xFF00838F),
                strokeWidth = 2.dp
            )
        } else {
            Icon(
                Icons.Default.ChevronRight, 
                null, 
                tint = if (isDarkTheme) Color.White.copy(alpha = 0.3f) else Color.Black.copy(alpha = 0.3f)
            )
        }
    }
}
