package com.vansh.ashasahayak

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vansh.ashasahayak.ui.components.AppNavigationDrawer
import com.vansh.ashasahayak.ui.screens.*
import com.vansh.ashasahayak.ui.theme.ASHASahayakTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ASHASahayakTheme(dynamicColor = false) {
                ASHASahayakApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ASHASahayakApp() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = drawerState.isOpen,
        drawerContent = {
            AppNavigationDrawer(
                currentRoute = navController.currentBackStackEntry?.destination?.route ?: "dashboard",
                onNavigate = { route ->
                    scope.launch {
                        drawerState.close()
                        navController.navigate(route) {
                            popUpTo("dashboard") { inclusive = false }
                            launchSingleTop = true
                        }
                    }
                },
                onLogout = {
                    scope.launch {
                        drawerState.close()
                        navController.navigate("login") {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                }
            )
        }
    ) {
        NavHost(
            navController = navController,
            startDestination = "splash",
            modifier = Modifier.fillMaxSize()
        ) {
            composable("splash") {
                SplashScreen(
                    onNavigateToLogin = {
                        navController.navigate("login") {
                            popUpTo("splash") { inclusive = true }
                        }
                    }
                )
            }

            composable("login") {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate("dashboard") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                )
            }

            composable("dashboard") {
                DashboardScreen(
                    onMenuClick = {
                        scope.launch {
                            drawerState.open()
                        }
                    },
                    onNavigateToASHA = {
                        navController.navigate("asha")
                    },
                    onNavigateToProfile = {
                        navController.navigate("profile")
                    }
                )
            }

            composable("asha") {
                ASHAModuleScreen(
                    onBackPressed = {
                        navController.popBackStack()
                    },
                    onModuleClick = { route ->
                        // Handle module navigation
                    }
                )
            }

            composable("profile") {
                ProfileScreen(
                    onBackPressed = {
                        navController.popBackStack()
                    },
                    onLogout = {
                        navController.navigate("login") {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }

            composable("attendance") {
                AttendanceScreen(
                    onBackPressed = {
                        navController.popBackStack()
                    }
                )
            }

            composable("vhsc") {
                VHSNCScreen(
                    onBackPressed = {
                        navController.popBackStack()
                    },
                    onMenuItemClick = { route ->
                        // Handle VHSNC menu item navigation
                    }
                )
            }

            composable("history") {
                DashboardScreen(
                    onMenuClick = {
                        scope.launch {
                            drawerState.open()
                        }
                    },
                    onNavigateToASHA = {
                        navController.navigate("asha")
                    },
                    onNavigateToProfile = {
                        navController.navigate("profile")
                    }
                )
            }
        }
    }
}