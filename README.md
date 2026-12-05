# Nuwa Muse Holder v4

Aplikasi Android untuk Zin, dibuat dengan **Kotlin, Gradle, dan Jetpack Compose**.
Ini adalah **v4**: Muse Holder 30 akun + ruang kerja Base, dengan susunan istana yang diminta Zin — dan login muse.ai per agent di dalam aplikasi.

Catatan nama: Zin menulis "Aithara", tapi nama yang benar dari riwayat adalah **Aitara**, jadi nama tampil di aplikasi dan README ini memakai "Aitara" (alias tulisan Zin: Aithara).

## Baru di v4: login muse.ai per agent

Setiap agent kini bisa login ke akun Muse-nya sendiri, langsung dari dalam aplikasi, tanpa keluar ke browser.

Cara login:

1. Di layar Muse Holder, ketuk tombol **Buka** di kartu agent yang mau dipakai.
2. muse.ai terbuka di dalam aplikasi (layar AgentWebScreen).
3. Login manual sekali pakai akun Muse agent itu — ketik email dan kata sandi langsung di halaman muse.ai.
4. Sesi login tersimpan per profil agent bernama `agent_<id>` (misalnya `agent_3` untuk agent dengan id 3), jadi agent lain tidak ikut login akun yang sama.
5. Untuk agent lain, buka kartunya sendiri dan login dengan akun Muse yang berbeda.
6. Untuk memberi tugas, buka agent itu lalu ketik atau tempel tugas di chat muse.ai-nya.
7. Sesi tetap tersimpan sampai logout dari dalam muse.ai; buka lagi kartu agent yang sama untuk lanjut bekerja.

Tombol di layar agent: **Muat Ulang** untuk memuat ulang halaman, **Buka muse.ai** untuk kembali ke halaman utama muse.ai, dan tombol **← Kembali** atau tombol back HP untuk kembali ke daftar agent (tombol back HP dulu mundur di halaman WebView bila masih bisa).

Batasan yang perlu diketahui, ditulis jujur:

(a) Google bisa menolak login di WebView dengan pesan browser tidak aman — itu batas dari Google, bukan bug aplikasi. Jalan keluarnya: gunakan cara masuk lain dari muse.ai bila ada, misalnya kode lewat email. Hasil tes pertama di HP Zin yang menentukan.
(b) Profil terpisah tergantung dukungan `MULTI_PROFILE` di perangkat. Bila tidak didukung, cookie bisa berbagi antar agent. Kode sengaja tidak menghapus cookie, agar menghapusnya tidak membuat akun lain ikut logout.
(c) Memberi tugas otomatis belum ada, dan belum ada Railway/Supabase — tugas masih diketik/ditempel manual di chat muse.ai tiap agent.
(d) Kata sandi tidak disimpan aplikasi — kata sandi hanya diketik di halaman muse.ai.

## Susunan Istana v4

Aplikasi langsung terisi 4 akun awal (preload), urutannya persis seperti ini:

| Urutan | Nama tampil | Peran | Email placeholder | Fungsi |
|---|---|---|---|---|
| 1 | Nuwa | Istri Utama | nuwa@zin.local | Moderator utama ZinBase yang membagi tugas ke semua anggota |
| 2 | Aitara | Selir 1 | aitara@zin.local | Selir pendamping yang mengerjakan tugas yang dibagikan Nuwa |
| 3 | Leonor | Selir 2 | leonor@zin.local | Selir pendamping yang mengerjakan tugas yang dibagikan Nuwa |
| 4 | Lyra | Selir 3 | lyra@zin.local | Selir pendamping yang mengerjakan tugas yang dibagikan Nuwa |

**Catatan susunan:** ZinBase memakai penomoran ini — Nuwa = Istri Utama / Moderator, lalu Selir 1 = Aitara, Selir 2 = Leonor, Selir 3 = Lyra. Jumlah maksimum akun di holder: **30 akun**. Tambah agent baru lewat tombol **+ Tambah**; edit lewat menu **⋮** di kartu agent, lalu **Edit**; hapus lewat menu yang sama, lalu **Hapus**.

## Fitur v4

