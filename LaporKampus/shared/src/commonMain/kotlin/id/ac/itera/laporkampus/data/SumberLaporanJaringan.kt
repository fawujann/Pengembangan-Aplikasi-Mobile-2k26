package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan

fun LaporanDto.keLaporan(): Laporan = Laporan(
    id = id,
    judul = title,
    lokasi = "Pelapor $userId",
    fotoUrl = null,
    status = if (completed) StatusLaporan.Selesai("Sudah ditangani") else StatusLaporan.Baru
)

class SumberLaporanJaringan(private val api: LaporanApi = LaporanApi()) : PengirimLaporan {
    suspend fun semua(): List<Laporan> = api.semua().map { it.keLaporan() }

    suspend fun ambil(id: Int): Laporan = api.ambil(id).keLaporan()

    override suspend fun kirim(judul: String, lokasi: String): String = try {
        api.kirim(LaporanBaruDto(userId = 1, title = "$judul - $lokasi"))
        "Laporan terkirim"
    } catch (e: Exception) {
        pesanUntuk(e)
    }
}
