package com.dropora.app.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dropora.app.ui.theme.DroporaBlue
import com.dropora.app.ui.theme.DroporaBlueDark
import com.dropora.app.ui.theme.DroporaBlueLight
import com.dropora.app.ui.theme.DroporaOrange
import com.dropora.app.ui.theme.DroporaWhite
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val logoScale = remember { Animatable(0.4f) }
    val logoAlpha = remember { Animatable(0f) }
    val textAlpha = remember { Animatable(0f) }
    val textOffsetY = remember { Animatable(24f) }

    val pulseTransition = rememberInfiniteTransition(label = "splashPulse")
    val pulseScale by pulseTransition.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 700, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )

    LaunchedEffect(Unit) {
        launch {
            logoAlpha.animateTo(1f, animationSpec = tween(durationMillis = 500))
        }
        launch {
            logoScale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
        }
        delay(350)
        launch {
            textAlpha.animateTo(1f, animationSpec = tween(durationMillis = 500))
        }
        launch {
            textOffsetY.animateTo(0f, animationSpec = tween(durationMillis = 500, easing = FastOutSlowInEasing))
        }
        delay(1750)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(DroporaBlueDark, DroporaBlue)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .scale(logoScale.value)
                    .alpha(logoAlpha.value),
                contentAlignment = Alignment.Center
            ) {
                DroporaLogoMark(modifier = Modifier.size(120.dp))
            }

            Spacer(modifier = Modifier.height(22.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .alpha(textAlpha.value)
                    .offset(y = textOffsetY.value.dp)
            ) {
                Text(
                    text = "Dropora",
                    fontSize = 38.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.5.sp,
                    color = DroporaWhite
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Drop notes, links & files instantly",
                    style = MaterialTheme.typography.bodyMedium,
                    color = DroporaBlueLight
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.alpha(textAlpha.value)
            ) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .scale(pulseScale)
                        .clip(CircleShape)
                        .background(DroporaOrange)
                )
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(DroporaWhite.copy(alpha = 0.8f))
                )
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .scale(pulseScale)
                        .clip(CircleShape)
                        .background(DroporaOrange)
                )
            }
        }
    }
}

@Composable
private fun DroporaLogoMark(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Outer translucent ring
        drawCircle(
            color = DroporaWhite.copy(alpha = 0.14f),
            radius = w * 0.48f,
            center = Offset(w / 2f, h / 2f)
        )

        // Inner crisp white badge
        drawCircle(
            color = DroporaWhite,
            radius = w * 0.39f,
            center = Offset(w / 2f, h / 2f)
        )

        // Stylized droplet shape
        val droplet = Path().apply {
            moveTo(w * 0.5f, h * 0.23f)
            cubicTo(
                w * 0.68f, h * 0.45f,
                w * 0.72f, h * 0.60f,
                w * 0.5f, h * 0.76f
            )
            cubicTo(
                w * 0.28f, h * 0.60f,
                w * 0.32f, h * 0.45f,
                w * 0.5f, h * 0.23f
            )
            close()
        }
        drawPath(
            path = droplet,
            brush = Brush.verticalGradient(
                colors = listOf(DroporaBlue, DroporaBlueDark)
            )
        )

        // Subtle white highlight arc inside droplet
        val shine = Path().apply {
            moveTo(w * 0.44f, h * 0.44f)
            quadraticTo(w * 0.39f, h * 0.54f, w * 0.44f, h * 0.63f)
        }
        drawPath(
            path = shine,
            color = DroporaWhite.copy(alpha = 0.65f),
            style = Stroke(width = w * 0.032f, cap = StrokeCap.Round)
        )

        // Orange accent spark at top-right of droplet
        drawCircle(
            color = DroporaOrange,
            radius = w * 0.085f,
            center = Offset(w * 0.71f, h * 0.29f)
        )
        drawCircle(
            color = DroporaWhite,
            radius = w * 0.03f,
            center = Offset(w * 0.73f, h * 0.27f)
        )
    }
}
