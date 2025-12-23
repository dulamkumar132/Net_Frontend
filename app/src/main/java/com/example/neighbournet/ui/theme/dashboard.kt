package com.example.neighbournet.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.Help
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen(
    userName: String = "Rahul",
    onProfileClick: () -> Unit
) {
    Scaffold(
        bottomBar = {
            DashboardBottomBar(
                onProfileClick = onProfileClick
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {

            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Welcome, $userName",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Your RWA at a glance",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
                Icon(Icons.Default.Search, contentDescription = "Search")
            }

            Spacer(modifier = Modifier.height(24.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(dashboardItems) { item ->
                    DashboardCard(item)
                }
            }
        }
    }
}

@Composable
fun DashboardCard(item: DashboardItem) {
    Column(
        modifier = Modifier
            .aspectRatio(1f)
            .background(item.color, MaterialTheme.shapes.medium)
            .clickable { }
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = item.icon,
            contentDescription = item.title,
            tint = Color.White,
            modifier = Modifier.size(28.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = item.title,
            color = Color.White,
            fontWeight = FontWeight.SemiBold
        )
    }
}

data class DashboardItem(
    val title: String,
    val icon: ImageVector,
    val color: Color
)

val dashboardItems = listOf(
    DashboardItem("Chats", Icons.AutoMirrored.Filled.Chat, Color(0xFF4F8EF7)),
    DashboardItem("Complaints", Icons.Default.Report, Color(0xFFFF8A65)),
    DashboardItem("Announcements", Icons.Default.Campaign, Color(0xFF7E57C2)),
    DashboardItem("Polls", Icons.Default.Poll, Color(0xFF26A69A)),
    DashboardItem("SOS", Icons.Default.Warning, Color(0xFFE53935)),
    DashboardItem("SkillSwap", Icons.Default.Build, Color(0xFFAB47BC)),
    DashboardItem("Share Items", Icons.Default.Share, Color(0xFF43A047)),
    DashboardItem("Request Help", Icons.AutoMirrored.Filled.Help, Color(0xFF29B6F6)),
    DashboardItem("Events", Icons.Default.Event, Color(0xFFEC407A)),
    DashboardItem("Visitors", Icons.Default.Badge, Color(0xFF5C6BC0)),
    DashboardItem("Payments", Icons.Default.Payments, Color(0xFF26C6DA)),
    DashboardItem("Amenities", Icons.Default.Pool, Color(0xFFFF7043))
)

@Composable
fun DashboardBottomBar(
    onProfileClick: () -> Unit
) {
    NavigationBar {
        NavigationBarItem(
            selected = true,
            onClick = { },
            icon = { Icon(Icons.Default.Home, null) },
            label = { Text("Home") }
        )

        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.AutoMirrored.Filled.Chat, null) },
            label = { Text("Chats") }
        )

        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.Default.Notifications, null) },
            label = { Text("Alerts") }
        )

        NavigationBarItem(
            selected = false,
            onClick = onProfileClick,
            icon = { Icon(Icons.Default.Person, null) },
            label = { Text("Profile") }
        )
    }
}
