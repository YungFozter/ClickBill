package com.example.clickbill.ui

import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import java.io.File
import java.io.FileOutputStream
import java.util.UUID
import android.net.Uri
import android.content.Context
import coil.compose.AsyncImage
import coil.compose.SubcomposeAsyncImage
import coil.compose.AsyncImagePainter
import coil.compose.SubcomposeAsyncImageContent
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.clickbill.data.model.Client
import com.example.clickbill.ui.theme.ClickBillTheme
import com.example.clickbill.viewmodel.ClientViewModel
import kotlinx.coroutines.launch

@Composable
fun ClientDirectoryScreen(
    onBack: () -> Unit = {},
    onNavigateToDashboard: () -> Unit = {},
    onNavigateToProducts: () -> Unit = {},
    onNavigateToHistory: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {},
    onClientSelected: ((Client) -> Unit)? = null,
    clientViewModel: ClientViewModel = viewModel(),
    isDarkTheme: Boolean = true
) {
    var isAddingClient by remember { mutableStateOf(false) }
    var editingClient by remember { mutableStateOf<Client?>(null) }
    var showDeleteDialog by remember { mutableStateOf<Client?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val isFormOpen = isAddingClient || editingClient != null

    BackHandler(enabled = true) {
        if (isFormOpen) {
            isAddingClient = false
            editingClient = null
        } else {
            onBack()
        }
    }

    // Aurora Theme Colors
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
            // Header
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
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = {
                                if (isFormOpen) {
                                    isAddingClient = false
                                    editingClient = null
                                } else {
                                    onBack()
                                }
                            },
                            modifier = Modifier.size(40.dp)
                        ) {
                            Icon(
                                if (isFormOpen) Icons.AutoMirrored.Filled.ArrowBack else Icons.Default.Menu,
                                null,
                                tint = if (isDarkTheme) cianTech else Color(0xFF00838F)
                            )
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            if (isFormOpen) "CLIENTS" else "Directorio de Clientes",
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
                AnimatedContent(
                    targetState = isFormOpen,
                    transitionSpec = {
                        fadeIn() + slideInHorizontally { it } togetherWith fadeOut() + slideOutHorizontally { -it }
                    },
                    label = "ScreenTransition"
                ) { isEditingOrAdding ->
                    if (isEditingOrAdding) {
                        AddClientForm(
                            client = editingClient,
                            isEditing = editingClient != null,
                            onSave = { name, nit, phone, email, address, isPriority, imagePath ->
                                val clientToEdit = editingClient

                                if (clientToEdit != null) {
                                    clientViewModel.updateClient(
                                        clientToEdit.copy(
                                            name = name,
                                            taxId = nit,
                                            phone = phone,
                                            email = email,
                                            address = address,
                                            isPriority = isPriority,
                                            imagePath = imagePath
                                        )
                                    )
                                } else {
                                    clientViewModel.addClient(
                                        Client(
                                            name = name,
                                            taxId = nit,
                                            phone = phone,
                                            email = email,
                                            address = address,
                                            iconName = "Person",
                                            isPriority = isPriority,
                                            imagePath = imagePath
                                        )
                                    )
                                }

                                scope.launch {
                                    snackbarHostState.showSnackbar(
                                        message = if (clientToEdit != null) "Cliente actualizado correctamente" else "Cliente guardado correctamente"
                                    )
                                }

                                isAddingClient = false
                                editingClient = null
                            },
                            isDarkTheme = isDarkTheme
                        )
                    } else {
                        val clients by clientViewModel.clients.collectAsState()
                        val isLoading by clientViewModel.isLoading.collectAsState()
                        
                        ClientListContent(
                            clients = clients,
                            isLoading = isLoading,
                            onAddClick = {
                                editingClient = null
                                isAddingClient = true
                            },
                            onEditClick = {
                                isAddingClient = false
                                editingClient = it
                            },
                            onDeleteClick = { showDeleteDialog = it },
                            onClientSelected = onClientSelected,
                            isDarkTheme = isDarkTheme
                        )
                    }
                }
            }

            // Delete Confirmation Dialog (Vault.K Style)
            showDeleteDialog?.let { client ->
                AlertDialog(
                    onDismissRequest = { showDeleteDialog = null },
                    containerColor = if (isDarkTheme) Color(0xFF0D1117) else Color.White,
                    tonalElevation = 8.dp,
                    modifier = Modifier.border(
                        1.dp, 
                        if (isDarkTheme) cianTech.copy(alpha = 0.5f) else Color.Black.copy(alpha = 0.1f), 
                        RoundedCornerShape(28.dp)
                    ),
                    title = { 
                        Text(
                            "ELIMINAR CLIENTE", 
                            color = if (isDarkTheme) Color.White else Color.Black,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 1.sp
                            )
                        ) 
                    },
                    text = { 
                        Text(
                            "¿Confirmas la eliminación de ${client.name}? Esta acción no se puede deshacer en la bóveda.", 
                            color = if (isDarkTheme) Color.White.copy(alpha = 0.7f) else Color.Black.copy(alpha = 0.7f)
                        ) 
                    },
                    confirmButton = {
                        Button(
                            onClick = {
                                clientViewModel.deleteClient(client)
                                scope.launch {
                                    snackbarHostState.showSnackbar("Cliente eliminado de la bóveda")
                                }
                                showDeleteDialog = null
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE53935)),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("ELIMINAR", fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { showDeleteDialog = null }) {
                            Text("CANCELAR", color = if (isDarkTheme) cianTech else Color.Gray, fontWeight = FontWeight.Bold)
                        }
                    }
                )
            }

            // Bottom Nav Bar
            BottomNavigationBar(
                currentScreen = "Clients", 
                onHomeClick = onNavigateToDashboard,
                onClientsClick = { 
                    if (isFormOpen) {
                        isAddingClient = false
                        editingClient = null
                    }
                },
                onProductsClick = onNavigateToProducts,
                onHistoryClick = onNavigateToHistory,
                onSettingsClick = onNavigateToSettings
            )
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 16.dp, vertical = 110.dp)
        )
    }
}

