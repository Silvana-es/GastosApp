package mx.edu.utez.misgastos.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import mx.edu.utez.misgastos.model.Gasto
import mx.edu.utez.misgastos.util.formatoMoneda

/** Fila de la lista: descripción, categoría, monto y botón para eliminar. */
@Composable
fun GastoItem(
    gasto: Gasto,
    onEliminar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(Modifier.weight(1f)) {
                Text(gasto.descripcion, style = MaterialTheme.typography.titleMedium)
                Text(gasto.categoria.etiqueta, style = MaterialTheme.typography.bodySmall)
            }
            Text(
                formatoMoneda(gasto.monto),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            TextButton(onClick = onEliminar) { Text("Quitar") }
        }
    }
}
