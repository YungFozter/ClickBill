package com.example.clickbill.ui

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.NoteAdd
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.core.graphics.toColorInt
import coil.compose.AsyncImage
import com.example.clickbill.R
import com.example.clickbill.ui.theme.ClickBillTheme
import com.example.clickbill.ui.theme.PrimaryContainer
import com.example.clickbill.ui.theme.SecondaryTeal
import com.example.clickbill.viewmodel.IssuerViewModel
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen2(
    issuerViewModel: IssuerViewModel,
    isDarkTheme: Boolean = true,
    onThemeChange: (Boolean) -> Unit = {},
    onNavigateToClients: () -> Unit = {},
    onNavigateToFolios: () -> Unit = {},
    onNavigateToTemplates: () -> Unit = {},
    onNavigateToCurrency: () -> Unit = {},
    onNavigateToBackup: () -> Unit = {},
    onNavigateToProducts: () -> Unit = {},
    onNavigateToNewQuote: () -> Unit = {},
    onNavigateToNewInvoice: () -> Unit = {},
    onNavigateToHistory: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {}
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var showProfileDialog by remember { mutableStateOf(false) }

    val auroraBrush = if (isDarkTheme) {
        Brush.radialGradient(
            0.0f to Color(0xFF003178),
            1.0f to Color(0xFF1A1C1C),
            center = Offset(200f, 300f),
            radius = 1000f
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(Color(0xFFE0F7FA), Color(0xFFFFFFFF))
        )
    }

    if (showProfileDialog) {
        ProfileDialog(
            currentName = issuerViewModel.businessName,
            currentNit = issuerViewModel.nit,
            currentAddress = issuerViewModel.address,
            currentPhone = issuerViewModel.phone,
            currentLogoPath = issuerViewModel.logoPath,
            currentBrandColor = issuerViewModel.brandColor,
            onDismiss = { showProfileDialog = false },
            onSave = { newName, newNit, newAddress, newPhone, newLogoUri, newColor -> 
                issuerViewModel.updateIssuer(newName, newNit, newAddress, newPhone, newLogoUri, newColor)
                showProfileDialog = false 
            }
        )
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = Color(0xFF1A1C1C).copy(alpha = 0.95f),
                drawerShape = RoundedCornerShape(topEnd = 32.dp, bottomEnd = 32.dp),
                modifier = Modifier.width(300.dp).fillMaxHeight()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .padding(24.dp)
                ) {
                    // Perfil de negocio simplificado
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showProfileDialog = true },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            modifier = Modifier.size(48.dp),
                            shape = CircleShape,
                            color = if (isDarkTheme) Color.White.copy(alpha = 0.1f) else Color.Black.copy(alpha = 0.05f)
                        ) {
                            if (issuerViewModel.logoPath != null) {
                                AsyncImage(
                                    model = issuerViewModel.logoPath,
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                Icon(
                                    Icons.Default.Business,
                                    null,
                                    modifier = Modifier.padding(8.dp),
                                    tint = if (isDarkTheme) Color(0xFF4DD0E1) else Color(0xFF006064)
                                )
                            }
                        }
                        
                        Column(modifier = Modifier.padding(start = 12.dp)) {
                            Text(
                                issuerViewModel.businessName.ifBlank { "Mi Negocio" },
                                color = if (isDarkTheme) Color.White else Color.Black,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                            Text(
                                if (issuerViewModel.nit.isBlank()) "Toca para configurar" else "NIT: ${issuerViewModel.nit}",
                                color = if (isDarkTheme) Color.White.copy(alpha = 0.6f) else Color.Black.copy(alpha = 0.5f),
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    DrawerItem(
                        icon = Icons.Default.People, 
                        label = stringResource(R.string.clients),
                        tint = if (isDarkTheme) Color.White else Color.Black
                    ) {
                        onNavigateToClients()
                        scope.launch { drawerState.close() }
                    }
                    DrawerItem(
                        icon = Icons.Default.Inventory, 
                        label = stringResource(R.string.products),
                        tint = if (isDarkTheme) Color.White else Color.Black
                    ) {
                        onNavigateToProducts()
                        scope.launch { drawerState.close() }
                    }
                    DrawerItem(
                        icon = Icons.Default.FormatListNumbered, 
                        label = stringResource(R.string.drawer_folios),
                        tint = if (isDarkTheme) Color.White else Color.Black
                    ) {
                        onNavigateToFolios()
                        scope.launch { drawerState.close() }
                    }
                    DrawerItem(
                        icon = Icons.Default.DashboardCustomize, 
                        label = stringResource(R.string.drawer_templates),
                        tint = if (isDarkTheme) Color.White else Color.Black
                    ) {
                        onNavigateToTemplates()
                        scope.launch { drawerState.close() }
                    }
                    DrawerItem(
                        icon = Icons.Default.CurrencyExchange, 
                        label = stringResource(R.string.drawer_currency),
                        tint = if (isDarkTheme) Color.White else Color.Black
                    ) {
                        onNavigateToCurrency()
                        scope.launch { drawerState.close() }
                    }
                    DrawerItem(
                        icon = Icons.Default.CloudSync, 
                        label = stringResource(R.string.drawer_backup),
                        tint = if (isDarkTheme) Color.White else Color.Black
                    ) {
                        onNavigateToBackup()
                        scope.launch { drawerState.close() }
                    }
                    
                    Spacer(modifier = Modifier.weight(1f))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            stringResource(R.string.drawer_dark_mode), 
                            color = if (isDarkTheme) Color.White.copy(alpha = 0.6f) else Color.Black.copy(alpha = 0.6f)
                        )
                        Switch(
                            checked = isDarkTheme, 
                            onCheckedChange = { onThemeChange(it) },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color(0xFF4DD0E1),
                                uncheckedThumbColor = Color.Gray
                            )
                        )
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            stringResource(R.string.dashboard_title),
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = (-1).sp
                            ),
                            color = if (isDarkTheme) Color.White else Color.Black
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(
                                Icons.Default.Menu, 
                                contentDescription = "Menú", 
                                tint = if (isDarkTheme) Color(0xFF4DD0E1) else Color(0xFF006064)
                            )
                        }
                    },
                    actions = {
                        IconButton(onClick = {}) {
                            Icon(
                                Icons.Outlined.Notifications, 
                                contentDescription = "Notificaciones", 
                                tint = if (isDarkTheme) Color(0xFF4DD0E1) else Color(0xFF006064)
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = if (isDarkTheme) Color(0xFF0D47A1).copy(alpha = 0.12f) else Color.Transparent
                    )
                )
            },
            bottomBar = {
                BottomNavigationBar(
                    currentScreen = "Home",
                    onHomeClick = {},
                    onClientsClick = onNavigateToClients,
                    onProductsClick = onNavigateToProducts,
                    onHistoryClick = onNavigateToHistory,
                    onSettingsClick = onNavigateToSettings
                )
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(auroraBrush)
                    .padding(padding)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .alpha(0.5f)
                        .background(
                            Brush.radialGradient(
                                listOf(Color(0xFF6DEBFD).copy(alpha = 0.08f), Color.Transparent),
                                radius = 1500f
                            )
                        )
                        .blur(80.dp)
                )

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    item { Spacer(modifier = Modifier.height(8.dp)) }

                    item {
                        SummaryCardWithEffects()
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            QuickActionButton(
                                modifier = Modifier.weight(1f),
                                title = stringResource(R.string.new_invoice),
                                icon = Icons.AutoMirrored.Filled.NoteAdd,
                                containerColor = PrimaryContainer,
                                contentColor = Color.White,
                                onClick = onNavigateToNewInvoice
                            )
                            QuickActionButton(
                                modifier = Modifier.weight(1f),
                                title = stringResource(R.string.new_quote),
                                icon = Icons.Default.RequestQuote,
                                containerColor = Color.White,
                                contentColor = Color(0xFF1A1C1C),
                                onClick = onNavigateToNewQuote
                            )
                        }
                    }

                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Bottom
                            ) {
                                Text(
                                    stringResource(R.string.recent_activity),
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White
                                )
                            }

                            EmptyActivityState()
                        }
                    }

                    item { Spacer(modifier = Modifier.height(32.dp)) }
                }
            }
        }
    }
}

