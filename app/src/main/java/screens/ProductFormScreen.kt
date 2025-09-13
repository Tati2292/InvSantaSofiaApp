@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.santasofia.inv.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.santasofia.inv.data.remote.Product

@Composable
fun ProductFormScreen(
    productId: String?,              // null -> crear, valor -> editar (id)
    onDone: () -> Unit               // callback para volver atrás al terminar
) {
    // Simulación de carga si es edición (puedes reemplazar por llamada real)
    val existing: Product? = remember(productId) {
        productId?.toLongOrNull()?.let { idNum ->
            Product(idNum.toInt(), "Producto $idNum", "Material", 10, 12345.0)
        }
    }

    var name by remember { mutableStateOf(existing?.name ?: "") }
    var category by remember { mutableStateOf(existing?.category ?: "") }
    var quantity by remember { mutableStateOf(existing?.quantity?.toString() ?: "") }
    var price by remember { mutableStateOf(existing?.price?.toString() ?: "") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (existing == null) "Nuevo producto" else "Editar producto") }
            )
        }
    ) { inner ->
        Column(
            modifier = Modifier
                .padding(inner)
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nombre") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = category,
                onValueChange = { category = it },
                label = { Text("Categoría") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = quantity,
                onValueChange = { quantity = it },
                label = { Text("Cantidad") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = price,
                onValueChange = { price = it },
                label = { Text("Precio") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = onDone) { Text("Cancelar") }
                Button(
                    onClick = {
                        // TODO: validar y guardar (crear o actualizar)
                        // Ej: si existing == null -> crear; else -> actualizar
                        onDone()
                    },
                    enabled = name.isNotBlank()
                ) { Text(if (existing == null) "Guardar" else "Actualizar") }
            }
        }
    }
}
