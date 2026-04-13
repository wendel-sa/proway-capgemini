package com.example.minhasdespesas.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.minhasdespesas.data.dao.GanhoDao
import com.example.minhasdespesas.data.dao.GastoDao
import com.example.minhasdespesas.data.dao.SonhoDao
import com.example.minhasdespesas.data.model.Ganho
import com.example.minhasdespesas.data.model.Gasto
import com.example.minhasdespesas.data.model.Sonho

@Database(entities = [Ganho::class, Gasto::class, Sonho::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun ganhoDao(): GanhoDao
    abstract fun gastoDao(): GastoDao
    abstract fun sonhoDao(): SonhoDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "minhas_despesas_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
