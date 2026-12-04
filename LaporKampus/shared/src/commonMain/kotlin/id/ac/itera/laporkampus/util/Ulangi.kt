package id.ac.itera.laporkampus.util

fun ulangi(kali: Int, aksi: (Int) -> Unit): Int {
    require(kali >= 0) { "kali tidak boleh negatif" }
    var putaran = 1
    while (putaran <= kali) {
        aksi(putaran)
        putaran++
    }
    return kali
}
