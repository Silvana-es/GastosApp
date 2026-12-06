package mx.edu.utez.misgastos.model

/** Entidad de dominio: un gasto personal registrado por el usuario. */
data class Gasto(
    val id: Long,
    val descripcion: String,
    val monto: Double,
    val categoria: Categoria
)
