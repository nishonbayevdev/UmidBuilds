package com.example.umidbuilds

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

fun toast(context: Context, message: String) {
    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
}

fun formatPhone(p: String): String =
    if (p.length == 9) {
        "+998 " + p.substring(0, 2) + " " + p.substring(2, 5) + " " + p.substring(5, 7) + " " + p.substring(7, 9)
    } else {
        "+998 $p"
    }

// DEMO rejim: kod ilovaning o‘zida hosil qilinadi.
// Haqiqiy SMS uchun shu funksiyani server / SMS xizmati bilan almashtirish kerak.
fun newCode(): String = (100000..999999).random().toString()

@Composable
fun Stars(rating: Int) {
    Row {
        repeat(5) { i ->
            Text("★", color = if (i < rating) Blue else Color(0xFFBBBBBB), fontSize = 14.sp)
        }
    }
}

@Composable
fun HouseImage(style: Int, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        when (style % 3) {
            0 -> {
                drawRect(Color(0xFF2A3C5A))
                drawRect(Color(0xFF3D5A3A), Offset(0f, h * 0.75f), Size(w, h * 0.25f))
                drawRect(Color(0xFFF2F2F2), Offset(w * 0.23f, h * 0.33f), Size(w * 0.54f, h * 0.42f))
                drawRect(Color(0xFF444444), Offset(w * 0.17f, h * 0.24f), Size(w * 0.4f, h * 0.1f))
                drawRect(Color(0xFFFFD27A), Offset(w * 0.32f, h * 0.43f), Size(w * 0.13f, h * 0.26f))
                drawRect(Color(0xFFFFD27A), Offset(w * 0.52f, h * 0.43f), Size(w * 0.18f, h * 0.26f))
            }
            1 -> {
                drawRect(Color(0xFF9FB4C4))
                drawRect(Color(0xFFE9E5DF), Offset(w * 0.13f, h * 0.22f), Size(w * 0.67f, h * 0.55f))
                drawRect(Color(0xFF8B5A2B), Offset(w * 0.2f, h * 0.38f), Size(w * 0.3f, h * 0.4f))
                drawRect(Color(0xFF2E8FA8), Offset(0f, h * 0.78f), Size(w, h * 0.22f))
            }
            else -> {
                drawRect(Color(0xFFBFE3FF))
                drawRect(Color(0xFFD7DEE6), Offset(w * 0.3f, h * 0.1f), Size(w * 0.4f, h * 0.9f))
                for (r in 0 until 5) {
                    for (c in 0 until 3) {
                        drawRect(
                            Color(0xFF5B8DB8),
                            Offset(w * (0.34f + c * 0.11f), h * (0.16f + r * 0.15f)),
                            Size(w * 0.07f, h * 0.09f)
                        )
                    }
                }
                drawRect(Color(0xFF6B8E5A), Offset(0f, h * 0.92f), Size(w, h * 0.08f))
            }
        }
    }
}
