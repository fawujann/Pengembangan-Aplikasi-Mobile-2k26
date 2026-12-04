package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.laporkampus.ai.SaranLaporan

@Composable
fun LayarAsisten(vm: AsistenViewModel, onPakai: (SaranLaporan) -> Unit) {
    val ui by vm.ui.collectAsState()
    var deskripsi by rememberSaveable { mutableStateOf("") }
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Asisten AI", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text(
            "Deskripsi diproses layanan AI. Jangan menulis nama, NIM, atau nomor HP.",
            fontSize = 12.sp,
            color = Color.Gray
        )
        KolomTeks("Deskripsi kerusakan", deskripsi) { deskripsi = it }
        Button(
            onClick = { vm.minta(deskripsi) },
            enabled = ui != AsistenUiState.Memuat && deskripsi.isNotBlank()
        ) {
            Text("Minta saran")
        }
        when (val s = ui) {
            AsistenUiState.Kosong -> Unit
            AsistenUiState.Memuat -> CircularProgressIndicator()
            is AsistenUiState.Saran -> KartuSaran(
                saran = s.isi,
                onPakai = {
                    onPakai(s.isi)
                    vm.abaikan()
                },
                onAbaikan = vm::abaikan
            )
            is AsistenUiState.Gagal -> Text(s.pesan, color = MaterialTheme.colorScheme.error)
        }
    }
}
