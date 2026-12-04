package com.itera.pam.myprofile.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.myprofile.viewmodel.ProfileUiState

@Composable
fun ProfileScreen(
    state: ProfileUiState,
    onDarkModeChange: (Boolean) -> Unit,
    onMulaiEdit: () -> Unit,
    onNamaChange: (String) -> Unit,
    onBioChange: (String) -> Unit,
    onSimpan: () -> Unit,
    onBatal: () -> Unit,
    onGantiTampilanKontak: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        PengaturanTema(darkMode = state.darkMode, onDarkModeChange = onDarkModeChange)

        ProfileHeader(state.profil)

        if (state.sedangEdit) {
            EditProfileForm(
                nama = state.draftNama,
                bio = state.draftBio,
                galatNama = state.galatNama,
                bisaSimpan = state.bisaSimpan,
                onNamaChange = onNamaChange,
                onBioChange = onBioChange,
                onSimpan = onSimpan,
                onBatal = onBatal
            )
        } else {
            ProfileCard(judul = "Tentang Saya") {
                Text(state.profil.bio)
            }
            OutlinedButton(onClick = onMulaiEdit, modifier = Modifier.fillMaxWidth()) {
                Icon(Icons.Default.Edit, contentDescription = null)
                Text("Edit Profil", modifier = Modifier.padding(start = 8.dp))
            }
        }

        state.pesan?.let {
            Text(it, color = MaterialTheme.colorScheme.primary)
        }

        Button(onClick = onGantiTampilanKontak, modifier = Modifier.fillMaxWidth()) {
            Text(if (state.tampilkanKontak) "Sembunyikan Kontak" else "Tampilkan Kontak")
        }

        AnimatedVisibility(visible = state.tampilkanKontak) {
            ProfileCard(judul = "Kontak") {
                InfoItem(Icons.Default.Email, "Email", state.profil.email)
                InfoItem(Icons.Default.Phone, "Phone", state.profil.telepon)
                InfoItem(Icons.Default.LocationOn, "Location", state.profil.lokasi)
            }
        }
    }
}
