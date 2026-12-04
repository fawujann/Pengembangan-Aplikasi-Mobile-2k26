package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.util.ulangi
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class UlangiTest {

    @Test
    fun lambdaDiLuarKurung() {
        val hasil = mutableListOf<String>()
        ulangi(3) { hasil += "Laporan ke-$it" }      // `it` = nomor putaran
        hasil.forEach { println("[ulangi] $it") }
        assertEquals(listOf("Laporan ke-1", "Laporan ke-2", "Laporan ke-3"), hasil)
    }

    @Test
    fun lambdaDisimpanDiVariabel() {
        var total = 0
        val tambahkan: (Int) -> Unit = { nomor -> total += nomor }  // fungsi sebagai nilai
        val jumlahPutaran = ulangi(4, tambahkan)
        println("[ulangi] 1+2+3+4 = $total dalam $jumlahPutaran putaran")
        assertEquals(10, total)
        assertEquals(4, jumlahPutaran)
    }

    @Test
    fun nolDanNegatif() {
        var dipanggil = 0
        ulangi(0) { dipanggil++ }
        assertEquals(0, dipanggil)
        assertFailsWith<IllegalArgumentException> { ulangi(-1) { } }
    }
}
