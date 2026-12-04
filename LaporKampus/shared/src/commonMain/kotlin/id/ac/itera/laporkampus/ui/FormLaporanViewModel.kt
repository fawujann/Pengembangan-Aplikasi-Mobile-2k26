package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.data.SumberLaporanJaringan
import id.ac.itera.laporkampus.db.DrafQueries
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@OptIn(FlowPreview::class)
class FormLaporanViewModel(
    private val sumber: SumberLaporanJaringan = SumberLaporanJaringan(),
    private val q: DrafQueries
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    init {
        q.ambilDraf().executeAsOneOrNull()?.let { d ->
            _uiState.update { it.copy(judul = d.judul, lokasi = d.lokasi) }
        }
        viewModelScope.launch {
            _uiState.debounce(500).collect {
                if (it.judul.isBlank() && it.lokasi.isBlank()) q.hapusDraf()
                else q.simpanDraf(it.judul, it.lokasi)
            }
        }
    }

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40), pesan = null) }

    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks, pesan = null) }

    fun kirim() {
        if (!_uiState.value.bisaKirim) return

        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true, pesan = null) }
            val pesan = sumber.kirim(_uiState.value.judul.trim(), _uiState.value.lokasi.trim())
            if (pesan == "Laporan terkirim") {
                q.hapusDraf()
                _uiState.value = FormLaporanUiState(pesan = pesan)
            } else {
                _uiState.update { it.copy(sedangMengirim = false, pesan = pesan) }
            }
        }
    }
}
