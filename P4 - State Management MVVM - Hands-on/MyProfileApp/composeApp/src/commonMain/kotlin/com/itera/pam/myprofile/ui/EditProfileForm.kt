package com.itera.pam.myprofile.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EditProfileForm(
    nama: String,
    bio: String,
    galatNama: String?,
    bisaSimpan: Boolean,
    onNamaChange: (String) -> Unit,
    onBioChange: (String) -> Unit,
    onSimpan: () -> Unit,
    onBatal: () -> Unit
) {
    ProfileCard(judul = "Edit Profil") {
        KolomTeks("Nama", nama, onNamaChange, pesanGalat = galatNama)
        KolomTeks("Bio", bio, onBioChange, satuBaris = false)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.End)
        ) {
            OutlinedButton(onClick = onBatal) { Text("Batal") }
            Button(onClick = onSimpan, enabled = bisaSimpan) { Text("Simpan") }
        }
    }
}
