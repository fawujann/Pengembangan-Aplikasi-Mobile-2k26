package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan

@Composable
fun LayarDaftar(semua: List<Laporan>) {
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

@Composable
fun LayarDaftar(
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit,
    vm: DaftarViewModel = viewModel { DaftarViewModel() }
) {
    val state by vm.uiState.collectAsState()
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = bukaForm) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan")
            }
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
            when (val s = state) {
                DaftarUiState.Memuat -> CircularProgressIndicator()
                is DaftarUiState.Berhasil -> DaftarLaporan(s.daftar, onPilih = { bukaDetail(it.id) })
                is DaftarUiState.Gagal -> Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(s.pesan)
                    Button(onClick = vm::muat) { Text("Coba lagi") }
                }
                DaftarUiState.Kosong -> Text("Belum ada laporan", color = Color.Gray)
            }
        }
    }
}
