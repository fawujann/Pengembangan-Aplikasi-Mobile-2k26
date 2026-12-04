package id.ac.itera.laporkampus.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val prioritas: Int = 3,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {
    val judulValid: Boolean
        get() = judul.trim().length >= 3

    val galatJudul: String?
        get() = if (judul.isNotEmpty() && !judulValid) "Judul minimal tiga huruf" else null

    val bisaKirim: Boolean
        get() = judulValid &&
                lokasi.isNotBlank() && !sedangMengirim
}
