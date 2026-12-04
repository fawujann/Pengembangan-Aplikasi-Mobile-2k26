package id.ac.itera.laporkampus.ai

import kotlinx.coroutines.delay

interface AsistenLaporan {
    suspend fun sarankan(isi: String): Result<SaranLaporan>
}

class AsistenPalsu : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> {
        delay(1000)
        return Result.success(SaranLaporan("AC", "GKU 1", "Sedang", "data palsu"))
    }
}

class AsistenGagal : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> {
        delay(1000)
        return Result.failure(Exception("Simulasi AI gagal"))
    }
}
