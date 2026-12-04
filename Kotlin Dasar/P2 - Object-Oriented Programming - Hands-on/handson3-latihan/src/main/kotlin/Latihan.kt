// Hands-on 3: Sealed Class untuk State

// TODO 1: sealed class, bukan class biasa
sealed class NetworkResult

// TODO 2: Loading tidak membawa data -> object (satu objek tunggal)
object Loading : NetworkResult()

// TODO 3: Success membawa data
data class Success(val data: String) : NetworkResult()

// TODO 4: Error membawa pesan
data class Error(val message: String) : NetworkResult()

fun describe(result: NetworkResult): String {
    // TODO 5: when exhaustive, tanpa else
    return when (result) {
        is Loading -> "Sedang memuat..."
        is Success -> "Berhasil: ${result.data}"
        is Error -> "Gagal: ${result.message}"
    }
}

fun main() {
    println(describe(Loading))
    println(describe(Success("Data pengguna berhasil diambil")))
    println(describe(Error("Koneksi terputus")))
}