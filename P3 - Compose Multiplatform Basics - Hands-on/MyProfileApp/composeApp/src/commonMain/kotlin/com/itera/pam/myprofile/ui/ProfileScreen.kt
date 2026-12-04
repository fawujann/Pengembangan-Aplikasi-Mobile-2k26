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
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.myprofile.model.Profil

@Composable
fun ProfileScreen(profil: Profil) {
    var tampilkanKontak by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ProfileHeader(profil)

        ProfileCard(judul = "Tentang Saya") {
            Text(profil.bio)
        }

        Button(
            onClick = { tampilkanKontak = !tampilkanKontak },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (tampilkanKontak) "Sembunyikan Kontak" else "Tampilkan Kontak")
        }

        AnimatedVisibility(visible = tampilkanKontak) {
            ProfileCard(judul = "Kontak") {
                InfoItem(Icons.Default.Email, "Email", profil.email)
                InfoItem(Icons.Default.Phone, "Phone", profil.telepon)
                InfoItem(Icons.Default.LocationOn, "Location", profil.lokasi)
            }
        }
    }
}