@Composable
fun ClientListContent(
    clients: List<Client>,
    isLoading: Boolean = false,
    onAddClick: () -> Unit,
    onEditClick: (Client) -> Unit = {},
    onDeleteClick: (Client) -> Unit = {},
    onClientSelected: ((Client) -> Unit)? = null,
    isDarkTheme: Boolean = true
) {
    val cianTech = Color(0xFF4DD0E1)
    val royalBlue = Color(0xFF0D47A1)

    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("Todos") }

    val clientsByFilter = when (selectedFilter) {
        "Primordiales" -> clients.filter { it.isPriority }
        // Usamos id autogenerado como proxy de antiguedad para mostrar los mas recientes primero.
        "Recientes" -> clients.sortedByDescending { it.id }.take(10)
        else -> clients
    }

    val filteredClients = clientsByFilter.filter { client ->
        val matchesSearch = if (searchQuery.isBlank()) true else {
            client.name.contains(searchQuery, ignoreCase = true) || 
            client.taxId.contains(searchQuery, ignoreCase = true)
        }

        matchesSearch
    }

    Box(modifier = Modifier.fillMaxSize()) {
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
                            "Buscar por nombre o NIT/ID...", 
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

            // Filter Tabs
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    FilterBadge("Todos", isSelected = selectedFilter == "Todos", isDarkTheme = isDarkTheme) {
                        selectedFilter = "Todos"
                    }
                    FilterBadge("Primordiales", isSelected = selectedFilter == "Primordiales", isDarkTheme = isDarkTheme) {
                        selectedFilter = "Primordiales"
                    }
                    FilterBadge("Recientes", isSelected = selectedFilter == "Recientes", isDarkTheme = isDarkTheme) {
                        selectedFilter = "Recientes"
                    }
                }
            }

            if (isLoading) {
                item {
                    LoadingStateIndicator(isDarkTheme = isDarkTheme)
                }
                items(5) {
                    ShimmerClientCard(isDarkTheme = isDarkTheme)
                }
            } else if (filteredClients.isEmpty()) {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(top = 40.dp), contentAlignment = Alignment.Center) {
                        Text("No se encontraron clientes", color = if (isDarkTheme) Color.White.copy(alpha = 0.5f) else Color.Gray)
                    }
                }
            } else {
                items(
                    items = filteredClients,
                    key = { it.id }
                ) { client ->
                    Surface(
                        modifier = Modifier.animateItem(),
                        onClick = { onClientSelected?.invoke(client) },
                        color = Color.Transparent,
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        AuroraClientCard(
                            client = client, 
                            isDarkTheme = isDarkTheme,
                            onEdit = onEditClick,
                            onDelete = onDeleteClick
                        )
                    }
                }
            }
            
            item { Spacer(modifier = Modifier.height(140.dp)) }
        }

        // Add Button
        FloatingActionButton(
            onClick = onAddClick,
            containerColor = royalBlue,
            contentColor = Color.White,
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = 32.dp, end = 24.dp)
                .size(64.dp)
                .shadow(20.dp, RoundedCornerShape(24.dp), spotColor = royalBlue)
        ) {
            Icon(Icons.Default.Add, null, modifier = Modifier.size(32.dp))
        }
    }
}

