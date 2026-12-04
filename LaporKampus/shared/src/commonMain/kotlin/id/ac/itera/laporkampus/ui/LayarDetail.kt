package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LayarDetail(id: Int, kembali: () -> Unit) {
    Column(Modifier.padding(16.dp)) {
        TextButton(onClick = kembali) { Text("Kembali") }
        Text("Detail laporan #$id", fontSize = 24.sp)
    }
}
