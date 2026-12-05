package com.zin.nuwaapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zin.nuwaapp.ui.theme.*
import com.zin.nuwaapp.viewmodel.HolderViewModel

@Composable
fun BaseScreen(
    viewModel: HolderViewModel,
    onBack: () -> Unit
) {
    val accounts by viewModel.accounts.collectAsState()
    val messages by viewModel.messages.collectAsState()
    var selectedTab by remember { mutableStateOf(0) }
    var input by remember { mutableStateOf("") }
    var moderatorIndex by remember { mutableStateOf(0) }
    var moderatorRemoved by remember { mutableStateOf(false) }

    val moderatorName = when {
        moderatorRemoved -> "Belum ada"
        accounts.isEmpty() -> "Nuwa"
        moderatorIndex == 0 -> accounts.firstOrNull { it.name == "Nuwa" }?.name
            ?: accounts[0].name
        else -> accounts[moderatorIndex % accounts.size].name
    }
    val memberCount = accounts.size + 1

    Column(modifier = Modifier.fillMaxSize().background(HolderBackground)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onBack,
                colors = ButtonDefaults.buttonColors(containerColor = HolderCard),
                shape = RoundedCornerShape(12.dp)
            ) { Text("← Kembali", color = HolderText, fontSize = 13.sp) }
            Column(modifier = Modifier.weight(1f)) {
                Text("ZinBase", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = HolderText)
                Text(
                    "$memberCount anggota (${accounts.size} akun Muse)",
                    color = HolderTextMuted, fontSize = 12.sp
                )
            }
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = HolderCard),
                shape = RoundedCornerShape(12.dp)
            ) { Text("i", color = HolderText) }
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = HolderCard),
                shape = RoundedCornerShape(12.dp)
            ) { Text("Inbox (${messages.size})", color = HolderText, fontSize = 13.sp) }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            TabButton(label = "Chat", selected = selectedTab == 0, modifier = Modifier.weight(1f)) { selectedTab = 0 }
            TabButton(label = "Tugas", selected = selectedTab == 1, modifier = Modifier.weight(1f)) { selectedTab = 1 }
        }
        Spacer(Modifier.height(12.dp))

        if (selectedTab == 1) {
            LazyColumn(
                modifier = Modifier.weight(1f).padding(horizontal = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (accounts.isEmpty()) {
                    item {
                        Card(colors = CardDefaults.cardColors(containerColor = HolderCard), shape = RoundedCornerShape(16.dp)) {
                            Text(
                                "Belum ada tugas. Tambah akun dulu di layar utama, lalu beri tugas lewat tab Chat.",
                                modifier = Modifier.padding(16.dp), color = HolderTextMuted
                            )
                        }
                    }
                } else {
                    items(accounts, key = { it.id }) { account ->
                        Card(colors = CardDefaults.cardColors(containerColor = HolderCard), shape = RoundedCornerShape(16.dp)) {
                            Column(Modifier.padding(16.dp)) {
                                Text(account.name, fontWeight = FontWeight.Bold, color = HolderText)
                                Text("Peran: ${account.role}", color = HolderTextMuted, fontSize = 13.sp)
                                Text(
                                    if (account.isActive) "Menunggu tugas dari Moderator: $moderatorName" else "Tidak aktif",
                                    color = HolderTextMuted, fontSize = 13.sp
                                )
                            }
                        }
                    }
                }
            }
        } else {
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
                colors = CardDefaults.cardColors(containerColor = HolderCard),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Moderator: $moderatorName", fontWeight = FontWeight.Bold, color = HolderText)
                    Spacer(Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = {
                                if (accounts.isNotEmpty()) {
                                    moderatorRemoved = false
                                    moderatorIndex = (moderatorIndex + 1) % accounts.size
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = HolderPurple),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.background(HolderGradient, RoundedCornerShape(12.dp))
                        ) { Text("Ganti", color = Color.White) }
                        Button(
                            onClick = { moderatorRemoved = true },
                            colors = ButtonDefaults.buttonColors(containerColor = HolderCardAlt),
                            shape = RoundedCornerShape(12.dp)
                        ) { Text("Hapus", color = HolderText) }
                        Button(
                            onClick = { input = "@$moderatorName tolong bagi tugas ini: " },
                            colors = ButtonDefaults.buttonColors(containerColor = HolderPurple),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.background(HolderGradient, RoundedCornerShape(12.dp))
                        ) { Text("Beri tugas", color = Color.White) }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))

            LazyColumn(
                modifier = Modifier.weight(1f).padding(horizontal = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(messages, key = { it.id }) { message ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = HolderCard),
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        Column(Modifier.padding(14.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                val seed = message.sender.sumOf { it.code }
                                Box(
                                    modifier = Modifier.size(36.dp).clip(CircleShape).background(avatarColorFor(seed)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        message.sender.firstOrNull()?.uppercase() ?: "?",
                                        color = Color.White, fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(Modifier.width(10.dp))
                                Text(
                                    message.sender,
                                    color = avatarColorFor(seed),
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(message.time, color = HolderTextMuted, fontSize = 12.sp)
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(message.text, color = HolderText)
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = HolderCard),
                shape = RoundedCornerShape(14.dp)
            ) { Text("Lampiran", color = HolderText, fontSize = 13.sp) }
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                placeholder = { Text("Tulis pesan...", color = HolderTextMuted) },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = HolderCard,
                    unfocusedContainerColor = HolderCard,
                    focusedTextColor = HolderText,
                    unfocusedTextColor = HolderText
                )
            )
            Button(
                onClick = {
                    viewModel.addMessage(input, sender = "Zin")
                    input = ""
                    if (selectedTab != 0) selectedTab = 0
                },
                enabled = input.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = HolderPurple),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.background(HolderGradient, RoundedCornerShape(14.dp))
            ) { Text("Kirim", color = Color.White, fontWeight = FontWeight.Bold) }
        }
    }
}

@Composable
private fun TabButton(label: String, selected: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    if (selected) {
        Button(
            onClick = onClick,
            colors = ButtonDefaults.buttonColors(containerColor = HolderPurple),
            shape = RoundedCornerShape(14.dp),
            modifier = modifier.background(HolderGradient, RoundedCornerShape(14.dp))
        ) { Text(label, color = Color.White, fontWeight = FontWeight.Bold) }
    } else {
        Button(
            onClick = onClick,
            colors = ButtonDefaults.buttonColors(containerColor = HolderCard),
            shape = RoundedCornerShape(14.dp),
            modifier = modifier
        ) { Text(label, color = HolderText) }
    }
}
