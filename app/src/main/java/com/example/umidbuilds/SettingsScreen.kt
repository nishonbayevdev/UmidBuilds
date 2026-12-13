package com.example.umidbuilds

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsScreen(phone: String, onLogout: () -> Unit) {
    val context = LocalContext.current
    var showPrivacy by remember { mutableStateOf(false) }
    var showLogout by remember { mutableStateOf(false) }
    val soon = { toast(context, "Tez orada qo’shiladi") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F8FC))
            .padding(horizontal = 18.dp)
    ) {
        Column(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            Text(
                "Sozlamalar",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 20.dp, bottom = 16.dp)
            )
            SettingsCard {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(56.dp).clip(CircleShape).background(Blue),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("U", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 22.sp)
                    }
                    Column(modifier = Modifier.padding(start = 14.dp)) {
                        Text("Foydalanuvchi", fontWeight = FontWeight.Bold)
                        Text(
                            formatPhone(phone),
                            color = Blue,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp
                        )
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            SettingsCard {
                SettingsItem(Icons.AutoMirrored.Filled.List, "Mening e’lonlarim", onClick = soon)
                SettingsItem(Icons.Filled.Favorite, "Saralanganlar", onClick = soon)
                SettingsItem(Icons.Filled.Notifications, "Xabarnomalar", onClick = soon)
                SettingsItem(Icons.Filled.Settings, "Til", value = "O’zbekcha", onClick = soon)
                SettingsItem(Icons.Filled.Call, "Yordam va aloqa", onClick = soon)
            }
            Spacer(Modifier.height(16.dp))
        }
        SettingsCard(modifier = Modifier.padding(bottom = 16.dp)) {
            SettingsItem(Icons.Filled.Lock, "Maxfiylik", onClick = { showPrivacy = true })
            SettingsItem(
                Icons.AutoMirrored.Filled.ExitToApp,
                "Chiqish",
                danger = true,
                showArrow = false,
                onClick = { showLogout = true }
            )
        }
    }

    if (showPrivacy) {
        AlertDialog(
            onDismissRequest = { showPrivacy = false },
            confirmButton = { TextButton(onClick = { showPrivacy = false }) { Text("Yopish") } },
            title = { Text("Maxfiylik") },
            text = {
                Text("Namuna matn: telefon raqamingiz hisobni tasdiqlash va e’lon egalari bilan bog’lanish uchun ishlatiladi. Haqiqiy maxfiylik siyosatini shu yerga yozing.")
            }
        )
    }
    if (showLogout) {
        AlertDialog(
            onDismissRequest = { showLogout = false },
            confirmButton = {
                TextButton(onClick = {
                    showLogout = false
                    onLogout()
                }) { Text("Ha, chiqish", color = Danger) }
            },
            dismissButton = { TextButton(onClick = { showLogout = false }) { Text("Yo’q") } },
            title = { Text("Chiqish") },
            text = { Text("Hisobingizdan chiqasizmi?") }
        )
    }
}

@Composable
fun SettingsCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White),
        content = content
    )
}

@Composable
fun SettingsItem(
    icon: ImageVector,
    title: String,
    value: String? = null,
    danger: Boolean = false,
    showArrow: Boolean = true,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(if (danger) Color(0xFFFDECEB) else SoftBlue),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = if (danger) Danger else Blue, modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.width(12.dp))
        Text(
            title,
            modifier = Modifier.weight(1f),
            fontSize = 14.sp,
            color = if (danger) Danger else Color.Black,
            fontWeight = if (danger) FontWeight.SemiBold else FontWeight.Normal
        )
        if (value != null) {
            Text(value, color = TextGray, fontSize = 12.sp)
        }
        if (showArrow) {
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color(0xFF999999))
        }
    }
}
