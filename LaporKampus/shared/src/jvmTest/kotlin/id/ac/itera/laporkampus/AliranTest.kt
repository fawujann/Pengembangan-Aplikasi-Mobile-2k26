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

/**
 * Pakai runBlocking (waktu nyata), bukan runTest, supaya delay di Flow benar-benar ditunggu.
 * Jalankan: ./gradlew :shared:jvmTest --tests "*AliranTest*" --rerun-tasks -i
 */
class AliranTest {

    /**
     * Latihan 1 — collect dua kali berturut-turut.
     * Flow itu cold: setiap collect menjalankan blok flow { } DARI AWAL, termasuk semua delay.
     * Satu kali collect ≈ 1500 + 2000 = 3500 ms, jadi dua kali ≈ 7000 ms dan ketiga status tercetak dua kali.
     */
    @Test
    fun latihan1_collectDuaKali() = runBlocking {
        val aliran = pantauStatus(7) // belum menjalankan apa pun
        val pertama = measureTimeMillis {
            aliran.collect { println("[Latihan 1] collect #1: ${it.label()}") }
        }
        val kedua = measureTimeMillis {
            aliran.collect { println("[Latihan 1] collect #2: ${it.label()}") }
        }
        println("[Latihan 1] collect #1: $pertama ms, collect #2: $kedua ms, total: ${pertama + kedua} ms")
    }

    /*
     * Latihan 2 — urutan filter dan map DITUKAR (map dulu, baru filter).
     *
     * SEBELUM diperbaiki:
     *     pantauStatus(7)
     *         .map { it.label() }
     *         .filter { it !is StatusLaporan.Baru }
     *
     * Error compiler:
     *   e: .../AliranTest.kt:20:23 Check for instance is always 'true'.
     *
     * Kenapa: setelah map, nilai di aliran sudah String ("Menunggu petugas", ...), bukan
     * StatusLaporan lagi. String tidak mungkin berupa StatusLaporan.Baru, jadi `it !is ...`
     * SELALU true. Seandainya compiler tidak menolak, filter itu tidak menyaring apa pun dan
     * "Menunggu petugas" ikut lolos sebagai notifikasi — bug diam-diam. Setiap operator
     * menerima tipe keluaran operator sebelumnya, jadi syarat filter harus ditulis untuk String.
     *
     * PERBAIKAN (urutan tetap ditukar): bandingkan dengan teks label status Baru.
     */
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

    /** Latihan 3 — SumberLaporanPalsu.pantau memancarkan tiga status lewat copy(status = ...). */
    @Test
    fun latihan3_pantauTigaStatus() = runBlocking {
        val hasil = SumberLaporanPalsu().pantau(7).toList()
        hasil.forEach { println("[Latihan 3] ${it.ringkasStatus()}") }
        assertEquals(3, hasil.size)
        assertEquals(StatusLaporan.Baru, hasil[0].status)
        assertEquals(StatusLaporan.Diproses("Pak Joko"), hasil[1].status)
        assertEquals(StatusLaporan.Selesai("Lampu proyektor diganti"), hasil[2].status)
        // copy hanya mengganti status; id, judul, lokasi tetap sama
        assertEquals(hasil[0], hasil[2].copy(status = StatusLaporan.Baru))
    }

    private fun id.ac.itera.laporkampus.model.Laporan.ringkasStatus() =
        "#$id $judul -> ${status.label()}"
}