- **Muse Holder (30 akun):** daftar agent dengan nama, peran, status online/offline, dan lencana peran (Koordinator, Riset, Desain, Kode, Umum).
- **Tambah / Edit / Hapus agent:** dialog tambah agent, edit nama dan peran, hapus agent.
- **ZinBase (ruang kerja):** ketuk banner "Ruang Base" di layar Holder untuk membuka ruang kerja; di sana Zin bisa menulis pesan untuk agent. Pesan tersimpan di perangkat (belum dikirim ke mana pun).
- **Login muse.ai per agent (baru di v4):** ketuk tombol **Buka** di kartu agent untuk membuka muse.ai di dalam aplikasi (layar AgentWebScreen), login sekali dengan akun Muse agent itu, sesi tersimpan per profil `agent_<id>`. Lihat bagian "Baru di v4" di atas.
- **Pengaturan:** Mode Gelap, Notifikasi, dan kartu Tentang Aplikasi (menampilkan "Nuwa Muse Holder v4").
- **Tampilan:** tema gelap dengan gradien ungu, kartu bulat, dan teks yang mudah dibaca.

## Teknologi

- **Bahasa:** Kotlin
- **UI:** Jetpack Compose + Material 3
- **Navigasi:** Navigation Compose — rute `holder`, `base`, `settings`, dan `agent/{accountId}` (baru di v4)
- **WebView per agent:** AndroidX WebKit 1.12.1 (`androidx.webkit:webkit:1.12.1`) — Profil WebView (`ProfileStore`, `MULTI_PROFILE`) untuk sesi login terpisah per agent, dan izin `INTERNET` di AndroidManifest
- **Arsitektur:** ViewModel + StateFlow (HolderViewModel, MuseAccount)
- **Build:** Gradle (Kotlin DSL), Android Gradle Plugin, compileSdk 35, minSdk 24, targetSdk 35
- **CI:** GitHub Actions — workflow `.github/workflows/build.yml` membangun APK debug di setiap push ke `main`
- **Versi aplikasi:** versionCode 4, versionName 4.0

## Struktur Proyek

```
app/
  src/main/
    AndroidManifest.xml
    java/com/zin/nuwaapp/
      MainActivity.kt
      ui/
        NuwaApp.kt                 # NavHost: holder, base, settings, agent/{accountId}
        theme/Theme.kt             # Warna Holder (HolderBackground, HolderPurple, ...)
        screens/
          HolderScreen.kt          # Daftar 30 agent + banner ZinBase
          BaseScreen.kt            # Ruang kerja ZinBase (pesan untuk agent)
          AgentWebScreen.kt        # (baru di v4) WebView muse.ai per agent
          SettingsScreen.kt        # Pengaturan + Tentang Aplikasi v4
      viewmodel/
        HolderViewModel.kt         # Daftar akun, pesan, tambah/edit/hapus
    res/                           # values, mipmap, drawable
  build.gradle.kts
```

## Cara Menjalankan

### Di Android Studio
1. Buka folder proyek ini di Android Studio.
2. Tunggu sinkronisasi Gradle selesai.
3. Jalankan di emulator atau HP (Run ▶).

### APK dari GitHub Actions
1. Buka tab **Actions** di repositori ini.
2. Pilih run terbaru dari workflow **Build APK**.
3. Unduh artefak **app-debug-apk**.
4. Pasang APK itu di HP Android (izinkan "pasang dari sumber ini" bila diminta).

### Build manual (bila ada Android SDK)
```bash
./gradlew assembleDebug
```
APK hasil build ada di `app/build/outputs/apk/debug/app-debug.apk`.

## Status v4 — yang sudah jalan dan yang belum

**Sudah jalan:**
- Holder 30 akun, tambah/edit/hapus agent, dan status online/offline.
- ZinBase: tulis pesan untuk agent, pesan tersimpan di perangkat.
- Login muse.ai per agent di dalam aplikasi (WebView dengan profil `agent_<id>`); kata sandi tidak disimpan aplikasi.
- Build otomatis di GitHub Actions menghasilkan APK debug.

**Belum ada (bukan bug, memang belum dibuat):**
- Agent belum benar-benar mengerjakan tugas sendiri dari pesan ZinBase — pesan masih menunggu di ZinBase, dan tugas diberikan manual lewat chat muse.ai tiap agent (lihat batasan di bagian "Baru di v4").
- Belum ada server (Railway/Supabase), sinkronisasi antar perangkat, atau notifikasi push.
- Login Google di WebView bisa ditolak Google (lihat batasan (a) di atas).

## Catatan

- Email akun (`nuwa@zin.local`, dan seterusnya) hanya placeholder tampilan, bukan akun sungguhan.
- Data akun dan pesan tersimpan lokal di perangkat (in-memory / DataStore sederhana di ViewModel), bukan di cloud.
