package id.ac.itera.laporkampus.model

/*
 * CATATAN ERROR setelah menambah `data class Ditolak(val alasan: String)` di StatusLaporan
 * (./gradlew :shared:compileKotlinJvm) — hanya 1 error yang muncul:
 *
 *   e: .../model/LaporanExt.kt:3:37 'when' expression must be exhaustive.
 *      Add the 'is Ditolak' branch or an 'else' branch.
 *
 * Penyebab: StatusLaporan adalah sealed class, jadi compiler tahu semua turunannya.
 * `when` di label() belum punya cabang untuk Ditolak, sehingga tidak lagi lengkap.
 *
 * Perbaikan: tambah cabang `is StatusLaporan.Ditolak`. Sengaja TIDAK memakai `else`,
 * supaya kalau nanti ada status baru lagi, compiler kembali menunjuk tempat ini.
 */
fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Menunggu petugas"
    is StatusLaporan.Diproses -> "Ditangani $petugas"
    is StatusLaporan.Selesai -> "Selesai: $catatan"
    is StatusLaporan.Ditolak -> "Ditolak: $alasan"
}

fun Laporan.ringkas(): String = "#$id $judul, $lokasi"

/**
 * true kalau laporan punya foto yang tidak kosong, tanpa memakai `!!`.
 * - fotoUrl null      -> `?.` berhenti dan menghasilkan null -> `?:` mengganti jadi false
 * - fotoUrl "" / "  " -> isNotBlank() = false
 * - fotoUrl berisi    -> isNotBlank() = true
 */
fun Laporan.adaFoto(): Boolean = fotoUrl?.isNotBlank() ?: false
