package com.example.minhasdespesas.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ganhos")
data class Ganho(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val descricao: String,
    val valor: Double,
    val mes: Int,
    val ano: Int
)
