package com.example.clickbill.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BottomNavigationBar(
    currentScreen: String,
    onHomeClick: () -> Unit,
    onClientsClick: () -> Unit,
    onProductsClick: () -> Unit,
    onHistoryClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(88.dp)
            .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)),
        color = Color(0xFF1A1C1C).copy(alpha = 0.85f)
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavBarItem(Icons.Default.Home, "Home", currentScreen == "Home", onClick = onHomeClick)
            NavBarItem(Icons.Default.Group, "Clients", currentScreen == "Clients", onClick = onClientsClick)
            NavBarItem(Icons.Default.Inventory2, "Products", currentScreen == "Products", onClick = onProductsClick)
            NavBarItem(Icons.Default.History, "History", currentScreen == "History", onClick = onHistoryClick)
            NavBarItem(Icons.Default.Settings, "Settings", currentScreen == "Settings", onClick = onSettingsClick)
        }
    }
}

@Composable
fun NavBarItem(icon: ImageVector, label: String, selected: Boolean, onClick: () -> Unit) {
    val cianTech = Color(0xFF4DD0E1)
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .then(if (selected) Modifier.background(cianTech.copy(alpha = 0.1f)) else Modifier)
            .padding(8.dp)
    ) {
        Icon(icon, null, tint = if (selected) cianTech else Color.Gray, modifier = Modifier.size(24.dp))
        Text(label, style = MaterialTheme.typography.labelSmall, color = if (selected) cianTech else Color.Gray, fontSize = 10.sp)
    }
}
