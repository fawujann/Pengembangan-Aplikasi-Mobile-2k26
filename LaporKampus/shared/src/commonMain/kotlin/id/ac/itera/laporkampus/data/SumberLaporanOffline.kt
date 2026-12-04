package id.ac.itera.laporkampus.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import app.cash.sqldelight.coroutines.mapToOneOrNull
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.db.LaporanEntity
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

fun LaporanEntity.keLaporan() = Laporan(
    id = id.toInt(),
    judul = judul,
    lokasi = lokasi,
    fotoUrl = null,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "Selesai" -> StatusLaporan.Selesai("")
        else -> StatusLaporan.Baru
    }
)

fun pantauSemua(db: LaporKampusDb): Flow<List<Laporan>> =
    db.laporanQueries.semua()
        .asFlow()
        .mapToList(Dispatchers.Default)
        .map { daftar -> daftar.map { it.keLaporan() } }

private fun StatusLaporan.teks(): String = when (this) {
    StatusLaporan.Baru -> "Baru"
    is StatusLaporan.Diproses -> "Diproses"
    is StatusLaporan.Selesai -> "Selesai"
    is StatusLaporan.Ditolak -> "Ditolak"
}

class SumberLaporanOffline(
    private val db: LaporKampusDb,
    private val jaringan: SumberLaporanJaringan = SumberLaporanJaringan()
) {
    fun pantauSemua(): Flow<List<Laporan>> = pantauSemua(db)

    fun pantau(id: Int): Flow<Laporan?> =
        db.laporanQueries.byId(id.toLong())
            .asFlow()
            .mapToOneOrNull(Dispatchers.Default)
            .map { it?.keLaporan() }

    suspend fun segarkan() {
        val dariServer = jaringan.semua()
        db.transaction {
            db.laporanQueries.hapusSemua()
            dariServer.forEach {
                db.laporanQueries.simpan(
                    it.id.toLong(), it.judul, it.lokasi, it.status.teks(),
                    (it.status as? StatusLaporan.Diproses)?.petugas
                )
            }
        }
    }
}
