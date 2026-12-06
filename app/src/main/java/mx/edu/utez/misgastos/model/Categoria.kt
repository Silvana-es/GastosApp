package mx.edu.utez.misgastos.model

/** Categorías disponibles para clasificar un gasto. */
enum class Categoria(val etiqueta: String) {
    ALIMENTOS("Alimentos"),
    TRANSPORTE("Transporte"),
    SERVICIOS("Servicios"),
    ENTRETENIMIENTO("Entretenimiento"),
    EDUCACION("Educación"),
    OTROS("Otros")
}
