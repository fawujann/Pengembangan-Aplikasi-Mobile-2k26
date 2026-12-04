package id.ac.itera.laporkampus

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.toRoute
import id.ac.itera.laporkampus.ai.AsistenGemini
import id.ac.itera.laporkampus.ai.buatClientGemini
import id.ac.itera.laporkampus.data.DriverFactory
import id.ac.itera.laporkampus.data.PenyimpanDrafDb
import id.ac.itera.laporkampus.data.SumberLaporanOffline
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import id.ac.itera.laporkampus.nav.RuteAsisten
import id.ac.itera.laporkampus.nav.RuteBeranda
import id.ac.itera.laporkampus.nav.RuteDetail
import id.ac.itera.laporkampus.nav.RuteForm
import id.ac.itera.laporkampus.nav.RuteProfil
import id.ac.itera.laporkampus.nav.TAB
import id.ac.itera.laporkampus.nav.pindahTab
import id.ac.itera.laporkampus.ui.AsistenViewModel
import id.ac.itera.laporkampus.ui.DaftarViewModel
import id.ac.itera.laporkampus.ui.DetailViewModel
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import id.ac.itera.laporkampus.ui.FormLaporanScreen
import id.ac.itera.laporkampus.ui.LayarAsisten
import id.ac.itera.laporkampus.ui.LayarDaftar
import id.ac.itera.laporkampus.ui.LayarDetail

val contoh = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti"))
)

val banyak = List(200) { i ->
    Laporan(i, "Laporan ke-$i", "GKU ${i % 3 + 1}", null)
}

@Composable
fun App(
    driverFactory: DriverFactory,
    slotFoto: @Composable () -> Unit = {},
    kunciGemini: String = ""
) = MaterialTheme {
    LaporKampusApp(driverFactory, slotFoto, kunciGemini)
}

@Composable
fun LaporKampusApp(
    driverFactory: DriverFactory,
    slotFoto: @Composable () -> Unit = {},
    kunciGemini: String = ""
) {
    val db = remember { LaporKampusDb(driverFactory.createDriver()) }
    val sumber = remember { SumberLaporanOffline(db) }
    val nav = rememberNavController()
    Scaffold(bottomBar = {
        NavigationBar {
            val entry by nav.currentBackStackEntryAsState()
            TAB.forEach { tab ->
                NavigationBarItem(
                    selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                    onClick = { pindahTab(nav, tab.rute) },
                    icon = { Icon(tab.ikon, contentDescription = null) },
                    label = { Text(tab.label) }
                )
            }
        }
    }) { padding ->
        NavHost(
            navController = nav,
            startDestination = RuteBeranda,
            modifier = Modifier.padding(padding).consumeWindowInsets(padding)
        ) {
            composable<RuteBeranda> {
                LayarDaftar(
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) },
                    vm = viewModel { DaftarViewModel(sumber) }
                )
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = viewModel { DetailViewModel(id, sumber) }
                val state by vm.uiState.collectAsState()
                LayarDetail(state, kembali = { nav.popBackStack() })
            }
            composable<RuteForm> {
                FormLaporanScreen(
                    selesai = { nav.popBackStack() },
                    vm = viewModel { FormLaporanViewModel(draf = PenyimpanDrafDb(db.drafQueries)) },
                    slotFoto = slotFoto
                )
            }
            composable<RuteAsisten> {
                LayarAsisten(
                    vm = viewModel { AsistenViewModel(AsistenGemini(buatClientGemini(), kunciGemini)) },
                    onPakai = { saran ->
                        val lokasi = if (saran.gedung == "Tidak disebut") "" else saran.gedung
                        db.drafQueries.simpanDraf("${saran.kategori}, urgensi ${saran.urgensi}", lokasi)
                        nav.navigate(RuteForm)
                    }
                )
            }
            composable<RuteProfil> { Text("Profil") }
        }
    }
}
