package com.example.gastospersonales.model

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GastosRepository {
    private val _gastos = MutableStateFlow(
        listOf(
            Gasto(1, "Comida corrido", "Comida", 95.0),
            Gasto(2, "Camión", "Transporte", 20.0),
            Gasto(3, "Internet", "Servicios", 350.0)
        )
    )
    val gastos: StateFlow<List<Gasto>> = _gastos.asStateFlow()

    private var siguienteId = 4

    fun agregar(concepto: String, categoria: String, monto: Double) {
        val nuevoGasto = Gasto(
            id = siguienteId++,
            concepto = concepto.trim(),
            categoria = categoria.trim().ifEmpty { "General" },
            monto = monto
        )
        _gastos.update { lista -> listOf(nuevoGasto) + lista }
    }

    fun eliminar(id: Int) {
        _gastos.update { lista -> lista.filterNot { it.id == id } }
    }
}