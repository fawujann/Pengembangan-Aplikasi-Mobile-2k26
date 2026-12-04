package id.ac.itera.laporkampus

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.ac.itera.laporkampus.ui.SapaanPelapor
import id.ac.itera.laporkampus.ui.TombolAksi

@Composable
@Preview
fun App() = MaterialTheme {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.safeContentPadding()) {
            SapaanPelapor(nama = "Fauzan")
            TombolAksi()
        }
    }
}
