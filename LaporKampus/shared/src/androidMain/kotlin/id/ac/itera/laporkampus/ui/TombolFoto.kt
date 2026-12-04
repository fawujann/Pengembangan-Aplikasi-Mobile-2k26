package id.ac.itera.laporkampus.ui

import android.Manifest
import android.app.Activity
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat

@Composable
fun TombolFoto(onFoto: (Bitmap?) -> Unit) {
    val context = LocalContext.current
    var ditolak by remember { mutableStateOf(false) }
    var ditolakPermanen by remember { mutableStateOf(false) }
    val kamera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { onFoto(it) }
    val izin = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { boleh ->
        ditolak = !boleh
        ditolakPermanen = !boleh && !ActivityCompat.shouldShowRequestPermissionRationale(
            context as Activity, Manifest.permission.CAMERA
        )
        if (boleh) kamera.launch(null)
    }
    Column {
        Button(onClick = { izin.launch(Manifest.permission.CAMERA) }) {
            Text("Ambil foto bukti")
        }
        if (ditolak) {
            Text("Foto membantu petugas melihat kerusakan. Tanpa foto, laporan tetap terkirim.")
            if (ditolakPermanen) {
                TextButton(onClick = { bukaPengaturan(context) }) { Text("Buka Pengaturan") }
            }
        }
    }
}

@Composable
fun FotoBukti() {
    var foto by remember { mutableStateOf<Bitmap?>(null) }
    Column {
        TombolFoto { hasil -> if (hasil != null) foto = hasil }
        foto?.let {
            Text("Foto terlampir, ${it.width}x${it.height} piksel")
            Image(it.asImageBitmap(), contentDescription = "Foto bukti", Modifier.size(160.dp))
        }
    }
}
