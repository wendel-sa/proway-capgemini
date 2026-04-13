package com.example.minhasdespesas.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.minhasdespesas.data.model.Ganho
import kotlinx.coroutines.flow.Flow

@Dao
interface GanhoDao {
    @Query("SELECT * FROM ganhos WHERE mes = :mes AND ano = :ano ORDER BY id DESC")
    fun getByMesAno(mes: Int, ano: Int): Flow<List<Ganho>>

    @Query("SELECT COALESCE(SUM(valor), 0) FROM ganhos WHERE mes = :mes AND ano = :ano")
    fun getTotalByMesAno(mes: Int, ano: Int): Flow<Double>

    @Query("SELECT COALESCE(SUM(valor), 0) FROM ganhos")
    fun getTotal(): Flow<Double>

    @Insert
    suspend fun insert(ganho: Ganho)

    @Delete
    suspend fun delete(ganho: Ganho)
}
