package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.ac.itera.laporkampus.model.Laporan

/** Versi modul: LazyColumn hanya menggambar kartu yang terlihat, lalu memakai ulang tempatnya. */
@Composable
fun DaftarLaporan(
    semua: List<Laporan>,
    onPilih: (Laporan) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(semua, key = { it.id }) { laporan ->
            KartuLaporan(laporan, onKlik = { onPilih(laporan) })
        }
    }
}

/**
 * Pembanding: Column + forEach menggambar SEMUA kartu sekaligus, termasuk yang tidak terlihat.
 * Column juga tidak bisa digulir tanpa verticalScroll(rememberScrollState()).
 */
@Composable
fun DaftarLaporanColumn(
    semua: List<Laporan>,
    onPilih: (Laporan) -> Unit
) {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        semua.forEach { laporan ->
            KartuLaporan(laporan, onKlik = { onPilih(laporan) })
        }
    }
}
