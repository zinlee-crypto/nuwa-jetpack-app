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
            contentPadding = PaddingValues(vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            "Muse Holder",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = HolderText
                        )
                        Text(
                            "${accounts.size} agent siap • ${accounts.count { it.isActive }} online",
                            color = HolderTextMuted,
                            fontSize = 13.sp
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = onOpenSettings,
                            colors = ButtonDefaults.buttonColors(containerColor = HolderCard),
                            shape = RoundedCornerShape(12.dp)
                        ) { Text("⚙", color = HolderText) }
                        Button(
                            onClick = { showAddDialog = true },
                            colors = ButtonDefaults.buttonColors(containerColor = HolderPurple),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.background(HolderGradient, RoundedCornerShape(12.dp))
                        ) { Text("+ Tambah", color = Color.White) }
                    }
                }
            }

            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(HolderGradient)
                        .clickable { onOpenBase() }
                        .padding(18.dp)
                ) {
                    Column {
                        Text("ZinBase", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text(
                            "${messages.size} pesan menunggu agent — Ruang Base: ketuk untuk buka ruang kerja",
                            color = Color.White.copy(alpha = 0.85f),
                            fontSize = 13.sp
                        )
                    }
                }
            }

            item {
                Text(
                    "Agent Saya",
                    fontWeight = FontWeight.Bold,
                    color = HolderText,
                    fontSize = 18.sp
                )
            }

            items(accounts) { account ->
                AccountCard(
                    account = account,
                    onOpen = { onOpenAgent(account) },
                    onEdit = { editing = account },
                    onDelete = { viewModel.removeAccount(account.id) }
                )
            }
        }

        if (showAddDialog) {
            AccountDialog(
                onDismiss = { showAddDialog = false },
                onSave = { name, role ->
                    viewModel.addAccount(name, "${name.lowercase().replace(" ", "")}@zin.local", role)
                    showAddDialog = false
                }
            )
        }
        if (editing != null) {
            AccountDialog(
                account = editing,
                onDismiss = { editing = null },
                onSave = { name, role ->
                    viewModel.updateAccount(editing!!.id, name, editing!!.email, role)
                    editing = null
                }
            )
        }
    }
}

@Composable
fun AccountCard(
    account: MuseAccount,
    onOpen: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    var showMenu by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onOpen() },
        colors = CardDefaults.cardColors(containerColor = HolderCard),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(HolderGradient),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    account.name.take(1).uppercase(),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(account.name, fontWeight = FontWeight.Bold, color = HolderText)
                Text(account.role, color = HolderTextMuted, fontSize = 13.sp)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    RoleBadge(account.role)
                    Text(
                        if (account.isActive) "● Online" else "○ Offline",
                        color = if (account.isActive) HolderGreen else HolderTextMuted,
                        fontSize = 12.sp
                    )
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Box {
                    IconButton(onClick = { showMenu = true }) {
                        Text("⋮", color = HolderText, fontSize = 20.sp)
                    }
                    DropdownMenu(expanded = showMenu, onDismissRequest = { showMenu = false }) {
                        DropdownMenuItem(text = { Text("Edit") }, onClick = { showMenu = false; onEdit() })
                        DropdownMenuItem(text = { Text("Hapus") }, onClick = { showMenu = false; onDelete() })
                    }
                }
                Button(
                    onClick = onOpen,
                    colors = ButtonDefaults.buttonColors(containerColor = HolderCardAlt),
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                ) { Text("Buka", color = HolderText, fontSize = 12.sp) }
            }
        }
    }
}

@Composable
fun RoleBadge(role: String) {
    val color = when {
        role.contains("Koordinator", ignoreCase = true) -> HolderPurple
        role.contains("Riset", ignoreCase = true) -> HolderBlue
        role.contains("Desain", ignoreCase = true) -> HolderPink
        role.contains("Kode", ignoreCase = true) -> HolderGreen
        else -> HolderCardAlt
    }
    Box(
        modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(color.copy(alpha = 0.25f)).padding(horizontal = 6.dp, vertical = 2.dp)
    ) {
        Text(role, color = color, fontSize = 11.sp, fontWeight = FontWeight.Medium)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountDialog(
    account: MuseAccount? = null,
    onDismiss: () -> Unit,
    onSave: (String, String) -> Unit
) {
    var name by remember { mutableStateOf(account?.name ?: "") }
    var role by remember { mutableStateOf(account?.role ?: "Koordinator") }
    var roleExpanded by remember { mutableStateOf(false) }
    val roles = listOf("Koordinator", "Riset", "Desain", "Kode", "Umum")

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = HolderCard,
        title = { Text(if (account == null) "Tambah Agent" else "Edit Agent", color = HolderText) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Nama agent") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                ExposedDropdownMenuBox(expanded = roleExpanded, onExpandedChange = { roleExpanded = it }) {
                    OutlinedTextField(
                        value = role,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Peran") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = roleExpanded) },
                        modifier = Modifier.menuAnchor().fillMaxWidth()
                    )
                    ExposedDropdownMenu(expanded = roleExpanded, onDismissRequest = { roleExpanded = false }) {
                        roles.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = { role = option; roleExpanded = false }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { if (name.isNotBlank()) onSave(name.trim(), role) },
                colors = ButtonDefaults.buttonColors(containerColor = HolderPurple)
            ) { Text("Simpan", color = Color.White) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Batal", color = HolderTextMuted) }
        }
    )
}
