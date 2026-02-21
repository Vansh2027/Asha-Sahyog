package com.vansh.ashasahayak.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vansh.ashasahayak.R
import com.vansh.ashasahayak.ui.theme.*

@Composable
fun SplashScreen(
    onNavigateToLogin: () -> Unit
) {
    // Animation for logo pulse
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_scale"
    )

    // Navigate after delay
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(3000)
        onNavigateToLogin()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LightBackground)
    ) {
        // Decorative background circles
        Box(
            modifier = Modifier
                .size(250.dp)
                .offset((-80).dp, (-80).dp)
                .alpha(0.05f)
                .background(
                    color = PrimaryBlue,
                    shape = CircleShape
                )
        )
        
        Box(
            modifier = Modifier
                .size(320.dp)
                .align(Alignment.BottomEnd)
                .offset(80.dp, 100.dp)
                .alpha(0.05f)
                .background(
                    color = PrimaryBlue,
                    shape = CircleShape
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.weight(1f))

            // Logo Container
            Box(
                modifier = Modifier
                    .size(160.dp)
                    .scale(pulseScale),
                contentAlignment = Alignment.Center
            ) {
                // Glow effect
                Box(
                    modifier = Modifier
                        .size(160.dp)
                        .alpha(0.1f)
                        .background(
                            color = PrimaryBlue,
                            shape = CircleShape
                        )
                )

                // Logo (Replace with actual logo resource)
                Surface(
                    modifier = Modifier.size(128.dp),
                    shape = CircleShape,
                    color = White,
                    shadowElevation = 8.dp
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        // Placeholder for logo
                        Text(
                            text = "E-ASHA",
                            style = MaterialTheme.typography.titleLarge,
                            color = PrimaryBlue,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // App Name
            Text(
                text = "ASHA Sahayak",
                style = MaterialTheme.typography.headlineLarge,
                color = DarkBlue,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Tagline
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "GOVERNMENT OF INDIA",
                    style = MaterialTheme.typography.labelSmall,
                    color = Slate500,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 1.5.sp
                )

                Box(
                    modifier = Modifier
                        .width(32.dp)
                        .height(4.dp)
                        .background(
                            color = PrimaryBlue.copy(alpha = 0.3f),
                            shape = MaterialTheme.shapes.extraLarge
                        )
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // Loading Indicator Section
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 40.dp)
            ) {
                Text(
                    text = "Initializing...",
                    style = MaterialTheme.typography.labelSmall,
                    color = Slate400,
                    fontWeight = FontWeight.SemiBold
                )

                LinearProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth(0.6f)
                        .height(6.dp),
                    color = PrimaryBlue,
                    trackColor = PrimaryBlue.copy(alpha = 0.1f)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Footer
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.alpha(0.6f)
                ) {
                    // Government emblem placeholder
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .background(
                                color = PrimaryBlue.copy(alpha = 0.2f),
                                shape = CircleShape
                            )
                    )

                    Divider(
                        modifier = Modifier
                            .width(1.dp)
                            .height(24.dp),
                        color = Slate300
                    )

                    Text(
                        text = "NATIONAL HEALTH\nMISSION",
                        style = MaterialTheme.typography.labelSmall,
                        color = Slate500,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 14.sp
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "© 2024 NHM. All rights reserved.",
                    style = MaterialTheme.typography.labelSmall,
                    color = Slate400
                )
            }
        }
    }
}