@Composable
fun ProfileDialog(
    currentName: String,
    currentNit: String,
    currentAddress: String,
    currentPhone: String,
    currentLogoPath: String?,
    currentBrandColor: String,
    onDismiss: () -> Unit,
    onSave: (String, String, String, String, String?, String) -> Unit
) {
    var businessName by remember { mutableStateOf(currentName) }
    var nit by remember { mutableStateOf(currentNit) }
    var address by remember { mutableStateOf(currentAddress) }
    var phone by remember { mutableStateOf(currentPhone) }
    var brandColor by remember { mutableStateOf(currentBrandColor) }

    var businessNameError by remember { mutableStateOf<String?>(null) }
    var nitError by remember { mutableStateOf<String?>(null) }
    var phoneError by remember { mutableStateOf<String?>(null) }
    
    // Almacenamos temporalmente la URI seleccionada o el path actual
    var selectedLogoUriString by remember { mutableStateOf(currentLogoPath) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { selectedLogoUriString = it.toString() }
    }

    val presetColors = listOf("#0D47A1", "#4DD0E1", "#1A1C1C", "#FF5252", "#4CAF50", "#FFC107", "#9C27B0")

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = MaterialTheme.shapes.extraLarge,
            color = Color(0xFF1A1C1C),
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .border(1.dp, Color.White.copy(alpha = 0.1f), MaterialTheme.shapes.extraLarge)
        ) {
            LazyColumn(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    Text(
                        stringResource(R.string.profile_dialog_title),
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    
                    Spacer(modifier = Modifier.height(24.dp))

                    Surface(
                        onClick = { launcher.launch("image/*") },
                        shape = CircleShape,
                        color = Color.White.copy(alpha = 0.05f),
                        modifier = Modifier.size(100.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF4DD0E1).copy(alpha = 0.3f))
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            if (selectedLogoUriString != null) {
                                AsyncImage(
                                    model = selectedLogoUriString,
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Icon(Icons.Default.AddAPhoto, null, tint = Color(0xFF4DD0E1), modifier = Modifier.size(32.dp))
                                    Text("Logo", color = Color(0xFF4DD0E1), style = MaterialTheme.typography.labelSmall)
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                }

                item {
                    ProfileTextField(
                        value = businessName, 
                        label = stringResource(R.string.business_name_label), 
                        errorText = businessNameError,
                        onValueChange = { 
                            businessName = it
                            businessNameError = if (it.isBlank()) "El nombre es obligatorio" else null
                        }
                    )
                    ProfileTextField(
                        value = nit, 
                        label = stringResource(R.string.nit_label), 
                        errorText = nitError,
                        onValueChange = { 
                            nit = it
                            nitError = if (it.isNotEmpty() && it.length < 5) "Demasiado corto" else null
                        }
                    )
                    ProfileTextField(
                        value = address, 
                        label = stringResource(R.string.address_label), 
                        onValueChange = { address = it }
                    )
                    ProfileTextField(
                        value = phone, 
                        label = stringResource(R.string.phone_label), 
                        errorText = phoneError,
                        onValueChange = { 
                            if (it.all { char -> char.isDigit() || char == '+' || char == ' ' }) {
                                phone = it
                                phoneError = if (it.length < 7 && it.isNotEmpty()) "Número inválido" else null
                            }
                        }
                    )

                    Spacer(modifier = Modifier.height(24.dp))
                    
                    Text(
                        "Color de Marca",
                        color = Color.White,
                        style = MaterialTheme.typography.titleSmall,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Start
                    )
                    
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        presetColors.forEach { colorStr ->
                            val isSelected = brandColor == colorStr
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(Color(colorStr.toColorInt()))
                                    .border(
                                        if (isSelected) 2.dp else 0.dp,
                                        if (isSelected) Color.White else Color.Transparent,
                                        CircleShape
                                    )
                                    .clickable { brandColor = colorStr }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        TextButton(
                            onClick = onDismiss,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(stringResource(R.string.cancel_button), color = Color.Gray)
                        }
                        Button(
                            onClick = { 
                                val isNameValid = businessName.isNotBlank()
                                val isNitValid = nit.isEmpty() || nit.length >= 5
                                val isPhoneValid = phone.isEmpty() || phone.length >= 7
                                
                                if (!isNameValid) businessNameError = "El nombre es obligatorio"
                                if (!isNitValid) nitError = "NIT demasiado corto"
                                if (!isPhoneValid) phoneError = "Número inválido"

                                if (isNameValid && isNitValid && isPhoneValid) {
                                    onSave(businessName, nit, address, phone, selectedLogoUriString, brandColor)
                                }
                            },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(brandColor.toColorInt())),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(stringResource(R.string.save_button))
                        }
                    }
                }
            }
        }
    }
}

