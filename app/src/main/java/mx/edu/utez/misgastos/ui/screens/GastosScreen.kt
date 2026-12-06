package mx.edu.utez.misgastos.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import mx.edu.utez.misgastos.ui.components.FormularioGastoDialog
import mx.edu.utez.misgastos.ui.components.GastoItem
import mx.edu.utez.misgastos.ui.components.ResumenCard
import mx.edu.utez.misgastos.viewmodel.GastosViewModel

/** Pantalla principal (capa View): solo dibuja el estado y reenvía eventos al ViewModel. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GastosScreen(viewModel: GastosViewModel) {
    val estado by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Mis Gastos") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = viewModel::abrirFormulario) { Text("+") }
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    ResumenCard(total = estado.total, totalPorCategoria = estado.totalPorCategoria)
                }
                items(estado.gastos, key = { it.id }) { gasto ->
                    GastoItem(gasto = gasto, onEliminar = { viewModel.eliminarGasto(gasto.id) })
                }
            }
        }
    }

    if (estado.mostrarFormulario) {
        FormularioGastoDialog(
            error = estado.errorFormulario,
            onGuardar = viewModel::guardarGasto,
            onCancelar = viewModel::cerrarFormulario
        )
    }
}
