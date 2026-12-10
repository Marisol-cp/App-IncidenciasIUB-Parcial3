package co.edu.iub.incidencias.domain.model

data class CategoriaOpcion(
    val publicId: String,
    val codigo: String,
    val nombre: String,
    val descripcion: String?
)

data class PrioridadOpcion(
    val publicId: String,
    val codigo: String,
    val nombre: String,
    val nivel: Int
)

data class EstadoOpcion(
    val publicId: String,
    val codigo: String,
    val nombre: String
)

data class IncidenciaOpciones(
    val categorias: List<CategoriaOpcion>,
    val prioridades: List<PrioridadOpcion>,
    val estadoInicial: EstadoOpcion
)
