package com.itera.pam.myprofile

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import com.itera.pam.myprofile.model.profilContoh
import com.itera.pam.myprofile.ui.ProfileScreen

@Composable
fun App() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            ProfileScreen(profilContoh)
        }
    }
}
