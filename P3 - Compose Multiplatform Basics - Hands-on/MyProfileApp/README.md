# My Profile App

Tugas Praktikum Minggu 3 (Pertemuan 3 — Compose Multiplatform Basics), IF25-22017 Pengembangan Aplikasi Mobile, ITERA.

Aplikasi Compose Multiplatform (Android dan Desktop) yang menampilkan halaman profil: header dengan foto profil bulat dan nama, bio singkat, serta daftar informasi Email, Phone, dan Location.

## Screenshot (Desktop)

![My Profile App di desktop](screenshots/my-profile-app-desktop.png)

## Composable yang Bisa Dipakai Ulang

| Composable | Parameter | Isi |
|---|---|---|
| `FotoProfil` | `ukuran: Dp = 96.dp` | `Box` bulat (`clip(CircleShape)`) berisi `Image` ikon orang |
| `ProfileHeader` | `profil: Profil` | `Column` berisi `FotoProfil`, nama (tebal), dan peran (abu-abu) |
| `ProfileCard` | `judul: String`, `isi: @Composable ColumnScope.() -> Unit` | `Card` dengan judul dan slot isi, dipakai untuk "Tentang Saya" dan "Kontak" |
| `InfoItem` | `ikon: ImageVector`, `label: String`, `nilai: String` | `Row` berisi `Icon` dan `Column` label + nilai, dipakai untuk Email, Phone, Location |
| `ProfileScreen` | `profil: Profil` | Menyusun semua komponen di atas menjadi satu layar |

Data profil disimpan di `data class Profil` (`model/Profil.kt`), sehingga isi halaman bisa diganti tanpa mengubah composable.

## Komponen dan Layout yang Dipakai

- **Layout:** `Column` (layar dan isi kartu), `Row` (`InfoItem`), `Box` (`FotoProfil`)
- **Komponen UI:** `Text`, `Button`, `Image`, `Icon`, `Card`
- **Modifier:** `size`, `clip(CircleShape)`, `background`, `padding`, `fillMaxWidth`, `fillMaxSize`, `verticalScroll`
- **Bonus animasi:** tombol **Sembunyikan Kontak / Tampilkan Kontak** menampilkan dan menyembunyikan kartu Kontak dengan `AnimatedVisibility`

## Struktur

```
composeApp/src/
├── commonMain/kotlin/com/itera/pam/myprofile/
│   ├── App.kt
│   ├── model/Profil.kt
│   └── ui/
│       ├── FotoProfil.kt
│       ├── InfoItem.kt
│       ├── ProfileCard.kt
│       ├── ProfileHeader.kt
│       └── ProfileScreen.kt
├── androidMain/   (MainActivity)
├── desktopMain/   (main.kt)
└── iosMain/       (MainViewController)
```

## Cara Menjalankan

1. Buka folder `MyProfileApp` ini di Android Studio (`File > Open`), tunggu Gradle sync selesai.
2. **Desktop:** `./gradlew :composeApp:run`
3. **Android:** pilih configuration `composeApp` lalu jalankan di emulator/device, atau `./gradlew :composeApp:installDebug`.

Proyek memakai Gradle 8.9 (wrapper disertakan), AGP 8.7.3, Kotlin 2.1.0, dan Compose Multiplatform 1.7.3. Jalankan Gradle dengan JDK 17 atau 21.
