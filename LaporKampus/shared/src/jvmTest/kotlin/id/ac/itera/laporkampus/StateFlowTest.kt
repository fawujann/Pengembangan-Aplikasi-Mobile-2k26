package id.ac.itera.laporkampus

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals

class StateFlowTest {

    private fun jalankan(label: String, urutan: List<String>): List<String> = runBlocking {
        val tercetak = mutableListOf<String>()
        val state = MutableStateFlow("")
        val ui = launch {
            state.collect {
                println("[$label] UI menggambar: '$it'")
                tercetak += it
            }
        }
        for (nilai in urutan) {
            delay(100)
            state.value = nilai
        }
        delay(100)
        ui.cancel()
        tercetak
    }

    @Test
    fun urutanModul() {
        val hasil = jalankan("modul", listOf("AC", "AC", "AC mati"))
        assertEquals(listOf("", "AC", "AC mati"), hasil)
    }

    @Test
    fun urutanDiganti() {
        val hasil = jalankan("diganti", listOf("AC", "AC mati", "AC"))
        assertEquals(listOf("", "AC", "AC mati", "AC"), hasil)
    }
}
