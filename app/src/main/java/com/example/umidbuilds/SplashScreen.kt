package com.example.umidbuilds

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onStart: () -> Unit) {
    val progress = remember { Animatable(0f) }
    var showName by remember { mutableStateOf(false) }
    var showButton by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        progress.animateTo(1f, tween(1800, easing = LinearEasing))
        showName = true
        delay(700)
        showButton = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(BlueLight, BlueDark)))
    ) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Canvas(modifier = Modifier.size(width = 120.dp, height = 108.dp)) {
                val sx = size.width / 100f
                val sy = size.height / 90f
                val paths = listOf(
                    Path().apply {
                        moveTo(38f * sx, 84f * sy)
                        lineTo(38f * sx, 10f * sy)
                        lineTo(62f * sx, 22f * sy)
                        lineTo(62f * sx, 84f * sy)
                    },
                    Path().apply {
                        moveTo(12f * sx, 84f * sy)
                        lineTo(12f * sx, 46f * sy)
                        lineTo(38f * sx, 34f * sy)
                    },
                    Path().apply {
                        moveTo(62f * sx, 84f * sy)
                        lineTo(62f * sx, 48f * sy)
                        lineTo(88f * sx, 62f * sy)
                        lineTo(88f * sx, 84f * sy)
                    }
                )
                paths.forEachIndexed { i, p ->
                    val f = ((progress.value - i * 0.25f) / 0.5f).coerceIn(0f, 1f)
                    val measure = PathMeasure()
                    measure.setPath(p, false)
                    val out = Path()
                    measure.getSegment(0f, measure.length * f, out, true)
                    drawPath(
                        out,
                        Color.White,
                        style = Stroke(width = 5.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
                    )
                }
            }
            AnimatedVisibility(visible = showName, enter = fadeIn(tween(800))) {
                Text(
                    "UMID BUILDS",
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }

        AnimatedVisibility(
            visible = showButton,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 38.dp, vertical = 56.dp),
            enter = slideInVertically(initialOffsetY = { it }) + fadeIn()
        ) {
            Button(
                onClick = onStart,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(27.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = BlueDark)
            ) {
                Text("BOSHLASH", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
