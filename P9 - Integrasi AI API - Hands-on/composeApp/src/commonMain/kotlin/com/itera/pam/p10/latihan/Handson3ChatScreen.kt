package com.itera.pam.p10.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.itera.pam.p10.AiRepository
import kotlinx.coroutines.launch
import androidx.compose.ui.unit.dp

// Hands-on 3: AI-Powered Chat UI
// Tugas: buat UI chat sederhana: TextField input, tombol "Kirim", daftar
// bubble pesan (isUser: Boolean, text: String) yang bisa di-scroll, dan
// indikator loading saat menunggu jawaban dari AiRepository.ask()
// (pakai MockAiRepository() secara default).
//
// CATATAN: layar ini sengaja hanya menampilkan placeholder di bawah sampai
// semua TODO dilengkapi — itu bagian dari latihan.

data class ChatMessage(val isUser: Boolean, val text: String)

@Composable
fun Handson3Screen() {
    // TODO 1: Buat state `messages`: remember { mutableStateOf(listOf<ChatMessage>()) }
    // TODO 2: Buat state `input` (String, awalnya "") dan `isLoading` (Boolean, awalnya false)
    // TODO 3: Buat Column berisi:
    //   - LazyColumn yang menampilkan semua `messages` (beda alignment untuk isUser=true/false)
    //   - CircularProgressIndicator jika isLoading == true
    //   - Row berisi OutlinedTextField(input) + Button("Kirim")
    // TODO 4: Saat "Kirim" diklik:
    //   - tambahkan ChatMessage(isUser = true, text = input) ke `messages`
    //   - kosongkan `input`, set isLoading = true
    //   - di dalam rememberCoroutineScope().launch { ... }, panggil
    //     MockAiRepository().ask(pertanyaan), lalu tambahkan hasilnya sebagai
    //     ChatMessage(isUser = false, text = hasil) ke `messages`
    //   - set isLoading = false setelah selesai

    var messages by remember { mutableStateOf(listOf<ChatMessage>()) }
    var input by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val repository: AiRepository = remember { RealAiRepository() }
    val daftar = rememberLazyListState()
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) daftar.animateScrollToItem(messages.lastIndex)
    }

    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Hands-on 3: AI-Powered Chat")
        LazyColumn(Modifier.fillMaxWidth().height(420.dp), state = daftar, verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(messages) { pesan ->
                Box(
                    Modifier.fillMaxWidth(),
                    contentAlignment = if (pesan.isUser) Alignment.CenterEnd else Alignment.CenterStart
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (pesan.isUser) MaterialTheme.colorScheme.primaryContainer
                        else MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.widthIn(max = 280.dp)
                    ) {
                        Text(
                            (if (pesan.isUser) "Kamu: " else "AI: ") + pesan.text,
                            Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }
        if (isLoading) CircularProgressIndicator()
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(input, { input = it }, Modifier.weight(1f), label = { Text("Pesan") })
            Button(enabled = !isLoading && input.isNotBlank(), onClick = {
                val pertanyaan = input
                messages = messages + ChatMessage(isUser = true, text = pertanyaan)
                input = ""
                isLoading = true
                scope.launch {
                    val hasil = repository.ask(buildPrompt(pertanyaan)).getOrElse { "Gagal: ${it.message}" }
                    messages = messages + ChatMessage(isUser = false, text = hasil)
                    isLoading = false
                }
            }) { Text("Kirim") }
        }
    }
}
