package id.ac.itera.laporkampus

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import id.ac.itera.laporkampus.ui.DaftarLaporan

val contoh = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti"))
)

val banyak = List(200) { i ->
    Laporan(i, "Laporan ke-$i", "GKU ${i % 3 + 1}", null)
}

/*
 * Perbandingan 200 laporan (desktop, satu kali jalan, waktu bisa sedikit berbeda):
 *   DaftarLaporan (LazyColumn)               : 6 dari 200 kartu digambar, frame pertama 365 ms
 *   DaftarLaporanColumn (Column + forEach)   : 200 dari 200 kartu digambar, frame pertama 627 ms
 * Tampilan di layar sama (±6 kartu terlihat), tetapi Column menggambar semua kartu sekaligus.
 */
@Composable
@Preview
fun App() = MaterialTheme {
    DaftarLaporan(banyak, onPilih = { println("Dipilih #${it.id}") })
}
