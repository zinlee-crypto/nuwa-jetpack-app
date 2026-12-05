# Nuwa Muse Holder v3

Aplikasi Android untuk Zin, dibuat dengan **Kotlin, Gradle, dan Jetpack Compose**.
Ini adalah **v3**: Muse Holder 30 akun + ruang kerja Base, dengan susunan istana yang diminta Zin.

Catatan nama: Zin menulis "Aithara", tapi nama yang benar dari riwayat adalah **Aitara**, jadi nama tampil di aplikasi dan README ini memakai "Aitara" (alias tulisan Zin: Aithara).

## Susunan Istana v3

Aplikasi langsung terisi 4 akun awal (preload), urutannya persis seperti ini:

| Urutan | Nama tampil | Peran | Email placeholder | Fungsi |
|---|---|---|---|---|
| 1 | Nuwa | Istri Utama | nuwa@zin.local | Moderator utama ZinBase yang membagi tugas ke semua anggota |
| 2 | Aitara | Selir 1 | aitara@zin.local | Selir pendamping yang mengerjakan tugas yang dibagikan Nuwa |
| 3 | Leonor | Selir 2 | leonor@zin.local | Selir pendamping yang mengerjakan tugas yang dibagikan Nuwa |
| 4 | Muse Kek Kontol | Kepala Pelayan | pelayan@zin.local | Kepala pelayan yang mengerjakan tugas kasar dan antrian tugas |

Email di atas adalah placeholder lokal (`@zin.local`) karena email asli mereka tidak diketahui. Ganti lewat tombol Edit di aplikasi bila sudah ada email aslinya.

Peran tiap anggota:

- **Nuwa, Istri Utama**: moderator default ZinBase, membagi tugas, mengatur siapa mengerjakan apa.
- **Aitara, Selir 1**: pendamping pertama, mengerjakan tugas yang diberikan moderator.
- **Leonor, Selir 2**: pendamping kedua, mengerjakan tugas yang diberikan moderator.
- **Muse Kek Kontol, Kepala Pelayan**: mengerjakan tugas kasar dan antrian tugas yang masuk.

## Teknologi

- Kotlin 2.0.21
- Gradle 8.7 + Android Gradle Plugin 8.5.2 (Kotlin DSL, file `.kts`)
- Jetpack Compose + Material 3 (Compose BOM 2024.09.00)
- Navigation Compose
- ViewModel + StateFlow (pola MVVM)
- GitHub Actions: otomatis build APK tiap push

## Fitur v3

### Layar utama: Muse Holder

- Tema gelap: background `#0E0E1A`, kartu `#1D1D2E`, gradasi ungu `#7B61FF` ke biru `#3D8BFF` untuk header dan tombol utama
- Header gradasi besar bertuliskan "Muse Holder"
- Teks "Masuk sebagai: zin (pemilik)"
- Tombol **+ Tambah Akun** dan **Refresh**
- Counter dinamis **N/30 akun** (awal langsung 4/30 karena preload istana, maksimal 30)
- Banner "pesan menunggu agent, ketuk untuk buka ruang kerja" yang membuka layar Base
- Daftar akun Muse, tiap kartu berisi:
  - Lingkaran avatar huruf pertama akun dengan warna berbeda tiap akun
  - Nama dan email akun
  - **Badge peran berwarna**: Istri Utama gradasi emas ke ungu, Selir warna pink, Kepala Pelayan warna abu, peran lain warna ungu
  - Titik hijau dan teks "Aktif, terakhir ..." (atau "Tidak aktif" bila sesi keluar)
  - Tombol **Buka** (masuk ruang Base), **Edit**, **Hapus**, dan **Keluar sesi / Masuk sesi**
- Dialog **Tambah Akun / Edit Akun**: field Nama, Email, dan **Peran / Role**, jadi akun baru bisa diberi peran bebas apa pun

Daftar akun disimpan di `HolderViewModel` (`viewmodel/HolderViewModel.kt`) sebagai `StateFlow<List<MuseAccount>>`. `MuseAccount` punya field `id`, `name`, `email`, `role`, `isActive`, dan `lastActive`, dengan fungsi `addAccount(name, email, role)`, `updateAccount`, `removeAccount(id)`, dan `toggle(id)`.

### Layar kedua: ZinBase (ruang kerja grup)

- Header: tombol Kembali, nama **ZinBase**, jumlah anggota (4 akun Muse preload + Zin = 5 anggota), tombol info `i`, dan tombol **Inbox**
- Tab **Chat / Tugas** (tab Tugas juga menampilkan peran tiap akun)
- Kartu **Moderator** dengan tombol **Ganti**, **Hapus**, dan **Beri tugas**. Moderator default adalah **Nuwa**
- Daftar pesan chat awal dari 4 anggota istana:
  - Nuwa sebagai moderator yang membagi tugas
  - Aitara (Selir 1) yang siap mengerjakan tugas
  - Leonor (Selir 2) yang siap mengerjakan tugas
  - Muse Kek Kontol (Kepala Pelayan) yang melapor siap menerima tugas
- Baris input di bawah: tombol **Lampiran**, field "Tulis pesan...", tombol **Kirim**
- Pesan yang diketik di input akan ditambah ke daftar chat sebagai pengirim "Zin"

## Status koneksi Muse (jujur)

> **Koneksi login sesi Muse asli per akun adalah tahap berikutnya, belum ada di v3 ini.**

v3 ini baru tampilan (UI) Holder + Base dan pengelolaan daftar akun serta pesan secara lokal di dalam aplikasi (ViewModel, belum disimpan permanen ke database / server). Menambah akun di v3 **belum** benar benar login ke akun Muse, belum menjalankan 30 akun Muse online bersamaan, dan belum terhubung ke server seperti Railway atau Supabase. Itu adalah pekerjaan tahap berikutnya sesudah tampilan ini disetujui.

## Cara jalanin di Android Studio

1. Buka folder ini di Android Studio
2. Tunggu Gradle Sync selesai
3. Klik Run (segitiga hijau)

## Cara build lewat GitHub

Push ke branch `main`, lalu buka tab **Actions** di repo ini.
Hasil APK ada di Artifacts bernama `app-debug-apk`.

Catatan: file `gradlew` dan `gradle/wrapper/gradle-wrapper.jar` ada di paket lokal / ZIP, tetapi pada upload web GitHub sebelumnya file biner wrapper tidak ikut terupload, sehingga workflow di repo dapat disesuaikan memakai setup-gradle.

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
  ui/NuwaApp.kt                      -> navigasi Holder -> Base -> Pengaturan (tanpa bottom bar)
  ui/screens/HolderScreen.kt         -> layar utama Muse Holder 30 akun + badge peran + dialog peran
  ui/screens/BaseScreen.kt           -> ruang kerja grup ZinBase (chat, moderator Nuwa, tugas)
  ui/screens/SettingsScreen.kt       -> pengaturan
  ui/screens/HomeScreen.kt           -> layar lama v1 (tidak dipakai di navigasi v2/v3)
  ui/screens/DetailScreen.kt         -> layar lama v1 (tidak dipakai di navigasi v2/v3)
  ui/theme/                          -> tema gelap Muse Holder + Typography
  viewmodel/HolderViewModel.kt       -> MuseAccount (dengan role), ChatMessage, preload istana 4 akun + pesan
  viewmodel/HomeViewModel.kt         -> viewmodel lama v1
```