@Composable
fun AuroraClientCard(
    client: Client, 
    isDarkTheme: Boolean = true,
    onEdit: (Client) -> Unit = {},
    onDelete: (Client) -> Unit = {}
) {
    val cianTech = Color(0xFF4DD0E1)
    val royalBlue = Color(0xFF0D47A1)
    
    var showMenu by remember { mutableStateOf(false) }

    val cardShape = RoundedCornerShape(if (client.isPriority) 32.dp else 24.dp)
    val cardBorder = when {
        isDarkTheme && client.isPriority -> BorderStroke(1.5.dp, cianTech.copy(alpha = 0.35f))
        isDarkTheme -> BorderStroke(1.dp, Color.White.copy(alpha = 0.12f))
        client.isPriority -> BorderStroke(1.25.dp, cianTech.copy(alpha = 0.24f))
        else -> BorderStroke(1.dp, Color.Black.copy(alpha = 0.08f))
    }
    val cardShadowElevation = when {
        isDarkTheme && client.isPriority -> 16.dp
        isDarkTheme -> 0.dp
        client.isPriority -> 8.dp
        else -> 4.dp
    }
    val cardShadowColor = when {
        isDarkTheme && client.isPriority -> cianTech.copy(alpha = 0.45f)
        isDarkTheme -> Color.Transparent
        client.isPriority -> cianTech.copy(alpha = 0.16f)
        else -> Color.Black.copy(alpha = 0.18f)
    }
    val avatarShadowColor = when {
        client.isPriority && isDarkTheme -> cianTech.copy(alpha = 0.35f)
        client.isPriority -> cianTech.copy(alpha = 0.14f)
        isDarkTheme -> Color.Transparent
        else -> Color.Black.copy(alpha = 0.12f)
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = cardShadowElevation,
                shape = cardShape,
                spotColor = cardShadowColor
            ),
        shape = cardShape,
        color = if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color.White,
        shadowElevation = 0.dp,
        border = cardBorder
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        modifier = Modifier
                            .size(48.dp)
                            .shadow(
                                if (client.isPriority) {
                                    if (isDarkTheme) 10.dp else 6.dp
                                } else if (isDarkTheme) {
                                    0.dp
                                } else {
                                    2.dp
                                },
                                RoundedCornerShape(16.dp),
                                spotColor = avatarShadowColor
                            ),
                        shape = RoundedCornerShape(16.dp),
                        color = when {
                            client.isPriority && isDarkTheme -> royalBlue
                            client.isPriority -> Color(0xFFE6F9FD)
                            isDarkTheme -> Color.White.copy(alpha = 0.05f)
                            else -> Color(0xFFE0F7FA)
                        },
                        border = if (!client.isPriority) {
                            if (isDarkTheme) BorderStroke(1.dp, Color.White.copy(alpha = 0.1f)) else BorderStroke(1.dp, Color.Black.copy(alpha = 0.08f))
                        } else if (!isDarkTheme) {
                            BorderStroke(1.dp, cianTech.copy(alpha = 0.25f))
                        } else null
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                            if (!client.imagePath.isNullOrEmpty()) {
                                SubcomposeAsyncImage(
                                    model = client.imagePath,
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(16.dp)),
                                    contentScale = ContentScale.Crop
                                ) {
                                    val state = painter.state
                                    if (state is AsyncImagePainter.State.Success) {
                                        SubcomposeAsyncImageContent()
                                    } else if (state !is AsyncImagePainter.State.Loading) {
                                        Icon(
                                            imageVector = Icons.Default.Person,
                                            contentDescription = null,
                                            modifier = Modifier.size(28.dp),
                                            tint = if (isDarkTheme) cianTech else Color(0xFF00838F)
                                        )
                                    }
                                }
                            } else {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = null,
                                    modifier = Modifier.size(28.dp),
                                    tint = if (isDarkTheme) cianTech else Color(0xFF00838F)
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            client.name, 
                            color = if (isDarkTheme) Color.White else Color.Black, 
                            fontWeight = FontWeight.Bold, 
                            fontSize = 18.sp
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "NIT/ID", 
                                style = MaterialTheme.typography.labelSmall, 
                                color = if (isDarkTheme) cianTech.copy(alpha = 0.6f) else Color(0xFF006064),
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                client.taxId, 
                                fontSize = 12.sp, 
                                color = if (isDarkTheme) cianTech.copy(alpha = 0.8f) else Color.Gray
                            )
                        }
                    }
                }
                Box {
                    IconButton(onClick = { showMenu = true }, modifier = Modifier.size(24.dp)) {
                        Icon(Icons.Default.MoreVert, null, tint = if (isDarkTheme) cianTech.copy(alpha = 0.6f) else Color.Gray)
                    }
                    
                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false },
                        containerColor = if (isDarkTheme) Color(0xFF1E1E1E) else Color.White,
                        modifier = Modifier.border(
                            1.dp, 
                            if (isDarkTheme) Color.White.copy(alpha = 0.1f) else Color.Black.copy(alpha = 0.05f),
                            RoundedCornerShape(8.dp)
                        )
                    ) {
                        DropdownMenuItem(
                            text = { Text("Editar", color = if (isDarkTheme) Color.White else Color.Black) },
                            leadingIcon = { Icon(Icons.Default.Edit, null, tint = if (isDarkTheme) cianTech else Color.Gray) },
                            onClick = { 
                                showMenu = false
                                onEdit(client)
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Eliminar", color = Color.Red) },
                            leadingIcon = { Icon(Icons.Default.Delete, null, tint = Color.Red) },
                            onClick = { 
                                showMenu = false
                                onDelete(client)
                            }
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                ContactRow(Icons.Default.Call, client.phone, isDarkTheme = isDarkTheme)
                ContactRow(Icons.Default.Mail, client.email, isDarkTheme = isDarkTheme)
            }
        }
    }
}

