package mx.edu.utez.misgastos.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import mx.edu.utez.misgastos.model.Categoria
import mx.edu.utez.misgastos.repository.GastoRepository

/** Capa ViewModel: contiene la lógica de presentación y valida los datos. */
class GastosViewModel(
    private val repositorio: GastoRepository = GastoRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(construirEstado())
    val uiState: StateFlow<GastosUiState> = _uiState.asStateFlow()

    private fun construirEstado(previo: GastosUiState = GastosUiState()): GastosUiState {
        val lista = repositorio.gastos.value
        return previo.copy(
            gastos = lista,
            total = lista.sumOf { it.monto },
            totalPorCategoria = lista.groupBy { it.categoria }
                .mapValues { (_, items) -> items.sumOf { it.monto } }
        )
    }

    fun abrirFormulario() = _uiState.update { it.copy(mostrarFormulario = true, errorFormulario = null) }

    fun cerrarFormulario() = _uiState.update { it.copy(mostrarFormulario = false, errorFormulario = null) }

    fun guardarGasto(descripcion: String, montoTexto: String, categoria: Categoria) {
        val monto = montoTexto.toDoubleOrNull()
        when {
            descripcion.isBlank() ->
                _uiState.update { it.copy(errorFormulario = "Escribe una descripción") }
            monto == null || monto <= 0.0 ->
                _uiState.update { it.copy(errorFormulario = "Ingresa un monto mayor a cero") }
            else -> {
                repositorio.agregar(descripcion, monto, categoria)
                _uiState.update { construirEstado(it.copy(mostrarFormulario = false, errorFormulario = null)) }
            }
        }
    }

    fun eliminarGasto(id: Long) {
        repositorio.eliminar(id)
        _uiState.update { construirEstado(it) }
    }
}
