package id.ac.itera.laporkampus.data

import kotlinx.serialization.Serializable

@Serializable
data class LaporanDto(
    val userId: Int,
    val id: Int,
    val title: String,
    val completed: Boolean,
)

@Serializable
data class LaporanBaruDto(
    val userId: Int,
    val title: String,
    val completed: Boolean = false,
)