private fun saveImageToInternalStorage(context: Context, uri: Uri): String? {
    return try {
        val inputStream = context.contentResolver.openInputStream(uri)
        val file = File(context.filesDir, "business_logo.png")
        val outputStream = FileOutputStream(file)
        inputStream?.use { input ->
            outputStream.use { output ->
                input.copyTo(output)
            }
        }
        file.absolutePath
    } catch (_: Exception) {
        null
    }
}

@Composable
fun ProfileTextField(
    value: String, 
    label: String, 
    errorText: String? = null,
    onValueChange: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        TextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(label, color = if (errorText != null) MaterialTheme.colorScheme.error else Color.Gray) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 2.dp),
            isError = errorText != null,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedIndicatorColor = Color(0xFF4DD0E1),
                unfocusedIndicatorColor = Color.White.copy(alpha = 0.1f),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                errorIndicatorColor = MaterialTheme.colorScheme.error
            )
        )
        if (errorText != null) {
            Text(
                text = errorText,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier.padding(start = 16.dp)
            )
        }
    }
}

@Composable
fun DrawerItem(
    icon: ImageVector, 
    label: String, 
    tint: Color = Color.White,
    onClick: () -> Unit = {}
) {
    Surface(
        onClick = onClick,
        color = Color.Transparent,
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(vertical = 12.dp, horizontal = 12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, null, tint = tint.copy(alpha = 0.6f), modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(20.dp))
            Text(label, color = tint, style = MaterialTheme.typography.bodyLarge)
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SummaryCardWithEffects() {
    var isExpanded by remember { mutableStateOf(false) }
    val infiniteTransition = rememberInfiniteTransition(label = "SummaryCardTransition")
    
    val xOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(10000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "xOffset"
    )

    val shimmerTranslate by infiniteTransition.animateFloat(
        initialValue = -1000f,
        targetValue = 3000f,
        animationSpec = infiniteRepeatable(
            animation = keyframes {
                durationMillis = 4500
                (-1000f) at 0 using LinearEasing
                3000f at 3000 using LinearEasing
                3000f at 4500 
            },
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmer"
    )

    val movingBrush = Brush.radialGradient(
        colors = listOf(Color(0xFF6DEBFD).copy(alpha = 0.15f), Color.Transparent),
        center = Offset(xOffset, 100f),
        radius = 600f
    )

    val shimmerBrush = Brush.linearGradient(
        colors = listOf(
            Color.White.copy(alpha = 0f),
            Color.White.copy(alpha = 0.12f),
            Color.White.copy(alpha = 0f)
        ),
        start = Offset(shimmerTranslate, 0f),
        end = Offset(shimmerTranslate + 500f, 500f)
    )

    Surface(
        onClick = { isExpanded = !isExpanded },
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
            .graphicsLayer {
                // Aplicar rotación leve si está expandido para efecto visual
                rotationZ = if (isExpanded) 0.5f else 0f
            },
        shape = MaterialTheme.shapes.extraLarge,
        color = Color.White.copy(alpha = 0.05f),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
    ) {
        Box {
            Box(modifier = Modifier.matchParentSize().background(movingBrush))
            Box(modifier = Modifier.matchParentSize().background(shimmerBrush))

            Column(modifier = Modifier.padding(24.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column {
                        Text(
                            stringResource(R.string.monthly_summary),
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 2.sp
                            ),
                            color = Color(0xFF93F1FF)
                        )
                        Text(
                            "$42,850.00",
                            style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold),
                            color = Color.White
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                stringResource(R.string.total_billed),
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF56D7E9)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            
                            Surface(
                                color = Color(0xFF4ADE80).copy(alpha = 0.15f),
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    "+12.5%",
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 10.sp
                                    ),
                                    color = Color(0xFF4ADE80)
                                )
                            }
                        }
                    }
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(
                                if (isExpanded) Color(0xFF93F1FF).copy(alpha = 0.2f) else Color(0xFF6DEBFD).copy(alpha = 0.2f),
                                CircleShape
                            )
                            .padding(12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.AutoMirrored.Filled.TrendingUp,
                            null,
                            tint = Color(0xFF93F1FF)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .alpha(0.8f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    val heights = listOf(0.3f, 0.45f, 0.35f, 0.6f, 0.5f, 0.75f, 0.65f, 1.0f)
                    heights.forEach { h ->
                        AnimatedBar(heightFactor = h)
                    }
                }

                AnimatedVisibility(
                    visible = isExpanded,
                    enter = fadeIn(tween(500)),
                    exit = fadeOut(tween(300))
                ) {
                    Column(modifier = Modifier.padding(top = 24.dp)) {
                        HorizontalDivider(color = Color.White.copy(alpha = 0.1f), thickness = 1.dp)
                        Spacer(modifier = Modifier.height(20.dp))
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            StatusMiniCard(
                                title = "Cobrado",
                                amount = "$32,400",
                                color = SecondaryTeal,
                                modifier = Modifier.weight(1f)
                            )
                            StatusMiniCard(
                                title = "Pendiente",
                                amount = "$10,450",
                                color = Color.Gray,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(20.dp))
                        
                        Text(
                            "Servicios: $30,000",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.6f)
                        )
                        Text(
                            "Productos: $12,850",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.6f)
                        )
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Button(
                            onClick = { },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF93F1FF).copy(alpha = 0.1f)),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.Description, null, tint = Color(0xFF93F1FF), modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Exportar Reporte del Mes", color = Color(0xFF93F1FF))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EmptyActivityState() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),
        shape = RoundedCornerShape(24.dp),
        color = Color.White.copy(alpha = 0.03f),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.05f))
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Outlined.History,
                contentDescription = null,
                tint = Color.White.copy(alpha = 0.2f),
                modifier = Modifier.size(48.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                "Sin actividad reciente",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.4f),
                fontWeight = FontWeight.Medium
            )
            Text(
                "Tus últimos documentos aparecerán aquí",
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.2f)
            )
        }
    }
}

