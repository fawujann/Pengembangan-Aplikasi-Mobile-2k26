package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.data.ambilLaporan
import id.ac.itera.laporkampus.data.ambilRiwayat
import id.ac.itera.laporkampus.data.muatDetail
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * measureTimeMillis hanya ada di JVM, jadi pengukuran ditaruh di jvmTest, bukan commonMain.
 * Sengaja memakai runBlocking (waktu nyata), BUKAN runTest — runTest melompati delay
 * (virtual time) sehingga semua hasil akan mendekati 0 ms.
 *
 * Jalankan: ./gradlew :shared:jvmTest --tests "*UkurWaktuTest*" -i
 */
class UkurWaktuTest {

    // Salinan ambilRiwayat versi modul asli (delay 800) untuk membuktikan angka 1800 ms.
    private suspend fun ambilRiwayatAsli(id: Int): List<String> {
        delay(800)
        return listOf("Dikirim 08.10", "Diterima 08.40")
    }

    /**
     * Latihan 1 — ambilRiwayat sekarang delay(1500), ambilLaporan delay(1000).
     * TEBAKAN: bersamaan ≈ 1500 ms (menunggu yang paling lama),
     *          berurutan ≈ 2500 ms (1000 + 1500).
     */
    @Test
    fun latihan1_bersamaanVsBerurutan() = runBlocking {
        val bersamaan = measureTimeMillis {
            val a = async { ambilLaporan(7) }
            val b = async { ambilRiwayat(7) }
            a.await(); b.await()
        }
        val berurutan = measureTimeMillis {
            ambilLaporan(7)
            ambilRiwayat(7)
        }
        println("[Latihan 1] Bersamaan: $bersamaan ms")
        println("[Latihan 1] Berurutan: $berurutan ms")
    }

    /**
     * Latihan 2 — async { }.await() ditulis SATU BARIS.
     * await() langsung dipanggil tepat setelah async dibuat, jadi coroutine pemanggil
     * berhenti menunggu hasil pertama SEBELUM async kedua sempat dimulai.
     * Hasilnya berurutan lagi: 1000 + 800 = 1800 ms (versi modul), bukan 1000 ms.
     */
    @Test
    fun latihan2_asyncAwaitSatuBaris() = runBlocking {
        val benar = measureTimeMillis {
            val a = async { ambilLaporan(7) }
            val b = async { ambilRiwayatAsli(7) }
            a.await(); b.await()
        }
        val satuBaris = measureTimeMillis {
            val laporan = async { ambilLaporan(7) }.await()
            val riwayat = async { ambilRiwayatAsli(7) }.await()
        }
        println("[Latihan 2] async dulu, await belakangan : $benar ms")
        println("[Latihan 2] async { }.await() satu baris : $satuBaris ms")
    }

    /** Latihan 3 — muatDetail lewat withContext(Dispatchers.IO) tetap mengembalikan Laporan. */
    @Test
    fun latihan3_muatDetail() = runBlocking {
        val laporan = muatDetail(7)
        println("[Latihan 3] muatDetail(7) = $laporan")
        assertEquals(7, laporan.id)
    }
}
