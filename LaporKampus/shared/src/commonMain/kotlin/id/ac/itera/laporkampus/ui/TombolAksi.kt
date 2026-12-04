package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Tiga level penekanan tombol Material 3:
 * - Button         -> aksi utama (paling menonjol, berwarna penuh)
 * - OutlinedButton -> aksi sekunder (hanya garis tepi)
 * - TextButton     -> aksi ringan/tersier (hanya teks)
 */
@Composable
fun TombolAksi(
    onKirim: () -> Unit = {},
    onSimpanDraf: () -> Unit = {},
    onBatal: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Button(onClick = onKirim) {
            Text("Kirim Laporan")
        }
        OutlinedButton(onClick = onSimpanDraf) {
            Text("Simpan Draf")
        }
        TextButton(onClick = onBatal) {
            Text("Batal")
        }
    }
}
