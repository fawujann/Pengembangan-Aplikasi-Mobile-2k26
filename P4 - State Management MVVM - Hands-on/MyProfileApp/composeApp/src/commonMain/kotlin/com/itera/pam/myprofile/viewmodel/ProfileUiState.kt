package com.itera.pam.myprofile.viewmodel

import com.itera.pam.myprofile.data.Profil
import com.itera.pam.myprofile.data.profilContoh

data class ProfileUiState(
    val profil: Profil = profilContoh,
    val sedangEdit: Boolean = false,
    val draftNama: String = "",
    val draftBio: String = "",
    val darkMode: Boolean = false,
    val tampilkanKontak: Boolean = true,
    val pesan: String? = null
) {
    val galatNama: String?
        get() = if (sedangEdit && draftNama.isBlank()) "Nama tidak boleh kosong" else null

    val adaPerubahan: Boolean
        get() = draftNama.trim() != profil.nama || draftBio.trim() != profil.bio

    val bisaSimpan: Boolean
        get() = sedangEdit && draftNama.isNotBlank() && adaPerubahan
}
