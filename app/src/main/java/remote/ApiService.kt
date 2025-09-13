package com.santasofia.inv.remote

import com.google.gson.annotations.SerializedName
import retrofit2.http.*

data class Product(
    @SerializedName("idProducto") val id: Int? = null,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("categoria") val categoria: String,
    @SerializedName("precio") val precio: Double,
    @SerializedName("stock") val stock: Int
)

interface ApiService {
    @GET("api/productos")
    suspend fun getProducts(): List<Product>

    @GET("api/productos/{id}")
    suspend fun getProduct(@Path("id") id: Int): Product

    @POST("api/productos")
    suspend fun createProduct(@Body product: Product): Product

    @PUT("api/productos/{id}")
    suspend fun updateProduct(@Path("id") id: Int, @Body product: Product): Product

    @DELETE("api/productos/{id}")
    suspend fun deleteProduct(@Path("id") id: Int)
}
