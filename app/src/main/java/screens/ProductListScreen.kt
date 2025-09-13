@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.santasofia.inv.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.santasofia.inv.data.remote.Product

@Composable
fun ProductListScreen(
    onAdd: () -> Unit,
    onEdit: (id: Int) -> Unit
) {
    // Lista demo en memoria (conéctala a tu repositorio cuando tengas backend)
    val products = remember {
        mutableStateListOf(
            Product(1, "Taladro", "Herramienta", 2, 150000.0),
            Product(2, "Cemento", "Material", 10, 30000.0)
        )
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Productos") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAdd) { Text("+") }
        }
    ) { inner ->
        LazyColumn(modifier = Modifier.padding(inner)) {
            items(products) { p ->
                ListItem(
                    headlineContent = { Text(p.name) },
                    supportingContent = {
                        Text("${p.category} • ${p.quantity} und • $${p.price}")
                    },
                    modifier = Modifier.clickable { onEdit(p.id) }
                )
                Divider()
            }
        }
    }
}
