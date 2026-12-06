package mx.edu.utez.misgastos.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val EsquemaClaro = lightColorScheme(
    primary = VerdePrimario,
    primaryContainer = VerdeClaro,
    background = FondoClaro,
    surface = FondoClaro,
    error = RojoError
)

@Composable
fun MisGastosTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EsquemaClaro,
        content = content
    )
}
