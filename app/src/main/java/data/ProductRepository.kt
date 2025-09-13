package com.santasofia.inv.data

import com.santasofia.inv.remote.ApiService
import com.santasofia.inv.remote.Product
import com.santasofia.inv.remote.RetrofitClient

class ProductRepository(
    private val api: ApiService = RetrofitClient.api
) {
    suspend fun list() = api.getProducts()

    suspend fun create(p: Product) = api.createProduct(p)

    suspend fun update(p: Product) = api.updateProduct(requireNotNull(p.id), p)

    suspend fun delete(id: Int) = api.deleteProduct(id)
}
