package com.example.minhasdespesas.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.minhasdespesas.data.AppDatabase
import com.example.minhasdespesas.data.model.Ganho
import com.example.minhasdespesas.data.model.Gasto
import com.example.minhasdespesas.data.model.Sonho
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar

@OptIn(ExperimentalCoroutinesApi::class)
class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val ganhoDao = db.ganhoDao()
    private val gastoDao = db.gastoDao()
    private val sonhoDao = db.sonhoDao()

    private val calendar = Calendar.getInstance()
    val mesSelecionado = MutableStateFlow(calendar.get(Calendar.MONTH) + 1)
    val anoSelecionado = MutableStateFlow(calendar.get(Calendar.YEAR))

    val ganhos: StateFlow<List<Ganho>> = mesSelecionado.flatMapLatest { mes ->
        anoSelecionado.flatMapLatest { ano ->
            ganhoDao.getByMesAno(mes, ano)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val gastos: StateFlow<List<Gasto>> = mesSelecionado.flatMapLatest { mes ->
        anoSelecionado.flatMapLatest { ano ->
            gastoDao.getByMesAno(mes, ano)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val totalGanhosMes: StateFlow<Double> = mesSelecionado.flatMapLatest { mes ->
        anoSelecionado.flatMapLatest { ano ->
            ganhoDao.getTotalByMesAno(mes, ano)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val totalGastosMes: StateFlow<Double> = mesSelecionado.flatMapLatest { mes ->
        anoSelecionado.flatMapLatest { ano ->
            gastoDao.getTotalByMesAno(mes, ano)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val totalGanhosGeral: StateFlow<Double> = ganhoDao.getTotal()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val totalGastosGeral: StateFlow<Double> = gastoDao.getTotal()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val sonhos: StateFlow<List<Sonho>> = sonhoDao.getAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setMesAno(mes: Int, ano: Int) {
        mesSelecionado.value = mes
        anoSelecionado.value = ano
    }

    fun addGanho(descricao: String, valor: Double) {
        viewModelScope.launch {
            ganhoDao.insert(
                Ganho(
                    descricao = descricao,
                    valor = valor,
                    mes = mesSelecionado.value,
                    ano = anoSelecionado.value
                )
            )
        }
    }

    fun deleteGanho(ganho: Ganho) {
        viewModelScope.launch { ganhoDao.delete(ganho) }
    }

    fun addGasto(descricao: String, valor: Double) {
        viewModelScope.launch {
            gastoDao.insert(
                Gasto(
                    descricao = descricao,
                    valor = valor,
                    mes = mesSelecionado.value,
                    ano = anoSelecionado.value
                )
            )
        }
    }

    fun deleteGasto(gasto: Gasto) {
        viewModelScope.launch { gastoDao.delete(gasto) }
    }

    fun addSonho(descricao: String, valorEstimado: Double, observacao: String) {
        viewModelScope.launch {
            sonhoDao.insert(
                Sonho(
                    descricao = descricao,
                    valorEstimado = valorEstimado,
                    observacao = observacao
                )
            )
        }
    }

    fun deleteSonho(sonho: Sonho) {
        viewModelScope.launch { sonhoDao.delete(sonho) }
    }
}