@Composable
fun ContactRow(icon: ImageVector, text: String, isDarkTheme: Boolean = true) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            icon, 
            null, 
            tint = if (isDarkTheme) Color(0xFF4DD0E1) else Color(0xFF00838F), 
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text, 
            color = if (isDarkTheme) Color.White.copy(alpha = 0.9f) else Color.Black.copy(alpha = 0.7f), 
            fontSize = 14.sp, 
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun FilterBadge(
    text: String, 
    isSelected: Boolean, 
    isDarkTheme: Boolean = true,
    onClick: () -> Unit = {}
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(100.dp),
        color = if (isSelected) Color(0xFF0D47A1) else if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color.White,
        border = BorderStroke(1.dp, if (isSelected) Color.Transparent else if (isDarkTheme) Color.White.copy(alpha = 0.1f) else Color.Black.copy(alpha = 0.05f)),
        modifier = Modifier.shadow(if (isSelected) 10.dp else 0.dp, CircleShape, spotColor = Color(0xFF0D47A1))
    ) {
        Text(
            text, 
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 10.dp),
            color = if (isSelected) Color.White else if (isDarkTheme) Color.White.copy(alpha = 0.7f) else Color.Black.copy(alpha = 0.6f),
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun AddClientForm(
    client: Client? = null,
    isEditing: Boolean = false,
    onSave: (String, String, String, String, String, Boolean, String?) -> Unit,
    isDarkTheme: Boolean = true
) {
    val cianTech = Color(0xFF4DD0E1)
    val auroraBorder = Color(0xFF22D3EE).copy(alpha = 0.2f)

    val context = LocalContext.current
    var name by remember(client?.id) { mutableStateOf(client?.name ?: "") }
    var nit by remember(client?.id) { mutableStateOf(client?.taxId ?: "") }
    var phone by remember(client?.id) { mutableStateOf(client?.phone ?: "") }
    var email by remember(client?.id) { mutableStateOf(client?.email ?: "") }
    var address by remember(client?.id) { mutableStateOf(client?.address ?: "") }
    var isPriority by remember(client?.id) { mutableStateOf(client?.isPriority ?: false) }
    var imagePath by remember(client?.id) { mutableStateOf(client?.imagePath) }
    var showValidationErrors by remember(client?.id) { mutableStateOf(false) }

    fun saveImageToInternalStorage(uri: Uri): String? {
        return try {
            val fileName = "client_${UUID.randomUUID()}.jpg"
            val file = File(context.filesDir, fileName)
            context.contentResolver.openInputStream(uri)?.use { inputStream ->
                FileOutputStream(file).use { outputStream ->
                    inputStream.copyTo(outputStream)
                }
            }
            file.absolutePath
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let { 
            val savedPath = saveImageToInternalStorage(it)
            if (savedPath != null) {
                imagePath = savedPath
            }
        }
    }

    val trimmedName = name.trim()
    val trimmedNit = nit.trim()
    val trimmedEmail = email.trim()
    val emailRegex = remember { Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$") }

    val isNameValid = trimmedName.isNotEmpty()
    val isNitValid = trimmedNit.length >= 3
    val isFormValid = isNameValid && isNitValid

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { Spacer(modifier = Modifier.height(20.dp)) }

        // Título Estilo Vault.K
        item {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    "REGISTRAR CLIENTE",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 2.sp
                    ),
                    color = if (isDarkTheme) Color.White else Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(4.dp)
                        .background(cianTech, RoundedCornerShape(2.dp))
                )
            }
        }

        item { Spacer(modifier = Modifier.height(10.dp)) }

        // Form Container
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, if (isDarkTheme) auroraBorder else Color.Black.copy(alpha = 0.05f), RoundedCornerShape(40.dp)),
                color = if (isDarkTheme) Color(0xFF0A0C10).copy(alpha = 0.6f) else Color.White,
                shape = RoundedCornerShape(40.dp),
                shadowElevation = if (isDarkTheme) 0.dp else 4.dp
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    // Avatar / Photo Section
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.clickable { imagePickerLauncher.launch("image/*") }
                    ) {
                        Surface(
                            modifier = Modifier.size(120.dp),
                            shape = CircleShape,
                            color = Color.Transparent,
                            border = BorderStroke(1.dp, if (isDarkTheme) cianTech.copy(alpha = 0.3f) else Color.Gray.copy(alpha = 0.3f))
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                if (!imagePath.isNullOrEmpty()) {
                                    SubcomposeAsyncImage(
                                        model = imagePath,
                                        contentDescription = null,
                                        modifier = Modifier.fillMaxSize().clip(CircleShape),
                                        contentScale = ContentScale.Crop
                                    ) {
                                        val state = painter.state
                                        if (state is AsyncImagePainter.State.Success) {
                                            SubcomposeAsyncImageContent()
                                        } else if (state !is AsyncImagePainter.State.Loading) {
                                            Icon(
                                                imageVector = Icons.Default.Person,
                                                contentDescription = null,
                                                modifier = Modifier.size(60.dp),
                                                tint = if (isDarkTheme) Color.White.copy(alpha = 0.3f) else Color.Gray.copy(alpha = 0.3f)
                                            )
                                        }
                                    }
                                } else {
                                    Icon(
                                        imageVector = Icons.Default.Person,
                                        contentDescription = null,
                                        modifier = Modifier.size(60.dp),
                                        tint = if (isDarkTheme) Color.White.copy(alpha = 0.3f) else Color.Gray.copy(alpha = 0.3f)
                                    )
                                }
                            }
                        }
                        // Edit Button Overlay
                        Surface(
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .offset(x = (-4).dp, y = (-4).dp)
                                .size(32.dp),
                            shape = CircleShape,
                            color = cianTech
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.Edit, null, tint = Color.Black, modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                    Text(
                        "FOTO DE PERFIL",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isDarkTheme) Color.White.copy(alpha = 0.5f) else Color.Gray,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Fields
                    FormTextField(
                        label = "NOMBRE COMPLETO",
                        value = name,
                        onValueChange = { name = it },
                        placeholder = "Ej. Alex Riviera",
                        isDarkTheme = isDarkTheme,
                        isError = showValidationErrors && !isNameValid,
                        errorText = "El nombre es obligatorio"
                    )

                    FormTextField(
                        label = "NIT / ID IDENTIFICACIÓN",
                        value = nit,
                        onValueChange = { nit = it },
                        placeholder = "1234567-8",
                        isDarkTheme = isDarkTheme,
                        isError = showValidationErrors && !isNitValid,
                        errorText = "ID demasiado corto"
                    )

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color.Black.copy(alpha = 0.05f))

                    Text(
                        "INFORMACIÓN DE CONTACTO",
                        modifier = Modifier.fillMaxWidth(),
                        style = MaterialTheme.typography.labelSmall,
                        color = cianTech,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )

                    FormTextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = "correo@ejemplo.com",
                        leadingIcon = Icons.Default.Mail,
                        isDarkTheme = isDarkTheme,
                        isError = showValidationErrors && trimmedEmail.isNotEmpty() && !trimmedEmail.matches(emailRegex),
                        errorText = "Correo inválido"
                    )

                    FormTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        placeholder = "+591 ---- ----",
                        leadingIcon = Icons.Default.Call,
                        isDarkTheme = isDarkTheme
                    )

                    FormTextField(
                        value = address,
                        onValueChange = { address = it },
                        placeholder = "Dirección fiscal o de oficina",
                        leadingIcon = Icons.Default.LocationOn,
                        isDarkTheme = isDarkTheme
                    )

                    // Priority Switch
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = if (isDarkTheme) Color.White.copy(alpha = 0.03f) else Color.Black.copy(alpha = 0.02f),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                Icon(Icons.Default.Verified, null, tint = Color(0xFFFFA726))
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        "CLIENTE PRIORITARIO",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (isDarkTheme) Color.White else Color.Black,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        "Asignar estatus VIP",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (isDarkTheme) Color.White.copy(alpha = 0.5f) else Color.Gray,
                                        fontSize = 10.sp
                                    )
                                }
                            }
                            Switch(
                                checked = isPriority,
                                onCheckedChange = { isPriority = it },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = cianTech,
                                    uncheckedThumbColor = Color.Gray,
                                    uncheckedTrackColor = Color.Transparent
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Guardar Button
                    Button(
                        onClick = {
                            showValidationErrors = true
                            if (isFormValid) {
                                onSave(trimmedName, trimmedNit, phone.trim(), trimmedEmail, address.trim(), isPriority, imagePath)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp)
                            .shadow(20.dp, RoundedCornerShape(32.dp), spotColor = cianTech),
                        shape = RoundedCornerShape(32.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = cianTech)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                if (isEditing) "ACTUALIZAR CLIENTE" else "GUARDAR CLIENTE",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    letterSpacing = 1.5.sp,
                                    color = Color.Black
                                )
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Icon(Icons.AutoMirrored.Filled.Send, null, tint = Color.Black)
                        }
                    }
                }
            }
        }

        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp)
            ) {
                Box(modifier = Modifier.size(8.dp).background(cianTech, CircleShape).blur(4.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    "LA INFORMACIÓN SE SINCRONIZARÁ CON LA BÓVEDA CENTRAL",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isDarkTheme) Color.White.copy(alpha = 0.5f) else Color.Gray,
                    fontSize = 9.sp,
                    letterSpacing = 1.sp
                )
            }
        }

        item { Spacer(modifier = Modifier.height(100.dp)) }
    }
}

