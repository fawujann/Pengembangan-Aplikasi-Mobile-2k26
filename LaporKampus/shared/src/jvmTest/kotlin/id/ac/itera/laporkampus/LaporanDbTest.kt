package id.ac.itera.laporkampus

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import id.ac.itera.laporkampus.db.LaporKampusDb
import kotlin.test.Test
import kotlin.test.assertEquals

class LaporanDbTest {
    @Test
    fun simpanDuaKaliLaluAmbilSemua() {
        val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        LaporKampusDb.Schema.create(driver)
        val q = LaporKampusDb(driver).laporanQueries

        q.simpan(7, "AC mati", "GKU 1 R201", "Diproses", "Pak Joko")
        q.simpan(8, "Kursi patah", "GKU 2 R305", "Baru", null)

        val semua = q.semua().executeAsList()
        semua.forEach { println("[semua] $it") }
        println("[byId 7] ${q.byId(7).executeAsOneOrNull()}")

        assertEquals(listOf(8L, 7L), semua.map { it.id })
    }
}
