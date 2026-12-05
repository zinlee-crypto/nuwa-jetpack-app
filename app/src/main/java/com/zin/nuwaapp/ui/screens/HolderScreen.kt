package com.zin.nuwaapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import com.zin.nuwaapp.viewmodel.MuseAccount

@Composable
fun HolderScreen(
    viewModel: HolderViewModel,
    onOpenBase: () -> Unit,
    onOpenAgent: (MuseAccount) -> Unit = {},
    onOpenSettings: () -> Unit = {}
) {
    val accounts by viewModel.accounts.collectAsState()
    val messages by viewModel.messages.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<MuseAccount?>(null) }

    Box(modifier = Modifier.fillMaxSize().background(HolderBackground)) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 24.dp)
        ) {
            item {
                Box(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))
                        .background(HolderGradient).padding(vertical = 28.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("MR", fontSize = 40.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                        Spacer(Modifier.height(6.dp))
                        Text("Muse Holder", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Masuk sebagai: zin (pemilik)", color = HolderTextMuted, fontSize = 14.sp)
                    TextButton(onClick = onOpenSettings) { Text("Pengaturan", color = HolderTextMuted) }
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(
                        onClick = { showAddDialog = true },
                        enabled = accounts.size < HolderViewModel.MAX_ACCOUNTS,
                        colors = ButtonDefaults.buttonColors(containerColor = HolderPurple),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.background(HolderGradient, RoundedCornerShape(14.dp))
                    ) { Text("+ Tambah Akun", color = Color.White, fontWeight = FontWeight.Bold) }
                    Button(
                        onClick = { viewModel.refresh() },
                        colors = ButtonDefaults.buttonColors(containerColor = HolderCard),
                        shape = RoundedCornerShape(14.dp)
                    ) { Text("Refresh", color = HolderText) }
                }
            }
            item {
                Text("${accounts.size}/${HolderViewModel.MAX_ACCOUNTS} akun", color = HolderTextMuted, fontSize = 14.sp)
            }
            item {
                Card(
                    modifier = Modifier.fillMaxWidth().clickable { onOpenBase() },
                    colors = CardDefaults.cardColors(containerColor = HolderCard),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        "${messages.size} pesan menunggu agent — Ruang Base: ketuk untuk buka ruang kerja",
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        color = HolderText, fontSize = 14.sp
                    )
                }
            }
            if (accounts.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = HolderCard),
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        Column(Modifier.padding(20.dp)) {
                            Text("Belum ada akun", fontWeight = FontWeight.Bold, color = HolderText)
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "Ketuk + Tambah Akun untuk menambah akun Muse pertama kamu. Maksimal 30 akun.",
                                color = HolderTextMuted
                            )
                        }
                    }
                }
            } else {
                items(accounts, key = { it.id }) { account ->
                    AccountCard(
                        account = account,
                        onOpen = { onOpenAgent(account) },
                        onEdit = { editing = account },
                        onDelete = { viewModel.removeAccount(account.id) },
                        onToggle = { viewModel.toggle(account.id) }
                    )
                }
            }
        }
    }

    if (showAddDialog) {
        AccountDialog(
            title = "Tambah Akun",
            initialName = "",
            initialEmail = "",
            initialRole = "",
            onDismiss = { showAddDialog = false },
            onSave = { name, email, role ->
                viewModel.addAccount(name, email, role)
                showAddDialog = false
            }
        )
    }
    editing?.let { account ->
        AccountDialog(
            title = "Edit Akun",
            initialName = account.name,
            initialEmail = account.email,
            initialRole = account.role,
            onDismiss = { editing = null },
            onSave = { name, email, role ->
                viewModel.updateAccount(account.id, name, email, role)
                editing = null
            }
        )
    }
}

@Composable
private fun AccountCard(
    account: MuseAccount,
    onOpen: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onToggle: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = HolderCard),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(56.dp).clip(CircleShape)
                        .background(avatarColorFor(account.id.toInt())),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        account.name.firstOrNull()?.uppercase() ?: "?",
                        color = Color.White, fontWeight = FontWeight.Bold, fontSize = 22.sp
                    )
                }
                Spacer(Modifier.width(14.dp))
                Column {
                    Text(account.name, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = HolderText)
                    Text(account.email, color = HolderTextMuted, fontSize = 14.sp)
                    Spacer(Modifier.height(6.dp))
                    RoleBadge(role = account.role)
                }
            }
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(10.dp).clip(CircleShape)
                        .background(if (account.isActive) HolderGreen else HolderTextMuted)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    if (account.isActive) "Aktif — terakhir ${account.lastActive}" else "Tidak aktif — terakhir ${account.lastActive}",
                    color = if (account.isActive) HolderGreen else HolderTextMuted, fontSize = 13.sp
                )
            }
            Spacer(Modifier.height(14.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = onOpen,
                    colors = ButtonDefaults.buttonColors(containerColor = HolderPurple),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.background(HolderGradient, RoundedCornerShape(12.dp))
                ) { Text("Buka", color = Color.White, fontWeight = FontWeight.Bold) }
                Button(
                    onClick = onEdit,
                    colors = ButtonDefaults.buttonColors(containerColor = HolderCardAlt),
                    shape = RoundedCornerShape(12.dp)
                ) { Text("Edit", color = HolderText) }
                Button(
                    onClick = onDelete,
                    colors = ButtonDefaults.buttonColors(containerColor = HolderDanger),
                    shape = RoundedCornerShape(12.dp)
                ) { Text("Hapus", color = HolderDangerText) }
            }
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = onToggle,
                colors = ButtonDefaults.buttonColors(containerColor = HolderCardAlt),
                shape = RoundedCornerShape(12.dp)
            ) { Text(if (account.isActive) "Keluar sesi" else "Masuk sesi", color = HolderText) }
        }
    }
}

@Composable
private fun RoleBadge(role: String) {
    val cleanRole = role.trim().ifEmpty { "Anggota" }
    val useGradient = cleanRole == "Istri Utama"
    val solidColor = when {
        cleanRole.startsWith("Selir") -> HolderPink
        cleanRole == "Kepala Pelayan" -> HolderGray
        else -> HolderPurple
    }
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .then(
                if (useGradient) Modifier.background(
                    androidx.compose.ui.graphics.Brush.horizontalGradient(listOf(HolderGold, HolderPurple))
                ) else Modifier.background(solidColor)
            )
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(cleanRole, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun AccountDialog(
    title: String,
    initialName: String,
    initialEmail: String,
    initialRole: String,
    onDismiss: () -> Unit,
    onSave: (String, String, String) -> Unit
) {
    var name by remember { mutableStateOf(initialName) }
    var email by remember { mutableStateOf(initialEmail) }
    var role by remember { mutableStateOf(initialRole) }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = HolderCard,
        title = { Text(title, color = HolderText) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = name, onValueChange = { name = it },
                    label = { Text("Nama") }, singleLine = true, modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = email, onValueChange = { email = it },
                    label = { Text("Email") }, singleLine = true, modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = role, onValueChange = { role = it },
                    label = { Text("Peran / Role") }, singleLine = true, modifier = Modifier.fillMaxWidth()
                )
                Text(
                    "Contoh peran: Istri Utama, Selir 1, Selir 2, Kepala Pelayan, atau peran bebas lainnya. Kosongkan untuk peran Anggota.",
                    color = HolderTextMuted, fontSize = 12.sp
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(name, email, role) },
                enabled = name.isNotBlank() && email.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = HolderPurple)
            ) { Text("Simpan", color = Color.White) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Batal", color = HolderTextMuted) }
        }
    )
}
