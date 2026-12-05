package com.zin.nuwaapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.zin.nuwaapp.ui.theme.HolderBackground
import com.zin.nuwaapp.ui.theme.HolderCard
import com.zin.nuwaapp.ui.theme.HolderText
import com.zin.nuwaapp.ui.theme.HolderTextMuted

@Composable
fun SettingsScreen(onBack: () -> Unit = {}) {
    var darkMode by remember { mutableStateOf(true) }
    var notifications by remember { mutableStateOf(true) }

    Column(modifier = Modifier.fillMaxSize().background(HolderBackground).padding(16.dp)) {
        Button(
            onClick = onBack,
            colors = ButtonDefaults.buttonColors(containerColor = HolderCard),
            shape = RoundedCornerShape(12.dp)
        ) { Text("← Kembali", color = HolderText) }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Pengaturan", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = HolderText)
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Mode Gelap", color = HolderText)
            Switch(checked = darkMode, onCheckedChange = { darkMode = it })
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Notifikasi", color = HolderText)
            Switch(checked = notifications, onCheckedChange = { notifications = it })
        }
        Spacer(modifier = Modifier.height(24.dp))
        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = HolderCard)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Tentang Aplikasi", fontWeight = FontWeight.Bold, color = HolderText)
                Spacer(Modifier.height(6.dp))
                Text(
                    "Nuwa Muse Holder v4\nDibuat untuk Zin dengan Kotlin, Gradle, dan Jetpack Compose.\nHolder 30 akun + ruang kerja Base (ZinBase) + login muse.ai per agent.",
                    color = HolderTextMuted
                )
            }
        }
    }
}
