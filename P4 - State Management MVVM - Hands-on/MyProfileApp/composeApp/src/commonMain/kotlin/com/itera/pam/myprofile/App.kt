package com.itera.pam.myprofile

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.itera.pam.myprofile.ui.ProfileScreen
import com.itera.pam.myprofile.ui.theme.ProfileTheme
import com.itera.pam.myprofile.viewmodel.ProfileViewModel

@Composable
fun App(vm: ProfileViewModel = viewModel { ProfileViewModel() }) {
    val state by vm.uiState.collectAsState()
    ProfileTheme(darkMode = state.darkMode) {
        Surface(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.safeContentPadding()) {
                ProfileScreen(
                    state = state,
                    onDarkModeChange = vm::aturDarkMode,
                    onMulaiEdit = vm::mulaiEdit,
                    onNamaChange = vm::ubahNama,
                    onBioChange = vm::ubahBio,
                    onSimpan = vm::simpan,
                    onBatal = vm::batal,
                    onGantiTampilanKontak = vm::gantiTampilanKontak
                )
            }
        }
    }
}
