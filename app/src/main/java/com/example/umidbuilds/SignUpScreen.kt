package com.example.umidbuilds

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SignUpScreen(onSubmit: (String) -> Unit) {
    var phone by rememberSaveable { mutableStateOf("") }
    val context = LocalContext.current

    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Canvas(modifier = Modifier.fillMaxWidth().fillMaxHeight(0.42f)) {
            val w = size.width
            val h = size.height
            drawRect(Brush.verticalGradient(listOf(Color(0xFF58B0F5), Color(0xFFBFE3FF))))
            drawOval(Color.White.copy(alpha = 0.85f), Offset(w * 0.05f, h * 0.6f), Size(w * 0.5f, h * 0.2f))
            drawOval(Color.White.copy(alpha = 0.8f), Offset(w * 0.55f, h * 0.65f), Size(w * 0.4f, h * 0.17f))
            val red = Color(0xFFD9442E)
            val sw = 5.dp.toPx()
            drawLine(red, Offset(w * 0.12f, h), Offset(w * 0.12f, h * 0.16f), sw)
            drawLine(red, Offset(w * 0.2f, h), Offset(w * 0.2f, h * 0.16f), sw)
            drawLine(red, Offset(w * 0.03f, h * 0.16f), Offset(w * 0.75f, h * 0.16f), sw)
            drawLine(red, Offset(w * 0.43f, h * 0.16f), Offset(w * 0.12f, h * 0.04f), sw)
            for (i in 0 until 3) {
                drawLine(
                    Color(0xFF777777),
                    Offset(w * 0.35f, h * (0.65f + i * 0.12f)),
                    Offset(w * 0.9f, h * (0.65f + i * 0.12f)),
                    3.dp.toPx()
                )
            }
            drawRect(Color(0xFFB58A1A), Offset(w * 0.3f, h * 0.93f), Size(w * 0.7f, h * 0.07f))
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 22.dp)
        ) {
            Text("Telefon raqamingiz", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text(
                "Telefon raqamingiz bilan hisob oching",
                color = TextGray,
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
            )
            OutlinedTextField(
                value = phone,
                onValueChange = { v ->
                    if (v.length <= 9 && v.all { it.isDigit() }) phone = v
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(26.dp),
                prefix = { Text("+998 ", fontWeight = FontWeight.Bold) },
                placeholder = { Text("90 123 45 67") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            Spacer(Modifier.height(14.dp))
            Button(
                onClick = { onSubmit(phone) },
                enabled = phone.length == 9,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(26.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White,
                    disabledContainerColor = Color(0xFF9A9A9A),
                    disabledContentColor = Color.White
                )
            ) {
                Text("Ro’yxatdan o’tish", fontSize = 16.sp)
            }
            Spacer(Modifier.height(18.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text("Hisobingiz bormi? ", fontSize = 12.sp)
                Text(
                    "Kirish",
                    fontSize = 12.sp,
                    color = Blue,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable {
                        if (phone.length == 9) onSubmit(phone)
                        else toast(context, "Avval telefon raqamingizni kiriting")
                    }
                )
            }
        }
    }
}
