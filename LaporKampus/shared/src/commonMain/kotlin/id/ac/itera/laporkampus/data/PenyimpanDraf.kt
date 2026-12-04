package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.db.DrafQueries

interface PenyimpanDraf {
    fun ambil(): Pair<String, String>?
    fun simpan(judul: String, lokasi: String)
    fun hapus()
}

class PenyimpanDrafDb(private val q: DrafQueries) : PenyimpanDraf {
    override fun ambil() = q.ambilDraf().executeAsOneOrNull()?.let { it.judul to it.lokasi }
    override fun simpan(judul: String, lokasi: String) {
        q.simpanDraf(judul, lokasi)
    }
    override fun hapus() {
        q.hapusDraf()
    }
}
