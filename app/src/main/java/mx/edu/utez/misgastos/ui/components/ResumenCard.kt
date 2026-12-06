package mx.edu.utez.misgastos.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import mx.edu.utez.misgastos.model.Categoria
import mx.edu.utez.misgastos.util.formatoMoneda

/** Tarjeta con el total gastado y el desglose por categoría. */
@Composable
fun ResumenCard(
    total: Double,
    totalPorCategoria: Map<Categoria, Double>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("Total gastado", style = MaterialTheme.typography.labelLarge)
            Text(
                formatoMoneda(total),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            if (totalPorCategoria.isNotEmpty()) {
                Spacer(Modifier.height(8.dp))
                totalPorCategoria.forEach { (categoria, monto) ->
                    Text(
                        "${categoria.etiqueta}: ${formatoMoneda(monto)}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}
