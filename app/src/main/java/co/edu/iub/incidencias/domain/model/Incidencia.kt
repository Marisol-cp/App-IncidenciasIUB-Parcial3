package co.edu.iub.incidencias.domain.model

data class Incidencia(
    val publicId: String,
    val folio: String,
    val titulo: String,
    val descripcion: String,
    val reportadoPorNombre: String,
    val reportadoPorCorreo: String,
    val ubicacionNombre: String,
    val ubicacionCodigo: String,
    val edificioNombre: String,
    val categoriaNombre: String,
    val prioridadNombre: String,
    val prioridadNivel: Int,
    val estadoCodigo: String,
    val estadoNombre: String,
    val esFinal: Boolean,
    val estado: Boolean,
    val piso: String,
    val tipo: String,
    val creado: String,
    val actualizado: String,
    val resueltaEn: String?
)
