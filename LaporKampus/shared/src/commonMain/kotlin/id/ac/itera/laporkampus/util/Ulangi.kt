package id.ac.itera.laporkampus.util

/**
 * Versi sendiri dari `ulangi` di Modul 3.
 *
 * Bedanya dengan versi modul (`for (i in 1..kali) aksi(i)`):
 * - memakai `while`, bukan `for` + range
 * - menolak `kali` negatif dengan require (pola Modul 2)
 * - mengembalikan berapa kali aksi dijalankan
 *
 * `aksi: (Int) -> Unit` artinya parameter ini adalah FUNGSI yang menerima satu Int
 * (nomor putaran, mulai dari 1) dan tidak mengembalikan apa-apa. Karena aksi adalah
 * parameter terakhir, lambda-nya boleh ditulis di luar kurung: ulangi(3) { ... }.
 */
fun ulangi(kali: Int, aksi: (Int) -> Unit): Int {
    require(kali >= 0) { "kali tidak boleh negatif" }
    var putaran = 1
    while (putaran <= kali) {
        aksi(putaran)
        putaran++
    }
    return kali
}
