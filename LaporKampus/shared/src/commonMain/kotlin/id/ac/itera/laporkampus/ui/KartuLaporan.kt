package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color // BUKAN java.awt.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import id.ac.itera.laporkampus.model.Laporan

@Composable
fun KartuLaporan(
    laporan: Laporan,          // wajib diisi
    ringkas: Boolean = false,  // punya nilai bawaan
    onKlik: () -> Unit = {}    // dipanggil saat diketuk
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onKlik() },
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(laporan.judul, fontWeight = FontWeight.Bold)
                if (!ringkas) Text(laporan.lokasi, color = Color.Gray)
            }
            LabelStatus(laporan.status)
        }
    }
}

/** Sementara: membuka detail baru dibahas di Modul 5, untuk sekarang cukup dicetak. */
fun bukaDetail(id: Int) {
    println("Buka detail laporan #$id")
}

/** Tiga cara memakai satu komponen KartuLaporan yang sama. */
@Composable
fun TigaCaraKartu(laporan: Laporan) {
    // 1. Hanya parameter wajib: ringkas = false, onKlik = {} (bawaan)
    KartuLaporan(laporan)
    // 2. Ganti satu nilai bawaan dengan argumen bernama: lokasi disembunyikan
    KartuLaporan(laporan, ringkas = true)
    // 3. Kirim lambda: KartuLaporan hanya memanggil onKlik, pemanggil yang memutuskan aksinya
    KartuLaporan(laporan, onKlik = { bukaDetail(laporan.id) })
}
