package id.ac.itera.laporkampus.data

class SumberUji : PengirimLaporan {
    val terkirim = mutableListOf<Pair<String, String>>()
    var gagal = false

    override suspend fun kirim(judul: String, lokasi: String): String {
        if (gagal) return "Tidak ada koneksi internet"
        terkirim += judul to lokasi
        return "Laporan terkirim"
    }
}

class DrafUji : PenyimpanDraf {
    var isi: Pair<String, String>? = null
    override fun ambil() = isi
    override fun simpan(judul: String, lokasi: String) { isi = judul to lokasi }
    override fun hapus() { isi = null }
}
