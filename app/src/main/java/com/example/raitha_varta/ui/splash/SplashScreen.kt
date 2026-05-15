package com.example.raitha_varta.ui.splash

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.raitha_varta.ui.theme.*
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.sin

/**
 * Premium animated splash screen for Raitha Varta.
 * Displays app branding with agricultural-themed animations
 * before transitioning to the main content.
 */
@Composable
fun SplashScreen(
    onSplashFinished: () -> Unit
) {
    var startAnimation by remember { mutableStateOf(false) }
    var showSubtitle by remember { mutableStateOf(false) }
    var showTagline by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        startAnimation = true
        delay(600)
        showSubtitle = true
        delay(400)
        showTagline = true
        delay(1500)
        onSplashFinished()
    }

    // Background pulse animation
    val infiniteTransition = rememberInfiniteTransition(label = "splash_pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    // Floating particles animation
    val particleOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "particles"
    )

    // Logo entrance animation
    val logoScale by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "logo_scale"
    )

    val logoRotation by animateFloatAsState(
        targetValue = if (startAnimation) 0f else -180f,
        animationSpec = tween(1000, easing = FastOutSlowInEasing),
        label = "logo_rotation"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        SplashGradientStart,
                        SplashGradientMid,
                        SplashGradientEnd
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Animated background particles (floating leaves effect)
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Draw floating golden dots (like seeds/pollen)
            for (i in 0..15) {
                val phase = (i * 0.3f + particleOffset * 2 * PI.toFloat())
                val x = (w * (i * 0.06f + 0.05f)) % w
                val y = (h * (sin(phase) * 0.1f + (i * 0.06f))) % h
                val radius = (3f + (i % 4) * 2f)
                val alpha = (0.15f + (sin(phase) * 0.1f)).coerceIn(0f, 0.35f)

                drawCircle(
                    color = Color(0xFFFFD54F).copy(alpha = alpha),
                    radius = radius,
                    center = Offset(x, y)
                )
            }

            // Draw subtle wave pattern at the bottom
            val wavePath = Path().apply {
                moveTo(0f, h * 0.85f)
                for (x in 0..w.toInt() step 20) {
                    val waveY = h * 0.85f + sin((x * 0.02f + particleOffset * 2 * PI).toFloat()) * 20f
                    lineTo(x.toFloat(), waveY)
                }
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }
            drawPath(
                path = wavePath,
                color = Color.White.copy(alpha = 0.05f)
            )
        }

        // Pulsing glow behind the logo
        Box(
            modifier = Modifier
                .size(200.dp)
                .scale(pulseScale)
                .alpha(0.15f)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            SplashAccent,
                            Color.Transparent
                        )
                    )
                )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 48.dp)
        ) {
            // Animated Logo Circle
            Surface(
                modifier = Modifier
                    .size(120.dp)
                    .scale(logoScale)
                    .rotate(logoRotation),
                shape = CircleShape,
                color = Color.White.copy(alpha = 0.15f),
                shadowElevation = 16.dp
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.White.copy(alpha = 0.2f),
                                    Color.White.copy(alpha = 0.05f)
                                )
                            )
                        )
                ) {
                    Icon(
                        imageVector = Icons.Default.Eco,
                        contentDescription = null,
                        modifier = Modifier.size(56.dp),
                        tint = SplashAccent
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // App Title
            AnimatedVisibility(
                visible = startAnimation,
                enter = fadeIn(tween(800)) + slideInVertically(
                    initialOffsetY = { 40 },
                    animationSpec = tween(800, easing = FastOutSlowInEasing)
                )
            ) {
                Text(
                    text = "Raitha Varta",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    color = SplashTextPrimary,
                    letterSpacing = 1.sp
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Kannada Title
            AnimatedVisibility(
                visible = showSubtitle,
                enter = fadeIn(tween(600)) + slideInVertically(
                    initialOffsetY = { 30 },
                    animationSpec = tween(600, easing = FastOutSlowInEasing)
                )
            ) {
                Text(
                    text = "ರೈತ ವಾರ್ತೆ",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Medium,
                    color = SplashAccent,
                    letterSpacing = 2.sp
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Tagline
            AnimatedVisibility(
                visible = showTagline,
                enter = fadeIn(tween(800))
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    // Accent divider line
                    Box(
                        modifier = Modifier
                            .width(60.dp)
                            .height(2.dp)
                            .clip(RoundedCornerShape(1.dp))
                            .background(SplashAccent.copy(alpha = 0.6f))
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Daily 1-Minute Tips for Smart Farming",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal,
                        color = SplashTextSecondary.copy(alpha = 0.8f),
                        textAlign = TextAlign.Center,
                        letterSpacing = 0.5.sp
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "ಬುದ್ಧಿವಂತ ಕೃಷಿಗೆ ಪ್ರತಿದಿನ 1-ನಿಮಿಷದ ಸಲಹೆ",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Normal,
                        color = SplashTextSecondary.copy(alpha = 0.6f),
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(60.dp))

            // Bottom loading indicator
            AnimatedVisibility(
                visible = showTagline,
                enter = fadeIn(tween(400))
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White.copy(alpha = 0.1f)
                ) {
                    Text(
                        text = "Krishi Vigyana Kendra",
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = SplashTextSecondary.copy(alpha = 0.5f),
                        letterSpacing = 1.sp
                    )
                }
            }
        }
    }
}
