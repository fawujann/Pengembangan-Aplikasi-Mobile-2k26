package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.platform.Pemberitahu

class PemberitahuPalsu : Pemberitahu {
    val pesan = mutableListOf<String>()

    override fun tampilkan(judul: String, isi: String) {
        pesan += "$judul: $isi"
    }
}
