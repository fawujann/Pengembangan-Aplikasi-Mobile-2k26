package com.itera.pam.myprofile.model

data class Profil(
    val nama: String,
    val peran: String,
    val bio: String,
    val email: String,
    val telepon: String,
    val lokasi: String
)

val profilContoh = Profil(
    nama = "Fauzan Naufal",
    peran = "Mahasiswa Teknik Informatika",
    bio = "Mahasiswa Teknik Informatika ITERA yang sedang belajar Kotlin Multiplatform dan Compose untuk membangun aplikasi Android dan desktop dari satu kode.",
    email = "fauzan@example.com",
    telepon = "+62 812-0000-0000",
    lokasi = "Lampung Selatan, Lampung"
)
