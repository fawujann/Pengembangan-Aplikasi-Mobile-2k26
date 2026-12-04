package id.ac.itera.laporkampus.data

import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ResponseException
import kotlinx.io.IOException

fun pesanUntuk(e: Throwable): String = when (e) {
    is HttpRequestTimeoutException -> "Server terlalu lama menjawab"
    is ResponseException -> {
        val kode = e.response.status.value
        "${artiStatus(kode)} ($kode)"
    }
    is IOException -> "Tidak ada koneksi internet"
    else -> "Terjadi kesalahan, coba lagi"
}
