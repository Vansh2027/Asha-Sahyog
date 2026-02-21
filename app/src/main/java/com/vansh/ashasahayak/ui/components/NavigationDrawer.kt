package com.vansh.ashasahayak.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vansh.ashasahayak.ui.theme.*

data class DrawerMenuItem(
    val title: String,
    val icon: ImageVector,
    val route: String,
    val isSelected: Boolean = false
)

@Composable
fun AppNavigationDrawer(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    ModalDrawerSheet(
        modifier = modifier.width(300.dp),
        drawerContainerColor = White
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header Section
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(PrimaryBlue)
                    .padding(24.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Profile Image/Logo
                        Surface(
                            modifier = Modifier.size(64.dp),
                            color = White,
                            shape = CircleShape,
                            shadowElevation = 4.dp
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "E",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = PrimaryBlue,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Sunita Sharma",
                            style = MaterialTheme.typography.titleLarge,
                            color = White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "ID: ASH88231",
                            style = MaterialTheme.typography.bodyMedium,
                            color = White.copy(alpha = 0.8f),
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            // Menu Items
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val menuItems = listOf(
                    DrawerMenuItem(
                        title = "Dashboard",
                        icon = Icons.Default.Dashboard,
                        route = "dashboard",
                        isSelected = currentRoute == "dashboard"
                    ),
                    DrawerMenuItem(
                        title = "ASHA",
                        icon = Icons.Default.Groups,
                        route = "asha",
                        isSelected = currentRoute == "asha"
                    ),
                    DrawerMenuItem(
                        title = "VHSC",
                        icon = Icons.Default.MedicalServices,
                        route = "vhsc",
                        isSelected = currentRoute == "vhsc"
                    ),
                    DrawerMenuItem(
                        title = "History",
                        icon = Icons.Default.History,
                        route = "history",
                        isSelected = currentRoute == "history"
                    )
                )

                menuItems.forEach { item ->
                    DrawerMenuItemView(
                        item = item,
                        onClick = { onNavigate(item.route) }
                    )
                }

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 16.dp),
                    color = Slate100
                )

                // Logout Button
                DrawerMenuItemView(
                    item = DrawerMenuItem(
                        title = "Logout",
                        icon = Icons.Default.Logout,
                        route = "logout"
                    ),
                    onClick = onLogout,
                    isLogout = true
                )
            }

            // Bottom Brand
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.alpha(0.4f)
                ) {
                    Icon(
                        imageVector = Icons.Default.HealthAndSafety,
                        contentDescription = null,
                        tint = PrimaryBlue,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "ASHA SAHAYAK",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Slate900,
                        letterSpacing = 1.5.sp
                    )
                }
            }
        }
    }
}

@Composable
fun DrawerMenuItemView(
    item: DrawerMenuItem,
    onClick: () -> Unit,
    isLogout: Boolean = false
) {
    val backgroundColor = when {
        item.isSelected -> SoftBlue
        else -> Color.Transparent
    }

    val iconColor = when {
        isLogout -> Red600
        item.isSelected -> PrimaryBlue
        else -> Slate500
    }

    val textColor = when {
        isLogout -> Red600
        item.isSelected -> PrimaryBlue
        else -> Slate700
    }

    val textWeight = if (item.isSelected) FontWeight.SemiBold else FontWeight.Medium

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick),
        color = backgroundColor
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = item.title,
                tint = iconColor
            )

            Text(
                text = item.title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = textWeight,
                color = textColor
            )
        }
    }
}
