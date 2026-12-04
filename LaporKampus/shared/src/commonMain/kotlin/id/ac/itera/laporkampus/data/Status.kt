package id.ac.itera.laporkampus.data

fun artiStatus(kode: Int): String = when (kode) {
    in 200..299 -> "Berhasil"
    in 300..399 -> "Dialihkan ke alamat lain"
    in 400..499 -> "Salah di klien"
    in 500..599 -> "Salah di server"
    else -> "Kode tidak dikenal"
}
