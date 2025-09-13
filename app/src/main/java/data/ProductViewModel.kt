package com.santasofia.inv.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.santasofia.inv.remote.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class ProductUiState(
    val loading: Boolean = false,
    val items: List<Product> = emptyList(),
    val error: String? = null
)

class ProductViewModel(
    private val repo: ProductRepository = ProductRepository()
) : ViewModel() {

    private val _state = MutableStateFlow(ProductUiState())
    val state: StateFlow<ProductUiState> = _state

    fun load() {
        _state.value = _state.value.copy(loading = true, error = null)
        viewModelScope.launch {
            runCatching { repo.list() }
                .onSuccess { _state.value = _state.value.copy(loading = false, items = it) }
                .onFailure { _state.value = _state.value.copy(loading = false, error = it.message) }
        }
    }

    fun add(nombre: String, categoria: String, precio: Double, stock: Int, onDone: (() -> Unit)? = null) {
        viewModelScope.launch {
            runCatching { repo.create(Product(null, nombre, categoria, precio, stock)) }
                .onSuccess { load(); onDone?.invoke() }
                .onFailure { _state.value = _state.value.copy(error = it.message) }
        }
    }

    fun update(p: Product, onDone: (() -> Unit)? = null) {
        val id = p.id ?: return
        viewModelScope.launch {
            runCatching { repo.update(p.copy(id = id)) }
                .onSuccess { load(); onDone?.invoke() }
                .onFailure { _state.value = _state.value.copy(error = it.message) }
        }
    }

    fun delete(id: Int) {
        viewModelScope.launch {
            runCatching { repo.delete(id) }
                .onSuccess { load() }
                .onFailure { _state.value = _state.value.copy(error = it.message) }
        }
    }
}
