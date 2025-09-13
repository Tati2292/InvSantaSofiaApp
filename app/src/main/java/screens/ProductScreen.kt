package com.santasofia.inv.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.santasofia.inv.data.remote.Product
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue


@Composable
fun ProductScreen(
    onCreate: () -> Unit,
    onEdit: (Product) -> Unit
) {
    // Datos de ejemplo (luego se conectan a MySQL)
    var products by remember {
        mutableStateOf(
            listOf(
                Product(1, "Taladro", "Herramienta", 5, 250000.0),
                Product(2, "Cemento 50kg", "Material", 30, 38000.0)
            )
        )
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onCreate) {
                Text("+")
            }
        }
    ) { padding ->
        LazyColumn(Modifier.padding(padding).padding(16.dp)) {
            items(products) { p ->
                Card(Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
                    Column(Modifier.padding(12.dp)) {
                        Text(p.name, style = MaterialTheme.typography.titleMedium)
                        Text("Categoría: ${p.category}")
                        Text("Cantidad: ${p.quantity}")
                        Text("Precio: ${p.price}")
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                            TextButton(onClick = { onEdit(p) }) { Text("Editar") }
                        }
                    }
                }
            }
        }
    }
}
