package com.example.minhasdespesas.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sonhos")
data class Sonho(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val descricao: String,
    val valorEstimado: Double,
    val observacao: String = ""
)
