package com.example.minhasdespesas.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.minhasdespesas.data.model.Sonho
import kotlinx.coroutines.flow.Flow

@Dao
interface SonhoDao {
    @Query("SELECT * FROM sonhos ORDER BY id DESC")
    fun getAll(): Flow<List<Sonho>>

    @Insert
    suspend fun insert(sonho: Sonho)

    @Delete
    suspend fun delete(sonho: Sonho)
}
