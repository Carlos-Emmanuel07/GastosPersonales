package com.example.gastospersonales.model

data class Gasto(
    val id: Int,
    val concepto: String,
    val categoria: String,
    val monto: Double
)