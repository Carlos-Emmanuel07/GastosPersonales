package com.example.gastospersonales.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.gastospersonales.model.Gasto


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GastosScreen(
    gastos: List<Gasto>,
    total: Double,
    onAbrirDialogo: () -> Unit,
    onEliminarGasto: (Int) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Gastos Personales") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAbrirDialogo) {
                Icon(Icons.Default.Add, contentDescription = "Nuevo gasto")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Total de gastos", style = MaterialTheme.typography.labelLarge)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "$${"%.2f".format(total)}",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (gastos.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Sin gastos registrados todavía.")
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(gastos, key = { it.id }) { gasto ->
                        GastoCard(
                            gasto = gasto,
                            onEliminar = { onEliminarGasto(gasto.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun GastoCard(
    gasto: Gasto,
    onEliminar: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(gasto.concepto, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = gasto.categoria,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Text(
                text = "-$${"%.2f".format(gasto.monto)}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
            IconButton(onClick = onEliminar) {
                Icon(Icons.Default.Delete, contentDescription = "Borrar")
            }
        }
    }
}