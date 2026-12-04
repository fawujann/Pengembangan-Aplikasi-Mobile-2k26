package id.ac.itera.laporkampus

import kotlin.test.Test
import kotlin.test.assertEquals

class PemberitahuPalsuTest {
    @Test
    fun setiapPesanTersimpan() {
        val palsu = PemberitahuPalsu()
        palsu.tampilkan("Laporan #7", "Diproses")
        palsu.tampilkan("Laporan #7", "Selesai")
        println("[PemberitahuPalsu] ${palsu.pesan}")
        assertEquals(listOf("Laporan #7: Diproses", "Laporan #7: Selesai"), palsu.pesan)
    }
}
