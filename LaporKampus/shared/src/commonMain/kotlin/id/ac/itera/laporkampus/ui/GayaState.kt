package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp

@Composable
fun JudulGayaBy() {
    var judul by remember { mutableStateOf("") }
    Column {
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul (by)") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}

@Composable
fun JudulGayaValue() {
    val judul = remember { mutableStateOf("") }
    Column {
        TextField(
            value = judul.value,
            onValueChange = { judul.value = it },
            label = { Text("Judul (.value)") }
        )
        Text("${judul.value.length} dari 40 karakter")
    }
}

@Composable
fun JudulGayaDestructuring() {
    val (judul, setJudul) = remember { mutableStateOf("") }
    Column {
        TextField(
            value = judul,
            onValueChange = { setJudul(it) },
            label = { Text("Judul (judul, setJudul)") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}

@Composable
fun TigaGayaState() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        JudulGayaBy()
        JudulGayaValue()
        JudulGayaDestructuring()
    }
}
