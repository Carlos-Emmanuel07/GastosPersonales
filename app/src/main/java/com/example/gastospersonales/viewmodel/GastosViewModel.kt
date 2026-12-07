package com.example.gastospersonales.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gastospersonales.model.Gasto
import com.example.gastospersonales.model.GastosRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class GastosUiState(
    val gastos: List<Gasto> = emptyList(),
    val total: Double = 0.0,
    val mostrarDialogo: Boolean = false
)

class GastosViewModel(
    private val repository: GastosRepository = GastosRepository()
) : ViewModel() {

    private val _mostrarDialogo = MutableStateFlow(false)

    val uiState: StateFlow<GastosUiState> = combine(
        repository.gastos,
        _mostrarDialogo
    ) { gastos, mostrarDialogo ->
        GastosUiState(
            gastos = gastos,
            total = gastos.sumOf { it.monto },
            mostrarDialogo = mostrarDialogo
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = GastosUiState()
    )

    fun abrirDialogo() {
        _mostrarDialogo.value = true
    }

    fun cerrarDialogo() {
        _mostrarDialogo.value = false
    }

    fun guardarGasto(concepto: String, categoria: String, montoTexto: String) {
        val monto = montoTexto.toDoubleOrNull()
        if (concepto.isNotBlank() && monto != null && monto > 0.0) {
            repository.agregar(concepto, categoria, monto)
            _mostrarDialogo.value = false
        }
    }

    fun eliminarGasto(id: Int) {
        repository.eliminar(id)
    }
}