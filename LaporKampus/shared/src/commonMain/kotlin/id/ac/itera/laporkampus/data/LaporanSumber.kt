package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext

suspend fun ambilLaporan(id: Int): Laporan {
    delay(1000) // pura-pura menunggu server
    return Laporan(id, "Proyektor mati", "GKU 1 R201", null)
}

suspend fun ambilRiwayat(id: Int): List<String> {
    delay(1500) // diubah dari delay(800) untuk latihan pengukuran waktu
    return listOf("Dikirim 08.10", "Diterima 08.40")
}

/**
 * withContext memindahkan pekerjaan ke dispatcher IO (jaringan/database/berkas),
 * lalu kembali ke pemanggil sambil membawa hasilnya.
 * Di commonMain, Dispatchers.IO butuh import kotlinx.coroutines.IO —
 * tanpa itu muncul "Unresolved reference: IO".
 */
suspend fun muatDetail(id: Int): Laporan =
    withContext(Dispatchers.IO) {
        ambilLaporan(id)
    }

/**
 * Flow memancarkan beberapa nilai dari waktu ke waktu. Tidak memakai `suspend`:
 * membuat Flow tidak menunggu apa-apa, yang menunggu adalah pihak yang collect.
 * Flow bersifat cold — isi blok ini baru jalan saat collect dipanggil.
 */
fun pantauStatus(id: Int): Flow<StatusLaporan> = flow {
    emit(StatusLaporan.Baru)
    delay(1500)
    emit(StatusLaporan.Diproses("Pak Joko"))
    delay(2000)
    emit(StatusLaporan.Selesai("Lampu proyektor diganti"))
}
