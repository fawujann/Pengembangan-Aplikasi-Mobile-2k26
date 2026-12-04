package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.ai.GeminiResponse
import id.ac.itera.laporkampus.ai.SaranLaporan
import id.ac.itera.laporkampus.ai.permintaan
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class GeminiDtoTest {
    private val json = Json { ignoreUnknownKeys = true }

    @Test
    fun permintaanMenjadiJsonSesuaiDokumentasi() {
        val teks = json.encodeToString(permintaan("AC netes"))
        println("[permintaan] $teks")
        assertTrue("\"responseMimeType\":\"application/json\"" in teks)
        assertTrue("\"responseSchema\":{\"type\":\"OBJECT\"" in teks)
        assertTrue("null" !in teks)
    }

    @Test
    fun jawabanDibacaDuaKali() {
        val badan = """{"candidates":[{"content":{"parts":[{"text":"{\"kategori\":\"AC\",\"gedung\":\"GKU 1\",\"urgensi\":\"Sedang\"}"}],"role":"model"},"finishReason":"STOP"}],"modelVersion":"gemini-3.5-flash-lite"}"""
        val luar = json.decodeFromString<GeminiResponse>(badan)
        val saran = json.decodeFromString<SaranLaporan>(luar.candidates!!.first().content!!.parts.first().text)
        println("[saran] $saran")
        assertEquals(SaranLaporan("AC", "GKU 1", "Sedang"), saran)
    }
}
