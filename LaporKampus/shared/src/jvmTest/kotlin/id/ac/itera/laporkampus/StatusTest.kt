package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.data.artiStatus
import kotlin.test.Test
import kotlin.test.assertEquals

class StatusTest {
    @Test
    fun artiStatusSetiapKelompok() {
        listOf(200, 201, 301, 404, 500, 99).forEach { println("[artiStatus] $it -> ${artiStatus(it)}") }
        assertEquals("Berhasil", artiStatus(200))
        assertEquals("Dialihkan ke alamat lain", artiStatus(301))
        assertEquals("Salah di klien", artiStatus(404))
        assertEquals("Salah di server", artiStatus(500))
    }
}
