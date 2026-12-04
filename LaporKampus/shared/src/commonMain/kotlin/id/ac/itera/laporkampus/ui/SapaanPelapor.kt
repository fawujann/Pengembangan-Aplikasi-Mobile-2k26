package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color // BUKAN java.awt.Color (hanya ada di JVM/desktop)
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * Sapaan untuk pelapor di halaman utama LaporKampus.
 * Ada di commonMain, jadi satu kode ini dipakai Android, Desktop, dan iOS.
 */
@Composable
fun SapaanPelapor(nama: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(16.dp)) {
        Text(
            text = "Halo, $nama!",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = "Ada fasilitas kampus yang perlu dilaporkan hari ini?",
            color = Color.Gray,
        )
    }
}
