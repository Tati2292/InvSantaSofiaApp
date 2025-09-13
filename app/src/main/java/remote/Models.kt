package com.santasofia.inv.data.remote


// Modelo de usuario
data class User(
    val id: Int,
    val name: String,
    val email: String,
    val password: String
)

// Modelo de producto
data class Product(
    val id: Int,
    val name: String,
    val category: String,   // Herramienta, Material, Maquinaria
    val quantity: Int,
    val price: Double
)
