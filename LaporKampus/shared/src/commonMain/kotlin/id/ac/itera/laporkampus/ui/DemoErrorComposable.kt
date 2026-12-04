package id.ac.itera.laporkampus.ui

import androidx.compose.runtime.Composable

/*
 * SEBELUM (salah) — fungsi biasa memanggil fungsi @Composable:
 *
 *     fun tampilkanSapaan() {
 *         SapaanPelapor(nama = "Fauzan")
 *     }
 *
 * Pesan error dari compiler (./gradlew :shared:compileKotlinJvm):
 *
 *   e: .../ui/DemoErrorComposable.kt:4:5 Functions which invoke @Composable functions
 *      must be marked with the @Composable annotation
 *   e: .../ui/DemoErrorComposable.kt:5:5 @Composable invocations can only happen from
 *      the context of a @Composable function
 *
 * Penyebab: fungsi @Composable butuh "Composer" (konteks komposisi) yang
 * diteruskan diam-diam oleh compiler. Fungsi biasa tidak punya konteks itu.
 *
 * SESUDAH (benar) — pemanggilnya juga diberi anotasi @Composable:
 */
@Composable
fun TampilkanSapaan() {
    SapaanPelapor(nama = "Fauzan")
}
