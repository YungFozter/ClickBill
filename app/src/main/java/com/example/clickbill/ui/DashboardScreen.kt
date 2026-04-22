/*package com.example.clickbill.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.clickbill.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen() {
    val auroraBrush = Brush.linearGradient(
        colors = listOf(
            Color(0xFF0D47A1).copy(alpha = 0.05f),
            Color(0xFF4DD0E1).copy(alpha = 0.08f),
            Color(0xFFF5F5F5)
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = CircleShape,
                            color = Color(0xFFE2E2E2),
                            modifier = Modifier.size(40.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.AccountBalance,
                                    contentDescription = null,
                                    tint = PrimaryBlue,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            "Ledger",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        BadgedBox(badge = { Badge { } }) {
                            Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                        }
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                        shape = CircleShape,
                        modifier = Modifier.size(40.dp),
                        color = Color.LightGray
                    ) {
                        // Profile image placeholder
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF6DEBFD).copy(alpha = 0.12f)
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFF6DEBFD).copy(alpha = 0.12f)
            ) {
                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Icon(Icons.Default.Home, null) },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Default.Description, null) },
                    label = { Text("Invoices") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Default.Group, null) },
                    label = { Text("Clients") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Default.Settings, null) },
                    label = { Text("Settings") }
                )
            }
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { },
                containerColor = PrimaryBlue,
                contentColor = Color.White,
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Add, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("New Invoice")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(auroraBrush)
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF56D7E9))
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Live Updates Active",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Gray
                        )
                    }
                    Text(
                        "Overview",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    BalanceCard(
                        title = "Total Balance",
                        amount = "$4,520.00",
                        isMain = true
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        BalanceCard(
                            title = "Pending",
                            amount = "$1,200.00",
                            icon = Icons.Default.Schedule,
                            modifier = Modifier.weight(1f)
                        )
                        BalanceCard(
                            title = "Paid",
                            amount = "$3,320.00",
                            icon = Icons.Default.CheckCircle,
                            iconTint = SecondaryTeal,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            item {
                Text(
                    "Recent Transactions",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Medium
                )
            }

            items(3) { index ->
                TransactionItem(index)
            }

            item {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    TextButton(onClick = { }) {
                        Text("View All Transactions", color = PrimaryBlue)
                    }
                }
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}

@Composable
fun BalanceCard(
    title: String,
    amount: String,
    isMain: Boolean = false,
    icon: ImageVector? = null,
    iconTint: Color = Color.Gray,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = if (isMain) Color.White else Color(0xFFF3F3F3)
        ),
        elevation = if (isMain) CardDefaults.cardElevation(defaultElevation = 2.dp) else CardDefaults.cardElevation(0.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(title, style = MaterialTheme.typography.labelMedium, color = Color.Gray)
                icon?.let { Icon(it, null, modifier = Modifier.size(16.dp), tint = iconTint) }
            }
            Text(
                amount,
                style = if (isMain) MaterialTheme.typography.headlineLarge else MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = if (iconTint != Color.Gray && !isMain) iconTint else TextOnSurface
            )
        }
    }
}

data class TransactionData(
    val name: String,
    val id: String,
    val date: String,
    val amount: String,
    val status: String,
    val color: Color
)

@Composable
fun TransactionItem(index: Int) {
    val data = when(index) {
        0 -> TransactionData("Acme Corp", "INV-2023-001", "Oct 24, 2023", "$1,500.00", "Paid", SecondaryTeal)
        1 -> TransactionData("Globex Inc.", "INV-2023-002", "Oct 22, 2023", "$850.00", "Pending", Color.Gray)
        else -> TransactionData("Initech", "INV-2023-003", "Sep 15, 2023", "$350.00", "Overdue", Color.Red)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF3F3F3)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Status Indicator Line
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(40.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(data.color)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(data.name, fontWeight = FontWeight.SemiBold)
                Text("${data.id} • ${data.date}", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(data.amount, fontWeight = FontWeight.SemiBold)
                Text(data.status, style = MaterialTheme.typography.labelSmall, color = data.color)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardPreview() {
    ClickBillTheme {
        DashboardScreen()
    }
}
*/