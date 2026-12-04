package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color // BUKAN java.awt.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan

@Composable
fun LayarDaftar(semua: List<Laporan>) {
    // Hanya yang belum Selesai, terbaru (id terbesar) di atas. Daftar `semua` tetap utuh.
    val aktif = semua
        .filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.id }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("LaporKampus", fontSize = 28.sp)
        Text("${aktif.size} laporan aktif", color = Color.Gray)
        aktif.take(3).forEach { KartuLaporan(it, onKlik = { bukaDetail(it.id) }) }

        Text("Tiga cara memakai KartuLaporan", color = Color.Gray)
        TigaCaraKartu(semua.first())
    }
}
