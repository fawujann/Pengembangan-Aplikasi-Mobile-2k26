package id.ac.itera.laporkampus.data

interface PengirimLaporan {
    suspend fun kirim(judul: String, lokasi: String): String
}
