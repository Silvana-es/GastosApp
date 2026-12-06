package mx.edu.utez.misgastos.util

import java.text.NumberFormat
import java.util.Locale

private val formatoMx: NumberFormat = NumberFormat.getCurrencyInstance(Locale("es", "MX"))

/** Convierte un monto a texto de moneda mexicana, por ejemplo "$850.00". */
fun formatoMoneda(monto: Double): String = formatoMx.format(monto)
