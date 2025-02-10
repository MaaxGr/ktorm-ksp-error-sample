package de.maaxgr.sample

import org.ktorm.database.Database
import org.ktorm.ksp.annotation.PrimaryKey
import org.ktorm.ksp.annotation.Table
import java.sql.Date

class MyNeukundenDao(private val database: Database) {

    @Table("neukunden")
    data class DBNeukundenEntity(
        @PrimaryKey
        val id: Int,
        val adrid: Int,
        val name: String?,
        val strasse: String?,
        val land: String?,
        val plz: String?,
        val ort: String?,
        val datAnlageAdresse: Date?,
        val adrKlasse: String,
        val adrKlasseBez: String?,
        val klasseVk: String?,
    )

}
