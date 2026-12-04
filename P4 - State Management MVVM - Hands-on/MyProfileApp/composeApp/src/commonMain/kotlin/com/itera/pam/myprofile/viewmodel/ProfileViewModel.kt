package com.itera.pam.myprofile.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProfileViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun mulaiEdit() = _uiState.update {
        it.copy(
            sedangEdit = true,
            draftNama = it.profil.nama,
            draftBio = it.profil.bio,
            pesan = null
        )
    }

    fun ubahNama(teks: String) = _uiState.update { it.copy(draftNama = teks.take(40)) }

    fun ubahBio(teks: String) = _uiState.update { it.copy(draftBio = teks.take(200)) }

    fun simpan() {
        if (!_uiState.value.bisaSimpan) return
        _uiState.update {
            it.copy(
                profil = it.profil.copy(nama = it.draftNama.trim(), bio = it.draftBio.trim()),
                sedangEdit = false,
                pesan = "Profil berhasil disimpan"
            )
        }
    }

    fun batal() = _uiState.update { it.copy(sedangEdit = false, pesan = null) }

    fun aturDarkMode(aktif: Boolean) = _uiState.update { it.copy(darkMode = aktif) }

    fun gantiTampilanKontak() = _uiState.update { it.copy(tampilkanKontak = !it.tampilkanKontak) }
}
