package co.edu.iub.incidencias.domain.model

data class AreaResponsable(
    val publicId: String,
    val codigo: String,
    val nombre: String
)

data class AsignacionResumen(
    val publicId: String,
    val areaPublicId: String,
    val areaCodigo: String,
    val areaNombre: String,
    val responsablePublicId: String?,
    val responsableNombre: String?,
    val responsableCorreo: String?,
    val asignadoEn: String,
    val finalizadoEn: String?,
    val observaciones: String?
)

data class Asignacion(
    val publicId: String,
    val areaPublicId: String,
    val areaCodigo: String,
    val areaNombre: String,
    val responsablePublicId: String?,
    val responsableNombre: String?,
    val responsableCorreo: String?,
    val asignadoEn: String,
    val finalizadoEn: String?,
    val observaciones: String?,
    val incidenciaPublicId: String,
    val folio: String,
    val asignadoPorPublicId: String,
    val asignadoPorNombre: String,
    val estado: Boolean
)

data class IncidenciaGestion(
    val publicId: String,
    val folio: String,
    val titulo: String,
    val reportadoPorNombre: String,
    val ubicacionNombre: String,
    val edificioNombre: String,
    val categoriaNombre: String,
    val prioridadNombre: String,
    val prioridadNivel: Int,
    val estadoCodigo: String,
    val estadoNombre: String,
    val esFinal: Boolean,
    val creado: String,
    val actualizado: String,
    val asignacion: AsignacionResumen?
)

data class EstadoActual(
    val publicId: String,
    val folio: String,
    val estadoPublicId: String,
    val codigo: String,
    val nombre: String,
    val esFinal: Boolean,
    val actualizado: String,
    val resueltaEn: String?,
    val asignacion: AsignacionResumen?
)

data class HistorialEstado(
    val publicId: String,
    val cambiadoPorNombre: String,
    val estadoAnteriorNombre: String?,
    val estadoNuevoNombre: String,
    val observacion: String?,
    val creado: String
)