@Composable
fun StatusMiniCard(title: String, amount: String, color: Color, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(title, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
        Text(amount, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = color)
    }
}

@Composable
fun RowScope.AnimatedBar(heightFactor: Float) {
    var startAnim by remember { mutableStateOf(false) }
    val animatedHeight by animateFloatAsState(
        targetValue = if (startAnim) heightFactor else 0.05f,
        animationSpec = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
        label = "BarHeight"
    )

    LaunchedEffect(Unit) {
        startAnim = true
    }

    Box(
        modifier = Modifier
            .weight(1f)
            .fillMaxHeight(animatedHeight)
            .background(
                brush = Brush.verticalGradient(
                    listOf(Color(0xFF93F1FF).copy(alpha = 0.8f), Color(0xFF93F1FF).copy(alpha = 0.2f))
                ),
                shape = RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp)
            )
    )
}

@Composable
fun QuickActionButton(
    title: String,
    icon: ImageVector,
    containerColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Surface(
        onClick = onClick,
        modifier = modifier.height(160.dp),
        shape = RoundedCornerShape(32.dp),
        color = containerColor
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .background(contentColor.copy(alpha = 0.1f), RoundedCornerShape(16.dp))
                    .padding(16.dp)
            ) {
                Icon(icon, null, modifier = Modifier.size(32.dp), tint = contentColor)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                title,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                ),
                color = contentColor,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Dashboard2Preview() {
    val context = LocalContext.current
    val issuerViewModel = IssuerViewModel(context.applicationContext as android.app.Application)
    ClickBillTheme {
        DashboardScreen2(issuerViewModel = issuerViewModel)
    }
}
