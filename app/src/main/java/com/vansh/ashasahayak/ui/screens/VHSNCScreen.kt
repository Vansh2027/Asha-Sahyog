package com.vansh.ashasahayak.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.vansh.ashasahayak.ui.theme.*

data class VHSNCMenuItem(
    val title: String,
    val titleEnglish: String,
    val icon: ImageVector,
    val route: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VHSNCScreen(
    onBackPressed: () -> Unit,
    onMenuItemClick: (String) -> Unit
) {
    var selectedNavItem by remember { mutableStateOf(1) }

    val menuItems = listOf(
        VHSNCMenuItem(
            title = "बैठक का विवरण",
            titleEnglish = "Meeting Details",
            icon = Icons.Default.CalendarMonth,
            route = "meeting"
        ),
        VHSNCMenuItem(
            title = "सदस्यों की सूची",
            titleEnglish = "Member List",
            icon = Icons.Default.Group,
            route = "members"
        ),
        VHSNCMenuItem(
            title = "मासिक कार्य योजना",
            titleEnglish = "Monthly Action Plan",
            icon = Icons.Default.AssignmentTurnedIn,
            route = "action_plan"
        ),
        VHSNCMenuItem(
            title = "व्यय का विवरण",
            titleEnglish = "Expenditure Details",
            icon = Icons.Default.AccountBalanceWallet,
            route = "expenditure"
        ),
        VHSNCMenuItem(
            title = "महत्वपूर्ण दस्तावेज",
            titleEnglish = "Documents",
            icon = Icons.Default.Description,
            route = "documents"
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            modifier = Modifier.size(32.dp),
                            color = White,
                            shape = CircleShape
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "E",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = PrimaryBlue,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Text(
                            text = "वीएचएसएनसी",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackPressed) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PrimaryBlue,
                    titleContentColor = White
                )
            )
        },
        bottomBar = {
            VHSNCBottomNavigationBar(
                selectedItem = selectedNavItem,
                onItemSelected = { selectedNavItem = it }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(LightBackground)
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
                ) {
                    Text(
                        text = "ग्राम स्वास्थ्य स्वच्छता एवं पोषण समिति",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = Slate900
                    )
                    Text(
                        text = "कृपया नीचे दिए गए विकल्पों में से एक चुनें",
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate500
                    )
                }
            }

            items(menuItems) { item ->
                VHSNCMenuCard(
                    menuItem = item,
                    onClick = { onMenuItemClick(item.route) }
                )
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = PrimaryBlue.copy(alpha = 0.05f)
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = PrimaryBlue
                        )

                        Column(
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "अगली बैठक का संभावित दिनांक:",
                                style = MaterialTheme.typography.bodySmall,
                                color = Slate700
                            )
                            Text(
                                text = "25 अक्टूबर 2023",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun VHSNCMenuCard(
    menuItem: VHSNCMenuItem,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp,
            hoveredElevation = 4.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(48.dp),
                color = SoftBlue,
                shape = CircleShape
            ) {
                Icon(
                    imageVector = menuItem.icon,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.padding(12.dp)
                )
            }

            Text(
                text = menuItem.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Medium,
                color = Slate800,
                modifier = Modifier.weight(1f)
            )

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Navigate",
                tint = Slate400
            )
        }
    }
}

@Composable
fun VHSNCBottomNavigationBar(
    selectedItem: Int,
    onItemSelected: (Int) -> Unit
) {
    NavigationBar(
        containerColor = White,
        tonalElevation = 8.dp
    ) {
        NavigationBarItem(
            icon = {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "होम"
                )
            },
            label = {
                Text(
                    text = "होम",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = if (selectedItem == 0) FontWeight.Bold else FontWeight.Medium
                )
            },
            selected = selectedItem == 0,
            onClick = { onItemSelected(0) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = PrimaryBlue,
                selectedTextColor = PrimaryBlue,
                indicatorColor = SoftBlue,
                unselectedIconColor = Slate500,
                unselectedTextColor = Slate500
            )
        )

        NavigationBarItem(
            icon = {
                Icon(
                    imageVector = Icons.Default.Task,
                    contentDescription = "कार्य"
                )
            },
            label = {
                Text(
                    text = "कार्य",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = if (selectedItem == 1) FontWeight.Bold else FontWeight.Medium
                )
            },
            selected = selectedItem == 1,
            onClick = { onItemSelected(1) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = PrimaryBlue,
                selectedTextColor = PrimaryBlue,
                indicatorColor = SoftBlue,
                unselectedIconColor = Slate500,
                unselectedTextColor = Slate500
            )
        )

        NavigationBarItem(
            icon = {
                Icon(
                    imageVector = Icons.Default.BarChart,
                    contentDescription = "रिपोर्ट"
                )
            },
            label = {
                Text(
                    text = "रिपोर्ट",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = if (selectedItem == 2) FontWeight.Bold else FontWeight.Medium
                )
            },
            selected = selectedItem == 2,
            onClick = { onItemSelected(2) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = PrimaryBlue,
                selectedTextColor = PrimaryBlue,
                indicatorColor = SoftBlue,
                unselectedIconColor = Slate500,
                unselectedTextColor = Slate500
            )
        )

        NavigationBarItem(
            icon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "प्रोफ़ाइल"
                )
            },
            label = {
                Text(
                    text = "प्रोफ़ाइल",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = if (selectedItem == 3) FontWeight.Bold else FontWeight.Medium
                )
            },
            selected = selectedItem == 3,
            onClick = { onItemSelected(3) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = PrimaryBlue,
                selectedTextColor = PrimaryBlue,
                indicatorColor = SoftBlue,
                unselectedIconColor = Slate500,
                unselectedTextColor = Slate500
            )
        )
    }
}
