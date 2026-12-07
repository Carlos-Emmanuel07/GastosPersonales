package com.example.gastospersonales

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gastospersonales.ui.screens.AgregarGastoDialog
import com.example.gastospersonales.ui.screens.GastosScreen
import com.example.gastospersonales.viewmodel.GastosViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val viewModel: GastosViewModel = viewModel()
                val uiState by viewModel.uiState.collectAsState()

                GastosScreen(
                    gastos = uiState.gastos,
                    total = uiState.total,
                    onAbrirDialogo = { viewModel.abrirDialogo() },
                    onEliminarGasto = { id -> viewModel.eliminarGasto(id) }
                )

                if (uiState.mostrarDialogo) {
                    AgregarGastoDialog(
                        onGuardar = { concepto, categoria, monto ->
                            viewModel.guardarGasto(concepto, categoria, monto)
                        },
                        onCerrar = { viewModel.cerrarDialogo() }
                    )
                }
            }
        }
    }
}