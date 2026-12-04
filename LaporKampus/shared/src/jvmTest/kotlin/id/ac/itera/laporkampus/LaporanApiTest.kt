package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.data.LaporanApi
import id.ac.itera.laporkampus.data.LaporanBaruDto
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals

class LaporanApiTest {
    private val api = LaporanApi()

    @Test
    fun ambilSemuaSatuDanKirim() = runBlocking {
        val semua = api.semua()
        println("[semua] ${semua.size} data, pertama: ${semua.first()}")
        val satu = api.ambil(1)
        println("[ambil] $satu")
        val baru = api.kirim(LaporanBaruDto(userId = 1, title = "Proyektor mati"))
        println("[kirim] $baru")
        assertEquals(200, semua.size)
        assertEquals(1, satu.id)
        assertEquals("Proyektor mati", baru.title)
    }
}