@Composable
fun FormTextField(
    label: String? = null,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    leadingIcon: ImageVector? = null,
    isDarkTheme: Boolean,
    isError: Boolean = false,
    errorText: String? = null
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (label != null) {
            Text(
                label,
                style = MaterialTheme.typography.labelSmall,
                color = if (isDarkTheme) Color.White.copy(alpha = 0.6f) else Color.Gray,
                fontWeight = FontWeight.Bold
            )
        }
        TextField(
            value = value,
            onValueChange = onValueChange,
            isError = isError,
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    0.5.dp,
                    if (isError) Color.Red else if (isDarkTheme) Color.White.copy(alpha = 0.1f) else Color.Black.copy(alpha = 0.1f),
                    RoundedCornerShape(24.dp)
                ),
            placeholder = { Text(placeholder, color = if (isDarkTheme) Color.White.copy(alpha = 0.2f) else Color.Gray) },
            leadingIcon = if (leadingIcon != null) {
                { Icon(leadingIcon, null, tint = if (isDarkTheme) Color(0xFF4DD0E1).copy(alpha = 0.6f) else Color.Gray) }
            } else null,
            supportingText = if (isError && errorText != null) {
                { Text(errorText, color = Color.Red, fontSize = 10.sp) }
            } else null,
            shape = RoundedCornerShape(24.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color.White,
                unfocusedContainerColor = if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                focusedTextColor = if (isDarkTheme) Color.White else Color.Black,
                unfocusedTextColor = if (isDarkTheme) Color.White else Color.Black,
                errorContainerColor = if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color.White,
                errorIndicatorColor = Color.Transparent
            )
        )
    }
}


