package com.example.umidbuilds

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.draw.clip
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun OtpScreen(phone: String, onVerified: () -> Unit, onBack: () -> Unit) {
    BackHandler(onBack = onBack)

    var expected by remember { mutableStateOf(newCode()) }
    var code by remember { mutableStateOf("") }
    var showSms by remember { mutableStateOf(false) }
    var verified by remember { mutableStateOf(false) }
    var wrong by remember { mutableStateOf(false) }

    // DEMO: "SMS" kelishi va kodni avtomatik o‘qib kiritish simulyatsiyasi.
    LaunchedEffect(expected) {
        code = ""
        wrong = false
        delay(1200)
        showSms = true
        delay(1800)
        for (i in 1..expected.length) {
            code = expected.take(i)
            delay(250)
        }
        delay(600)
        showSms = false
    }

    LaunchedEffect(code) {
        if (code.length == 6) {
            if (code == expected) {
                verified = true
                delay(900)
                onVerified()
            } else {
                wrong = true
            }
        } else {
            wrong = false
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .padding(top = 96.dp)
        ) {
            Text("Tasdiqlash", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(
                "${formatPhone(phone)} raqamiga 6 xonali kod yuborildi. Ilova kodni o’zi o’qiydi.",
                color = TextGray,
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 8.dp, bottom = 24.dp)
            )

            BasicTextField(
                value = code,
                onValueChange = { v ->
                    if (v.length <= 6 && v.all { it.isDigit() }) code = v
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                decorationBox = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        repeat(6) { i ->
                            val borderColor = when {
                                verified -> Success
                                wrong -> Danger
                                i < code.length -> Blue
                                else -> Color(0xFFCCCCCC)
                            }
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(54.dp)
                                    .border(1.5.dp, borderColor, RoundedCornerShape(12.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    code.getOrNull(i)?.toString() ?: "",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            )

            Box(modifier = Modifier.fillMaxWidth().height(34.dp), contentAlignment = Alignment.Center) {
                when {
                    verified -> Text("✓ Tasdiqlandi", color = Success, fontWeight = FontWeight.Bold)
                    wrong -> Text("Kod noto’g’ri", color = Danger)
                }
            }

            TextButton(
                onClick = {
                    verified = false
                    expected = newCode()
                },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Kodni qayta yuborish")
            }

            Text(
                "Demo rejim: kod ilovaning o’zida hosil qilinadi.",
                color = TextGray,
                fontSize = 11.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }

        IconButton(
            onClick = onBack,
            modifier = Modifier.align(Alignment.TopStart).padding(top = 36.dp, start = 8.dp)
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Orqaga")
        }

        AnimatedVisibility(
            visible = showSms,
            modifier = Modifier.align(Alignment.TopCenter).padding(12.dp),
            enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFF1E1E1E))
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Text("SMS · 8800", color = Color(0xFFAAAAAA), fontSize = 12.sp)
                Text(
                    "Umid builds tasdiqlash kodi: $expected. Kodni hech kimga bermang.",
                    color = Color.White,
                    fontSize = 13.sp
                )
            }
        }
    }
}
