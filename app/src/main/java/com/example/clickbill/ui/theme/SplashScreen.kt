package com.example.clickbill.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.clickbill.ui.theme.ClickBillTheme
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onAnimationFinish: () -> Unit) {
    val progress = remember { Animatable(0f) }
    val pathMeasure = remember { PathMeasure() }
    
    LaunchedEffect(Unit) {
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 4000, easing = LinearEasing)
        )
        delay(800)
        onAnimationFinish()
    }

    val darkBlue = Color(0xFF040C16)
    val lightBlue = Color(0xFF1A5F7A)
    val currentBgColor = lerp(darkBlue, lightBlue, progress.value)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.radialGradient(
                    colors = listOf(currentBgColor.copy(alpha = 0.8f), darkBlue),
                    center = Offset.Unspecified,
                    radius = 2500f * progress.value.coerceAtLeast(0.1f)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        val logoAlpha by animateFloatAsState(
            targetValue = if (progress.value > 0.85f) 1f else 0f,
            animationSpec = tween(800)
        )

        Text(
            text = "Click & Bill",
            color = Color.White,
            fontSize = 40.sp,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier
                .align(Alignment.Center)
                .alpha(logoAlpha)
        )

        Canvas(
            modifier = Modifier
                .fillMaxSize(0.8f)
                .graphicsLayer(alpha = 1f) // Forzar renderizado en capa de hardware para mejor performance
        ) {
            val w = size.width
            val h = size.height

            val invoicePath = Path().apply {
                moveTo(w * 0.3f, h * 0.25f)
                lineTo(w * 0.7f, h * 0.25f)
                lineTo(w * 0.7f, h * 0.75f)
                lineTo(w * 0.3f, h * 0.75f)
                close()
                moveTo(w * 0.4f, h * 0.4f); lineTo(w * 0.6f, h * 0.4f)
                moveTo(w * 0.4f, h * 0.5f); lineTo(w * 0.6f, h * 0.5f)
                moveTo(w * 0.4f, h * 0.6f); lineTo(w * 0.6f, h * 0.6f)
            }

            val signaturePath = Path().apply {
                // Signo BIEN / CORRECTO (Checkmark) reducido y posicionado dentro de la factura
                moveTo(w * 0.45f, h * 0.66f) // Inicio del trazo corto descendente
                lineTo(w * 0.52f, h * 0.72f) // Vértice inferior
                lineTo(w * 0.65f, h * 0.58f) // Trazo largo ascendente
            }

            if (progress.value <= 0.4f) {
                val invProgress = (progress.value / 0.4f).coerceIn(0f, 1f)
                pathMeasure.setPath(invoicePath, false)
                val partialPath = Path()
                pathMeasure.getSegment(0f, pathMeasure.length * invProgress, partialPath, true)
                drawPath(partialPath, Color.White.copy(alpha = 0.3f), style = Stroke(2.dp.toPx()))
            } else {
                drawPath(invoicePath, Color.White.copy(alpha = 0.1f), style = Stroke(1.dp.toPx()))
            }

            if (progress.value > 0.4f) {
                val sigProgress = ((progress.value - 0.4f) / 0.5f).coerceIn(0f, 1f)
                pathMeasure.setPath(signaturePath, false)
                val partialSigPath = Path()
                pathMeasure.getSegment(0f, pathMeasure.length * sigProgress, partialSigPath, true)

                drawPath(
                    path = partialSigPath,
                    color = Color(0xFF00E5FF),
                    style = Stroke(
                        width = 6.dp.toPx(), // Grosor ajustado para el tamaño más chico
                        cap = StrokeCap.Round, 
                        join = StrokeJoin.Round
                    )
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SplashScreenPreview() {
    ClickBillTheme {
        SplashScreen(onAnimationFinish = {})
    }
}
