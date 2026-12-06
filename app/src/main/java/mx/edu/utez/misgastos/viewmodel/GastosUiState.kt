package mx.edu.utez.misgastos.viewmodel

import mx.edu.utez.misgastos.model.Categoria
import mx.edu.utez.misgastos.model.Gasto

/** Estado inmutable que la vista (Compose) observa y dibuja. */
data class GastosUiState(
    val gastos: List<Gasto> = emptyList(),
    val total: Double = 0.0,
    val totalPorCategoria: Map<Categoria, Double> = emptyMap(),
    val mostrarFormulario: Boolean = false,
    val errorFormulario: String? = null
)
