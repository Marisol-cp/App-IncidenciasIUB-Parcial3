package co.edu.iub.incidencias.domain.model

data class IncidenciaInput(
    val solicitudId: String,
    val qrPublicId: String,
    val categoriaPublicId: String,
    val prioridadPublicId: String,
    val titulo: String,
    val descripcion: String
)
