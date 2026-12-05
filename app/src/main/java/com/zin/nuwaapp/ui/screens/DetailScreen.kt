package com.zin.nuwaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun DetailScreen() {
    val features = listOf(
        "Kotlin 2.0.21" to "Bahasa modern, aman, ringkas",
        "Jetpack Compose" to "UI deklaratif pakai Material 3",
        "Gradle Kotlin DSL" to "Build pakai build.gradle.kts",
        "Navigation Compose" to "Pindah layar Beranda / Detail / Pengaturan",
        "ViewModel + StateFlow" to "Pola MVVM yang rapi",
        "GitHub Actions" to "Otomatis build APK tiap push ke GitHub"
    )
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Teknologi yang dipakai", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
        }
        items(features) { (title, desc) ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(title, fontWeight = FontWeight.Bold)
                    Text(desc, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}
