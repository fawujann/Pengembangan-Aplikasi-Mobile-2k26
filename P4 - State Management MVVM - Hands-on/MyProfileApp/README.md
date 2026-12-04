# My Profile App (Minggu 4)

Tugas Praktikum Minggu 4 (Pertemuan 4 — State Management dan MVVM), IF25-22017 Pengembangan Aplikasi Mobile, ITERA.

Pengembangan dari My Profile App minggu lalu (`P3 - Compose Multiplatform Basics - Hands-on/MyProfileApp`) dengan:

1. **MVVM** — `ProfileViewModel` dengan `StateFlow` dan data class `ProfileUiState`
2. **Edit profil** — form edit nama dan bio dengan state hoisting dan tombol Simpan yang memperbarui ViewModel
3. **Dark mode** — `Switch` gelap/terang yang state-nya disimpan di ViewModel, dengan transisi warna yang halus

## Screenshot (Android)

| Profile view | Edit form | Dark mode |
|---|---|---|
| ![Profile view](screenshots/1-profile-view.png) | ![Edit form](screenshots/3-edit-form.png) | ![Dark mode](screenshots/5-dark-mode.png) |

| Validasi nama kosong | Setelah disimpan | Transisi ke dark mode | Dark mode setelah layar diputar |
|---|---|---|---|
| ![Nama kosong](screenshots/2-edit-nama-kosong.png) | ![Tersimpan](screenshots/4-profil-tersimpan.png) | ![Transisi](screenshots/5a-dark-mode-transisi.png) | ![Diputar](screenshots/6-dark-mode-diputar.png) |

## Struktur Folder

```
composeApp/src/commonMain/kotlin/com/itera/pam/myprofile/
├── App.kt
├── data/
│   └── Profil.kt                 data class Profil dan data awal
├── viewmodel/
│   ├── ProfileUiState.kt         satu data class untuk seluruh layar
│   └── ProfileViewModel.kt       MutableStateFlow private, StateFlow publik
└── ui/
    ├── ProfileScreen.kt          layar stateless, menerima state dan lambda
    ├── EditProfileForm.kt        form edit stateless
    ├── KolomTeks.kt              TextField stateless
    ├── PengaturanTema.kt         Switch dark mode stateless
    ├── ProfileHeader.kt, ProfileCard.kt, InfoItem.kt, FotoProfil.kt
    └── theme/ProfileTheme.kt     tema terang/gelap dengan animasi warna
```

## MVVM

**`ProfileUiState`** menyimpan semua yang dibutuhkan layar: `profil` yang tersimpan, `sedangEdit`, `draftNama`, `draftBio`, `darkMode`, `tampilkanKontak`, dan `pesan`. Nilai turunan dihitung dengan `get()`, tidak disimpan:

- `galatNama` — "Nama tidak boleh kosong" saat nama di form kosong
- `adaPerubahan` — draft berbeda dari profil tersimpan
- `bisaSimpan` — sedang edit, nama tidak kosong, dan ada perubahan

**`ProfileViewModel`** memegang `private val _uiState = MutableStateFlow(ProfileUiState())` dan membukanya sebagai `val uiState: StateFlow<ProfileUiState>`. Semua perubahan memakai `_uiState.update { it.copy(...) }`:

| Fungsi | Yang dilakukan |
|---|---|
| `mulaiEdit()` | Membuka form dan menyalin nama serta bio ke draft |
| `ubahNama(teks)`, `ubahBio(teks)` | Mengubah draft (maksimal 40 dan 200 karakter) |
| `simpan()` | Menyalin draft ke `profil` hanya bila `bisaSimpan`, lalu menutup form |
| `batal()` | Menutup form tanpa mengubah profil |
| `aturDarkMode(aktif)` | Menyimpan pilihan tema |
| `gantiTampilanKontak()` | Menampilkan/menyembunyikan kartu Kontak |

`App` mengambil ViewModel dengan `viewModel { ProfileViewModel() }` dan membacanya dengan `collectAsState()`. Karena state ada di ViewModel, isi form dan pilihan dark mode tetap bertahan saat layar diputar.

## State Hoisting

Semua komponen di `ui/` stateless: tidak ada `remember` untuk data profil di dalamnya. State turun sebagai parameter, event naik lewat lambda:

```
App ── state ──▶ ProfileScreen ── nama, bio, galatNama, bisaSimpan ──▶ EditProfileForm ── value ──▶ KolomTeks
App ◀── vm::ubahNama, vm::simpan, ... ── ProfileScreen ◀── onNamaChange, onSimpan ── EditProfileForm ◀── onValueChange ── KolomTeks
```

`KolomTeks` dipakai untuk Nama (satu baris, dengan pesan galat) dan Bio (beberapa baris).

## Dark Mode yang Halus (bonus)

`ProfileTheme(darkMode)` memilih `lightColorScheme()` atau `darkColorScheme()`, lalu setiap warna utama (`primary`, `background`, `surface`, `onSurface`, `surfaceContainerHighest`, dan lainnya) dianimasikan dengan `animateColorAsState(tween(500))`. Hasilnya warna berpindah perlahan selama 0,5 detik, bukan langsung berganti — terlihat di screenshot transisi di atas. Warna teks sekunder memakai `colorScheme.onSurfaceVariant` sehingga tetap terbaca di kedua tema.

## Cara Menjalankan

1. Buka folder `MyProfileApp` ini di Android Studio (`File > Open`), tunggu Gradle sync selesai.
2. **Android:** pilih configuration `composeApp` lalu jalankan di emulator/device, atau `./gradlew :composeApp:installDebug`.
3. **Desktop:** `./gradlew :composeApp:run`

Proyek memakai Gradle 8.9 (wrapper disertakan), AGP 8.7.3, Kotlin 2.1.0, Compose Multiplatform 1.7.3, dan `lifecycle-viewmodel-compose` 2.8.4 dari JetBrains. Jalankan Gradle dengan JDK 17 atau 21.
