package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.data.SumberLaporanPalsu
import id.ac.itera.laporkampus.data.pantauStatus
import id.ac.itera.laporkampus.model.StatusLaporan
import id.ac.itera.laporkampus.model.label
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis
import kotlin.test.Test
import kotlin.test.assertEquals

class AliranTest {
    @Test
    fun latihan1_collectDuaKali() = runBlocking {
        val aliran = pantauStatus(7)
        val pertama = measureTimeMillis {
            aliran.collect { println("[Latihan 1] collect #1: ${it.label()}") }
        }
        val kedua = measureTimeMillis {
            aliran.collect { println("[Latihan 1] collect #2: ${it.label()}") }
        }
        println("[Latihan 1] collect #1: $pertama ms, collect #2: $kedua ms, total: ${pertama + kedua} ms")
    }

    @Test
    fun latihan2_tukarFilterDanMap() = runBlocking {
        val notifikasi = mutableListOf<String>()
        pantauStatus(7)
            .map { it.label() }
            .filter { it != StatusLaporan.Baru.label() }
            .onEach { println("[Latihan 2] Log: $it") }
            .collect {
                println("[Latihan 2] Notifikasi: $it")
                notifikasi += it
            }
        assertEquals(listOf("Ditangani Pak Joko", "Selesai: Lampu proyektor diganti"), notifikasi)
    }

    @Test
    fun latihan3_pantauTigaStatus() = runBlocking {
        val hasil = SumberLaporanPalsu().pantau(7).toList()
        hasil.forEach { println("[Latihan 3] ${it.ringkasStatus()}") }
        assertEquals(3, hasil.size)
        assertEquals(StatusLaporan.Baru, hasil[0].status)
        assertEquals(StatusLaporan.Diproses("Pak Joko"), hasil[1].status)
        assertEquals(StatusLaporan.Selesai("Lampu proyektor diganti"), hasil[2].status)
        assertEquals(hasil[0], hasil[2].copy(status = StatusLaporan.Baru))
    }

    private fun id.ac.itera.laporkampus.model.Laporan.ringkasStatus() =
        "#$id $judul -> ${status.label()}"
}
