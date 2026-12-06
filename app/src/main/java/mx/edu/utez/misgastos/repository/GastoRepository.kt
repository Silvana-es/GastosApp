package mx.edu.utez.misgastos.repository

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import mx.edu.utez.misgastos.model.Categoria
import mx.edu.utez.misgastos.model.Gasto

/**
 * Fuente única de datos de gastos (capa Model).
 * Se mantiene en memoria para simplificar el caso práctico; en producción
 * se sustituiría por Room sin cambiar el ViewModel.
 */
class GastoRepository {

    private var siguienteId = 1L

    private val _gastos = MutableStateFlow(
        listOf(
            Gasto(siguienteId++, "Despensa semanal", 850.0, Categoria.ALIMENTOS),
            Gasto(siguienteId++, "Pasaje de autobús", 120.0, Categoria.TRANSPORTE)
        )
    )
    val gastos: StateFlow<List<Gasto>> = _gastos.asStateFlow()

    fun agregar(descripcion: String, monto: Double, categoria: Categoria) {
        val nuevo = Gasto(siguienteId++, descripcion.trim(), monto, categoria)
        _gastos.update { listOf(nuevo) + it }
    }

    fun eliminar(id: Long) {
        _gastos.update { lista -> lista.filterNot { it.id == id } }
    }
}