@Composable
fun LoadingStateIndicator(isDarkTheme: Boolean) {
    val transition = rememberInfiniteTransition(label = "rotation")
    val rotation by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )

    val cianTech = Color(0xFF4DD0E1)
    val pulsing by transition.animateFloat(
        initialValue = 0.5f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulsing"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Rotating Circle Spinner
        Box(
            modifier = Modifier
                .size(48.dp)
                .rotate(rotation)
        ) {
            Canvas(modifier = Modifier.size(48.dp)) {
                drawCircle(
                    color = cianTech.copy(alpha = 0.3f * pulsing),
                    radius = size.width / 2 * 0.6f
                )
                drawCircle(
                    color = cianTech,
                    radius = size.width / 2 * 0.2f
                )
            }
        }

        // Loading Text
        Text(
            "Cargando clientes...",
            color = if (isDarkTheme) Color.White.copy(alpha = 0.7f) else Color.Black.copy(alpha = 0.6f),
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun ShimmerClientCard(isDarkTheme: Boolean) {
    val transition = rememberInfiniteTransition(label = "shimmer")
    val shimmerAlpha by transition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.8f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "shimmerAlpha"
    )

    val shimmerColor = if (isDarkTheme) Color.White.copy(alpha = shimmerAlpha * 0.15f) else Color.Black.copy(alpha = shimmerAlpha * 0.08f)

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .shadow(if (isDarkTheme) 0.dp else 4.dp, RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        color = if (isDarkTheme) Color.White.copy(alpha = 0.05f) else Color.White,
        border = BorderStroke(1.dp, if (isDarkTheme) Color.White.copy(alpha = 0.1f) else Color.Black.copy(alpha = 0.05f))
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            // Header Row with Avatar and Name
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(shimmerColor, RoundedCornerShape(16.dp))
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(
                        modifier = Modifier
                            .width(140.dp)
                            .height(16.dp)
                            .background(shimmerColor, RoundedCornerShape(8.dp))
                    )
                    Box(
                        modifier = Modifier
                            .width(100.dp)
                            .height(12.dp)
                            .background(shimmerColor, RoundedCornerShape(6.dp))
                    )
                }
            }
            Spacer(modifier = Modifier.height(20.dp))

            // Contact Info Skeleton
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.75f)
                        .height(12.dp)
                        .background(shimmerColor, RoundedCornerShape(6.dp))
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.65f)
                        .height(12.dp)
                        .background(shimmerColor, RoundedCornerShape(6.dp))
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ClientDirectoryPreview() {
    ClickBillTheme {
        ClientDirectoryScreen()
    }
}
