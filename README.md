# Nuwa Jetpack App

Aplikasi Android untuk Zin, dibuat dengan **Kotlin, Gradle, dan Jetpack Compose**.

## Teknologi

- Kotlin 2.0.21
- Gradle 8.7 + Android Gradle Plugin 8.5.2 (Kotlin DSL, file `.kts`)
- Jetpack Compose + Material 3 (Compose BOM 2024.09.00)
- Navigation Compose
- ViewModel + StateFlow (pola MVVM)
- GitHub Actions: otomatis build APK tiap push

## Fitur

- 3 layar: Beranda, Detail, Pengaturan (bottom navigation)
- Beranda: penghitung interaktif pakai ViewModel
- Detail: daftar teknologi yang dipakai
- Pengaturan: contoh switch + info aplikasi
- Tema terang / gelap + dynamic color (Android 12+)

## Cara jalanin di Android Studio

1. Buka folder ini di Android Studio
2. Tunggu Gradle Sync selesai
3. Klik Run (segitiga hijau)

## Cara build lewat GitHub

Push ke branch `main`, lalu buka tab **Actions** di repo ini.
Hasil APK ada di Artifacts bernama `app-debug-apk`.

## Cara build manual di terminal

```bash
chmod +x ./gradlew
./gradlew assembleDebug
# APK jadi di: app/build/outputs/apk/debug/app-debug.apk
```

## Struktur

```
app/src/main/java/com/zin/nuwaapp/
  MainActivity.kt
  ui/NuwaApp.kt            -> navigasi utama
  ui/screens/              -> Home, Detail, Settings
  ui/theme/                -> tema Material 3
  viewmodel/HomeViewModel.kt
```
